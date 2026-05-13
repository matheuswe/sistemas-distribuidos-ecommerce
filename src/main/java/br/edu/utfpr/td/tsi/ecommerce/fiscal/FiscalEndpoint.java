package br.edu.utfpr.td.tsi.ecommerce.fiscal;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fiscal")
public class FiscalEndpoint {

    @PostMapping(value = "/gerar-nota", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> gerarNotaFiscal(@RequestBody String dadosPedido) {
        System.out.println("[API FISCAL] Gerando Nota Fiscal para o pedido...");
        return ResponseEntity.ok("{\"numeroNF\": \"123456\", \"status\": \"EMITIDA\"}");
    }
}