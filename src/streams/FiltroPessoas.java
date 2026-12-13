package streams;

import java.util.List;
import java.util.stream.Collectors;

public class FiltroPessoas {

    // Cria uma nova lista só com as mulheres. A lista original não é alterada.
    public List<Pessoa> filtrarMulheres(List<Pessoa> pessoas) {
        return pessoas.stream()
                .filter(pessoa -> pessoa.getSexo().equalsIgnoreCase("Feminino"))
                .collect(Collectors.toList());
    }
}
