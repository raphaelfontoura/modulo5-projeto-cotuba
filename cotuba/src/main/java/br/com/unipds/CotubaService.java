package br.com.unipds;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@ApplicationScoped
public class CotubaService {

    private final RepositorioCapitulos repositorio;
    private final ParserMarkdown parserMarkdown;
    private final EbookProperties ebookProperties;
    private final GenerateEbook generatePDF;
    private final GenerateEbook generateEPUB;

    @Inject
    public CotubaService(RepositorioCapitulos repositorio,
                         ParserMarkdown parserMarkdown,
                         EbookProperties ebookProperties,
                         @Named("generatePDF") GenerateEbook generatePDF,
                         @Named("generateEPUB") GenerateEbook generateEPUB) {
        this.repositorio = repositorio;
        this.parserMarkdown = parserMarkdown;
        this.ebookProperties = ebookProperties;
        this.generatePDF = generatePDF;
        this.generateEPUB = generateEPUB;
    }

    public void executar(ParametrosCotuba parametrosCotuba) {

        var diretorioDosMD = parametrosCotuba.diretorioDosMD();
        var formato = parametrosCotuba.formato();
        var arquivoDeSaida = parametrosCotuba.arquivoDeSaida();

        var capitulos = repositorio.buscar(diretorioDosMD);

        capitulos.forEach(parserMarkdown::render);

        var ebook = new Ebook();
        ebookProperties.ler(diretorioDosMD, ebook);

        ebook.setFormato(formato);
        ebook.setArquivoSaida(arquivoDeSaida);
        ebook.setCapitulos(capitulos);

        GenerateEbook generateEbook;
        if (FormatoEbook.PDF.equals(ebook.getFormato())) {
            generateEbook = generatePDF;
            generateEbook.generate(ebook);

        } else if (FormatoEbook.EPUB.equals(ebook.getFormato())) {
            generateEbook = generateEPUB;
            generateEbook.generate(ebook);

        } else {
            throw new IllegalArgumentException("Formato do ebook inválido: " + formato);
        }

        System.out.println("Arquivo gerado com sucesso: " + arquivoDeSaida);
    }
}
