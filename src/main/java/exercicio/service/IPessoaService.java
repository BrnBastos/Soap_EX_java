package exercicio.service;

import javax.jws.WebMethod;
import javax.jws.WebService;
import exercicio.model.Pessoa;

@WebService
public interface IPessoaService {

    @WebMethod
    Pessoa cadastrarPessoa(String nome, int idade);

    @WebMethod
    Pessoa buscarPessoa(int id);
}
