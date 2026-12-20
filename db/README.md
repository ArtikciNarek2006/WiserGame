# Edit quiz data

Use Adminer to edit the database for a running quiz. Edit the SQL files to change which data a fresh volume imports.

## Open Adminer

Start the intended stack with the `admin` profile. See the [demo and classroom commands](../README.md).

| Stack | Adminer |
| --- | --- |
| Demo | [127.0.0.1:8081](http://127.0.0.1:8081/) |
| Classroom running alongside the demo | [127.0.0.1:8181](http://127.0.0.1:8181/) |

In Adminer select **MySQL**, use `db` as the server, and enter the username, password, and database from `MYSQL_USER`, `MYSQL_PASSWORD`, and `MYSQL_DATABASE` in `.env`.

## Edit teams, questions, and answers

| Table | What to edit |
| --- | --- |
| `category` | `name` is the team label shown on the scoreboard. |
| `answer` | `text` is the answer shown to the audience. Set `media_type` to `IMG`, `VIDEO`, or `AUDIO` if needed. Use `media_file` for the path and `audio_volume` for a value from 0 to 100. |
| `question` | Set `text` for the prompt, `category_id` to the team's ID, and `answer_id` to the answer's ID. Set `answer_id` to `NULL` for a question without a stored answer. The presenter reads questions in ascending ID order. |

Create or find the team and answer first, then use their IDs when you save the question. Reload the presenter page after editing questions or answers. After adding or renaming teams, restart the app and reload the presenter page so both the server and presenter load the team list again. Restarting the app resets live scores.

For the demo, place media under `server/res/`. For the classroom overlay, place it under `local-data/v5/original/res/`. Set the answer's `media_file` to the relative path, for example `examples/diagram.png`, with the exact filename and case. Restart the app container to include the new file in the deployed site. The classroom presentation hides prompt media, so attach media to the answer if it should appear on screen.

## Edit the SQL used for new volumes

- The demo first imports [01-schema.sql](01-schema.sql), then [02-sample-data.sql](02-sample-data.sql).
- The classroom overlay imports `local-data/v5/init/01-classroom.sql`. The untouched archive dump is in `local-data/v5/original/`.
- MySQL imports these files when it initializes an empty volume. To update an existing database, edit it in Adminer or apply SQL there. To start over from the chosen SQL, use the matching [volume reset command](../README.md#stop-remove-or-reset-the-stack).

To save quiz edits before a reset, select the database in Adminer, choose **Export**, and save the SQL. This export contains the database records. Media files are stored in the directories above, and live team scores are stored in the running Java app.
