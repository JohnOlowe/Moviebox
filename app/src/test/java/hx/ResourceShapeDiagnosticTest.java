package hx;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * The shape line is what distinguishes "the endpoint renamed/nested a field" from
 * "the catalog really has no files". It must stay informative and must never leak
 * a title, a download URL, or any other user content into the log.
 */
public class ResourceShapeDiagnosticTest {

    private static JSONObject seriesData() throws Exception {
        JSONArray list = new JSONArray();
        list.put(new JSONObject().put("resourceId", "r1080").put("postId", "p")
                .put("resolution", 1080).put("size", 687016980L)
                .put("resourceLink", "https://cdn.example.test/secret-token/index.mpd")
                .put("subjectName", "A Show Title That Must Not Be Logged"));
        return new JSONObject().put("subjectId", "5209002732488643616").put("subjectType", 2)
                .put("resolution", 1080).put("se", 1).put("ep", 1)
                .put("list", list)
                .put("collectionResolutions", new JSONArray().put(new JSONObject().put("resolution", 1080)));
    }

    @Test public void namesTheKeysWithoutLeakingValues() throws Exception {
        JSONObject data = seriesData();
        String line = AppPatch.describeResourceShape(null, data.toString(), data, 1);
        assertTrue(line, line.contains("keys{"));
        assertTrue("list must be reported as an array", line.contains("list:arr1"));
        assertTrue(line, line.contains("routed=1"));
        assertFalse("titles must not be logged", line.contains("A Show Title"));
        assertFalse("CDN paths must not be logged", line.contains("secret-token"));
        assertFalse("links must not be logged", line.contains("cdn.example.test"));
    }

    @Test public void revealsARenamedEpisodeField() throws Exception {
        // The failure mode we are hunting: the list is present but the episode coordinates
        // moved out of the fields the router reads.
        JSONObject data = new JSONObject().put("subjectId", "1").put("subjectType", 2)
                .put("list", new JSONArray().put(new JSONObject()
                        .put("resourceId", "r").put("resolution", 1080).put("size", 10)
                        .put("episodeNumber", 3).put("seasonNumber", 1)
                        .put("resourceLink", "https://cdn.example.test/x.mp4")));
        String line = AppPatch.describeResourceShape(null, data.toString(), data, 0);
        assertTrue("episodeNumber must appear so a rename is visible", line.contains("episodeNumber"));
        assertTrue(line.contains("resourcesLink") || line.contains("resourceLink"));
        assertTrue(line.contains("routed=0"));
    }

    @Test public void reportsAnEmptyListRatherThanHidingIt() throws Exception {
        JSONObject data = new JSONObject().put("subjectId", "1").put("subjectType", 2)
                .put("list", new JSONArray());
        String line = AppPatch.describeResourceShape(null, data.toString(), data, 0);
        assertTrue(line, line.contains("list:arr0"));
        assertTrue(line, line.contains("routed=0"));
    }

    @Test public void survivesMalformedInput() {
        String line = AppPatch.describeResourceShape(null, "not json", new JSONObject(), 0);
        assertNotNull(line);
        assertTrue(line, line.contains("routed=0"));
    }
}
