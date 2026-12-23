# Whack-a-Mole — COMPX202/Y05853 Assignment Two

Android implementation of the classic "Whack-a-Mole" arcade game, built to the Assignment Two
specification: four activities, the `Mole`, `Player`, `GameLogic` and `Leaderboard` classes from
the UML class diagram, and the state machine from the UML state diagram.

Java + XML layouts, `minSdk` 24 (Android 7.0), purple `#6750A4` (`@color/purple`).

## Screens and flow

| Screen | Activity | Purpose |
| --- | --- | --- |
| Main menu | `MainActivity` | Banner, **Play Game** and **Leaderboard** buttons |
| Game | `GameActivity` | 30 second game: timer, score and a 3×3 grid of mole holes |
| Player | `PlayerActivity` | Shows the final score, asks for a name and an avatar colour |
| Leaderboard | `LeaderboardActivity` | The top five scores of the session, highest first |

State transitions follow the UML state diagram:

```
MainActivity --"Play Game"--> GameActivity --back--> MainActivity
GameActivity --countdown finishes--> PlayerActivity --"Submit"--> LeaderboardActivity
PlayerActivity --back--> MainActivity        LeaderboardActivity --back--> MainActivity
```

`GameActivity` and `PlayerActivity` declare `android:noHistory="true"`, so leaving them removes
them from the back stack and Back always returns to the main menu.

## Classes (UML class diagram)

| Class | Responsibility |
| --- | --- |
| `MainActivity` | `onCreate`, `onClickPlay`, `onClickLeaderboard` (wired with `android:onClick`) |
| `GameActivity` | Builds the list of nine hole `ImageView`s and hands them to `GameLogic` |
| `GameLogic` | Runs the countdown and the mole loop, scores taps, passes the final score on |
| `Mole` | One hole: `index`, `imageView`, `isVisible` and their accessors |
| `Player` | One leaderboard entry: `playerName`, `playerAvatar`, `playerScore` |
| `Leaderboard` | Singleton holding the top five `Player`s (`MAX_LEADERBOARD_SIZE = 5`) |
| `PlayerActivity` | `tv_playerscore`, `et_playername`, `rg_avatar`, `finalScore`, `leaderboardInstance`, `onclickSubmit` |
| `LeaderboardActivity` | Fills the five rows from `Leaderboard.getInstance().getLeaderboard()` |

### How the game runs

- `MOLE_DISPLAY_TIME = 1000` ms, `GAME_DURATION = 30000` ms.
- A `Handler` posts `moleRunnable` every second: the previous mole is hidden and a new one is
  shown in a random hole (never the same hole twice in a row).
- A `CountDownTimer` ticks once per second, updating `tv_timer_text` ("Time: n"), and calls
  `endGame()` when it finishes.
- Each hole has a click listener: tapping a hole while its mole is visible adds one point and
  updates `tv_score_text` ("Score: n").
- At the end of the game the final score is passed to `PlayerActivity` as the `finalScore`
  intent extra.
- `PlayerActivity.onclickSubmit` builds a `Player` from the typed name (default "Anonymous"),
  the selected avatar colour (default Grey) and the score, adds it to the leaderboard and opens
  `LeaderboardActivity`. The leaderboard re-sorts itself and keeps only the best five.
- The leaderboard is kept in memory for the current session (as per the singleton in the UML).

## Layouts

Each layout follows the XML layout diagram from Appendix A:

| File | Structure |
| --- | --- |
| `activity_main.xml` | Vertical `LinearLayout`: banner (`weight 8`), two `ConstraintLayout`s (`weight 2`, margin 20dp) each holding a `Button` |
| `activity_game.xml` | Top panel (`weight 1`: title `weight 3` + timer/score row), three rows (`weight 1`) of three `ImageView`s (`iv_without_mole_01`…`09`, `padding 2dp`) |
| `activity_player.xml` | Title, `tv_playerscore`, name + "Avatar Colour" block, `rg_avatar` block (`weight 6`), Submit block (`weight 2`) |
| `activity_leaderboard.xml` | Title, heading, five rows of avatar (`iv_leaderboard_avatar1..5`), name (`tv_leaderboard_name1..5`) and score (`tv_leaderboard_score1..5`) |

The text sizes use the Material text appearances named in the diagrams (Large → BodyLarge,
Title → TitleMedium, Headline → HeadlineSmall, Medium → BodyMedium).

## Resources

| Resource | Use |
| --- | --- |
| `img_wackamole_banner.png` | Main menu banner |
| `img_wakamole_text.png` | "WHACK-A-MOLE" title on the game, player and leaderboard screens |
| `img_with_mole.png` / `img_without_mole.png` | Mole hole with and without a mole |
| `img_grey_mole.png`, `img_blue_mole.png`, `img_orange_mole.png`, `img_green_mole.png`, `img_purple_mole.png`, `img_pink_mole.png` | Player avatars in radio button order |
| `@color/purple` `#6750A4` | Score / heading text and Material 3 buttons |

## Build and run

```bash
./gradlew :app:assembleDebug
```

or open the project in Android Studio and run it on an emulator or device. The debug APK is
written to `app/build/outputs/apk/debug/app-debug.apk`.

## Manual test checklist

1. Main → **Play Game** → game screen shows "Time: 30" and "Score: 0".
2. A mole appears in a random hole every second; tapping it hides it and adds a point.
3. Tapping an empty hole does not change the score.
4. The timer counts down to 0; the player screen opens with the final score.
5. Type a name, choose an avatar colour, **Submit** → leaderboard shows the entry.
6. Play again with a different score → the leaderboard sorts highest first and keeps 5 entries.
7. **Back** from the game, player or leaderboard returns to the main menu.
8. **Leaderboard** on the main menu shows the current top five.

## Commit history

One commit per major addition: project set-up and main menu, `Mole`, `Player`/`Leaderboard`,
`PlayerActivity`, `LeaderboardActivity`, `GameLogic`, `GameActivity`, and this README.
