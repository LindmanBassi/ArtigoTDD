package artigotdd.pessoa;

public class PessoaController {

    private PessoaDAO pessoaDAO;
    private GeradorDeLog log;

    public PessoaController(GeradorDeLog log) {
        this.pessoaDAO = new PessoaDAO();
        this.log = log;
    }

    public void exclui(Pessoa pessoa) {
        pessoaDAO.exclui(pessoa);
        log.criaLog(pessoa.getNome());
    }
}