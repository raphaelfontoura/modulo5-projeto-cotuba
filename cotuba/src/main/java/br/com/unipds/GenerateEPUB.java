package br.com.unipds;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;
import nl.siegmann.epublib.domain.Author;
import nl.siegmann.epublib.domain.Book;
import nl.siegmann.epublib.domain.GuideReference;
import nl.siegmann.epublib.domain.Resource;
import nl.siegmann.epublib.epub.EpubWriter;
import nl.siegmann.epublib.service.MediatypeService;

import java.io.IOException;
import java.nio.file.Files;

@ApplicationScoped
@Named("generateEPUB")
public class GenerateEPUB implements GenerateEbook {

    @Override
    public void generate(Ebook ebook) {
        var capitulos = ebook.getCapitulos();
        var arquivoDeSaida = ebook.getArquivoSaida();
        try {
            var epub = new Book();

            epub.getMetadata().addTitle(ebook.getTitulo());
            epub.getMetadata().addAuthor(new Author(ebook.getAutor()));

            boolean[] ehPrimeiroCapitulo = {true};

            capitulos.forEach(capitulo -> {
                String epubHtml = """
                          <html xmlns="http://www.w3.org/1999/xhtml">
                            <head>
                              <title>Capítulo</title>
                            </head>
                            <body>
                              %s
                            </body>
                          </html>
                        """.formatted(capitulo.getHtml());

                var chapter = new Resource(epubHtml.getBytes(), MediatypeService.XHTML);
                epub.addSection(capitulo.getTitulo(), chapter);

                if (ehPrimeiroCapitulo[0]) {
                    epub.getGuide().addReference(new GuideReference(chapter, "text", "Start Reading"));
                    ehPrimeiroCapitulo[0] = false;
                }

            });

            var epubWriter = new EpubWriter();

            try {
                epubWriter.write(epub, Files.newOutputStream(arquivoDeSaida));
            } catch (IOException ex) {
                throw new IllegalStateException("Erro ao criar arquivo EPUB: " + arquivoDeSaida.toAbsolutePath(), ex);
            }

        } catch (Exception ex) {
            throw new IllegalStateException("Erro ao gerar EPUB: " + arquivoDeSaida.toAbsolutePath(), ex);
        }
    }

}
