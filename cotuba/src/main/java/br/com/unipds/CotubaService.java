package br.com.unipds;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Any;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;

import java.util.List;
import java.util.stream.Stream;

@ApplicationScoped
public class CotubaService {

    private final RepositorioMarkdowns repositorio;
    private final ParserMarkdown parserMarkdown;
    private final EbookProperties ebookProperties;
    private final Instance<GenerateEbook> geradores;

    @Inject
    public CotubaService(RepositorioMarkdowns repositorio,
                         ParserMarkdown parserMarkdown,
                         EbookProperties ebookProperties,
                         @Any Instance<GenerateEbook> geradoresEbook) {
        this.repositorio = repositorio;
        this.parserMarkdown = parserMarkdown;
        this.ebookProperties = ebookProperties;
        this.geradores = geradoresEbook;
    }

    public void executar(ParametrosCotuba parametrosCotuba) {

        var diretorioDosMD = parametrosCotuba.diretorioDosMD();
        var formato = parametrosCotuba.formato();
        var arquivoDeSaida = parametrosCotuba.arquivoDeSaida();

        var markdowns = repositorio.buscar(diretorioDosMD);

        List<Capitulo> capitulos = markdowns.stream().map(parserMarkdown::render).toList();

        var ebook = new Ebook();
        ebookProperties.ler(diretorioDosMD, ebook);

        ebook.setFormato(formato);
        ebook.setArquivoSaida(arquivoDeSaida);
        ebook.setCapitulos(capitulos);

        try {
            GenerateEbook generateEbook = geradores.select(FormatoEbookFilter.of(formato)).get();
            generateEbook.generate(ebook);
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Formato do ebook inválido: " + formato);
        }

        System.out.println("Arquivo gerado com sucesso: " + arquivoDeSaida);
    }
}
