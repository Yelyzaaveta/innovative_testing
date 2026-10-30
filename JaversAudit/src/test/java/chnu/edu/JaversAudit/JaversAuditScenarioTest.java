package chnu.edu.JaversAudit;


/*
  @author  Orynchuk Yelyzaveta
  @project   JaversAudit
  @class  JaversAuditScenarioTest
  @version  1.0.0
  @since 30/10/2026 - 12.00
*/

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Scenario from the lecture: create -> update -> delete one item,
// then 5 audit requests to JaVers. Every request and response is printed to the console.
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class JaversAuditScenarioTest {

    @LocalServerPort
    private int port;

    private final HttpClient client = HttpClient.newHttpClient();

    @Test
    void javersKeepsTheWholeHistoryOfAnItem() throws Exception {
        // ---------------- CRUD ----------------
        String created = send("POST", "/api/v1/items",
                "{\"name\":\"name 4\",\"code\":\"00004\",\"quantity\":4}");
        String id = idOf(created);

        send("PUT", "/api/v1/items",
                "{\"id\":\"" + id + "\",\"name\":\"name 44\",\"code\":\"00044\",\"quantity\":44}");

        send("DELETE", "/api/v1/items/" + id, null);

        // ---------------- AUDIT ----------------
        String allChanges = send("GET", "/api/v1/audit/items/changes", null);
        String allShadows = send("GET", "/api/v1/audit/items/shadows", null);
        String itemSnapshots = send("GET", "/api/v1/audit/items/" + id + "/snapshots", null);
        String itemShadows = send("GET", "/api/v1/audit/items/" + id + "/shadows", null);
        String itemChanges = send("GET", "/api/v1/audit/items/" + id + "/changes", null);

        // the history of the item: created -> updated -> deleted
        assertTrue(itemSnapshots.contains("\"INITIAL\""));
        assertTrue(itemSnapshots.contains("\"UPDATE\""));
        assertTrue(itemSnapshots.contains("\"TERMINAL\""));
        // what exactly was changed and who did it
        assertTrue(itemChanges.contains("\"name 4\"") && itemChanges.contains("\"name 44\""));
        assertTrue(itemChanges.contains("\"author\": \"Admin\""));
        assertTrue(allChanges.contains(id));
        assertTrue(allShadows.contains(id));
        assertTrue(itemShadows.contains(id));
    }

    //----------------  helpers ---------------------------

    private String send(String method, String path, String json) throws Exception {
        HttpRequest.Builder request = HttpRequest.newBuilder(URI.create("http://localhost:" + port + path));
        if (json == null) {
            request.method(method, HttpRequest.BodyPublishers.noBody());
        } else {
            request.header("Content-Type", "application/json")
                    .method(method, HttpRequest.BodyPublishers.ofString(json));
        }
        HttpResponse<String> response = client.send(request.build(), HttpResponse.BodyHandlers.ofString());

        System.out.println();
        System.out.println("==================== " + method + " " + path + " ====================");
        if (json != null) {
            System.out.println("Request body: " + json);
        }
        System.out.println("Status: " + response.statusCode());
        System.out.println(response.body());

        assertEquals(200, response.statusCode());
        return response.body();
    }

    private String idOf(String itemJson) {
        Matcher matcher = Pattern.compile("\"id\":\"([^\"]+)\"").matcher(itemJson);
        assertTrue(matcher.find(), "no id in " + itemJson);
        return matcher.group(1);
    }
}
