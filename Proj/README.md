# Travel Itinerary Planner

Spring Boot REST API + H2 database + small web page.
Tree: **Trip → Day → Stop → Note / Photo / Expense ($) / Duration (mins)**.
See `project_description.txt` for the design and the list of patterns.

## Run
Requirements: JDK 17+, IntelliJ IDEA (Gradle is downloaded automatically).

1. IntelliJ: *File → Open* → select the `build.gradle` file → *Open as Project*.
2. Run `TravelPlannerApplication` (or `./gradlew bootRun`).
3. Web UI: http://localhost:8080
4. H2 console: http://localhost:8080/h2-console
   (JDBC URL `jdbc:h2:file:~/h2db/travel-planner`, user `sa`, empty password)
5. Request log: `logs/requests.log`

## API
| Method | URL | Description |
|--------|-----|-------------|
| POST | /trips | add trip `{title, destination, startDate, endDate}` |
| GET | /trips | list trips (full trees) |
| GET | /trips/{id} | view a trip as a tree |
| GET | /trips/{id}/render | text view (RenderTreeVisitor) |
| GET | /trips/{id}/summary | summary (SummaryVisitor) |
| DELETE | /trips/{id} | delete trip |
| POST | /trips/{id}/days | add day `{date}` (optional) |
| GET | /days/{id}/summary | day summary |
| POST | /days/{id}/stops | add stop `{name, location}` |
| GET | /days/{id}/stops?sort=order\|cost\|duration\|name | stops ordered with a Strategy |
| POST | /stops/{id}/notes | `{content}` |
| POST | /stops/{id}/photos | `{url, caption}` |
| POST | /stops/{id}/expenses | `{amount, category}` |
| POST | /stops/{id}/durations | `{minutes}` |
| GET | /trips-sse | live events (Server-Sent Events) |

Example:
```
curl -X POST localhost:8080/trips -H "Content-Type: application/json" \
     -d '{"title":"Rome 2027","destination":"Italy","startDate":"2027-05-01","endDate":"2027-05-03"}'
curl -X POST localhost:8080/trips/1/days
curl -X POST localhost:8080/days/2/stops -H "Content-Type: application/json" -d '{"name":"Colosseum","location":"Rome"}'
curl -X POST localhost:8080/stops/3/expenses -H "Content-Type: application/json" -d '{"amount":20,"category":"tickets"}'
curl localhost:8080/trips/1/summary
```
(The ids depend on the database content - use the web page or `GET /trips` to see them.)
