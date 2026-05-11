package artigotdd.pessoa.teste;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import artigotdd.pessoa.LogMock;
import artigotdd.pessoa.Pessoa;
import artigotdd.pessoa.PessoaController;

public class PessoaTeste {

    @Test
    public void deveriaCriarUmLogQuandoUmaPessoaForExcluida() {

        Pessoa pessoa = new Pessoa();
        pessoa.setNome("Henrique");

        LogMock nossoLogMock = new LogMock();

        PessoaController pessoaController =
                new PessoaController(nossoLogMock);

        pessoaController.exclui(pessoa);

        assertEquals(pessoa.getNome(), nossoLogMock.getNome());
    }
}