package com.example.assignmenttwo;

import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * Runs one game of Whack-a-Mole.
 *
 * <p>The game lasts {@link #GAME_DURATION} milliseconds. While it runs, a mole appears in a
 * random hole every {@link #MOLE_DISPLAY_TIME} milliseconds; tapping that hole hides the mole
 * and adds a point. When the countdown reaches zero the final score is passed to
 * {@link PlayerActivity}.</p>
 */
public class GameLogic {

    /** How long a mole stays up before the next one appears. */
    private static final long MOLE_DISPLAY_TIME = 1000;

    /** Length of one game. */
    private static final long GAME_DURATION = 30000;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;
    private final Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private final Random random;
    private final ArrayList<Mole> moles;
    private final TextView scoreTextView;
    private final TextView timerTextView;
    private boolean isGameRunning;
    private final Context context;

    /**
     * Creates the logic for one board.
     *
     * @param context     context used to start the next activity
     * @param moleViews   the nine hole ImageViews, in board order
     * @param scoreText   label showing the current score
     * @param timerText   label showing the time remaining
     */
    public GameLogic(Context context, ArrayList<ImageView> moleViews, TextView scoreText,
                     TextView timerText) {
        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;
        this.moles = new ArrayList<>();
        this.random = new Random();
        this.moleHandler = new Handler(Looper.getMainLooper());
        this.currentMoleIndex = -1;
        this.timeRemaining = (int) (GAME_DURATION / 1000);

        for (int i = 0; i < moleViews.size(); i++) {
            final Mole mole = new Mole(i, moleViews.get(i));
            mole.getImageView().setOnClickListener(view -> onMoleTapped(mole));
            moles.add(mole);
        }
    }

    /** Resets the score and starts both the countdown and the mole loop. */
    public void startGame() {
        currentScore = 0;
        currentMoleIndex = -1;
        timeRemaining = (int) (GAME_DURATION / 1000);
        isGameRunning = true;

        updateScoreText();
        timerTextView.setText(context.getString(R.string.time_remaining, timeRemaining));

        startTimer();
        startMoleLoop();
    }

    /** Starts a 30 second countdown that ticks once per second. */
    public void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) Math.ceil(millisUntilFinished / 1000.0);
                timerTextView.setText(context.getString(R.string.time_remaining, timeRemaining));
            }

            @Override
            public void onFinish() {
                timeRemaining = 0;
                timerTextView.setText(context.getString(R.string.time_remaining, timeRemaining));
                endGame();
            }
        };
        gameTimer.start();
    }

    /** Starts the repeating task that moves the mole to a new hole. */
    private void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) {
                    return;
                }
                int nextIndex = random.nextInt(moles.size());
                if (nextIndex == currentMoleIndex) {
                    nextIndex = (nextIndex + 1) % moles.size();
                }
                hideMole();
                showMole(nextIndex);
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
        moleHandler.post(moleRunnable);
    }

    /** Stops any pending mole from appearing. */
    private void stopMoleLoop() {
        if (moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }
    }

    /** Shows the mole in the given hole. */
    private void showMole(int index) {
        currentMoleIndex = index;
        Mole mole = moles.get(index);
        mole.setVisible(true);
        mole.getImageView().setImageResource(R.drawable.img_with_mole);
    }

    /** Hides whichever mole is currently showing, if any. */
    private void hideMole() {
        if (currentMoleIndex < 0) {
            return;
        }
        Mole mole = moles.get(currentMoleIndex);
        mole.setVisible(false);
        mole.getImageView().setImageResource(R.drawable.img_without_mole);
        currentMoleIndex = -1;
    }

    /** Refreshes the score label from {@link #currentScore}. */
    private void updateScoreText() {
        scoreTextView.setText(context.getString(R.string.score_value, currentScore));
    }

    /** Handles a tap on a hole: only a visible mole scores a point. */
    private void onMoleTapped(Mole mole) {
        if (!isGameRunning || !mole.isVisible()) {
            return;
        }
        currentScore++;
        hideMole();
        updateScoreText();
    }

    /** Stops the countdown and the mole loop and opens the player screen. */
    private void endGame() {
        isGameRunning = false;
        stopMoleLoop();
        hideMole();

        Intent intent = new Intent(context, PlayerActivity.class);
        intent.putExtra(PlayerActivity.EXTRA_FINAL_SCORE, currentScore);
        context.startActivity(intent);
    }

    /** Stops the game immediately, for example when the screen is closed. */
    public void stopGame() {
        isGameRunning = false;
        stopMoleLoop();
        if (gameTimer != null) {
            gameTimer.cancel();
        }
    }
}
