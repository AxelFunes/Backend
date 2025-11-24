package utn.backend.logistica.dto.response;

public record SolicitudDTO(
        Integer id,
        Double costoEstimado,
        Integer tiempoEstimadoDias,
        String ubicacionOrigen,
        String ubicacionDestino,
        ContenedorDTO contenedor,
        ClienteDTO cliente,
        TarifaDTO tarifa
) {

    public record ContenedorDTO(
            Integer idContenedor,
            String identificador,
            Double volumen,
            Double peso
    ) {
    }

    public record ClienteDTO(
            Integer id,
            String nombre,
            String apellido,
            String email
    ) {
    }

    public record TarifaDTO(
            Double cargoGestionPorTramo,
            Double precioLitroCombustible
    ) {
    }
}
