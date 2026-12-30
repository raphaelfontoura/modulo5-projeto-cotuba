package br.com.unipds.cotuba.adapters.config;

import br.com.unipds.cotuba.adapters.ebook.FormatoEbookFilter;
import br.com.unipds.cotuba.domain.FormatoEbook;
import br.com.unipds.cotuba.ports.out.GenerateEbook;
import br.com.unipds.cotuba.ports.out.SelecionadorGeradorEbook;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Any;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;

@ApplicationScoped
public class SelecionadorGeradorEbookCdi implements SelecionadorGeradorEbook {
    private final Instance<GenerateEbook> geradores;

    @Inject
    public SelecionadorGeradorEbookCdi(@Any Instance<GenerateEbook> geradores) {
        this.geradores = geradores;
    }

    @Override
    public GenerateEbook selecionar(FormatoEbook formato) {
        return geradores.select(FormatoEbookFilter.of(formato)).get();
    }
}
