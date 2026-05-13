package br.edu.utfpr.td.tsi.ecommerce.loja;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/loja")
public class LojaEndpoint {

    @Autowired
    private LojaService lojaService;

    //1: Loja Web exibe catálogo de produtos
    @GetMapping(value = "/catalogo", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> exibirCatalogo() {
        String jsonCatalogo = lojaService.buscarCatalogoDeProdutos();
        return ResponseEntity.status(HttpStatus.OK).body(jsonCatalogo);
    }
    //Fluxo 2 a 4 realizar pelo POSTMAN

    //5: Usuário confirma a compra [
    @PostMapping(value = "/comprar", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> realizarCompra(@RequestBody CompraDTO dadosCompra) {

        //4: Usuário informa CEP para preenchimento automático do endereço
        String enderecoConfirmado = lojaService.validarEndereco(dadosCompra.getCepEntrega());
        System.out.println("Endereço via CEP: " + enderecoConfirmado);

        //6: Sistema envia e-mail de confirmação da compra
        String jsonEmailConfirmacao = "{\"assunto\": \"Pedido Recebido\", \"mensagem\": \"Seu pedido foi registrado.\"}";
        String respostaEmail1 = lojaService.fazerRequisicaoPost("http://localhost:8081/ecommerce.web/email/enviar", jsonEmailConfirmacao);
        System.out.println("Confirmação email compra: " + respostaEmail1);

        //7: Sistema realiza a transação de pagamento
        String jsonPagamento = "{\"metodo\": \"" + dadosCompra.getDadosPagamento() + "\", \"valor\": 3500.00}";
        String respostaPagamento = lojaService.fazerRequisicaoPost("http://localhost:8081/ecommerce.web/pagamento/processar", jsonPagamento);
        System.out.println("Status do Pagamento: " + respostaPagamento);

        //8: Sistema envia e-mail com resultado do pagamento
        String jsonEmailResultado = "{\"assunto\": \"Resultado do Pagamento\", \"status\": " + respostaPagamento + "}";
        String respostaEmail2 = lojaService.fazerRequisicaoPost("http://localhost:8081/ecommerce.web/email/enviar", jsonEmailResultado);
        System.out.println("Notificação de pagamento: " + respostaEmail2);

        // 9: Sistema gera nota fiscal e baixa o estoque
        String jsonFiscal = "{\"produtoId\": \"" + dadosCompra.getIdProduto() + "\"}";
        String respostaFiscal = lojaService.fazerRequisicaoPost("http://localhost:8081/ecommerce.web/fiscal/gerar-nota", jsonFiscal);
        System.out.println("Nota Fiscal Gerada: " + respostaFiscal);

        String jsonEstoque = "{\"id\": \"" + dadosCompra.getIdProduto() + "\", \"acao\": \"BAIXA\"}";
        String respostaEstoque = lojaService.fazerRequisicaoPost("http://localhost:8081/ecommerce.web/produtos/baixar-estoque", jsonEstoque);
        System.out.println("Modifica estoque: " + respostaEstoque);

        //10: Sistema envia e-mail com a nota fiscal
        String jsonEmailNF = "{\"assunto\": \"Sua Nota Fiscal\", \"corpo\": \"Segue anexo a sua NF.\"}";
        String respostaEmail3 = lojaService.fazerRequisicaoPost("http://localhost:8081/ecommerce.web/email/enviar", jsonEmailNF);
        System.out.println("Notificação de nota fiscal: " + respostaEmail3);

        //11: Sistema disponibiliza produtos para entrega
        String jsonEntrega = "{\"cep\": \"" + dadosCompra.getCepEntrega() + "\", \"nf\": \"12345\"}";
        String respostaEntrega = lojaService.fazerRequisicaoPost("http://localhost:8081/ecommerce.web/entrega/despachar", jsonEntrega);
        System.out.println("Entrega iniciada: " + respostaEntrega);

        //12: Sistema envia e-mail com dados da entrega
        String jsonEmailEntrega = "{\"assunto\": \"Dados da Entrega\", \"rastreio\": \"XXXX-XXX\"}";
        String respostaEmail4 = lojaService.fazerRequisicaoPost("http://localhost:8081/ecommerce.web/email/enviar", jsonEmailEntrega);
        System.out.println("Notificação de entrega: " + respostaEmail4);

        return ResponseEntity.ok("{\"status\": \"Compra processada com sucesso! Todos os 12 passos da orquestração foram executados.\"}");
    }
}