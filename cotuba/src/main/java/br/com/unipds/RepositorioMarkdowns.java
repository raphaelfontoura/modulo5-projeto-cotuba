package br.com.unipds;

import org.jmolecules.ddd.annotation.Repository;

import java.nio.file.Path;
import java.util.List;

@Repository // Apenas para exercício. O DDD do livro azul trata repositórios para agregados.
public interface RepositorioMarkdowns {
    List<Markdown> buscar(Path diretorio);
}
