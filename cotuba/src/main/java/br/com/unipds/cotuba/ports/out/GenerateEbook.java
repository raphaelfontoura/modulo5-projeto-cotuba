package br.com.unipds.cotuba.ports.out;

import br.com.unipds.cotuba.domain.Ebook;

import java.nio.file.Path;

public interface GenerateEbook {
    void generate(Ebook ebook, Path arquivoSaida);
}
