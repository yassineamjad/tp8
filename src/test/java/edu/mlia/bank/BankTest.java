package edu.mlia.bank;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class BankTest {
    @LocalServerPort int port;
    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper json = new ObjectMapper();

    @ParameterizedTest
    @ValueSource(strings = {"/api/comptes", "/jersey/banque/comptes"})
    void verifiesCrudAndContentNegotiation(String path) throws Exception {
        String payload = """
                {"solde": 84.75, "dateCreation": "2025-07-01", "type": "COURANT"}
                """;
        var created = request("POST", path, "application/json", "application/json", payload);
        assertEquals(201, created.statusCode(), created.body());
        String id = json.readTree(created.body()).get("id").asText();
        var xml = request("GET", path + "/" + id, "application/xml", null, null);
        assertEquals(200, xml.statusCode(), xml.body());
        assertTrue(xml.headers().firstValue("content-type").orElseThrow().contains("application/xml"));
        assertTrue(xml.body().contains("84.75"), xml.body());
        var list = request("GET", path, "application/xml", null, null);
        assertEquals(200, list.statusCode(), list.body());
        assertTrue(list.body().contains("84.75"), list.body());
        var updated = request("PUT", path + "/" + id, "application/json", "application/json",
                payload.replace("84.75","111.50"));
        assertEquals(200, updated.statusCode(), updated.body());
        assertTrue(updated.body().contains("111.50"), updated.body());
        assertEquals(400, request("POST", path, "application/json", "application/json", "{}").statusCode());
        assertEquals(204, request("DELETE", path + "/" + id, "application/json", null, null).statusCode());
        assertEquals(404, request("GET", path + "/" + id, "application/json", null, null).statusCode());
    }

    @Test
    void verifiesHalProjectionAndOpenApi() throws Exception {
        var filtered = request("GET", "/data/comptes/search/byType?type=COURANT&page=0&size=1",
                "application/hal+json", null, null);
        assertEquals(200, filtered.statusCode(), filtered.body());
        assertTrue(json.readTree(filtered.body()).path("_embedded").path("comptes").get(0).has("id"));
        var clientAccounts = request("GET", "/data/clients/1/comptes", "application/hal+json", null, null);
        assertEquals(200, clientAccounts.statusCode(), clientAccounts.body());
        var projection = request("GET", "/data/comptes/1?projection=resume", "application/hal+json", null, null);
        assertEquals(200, projection.statusCode(), projection.body());
        assertTrue(json.readTree(projection.body()).has("solde"));
        assertFalse(json.readTree(projection.body()).has("dateCreation"));
        var spec = request("GET", "/v3/api-docs", "application/json", null, null);
        assertEquals(200, spec.statusCode(), spec.body());
        assertTrue(json.readTree(spec.body()).path("paths").has("/api/comptes"));
    }

    private HttpResponse<String> request(String method, String path, String accept,
                                         String contentType, String body) throws Exception {
        var request = HttpRequest.newBuilder(URI.create("http://127.0.0.1:" + port + path))
                .header("Accept", accept);
        if (contentType != null) {
            request.header("Content-Type", contentType);
        }
        return client.send(request.method(method, body == null ? HttpRequest.BodyPublishers.noBody()
                : HttpRequest.BodyPublishers.ofString(body)).build(), HttpResponse.BodyHandlers.ofString());
    }
}
