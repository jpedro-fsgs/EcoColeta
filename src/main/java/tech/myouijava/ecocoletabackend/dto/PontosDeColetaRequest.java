package tech.myouijava.ecocoletabackend.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class PontosDeColetaRequest {
    List<PontoDeColetaRequest> pontos;

    @Getter
    @Setter
    @NoArgsConstructor
    public static class PontoDeColetaRequest {
        private Double latitude;
        private Double longitude;
        private String endereco;
    }

}

