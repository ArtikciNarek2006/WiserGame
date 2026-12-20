# Wiser Game

Wiser Game is a classroom quiz system built for two English lessons. The presenter runs the quiz on a projected browser while a judge manages team scores from an Android phone.

The judge refreshes the team list, adjusts points, and posts the totals to the server while the scoreboard is hidden. When the presenter opens the scoreboard, it fetches the new scores and animates the teams into rank order. To show another score change, hide the scoreboard, have the judge post the scores, and open it again.

| Directory | Contents |
| --- | --- |
| [server/](server/) | Quiz presentation, scoreboard, and Java servlets |
| [android/](android/README.md) | Android controller and judge workflow |
| [db/](db/README.md) | MySQL schema, sample quiz, and data-editing guide |

## Start the demo

From the repository root, with Docker and Docker Compose installed:

```sh
test -f .env || cp .env.example .env
docker compose up --build --wait
```

Open the [presenter view](http://127.0.0.1:8080/WiserWeb/). To start the demo with the optional database editor, use `docker compose --profile admin up --build --wait` and open [Adminer](http://127.0.0.1:8081/).

Compose mounts `server/` read-only. Tomcat builds the WAR from that source when the app container starts, using Java 17 and Tomcat's Servlet API. After editing the server, run `docker compose restart app` to load the changes. MySQL initializes its database from `db/` when the volume is first created. Quiz data persists in that volume. Scores reset when the app restarts. [Tomcat class loading](https://tomcat.apache.org/tomcat-9.0-doc/class-loader-howto.html) · [MySQL image initialization](https://hub.docker.com/_/mysql)

## Presenter controls

Click the browser page before using the shortcuts so it receives keyboard input.

| Key | Action |
| --- | --- |
| **Space** | Show the selected question and start its 10-second timer. The answer reveals automatically when time runs out. |
| **Enter** | Reveal the selected answer immediately and stop the question timer. |
| **Shift+P** | Stop the current question timer and pause question or answer media. This also cancels the timed answer reveal. |
| **Shift+S** | Show or hide the question and answer panel. The timer keeps running if it was already started. |
| **Shift+N** | Select the next question. Press Space to start it. |
| **Shift+B** | Select the previous question. Press Space to start it. |
| **Numpad +** | Open or close the scoreboard. Opening it fetches the latest scores and animates rank changes. |
| **C** | Alternate scoreboard toggle in builds that include the `KeyC` binding. |

The on-screen **next** button selects and starts the next question. **Show answer** performs the same action as Enter.

## Run the local classroom archive

The classroom overlay uses an independent database volume. It expects local media at `local-data/v5/original/res/` and a compatible SQL dump under `local-data/v5/init/`.

Run it alongside the demo on separate ports:

```sh
WISER_PORT=8180 ADMINER_PORT=8181 docker compose -p wisergame-classroom \
  -f compose.yaml -f compose.classroom.yaml --profile admin up --build --wait
```

Open the [archived quiz](http://127.0.0.1:8180/WiserWeb/) or its [Adminer instance](http://127.0.0.1:8181/). The current Android controller expects the quiz on port **8080**. To use it with the archive, stop the demo and run the classroom command with `WISER_PORT=8080 ADMINER_PORT=8081`. For a physical phone, follow the [LAN setup in the Android guide](android/README.md#connect-to-the-presentation-computer).

## Stop, remove, or reset the stack

`stop` shuts down the services and keeps their containers. `down` removes the project's containers and network and keeps its database volume.

| Stack | Stop and keep containers | Remove containers and keep database |
| --- | --- | --- |
| Demo | `docker compose --profile admin stop` | `docker compose --profile admin down` |
| Classroom | `docker compose -p wisergame-classroom -f compose.yaml -f compose.classroom.yaml --profile admin stop` | `docker compose -p wisergame-classroom -f compose.yaml -f compose.classroom.yaml --profile admin down` |

**Use the reset commands only when you intend to erase that stack's MySQL data.** This removes quiz edits saved in the volume. The next startup imports the selected SQL files again. [Backup and editing guide](db/README.md)

```sh
# Reset the default demo project.
docker compose -p wisergame --profile admin down --volumes

# Reset the separate classroom project.
docker compose -p wisergame-classroom -f compose.yaml -f compose.classroom.yaml \
  --profile admin down --volumes
```

## Project history

The original web and Android branches preserve the versions used during development. Both components now live under `main` and share the Compose setup.
