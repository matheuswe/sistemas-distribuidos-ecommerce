package br.edu.utfpr.td.tsi.ecommerce.entrega;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/entrega")
public class EntregaEndpoint {

    @PostMapping(value = "/despachar", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> despacharProduto(@RequestBody String dadosEntrega) {

        System.out.println("[API DE ENTREGA] Enviado");
        return ResponseEntity.ok("{\"codigoRastreio\": \"XXXX-XXX\", \"previsao\": \"01 semanas\"}");
    }
}