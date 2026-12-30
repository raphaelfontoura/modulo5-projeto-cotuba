package br.com.unipds;

import java.nio.file.Path;

public interface GenerateEbook {
    void generate(Ebook ebook, Path arquivoSaida);
}
