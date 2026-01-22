package testrail;

import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.entity.StringEntity;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.json.JSONObject;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class TestRailManager {

    private static final String TESTRAIL_URL = "https://mostedge.testrail.io/index.php?/api/v2/";
    private static final String USERNAME = "sujit.manmode@mostedge.com";
    private static final String API_KEY = "Zoujyi1lxeahc/rzA5UJ-qOVwKACdgUFLdEFYs8Z7";
    private static final int RUN_ID = 13;

    private static String authHeader() {
        String auth = USERNAME + ":" + API_KEY;
        return "Basic " + Base64.getEncoder().encodeToString(auth.getBytes());
    }

    public static void addResultForCase(int caseId, int status, String comment) {
        try (CloseableHttpClient client = HttpClients.createDefault()) {

            String url = TESTRAIL_URL +
                    "/index.php?/api/v2/add_result_for_case/" +
                    RUN_ID + "/" + caseId;

            HttpPost post = new HttpPost(url);
            post.setHeader("Authorization", authHeader());
            post.setHeader("Content-Type", "application/json");

            JSONObject body = new JSONObject();
            body.put("status_id", status);
            body.put("comment", comment);

            post.setEntity(new StringEntity(body.toString(), StandardCharsets.UTF_8));

            HttpResponse response = client.execute(post);
            EntityUtils.consume(response.getEntity());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
