package utn.backend.logistica.dto.response.external;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record DistanceMatrixResponseDTO(
        @JsonProperty("destination_addresses") List<String> destinationAddresses,
        @JsonProperty("origin_addresses") List<String> originAddresses,
        @JsonProperty("rows") List<Row> rows,
        @JsonProperty("status") String status
) {
    public record Row(
            @JsonProperty("elements") List<Element> elements
    ) {
    }

    public record Element(
            @JsonProperty("distance") Distance distance,
            @JsonProperty("duration") Duration duration,
            @JsonProperty("status") String status
    ) {
    }

    public record Distance(
            @JsonProperty("text") String text,
            @JsonProperty("value") long value
    ) {
    }

    public record Duration(
            @JsonProperty("text") String text,
            @JsonProperty("value") long value
    ) {
    }
}

