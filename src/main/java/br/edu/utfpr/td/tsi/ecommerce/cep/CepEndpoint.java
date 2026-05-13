package br.edu.utfpr.td.tsi.ecommerce.cep;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cep")
public class CepEndpoint {

    @GetMapping(value = "/{numeroCep}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> buscarCep(@PathVariable String numeroCep) {

        String jsonEndereco = String.format(
                "{\"cep\": \"%s\", \"logradouro\": \"Rua Cristo Rei\", \"uf\": \"PR\", \"bairro\": \" Vila Becker\", \"cidade\": \"Toledo\"}",
                numeroCep
        );

        return ResponseEntity.ok(jsonEndereco);
    }
}