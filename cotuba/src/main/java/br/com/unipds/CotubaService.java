package br.com.unipds;

public class CotubaService {

    public void executar(ParametrosCotuba parametrosCotuba) {

        var diretorioDosMD = parametrosCotuba.diretorioDosMD();
        var formato = parametrosCotuba.formato();
        var arquivoDeSaida = parametrosCotuba.arquivoDeSaida();

        var repositorio = new RepositorioCapitulos();
        var capitulos = repositorio.buscarPorDiretorio(diretorioDosMD);
        var parserMarkdown = new ParserMarkdown();
        capitulos.forEach(parserMarkdown::render);

        var ebook = new Ebook();
        EbookProperties.ler(diretorioDosMD, ebook);

        ebook.setFormato(formato);
        ebook.setArquivoSaida(arquivoDeSaida);
        ebook.setCapitulos(capitulos);

        if (FormatoEbook.PDF.equals(ebook.getFormato())) {
            var geradorPdf = new GeneratePDF();
            geradorPdf.generatePdf(ebook);

        } else if (FormatoEbook.EPUB.equals(ebook.getFormato())) {
            var geradorEpub = new GenerateEPUB();
            geradorEpub.generateEpub(ebook);

        } else {
            throw new IllegalArgumentException("Formato do ebook inválido: " + formato);
        }

        System.out.println("Arquivo gerado com sucesso: " + arquivoDeSaida);
    }
}
