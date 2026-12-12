package biblioteca.bot;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.Locale;
import java.util.Set;

public class GestorComandos {
    private static final Set<String> SECCIONES = Set.of("GENERAL", "INFANTIL", "REFERENCIA", "ACADEMICA", "TECNOLOGIA", "LITERATURA");
    private final ClienteBiblioteca servicio = new ClienteBiblioteca();

    public String responderMensaje(String mensaje) {
        if (mensaje == null || mensaje.isBlank()) return ayuda();
        String texto = mensaje.trim();
        String[] partes = texto.split("\\s+", 2);
        String comando = partes[0].toLowerCase(Locale.ROOT).replaceFirst("^/", "");
        String argumento = partes.length == 2 ? partes[1].trim() : "";
        try {
            return switch (comando) {
                case "start", "ayuda" -> ayuda();
                case "libros" -> listarLibros();
                case "libro" -> consultarLibro(argumento);
                case "autores" -> listarAutores();
                case "secciones" -> listarSecciones();
                case "nuevo-libro" -> registrarLibro(argumento);
                default -> "Comando no disponible. Escribe /ayuda para consultar el menú.";
            };
        } catch (Exception ex) {
            return "No fue posible consultar la biblioteca en este momento.";
        }
    }

    private String ayuda() {
        return "Opciones del catálogo:\n"
                + "/libros — ver ejemplares\n"
                + "/libro ID — consultar un ejemplar\n"
                + "/autores — ver autores y sus libros\n"
                + "/secciones — consultar tarifas\n"
                + "/nuevo-libro título | SECCION | autorId — registrar un libro\n"
                + "/ayuda — mostrar este menú";
    }

    private String listarLibros() throws Exception {
        String cuerpo = servicio.consultar("/libros");
        if (cuerpo == null) return "El catálogo de libros no está disponible.";
        JSONArray lista = new JSONArray(cuerpo);
        if (lista.isEmpty()) return "No hay libros registrados.";
        StringBuilder salida = new StringBuilder("Catálogo:\n");
        for (Object valor : lista) {
            JSONObject libro = (JSONObject) valor;
            salida.append("#").append(libro.optLong("id"))
                    .append(" ").append(libro.optString("titulo", "Sin título"))
                    .append(" | ").append(libro.optString("seccion", "Sin sección"))
                    .append(" | multa diaria: $").append(multa(libro)).append("\n");
        }
        return salida.toString();
    }

    private String consultarLibro(String argumento) throws Exception {
        if (!argumento.matches("[1-9][0-9]*")) return "Usa /libro seguido de un ID positivo.";
        String cuerpo = servicio.consultar("/libros/" + argumento);
        if (cuerpo == null) return "No existe un libro con ese ID.";
        JSONObject libro = new JSONObject(cuerpo);
        return "Libro consultado\nTítulo: " + libro.optString("titulo", "Sin título")
                + "\nSección: " + libro.optString("seccion", "Sin sección")
                + "\nMulta diaria: $" + multa(libro)
                + "\nAutor: " + nombreAutor(libro);
    }

    private String listarAutores() throws Exception {
        String cuerpo = servicio.consultar("/autores");
        if (cuerpo == null) return "El catálogo de autores no está disponible.";
        JSONArray lista = new JSONArray(cuerpo);
        if (lista.isEmpty()) return "No hay autores registrados.";
        StringBuilder salida = new StringBuilder("Autores:\n");
        for (Object valor : lista) {
            JSONObject autor = (JSONObject) valor;
            salida.append("#").append(autor.optLong("id")).append(" ")
                    .append(autor.optString("nombre", "Sin nombre")).append("\n");
            JSONArray libros = autor.optJSONArray("libros");
            if (libros == null || libros.isEmpty()) salida.append("  (sin libros)\n");
            else for (Object dato : libros)
                salida.append("  - ").append(((JSONObject) dato).optString("titulo", "Sin título")).append("\n");
        }
        return salida.toString();
    }

    private String listarSecciones() {
        return "Tarifa diaria por sección:\nGENERAL $0.75\nINFANTIL $0.35\nREFERENCIA $1.25\nACADEMICA $1.10\nTECNOLOGIA $0.90\nLITERATURA $0.60";
    }

    private String registrarLibro(String argumento) throws Exception {
        String[] campos = argumento.split("\\|", -1);
        if (campos.length != 3) return "Formato: /nuevo-libro título | SECCION | autorId";
        String titulo = campos[0].trim();
        String seccion = campos[1].trim().toUpperCase(Locale.ROOT);
        String autorId = campos[2].trim();
        if (titulo.isEmpty()) return "Indica el título del libro.";
        if (!SECCIONES.contains(seccion)) return "La sección no existe. Consulta /secciones.";
        if (!autorId.matches("[1-9][0-9]*")) return "autorId debe ser un número positivo.";
        JSONObject payload = new JSONObject().put("titulo", titulo).put("seccion", seccion).put("autorId", Long.parseLong(autorId));
        int estado = servicio.crear("/libros", payload.toString());
        if (estado == 200 || estado == 201) return "Libro registrado correctamente.";
        if (estado == 401 || estado == 403) return "No tienes autorización para registrar libros.";
        return "La biblioteca rechazó el registro. Estado: " + estado;
    }

    private String nombreAutor(JSONObject libro) {
        JSONObject autor = libro.optJSONObject("autor");
        return autor == null ? "Sin autor" : autor.optString("nombre", "Sin autor");
    }

    private String multa(JSONObject libro) {
        return libro.has("multaPorDia") && !libro.isNull("multaPorDia") ? String.format(Locale.ROOT, "%.2f", libro.optDouble("multaPorDia")) : "no disponible";
    }
}
