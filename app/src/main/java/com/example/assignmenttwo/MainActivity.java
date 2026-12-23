package com.example.assignmenttwo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Main menu of the Whack-a-Mole application.
 *
 * <p>The Play Game and Leaderboard buttons are wired through {@code android:onClick} in
 * {@code activity_main.xml}, which calls {@link #onClickPlay(View)} and
 * {@link #onClickLeaderboard(View)}.</p>
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    /** Opens the game screen. */
    public void onClickPlay(View view) {
        startActivity(new Intent(this, GameActivity.class));
    }

    /** Opens the leaderboard screen. */
    public void onClickLeaderboard(View view) {
        startActivity(new Intent(this, LeaderboardActivity.class));
    }
}
