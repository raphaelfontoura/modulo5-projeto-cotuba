package br.com.unipds.cotuba.ports.out;

import br.com.unipds.cotuba.domain.PropriedadesEbook;

import java.nio.file.Path;

public interface LerPropriedadesEbook {
    PropriedadesEbook ler(Path diretorioMd);
}
