package br.edu.utfpr.td.tsi.ecommerce.pagamento;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pagamento")
public class PagamentoEndpoint {

    @PostMapping(value = "/processar", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> processarPagamento(@RequestBody String dadosCartao) {

        System.out.println("[API DE PAGAMENTO] Processando pagamento para: " + dadosCartao);
        return ResponseEntity.ok("{\"status\": \"PAGAMENTO_APROVADO\"}");
    }
}