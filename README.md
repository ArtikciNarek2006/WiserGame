# Wiser Game

A classroom quiz system I built for two English lessons. The Java web app runs the quiz on the presentation computer, and the Android controller lets an operator update scores from a phone.

| Directory | Contents |
| --- | --- |
| [server/](server/) | Presentation UI, Java servlets, and the Tomcat image build |
| [android/](android/) | Android Studio project for the scoreboard controller |
| [db/](db/) | MySQL schema and synthetic classroom quiz |

## Run the presentation

With Docker and Docker Compose installed, run from the repository root:

```sh
cp .env.example .env
docker compose up --build
```

Open [the quiz](http://localhost:8080/WiserWeb/). The build packages the app as `WiserWeb.war` using Java 17 and Tomcat 9. MySQL 8.4 loads the schema and sample questions automatically the first time it creates its data volume. The volume keeps database edits across restarts. Scores live in the running web app and reset when it restarts.

The compile stage gets `servlet-api.jar` from its Tomcat installation. The runtime image uses the same Tomcat release and supplies the Servlet API to the deployed WAR. [Tomcat class loading](https://tomcat.apache.org/tomcat-9.0-doc/class-loader-howto.html)

| Key | Presenter action |
| --- | --- |
| Space | Start the question timer |
| Enter | Reveal the answer |
| Shift+N / Shift+B | Move to the next or previous question |
| Numpad + | Toggle the scoreboard |

To check the server from the host, request the questions and the current scoreboard with:

```sh
curl "http://localhost:8080/WiserWeb/getfromdb?tablename=question"
curl "http://localhost:8080/WiserWeb/scoreboard"
```

## Connect the Android controller

Open `android/` in Android Studio. The imported project targets Android API 34. The current controller appends port `8080` and `/WiserWeb/scoreboard` itself.

- For a phone on the same classroom network, set `WISER_BIND_ADDRESS` in `.env` to the presentation computer's LAN IP, keep `WISER_PORT=8080`, then rerun `docker compose up --build`. In the controller replace the original address with the host and scheme, for example `http://192.168.1.10`. Use this LAN configuration on a trusted classroom network because the original controller protocol uses HTTP and the scoreboard accepts updates without a login.
- For the Android Emulator on the same computer, enter `http://10.0.2.2` with the default Compose configuration.

Tap **R** to load the teams, adjust the scores, then tap **P** to send them.

## Edit quiz content

Start the optional Adminer service with:

```sh
docker compose --profile admin up --build
```

Open [Adminer](http://127.0.0.1:8081/) on the presentation computer. Select **MySQL**, enter `db` as the server, and use `MYSQL_USER`, `MYSQL_PASSWORD`, and `MYSQL_DATABASE` from `.env`. Adminer opens on localhost. The database is reached on the Compose network.

Edit `category`, `question`, and `answer` to customize the quiz. Reload the presentation after editing questions or answers. Restart the `app` service after changing the set of teams so it can reload the scoreboard categories. If you add media, put files in `server/res/`, use paths relative to that directory in the relevant `media_file` column, and rebuild the app.

Changing the SQL files affects new database volumes. Use Adminer or apply a migration for a volume with data you want to keep.

## Project history

The original web and Android branches remain available as historical references. Development of both components and their shared Compose setup takes place on `main`.
