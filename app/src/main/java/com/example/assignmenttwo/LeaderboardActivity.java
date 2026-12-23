package com.example.assignmenttwo;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Leaderboard screen: fills the five rows of {@code activity_leaderboard.xml} from the
 * {@link Leaderboard} singleton, highest score first.
 */
public class LeaderboardActivity extends AppCompatActivity {

    private static final int[] AVATAR_IDS = {
            R.id.iv_leaderboard_avatar1,
            R.id.iv_leaderboard_avatar2,
            R.id.iv_leaderboard_avatar3,
            R.id.iv_leaderboard_avatar4,
            R.id.iv_leaderboard_avatar5
    };

    private static final int[] NAME_IDS = {
            R.id.tv_leaderboard_name1,
            R.id.tv_leaderboard_name2,
            R.id.tv_leaderboard_name3,
            R.id.tv_leaderboard_name4,
            R.id.tv_leaderboard_name5
    };

    private static final int[] SCORE_IDS = {
            R.id.tv_leaderboard_score1,
            R.id.tv_leaderboard_score2,
            R.id.tv_leaderboard_score3,
            R.id.tv_leaderboard_score4,
            R.id.tv_leaderboard_score5
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        ArrayList<Player> players = Leaderboard.getInstance().getLeaderboard();

        for (int row = 0; row < AVATAR_IDS.length; row++) {
            ImageView avatar = findViewById(AVATAR_IDS[row]);
            TextView name = findViewById(NAME_IDS[row]);
            TextView score = findViewById(SCORE_IDS[row]);

            if (row < players.size()) {
                Player player = players.get(row);
                avatar.setImageDrawable(player.getPlayerAvatar());
                name.setText(getString(R.string.leaderboard_row, player.getPlayerName()));
                score.setText(String.valueOf(player.getPlayerScore()));
            } else {
                // No player for this row: hide the whole row.
                ((View) avatar.getParent()).setVisibility(View.GONE);
            }
        }
    }
}
