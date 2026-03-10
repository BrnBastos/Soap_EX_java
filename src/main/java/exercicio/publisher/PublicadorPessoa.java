package exercicio.publisher;

import javax.xml.ws.Endpoint;
import exercicio.service.PessoaService;

public class PublicadorPessoa {

    public static void main(String[] args) {
        Endpoint.publish(
                "http://localhost:8080/pessoa",
                new PessoaService()
        );

        System.out.println("Pessoa publicada com sucesso!");
        System.out.println("Acesse em: http://localhost:8080/pessoa?wsdl");
    }
}
