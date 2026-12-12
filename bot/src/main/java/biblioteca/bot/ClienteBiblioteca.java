package biblioteca.bot;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;

public class ClienteBiblioteca {

    public static final String URL_BASE = "https://biblioteca-produccion-kds9077.up.railway.app";
    private final HttpClient clienteHttp = HttpClient.newHttpClient();

    public String consultar(String ruta) throws IOException, InterruptedException {
        HttpRequest peticion = HttpRequest.newBuilder()
                .uri(URI.create(URL_BASE + ruta))
                .GET()
                .build();

        HttpResponse<String> respuesta = clienteHttp.send(peticion, HttpResponse.BodyHandlers.ofString());
        if (respuesta.statusCode() == 404) return null;
        if (respuesta.statusCode() != 200) {
            throw new IOException("El servicio de biblioteca respondió con estado " + respuesta.statusCode());
        }
        return respuesta.body();
    }

    private String leerArchivoTexto(String nombre) throws IOException {
        Path ruta = Path.of(nombre);
        if (!Files.exists(ruta)) {
            Path alterna = Path.of("bot-telegram", nombre);
            if (Files.exists(alterna)) ruta = alterna;
        }
        return Files.readString(ruta, StandardCharsets.UTF_8).trim();
    }

    public int crear(String ruta, String json) throws IOException, InterruptedException {
        String credenciales = leerArchivoTexto("credenciales.txt");
        String basic = Base64.getEncoder().encodeToString(credenciales.getBytes(StandardCharsets.UTF_8));

        HttpRequest peticion = HttpRequest.newBuilder()
                .uri(URI.create(URL_BASE + ruta))
                .header("Content-Type", "application/json")
                .header("Authorization", "Basic " + basic)
                .POST(HttpRequest.BodyPublishers.ofString(json, StandardCharsets.UTF_8))
                .build();

        HttpResponse<String> respuesta = clienteHttp.send(peticion, HttpResponse.BodyHandlers.ofString());
        return respuesta.statusCode();
    }
}
