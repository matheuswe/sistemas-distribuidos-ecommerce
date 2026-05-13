package br.edu.utfpr.td.tsi.ecommerce.email;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/email")
public class EmailEndpoint {

    @PostMapping(value = "/enviar", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> enviarEmail(@RequestBody String dadosEmail) {

        System.out.println("[API DE EMAIL] Enviando mensagem: " + dadosEmail);
        return ResponseEntity.ok("{\"status\": \"Email enviado com sucesso\"}");
    }
}