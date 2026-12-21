package br.com.unipds;

import java.nio.file.Path;
import java.util.List;

public interface RepositorioCapitulos {
    List<Capitulo> buscar(Path diretorio);
}
