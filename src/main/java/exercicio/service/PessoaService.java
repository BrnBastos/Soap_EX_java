package exercicio.service;

import java.util.HashMap;
import java.util.Map;
import javax.jws.WebService;

import exercicio.model.Pessoa;
import exercicio.service.IPessoaService;

@WebService(endpointInterface = "exercicio.service.IPessoaService")
public class PessoaService implements IPessoaService {

    private Map<Integer, Pessoa> pessoas = new HashMap<>();
    private int contadorId = 1;

    @Override
    public Pessoa cadastrarPessoa(String nome, int idade) {
        Pessoa pessoa = new Pessoa(contadorId, nome, idade);
        pessoas.put(contadorId, pessoa);
        contadorId++;
        return pessoa;
    }

    @Override
    public Pessoa buscarPessoa(int id) {
        return pessoas.get(id);
    }
}
