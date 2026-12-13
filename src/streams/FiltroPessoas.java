package streams;

import java.util.List;
import java.util.stream.Collectors;

public class FiltroPessoas {

    // Cria uma nova lista só com as mulheres. A lista original não é alterada.
    // O texto fixo vem primeiro para que uma pessoa sem sexo informado (null) fique de fora, sem causar erro.
    public List<Pessoa> filtrarMulheres(List<Pessoa> pessoas) {
        return pessoas.stream()
                .filter(pessoa -> "Feminino".equalsIgnoreCase(pessoa.getSexo()))
                .collect(Collectors.toList());
    }
}
