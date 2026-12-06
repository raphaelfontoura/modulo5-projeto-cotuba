package br.com.unipds;

import nl.siegmann.epublib.domain.*;

public class Main {

    void main(String[] args) {
        int exitCode = executar(args);
        if (exitCode != 0) {
            System.exit(exitCode);
        }
    }

    int executar(String[] args) {

        try {
            var cmd = CommandLineBuilder.builder(args);

            var formato = cmd.getFormato();
            var arquivoDeSaida = cmd.getArquivoDeSaida();
            var diretorioDosMD = cmd.getDiretorioDosMD();

            var parserMarkdonw = new ParserMarkdown();
            var htmls = parserMarkdonw.renderHtmls(diretorioDosMD);

            if ("pdf".equals(formato)) {
                var geradorPdf = new GeneratePDF();
                geradorPdf.generatePdf(htmls, arquivoDeSaida);

            } else if ("epub".equals(formato)) {
                var geradorEpub = new GenerateEPUB();
                geradorEpub.generateEpub(htmls, arquivoDeSaida);

            } else {
                throw new IllegalArgumentException("Formato do ebook inválido: " + formato);
            }

            System.out.println("Arquivo gerado com sucesso: " + arquivoDeSaida);
            return 0;

        } catch (Exception ex) {
            System.err.println(ex.getMessage());
            if (CommandLineBuilder.modoVerboso) {
                System.err.println();
                ex.printStackTrace();
            }
            return 1;
        }
    }


}