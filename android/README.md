# Wiser Game scoreboard controller

The judge uses this Android app to update team scores while the presenter runs the quiz in a browser. The phone sends score totals to the Wiser Game server. The projected scoreboard fetches those totals when the presenter opens it and animates any changes to the teams' order.

## Build in Android Studio

Open this `android/` directory as a Gradle project. Sync Gradle and install the Android SDK platform declared in [app/build.gradle.kts](app/build.gradle.kts). Select a phone or emulator and run the `app` configuration. Start the server from the [root README](../README.md) before connecting.

## Connect to the presentation computer

- **Phone on the same LAN.** Set `WISER_BIND_ADDRESS` in the server's `.env` to the presentation computer's LAN IP, keep `WISER_PORT=8080`, and recreate the server with the relevant `docker compose up` command. Enter the IP with its scheme on the phone, for example `http://192.168.1.10`. Open `http://192.168.1.10:8080/WiserWeb/` in the presenter browser using the same IP. Use a trusted classroom network for this setup. The server accepts scoreboard updates over HTTP without a login.
- **Emulator on the presentation computer.** Enter `http://10.0.2.2` for the default local setup.

The app appends port `8080` and the scoreboard path. Enter the scheme and host in the address field.

## Judge controls

| Control | Action |
| --- | --- |
| **Refresh** (older builds show **R**) | Load the current teams and scores from the server. This replaces any changes you have made locally since the last post. |
| Team **+** or **−** | Add or subtract one point from the score shown for that team. |
| **Post** (older builds show **P**) | Send the current totals to the server. The presenter can now open the scoreboard to show the updated standings. |

For a visible rank-change animation, have the presenter open the quiz first, keep its scoreboard hidden while you post the new scores, then reveal it with **Numpad +**. To present the next change, close the scoreboard before posting again.
