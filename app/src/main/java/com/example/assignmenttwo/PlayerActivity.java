package com.example.assignmenttwo;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Player screen: shows the score just achieved, asks for the player's name and avatar
 * colour, then adds the result to the leaderboard.
 */
public class PlayerActivity extends AppCompatActivity {

    /** Intent extra carrying the score from the finished game. */
    public static final String EXTRA_FINAL_SCORE = "finalScore";

    /**
     * Avatar drawables in the same order as the radio buttons in
     * {@code activity_player.xml}: Grey, Blue, Orange, Green, Purple, Pink.
     */
    private static final int[] AVATAR_RESOURCES = {
            R.drawable.img_grey_mole,
            R.drawable.img_blue_mole,
            R.drawable.img_orange_mole,
            R.drawable.img_green_mole,
            R.drawable.img_purple_mole,
            R.drawable.img_pink_mole
    };

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);

        finalScore = getIntent().getIntExtra(EXTRA_FINAL_SCORE, 0);
        tv_playerscore.setText(getString(R.string.score_value, finalScore));

        leaderboardInstance = Leaderboard.getInstance();
    }

    /** Called by the Submit button in {@code activity_player.xml}. */
    public void onclickSubmit(View view) {
        String name = et_playername.getText().toString().trim();
        if (name.isEmpty()) {
            name = getString(R.string.default_player_name);
        }

        Player player = new Player(name, selectedAvatar(), finalScore);
        leaderboardInstance.updateLeaderboard(player);

        startActivity(new Intent(this, LeaderboardActivity.class));
    }

    /** The avatar that matches the selected radio button, or grey when nothing is selected. */
    private Drawable selectedAvatar() {
        int checkedId = rg_avatar.getCheckedRadioButtonId();
        int checkedIndex = checkedId == View.NO_ID
                ? -1
                : rg_avatar.indexOfChild(findViewById(checkedId));
        int resourceId = checkedIndex < 0 ? AVATAR_RESOURCES[0] : AVATAR_RESOURCES[checkedIndex];
        return getDrawable(resourceId);
    }
}
