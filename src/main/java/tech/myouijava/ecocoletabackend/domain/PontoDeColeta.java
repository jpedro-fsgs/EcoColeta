package tech.myouijava.ecocoletabackend.domain;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@RequiredArgsConstructor
public class PontoDeColeta {
    UUID id = UUID.randomUUID();
    Double latitude;
    Double longitude;
    String endereco;
}
