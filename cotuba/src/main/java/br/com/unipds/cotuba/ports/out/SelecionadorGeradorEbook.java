package br.com.unipds.cotuba.ports.out;

import br.com.unipds.cotuba.domain.FormatoEbook;

public interface SelecionadorGeradorEbook {
    GenerateEbook selecionar(FormatoEbook formato);
}
