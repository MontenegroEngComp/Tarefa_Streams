package streams;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;
import org.junit.Test;

public class FiltroPessoasTest {

    @Test
    public void deveRetornarSomenteMulheres() {
        List<Pessoa> pessoas = List.of(
                new Pessoa("Ana", "Feminino"),
                new Pessoa("João", "Masculino"),
                new Pessoa("Maria", "Feminino"));

        List<Pessoa> mulheres = new FiltroPessoas().filtrarMulheres(pessoas);

        // O tamanho garante que nenhuma mulher se perdeu. Sozinho, allMatch aprovaria uma lista vazia.
        Assert.assertEquals(2, mulheres.size());
        Assert.assertTrue(mulheres.stream()
                .allMatch(pessoa -> pessoa.getSexo().equalsIgnoreCase("Feminino")));
    }

    @Test
    public void deveRetornarListaVaziaQuandoNaoHaMulheres() {
        List<Pessoa> pessoas = List.of(new Pessoa("João", "Masculino"));

        List<Pessoa> mulheres = new FiltroPessoas().filtrarMulheres(pessoas);

        Assert.assertTrue(mulheres.isEmpty());
    }

    @Test
    public void deveRetornarListaVaziaQuandoAEntradaEVazia() {
        List<Pessoa> mulheres = new FiltroPessoas().filtrarMulheres(List.of());

        Assert.assertTrue(mulheres.isEmpty());
    }

    @Test
    public void deveIgnorarMaiusculasEMinusculas() {
        List<Pessoa> pessoas = List.of(new Pessoa("Ana", "FEMININO"));

        List<Pessoa> mulheres = new FiltroPessoas().filtrarMulheres(pessoas);

        Assert.assertEquals(1, mulheres.size());
    }

    @Test
    public void deveIgnorarPessoaSemSexoInformado() {
        List<Pessoa> pessoas = List.of(new Pessoa("Alex", null), new Pessoa("Ana", "Feminino"));

        List<Pessoa> mulheres = new FiltroPessoas().filtrarMulheres(pessoas);

        Assert.assertEquals(1, mulheres.size());
        Assert.assertEquals("Ana", mulheres.get(0).getNome());
    }

    @Test
    public void naoDeveAlterarAListaOriginal() {
        List<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(new Pessoa("Ana", "Feminino"));
        pessoas.add(new Pessoa("João", "Masculino"));

        new FiltroPessoas().filtrarMulheres(pessoas);

        Assert.assertEquals(2, pessoas.size());
    }
}
