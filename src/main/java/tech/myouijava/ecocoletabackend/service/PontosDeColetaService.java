package tech.myouijava.ecocoletabackend.service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import tech.myouijava.ecocoletabackend.domain.PontoDeColeta;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class PontosDeColetaService {
    final private List<PontoDeColeta> pontosDeColetas =  new ArrayList<>();

    public List<PontoDeColeta> getPontosDeColetas() {
        return pontosDeColetas;
    }

    public PontoDeColeta addPontoDeColeta(PontoDeColeta pontoDeColeta) {
        pontosDeColetas.add(pontoDeColeta);
        return pontoDeColeta;
    }

    public PontoDeColeta removePontoDeColeta(UUID id) {
        PontoDeColeta pontoDeColeta = pontosDeColetas.stream()
                .filter(p -> p.getId().equals(id)).findFirst().orElse(null);

        if(pontoDeColeta != null) {
            pontosDeColetas.remove(pontoDeColeta);
        }
        return pontoDeColeta;
    }


}
