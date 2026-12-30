package br.com.unipds;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Any;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import org.jmolecules.ddd.annotation.Service;

import java.util.List;

@Service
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

        PropriedadesEbook propriedadesEbook = ebookProperties.ler(diretorioDosMD);

        var ebook = new Ebook.Builder()
                .titulo(propriedadesEbook.titulo())
                .autor(propriedadesEbook.autor())
                .formato(formato)
                .capitulos(capitulos).builder();

        try {
            GenerateEbook generateEbook = geradores.select(FormatoEbookFilter.of(formato)).get();
            generateEbook.generate(ebook, arquivoDeSaida);
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Formato do ebook inválido: " + formato);
        }

        System.out.println("Arquivo gerado com sucesso: " + arquivoDeSaida);
    }
}
