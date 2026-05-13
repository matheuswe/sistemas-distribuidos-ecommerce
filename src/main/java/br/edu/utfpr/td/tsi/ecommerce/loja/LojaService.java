package br.edu.utfpr.td.tsi.ecommerce.loja;

import org.springframework.stereotype.Service;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

@Service
public class LojaService {

    public String buscarCatalogoDeProdutos() {
        try {
            URL url = new URL("http://localhost:8081/ecommerce.web/produtos/catalogo");
            HttpURLConnection con = (HttpURLConnection) url.openConnection();

            // Configurações da requisição
            con.setRequestMethod("GET");
            con.setRequestProperty("Accept", "application/json");

            // Lê a resposta
            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();
            con.disconnect();

            // Exibe o JSON retornado
            return response.toString();

        } catch (Exception e) {
            e.printStackTrace();
            return "Erro ao buscar catálogo: " + e.getMessage();
        }
    }

    public String validarEndereco(String cep) {
        try {
            URL url = new URL("http://localhost:8081/ecommerce.web/cep/" + cep);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            con.setRequestProperty("Accept", "application/json");

            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();
            con.disconnect();

            return response.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "{\"erro\": \"Não foi possível validar o endereço\"}";
        }
    }
    public String fazerRequisicaoPost(String urlString, String jsonBody) {
        try {
            URL url = new URL(urlString);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("POST");
            con.setRequestProperty("Content-Type", "application/json");
            con.setRequestProperty("Accept", "application/json");
            con.setDoOutput(true);

            try(OutputStream os = con.getOutputStream()) {
                byte[] input = jsonBody.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();
            con.disconnect();

            return response.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "{\"erro\": \"Falha na comunicação com o serviço: " + urlString + "\"}";
        }
    }
}