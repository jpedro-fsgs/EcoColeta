package tech.myouijava.ecocoletabackend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.myouijava.ecocoletabackend.domain.PontoDeColeta;
import tech.myouijava.ecocoletabackend.dto.PontosDeColetaRequest;
import tech.myouijava.ecocoletabackend.service.PontosDeColetaService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PontosDeColetaController {

    private final PontosDeColetaService pontosDeColetaService;

    @GetMapping("/all")
    public ResponseEntity<List<PontoDeColeta>> getAllPontosDeColetas() {
        return ResponseEntity.ok(pontosDeColetaService.getPontosDeColetas());
    }

    @PostMapping("/add")
    public ResponseEntity<List<PontoDeColeta>> addPontoDeColeta(@RequestBody PontosDeColetaRequest request) {

        List<PontoDeColeta> response = request.getPontos().stream().map(ponto -> {
            PontoDeColeta pontoDeColeta = new PontoDeColeta();
            pontoDeColeta.setLatitude(ponto.getLatitude());
            pontoDeColeta.setLongitude(ponto.getLongitude());
            pontoDeColeta.setEndereco(ponto.getEndereco());
            return pontoDeColeta;
        }).map(pontosDeColetaService::addPontoDeColeta).toList();

        // UUID is generated in the PontoDeColeta constructor
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/remove")
    public ResponseEntity<Void> removePontoDeColeta(@RequestBody UUID id){
        PontoDeColeta pontoDeColeta = pontosDeColetaService.removePontoDeColeta(id);
        if(pontoDeColeta != null){
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

}
