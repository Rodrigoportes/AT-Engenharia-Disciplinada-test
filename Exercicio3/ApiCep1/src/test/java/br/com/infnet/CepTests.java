package br.com.infnet;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.Test;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import static org.junit.jupiter.api.Assertions.*;

public class CepTests {

    private final String BASE_URL = "https://viacep.com.br/ws/";
    private final HttpClient httpClient = HttpClient.newHttpClient();

    @Test
    void testandoCEPComLetras() throws Exception {
        // Testando um CEP com letras
        String cepInvalido = "kshfmzhd";
        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(BASE_URL + cepInvalido + "/json/"))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        // A API retorna um código de status HTTP 400  para CEPs inválidos.
        assertEquals(400, response.statusCode());
    }

    @Test
    void testandoCEPInexistente() throws Exception {
        // Testando um CEP que não existe, mas segue o formato correto
        String cepInexistente = "99999999";
        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(BASE_URL + cepInexistente + "/json/"))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        // A API retorna um JSON com "erro": true para CEPs inexistentes.
        JSONObject jsonResponse = new JSONObject(response.body());
        assertTrue(jsonResponse.getBoolean("erro"));
    }

    @Test
    void testandoCEPInvalidoCom7Digitos() throws Exception {
        // Testando um CEP com quantidade incorreta de dígitos, menos de 8.
        String cepInvalido = "1234567";
        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(BASE_URL + cepInvalido + "/json/"))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        // A API retorna um status de erro 400 Bad Request
        assertEquals(400, response.statusCode());
    }

    @Test
    void testandoCEPInvalidoCom9Digitos() throws Exception {
        // Testando um CEP com quantidade incorreta de dígitos, mais de 8.
        String cepInvalido = "123456789";
        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(BASE_URL + cepInvalido + "/json/"))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        // A API retorna um status de erro 400 Bad Request
        assertEquals(400, response.statusCode());
    }

    @Test
    void testandoCEPVazio() throws Exception {
        // Testando uma requisição com CEP vazio
        String cepVazio = "";
        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(BASE_URL + cepVazio + "/json/"))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        // A API retorna um status de erro 400 Bad Request
        assertEquals(400, response.statusCode());
    }

    //////////////////////////////////////////////////////////////////////////////////////////////////

    @Test
    void testandoConsultaPorEnderecoValido() throws Exception {
        // Consultando um endereço válido e específico
        String uf = "SP";
        String cidade = "Sao Paulo";
        String logradouro = "Avenida Paulista";

        // API exige que o logradouro seja transformado para URLs
        String url = String.format("%s%s/%s/%s/json/", BASE_URL, uf, cidade.replace(" ", "%20"),
                logradouro.replace(" ", "%20"));

        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(url))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        // Verifica se a resposta é um array de JSONs e não está vazio
        assertEquals(200, response.statusCode());
        JSONArray jsonArray = new JSONArray(response.body());
        assertFalse(jsonArray.isEmpty());

        // O primeiro objeto no array deve conter o nome da rua esperada
        JSONObject firstResult = jsonArray.getJSONObject(0);
        assertEquals("Avenida Paulista", firstResult.getString("logradouro"));
    }

    @Test
    void testConsultaPorEnderecoComMultiplosResultados() throws Exception {
        // Consultando um endereço que pode ter vários resultados
        String uf = "RJ";
        String cidade = "Rio de Janeiro";
        String logradouro = "Rua do Rosário";

        String url = String.format("%s%s/%s/%s/json/", BASE_URL, uf, cidade.replace(" ", "%20"),
                logradouro.replace(" ", "%20"));

        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(url))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        // Espera um status 200 e um array com mais de um resultado
        assertEquals(200, response.statusCode());
        JSONArray jsonArray = new JSONArray(response.body());
        assertTrue(jsonArray.length() > 1);
    }

    @Test
    void testConsultaPorEnderecoInexistente() throws Exception {
        // Consultando com uma combinação que não existe
        String uf = "SC";
        String cidade = "CidadeInexistente";
        String logradouro = "RuaInexistente";

        String url = String.format("%s%s/%s/%s/json/", BASE_URL, uf, cidade, logradouro);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(url))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        // A API retorna um array vazio quando nenhum endereço é encontrado
        assertEquals(200, response.statusCode());
        JSONArray jsonArray = new JSONArray(response.body());
        assertTrue(jsonArray.isEmpty());
    }

    @Test
    void testConsultaComUFInvalida() throws Exception {
        // Consultando com uma UF inválida, mais de 2 caracteres.
        String uf = "SPP";
        String cidade = "Sao Paulo";
        String logradouro = "Avenida Paulista";

        String url = String.format("%s%s/%s/%s/json/", BASE_URL, uf, cidade.replace(" ", "%20"),
                logradouro.replace(" ", "%20"));

        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(url))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        // Espera um status 400
        assertEquals(400, response.statusCode());
    }
}