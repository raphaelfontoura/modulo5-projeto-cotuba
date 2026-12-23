package br.com.unipds;

import jakarta.enterprise.context.ApplicationScoped;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

@ApplicationScoped
@EbookQualifier(FormatoEbook.HTML)
public class GenerateHTML implements GenerateEbook{

    @Override
    public void generate(Ebook ebook) {
        Path arquivoSaida = ebook.getArquivoSaida();
        try {
            Path diretorioHTML = Files.createDirectory(arquivoSaida);
            int i = 1;
            Map<Capitulo, Path> htmlCapitulo = new LinkedHashMap<>();
            for (Capitulo capitulo : ebook.getCapitulos()) {
                String nomeArquivoHTML = obterNomeArquivoHtml(i, capitulo);
                Path arquivoHTML = diretorioHTML.resolve(nomeArquivoHTML);
                htmlCapitulo.put(capitulo, arquivoHTML);
                escreveArquivoHTML(capitulo, arquivoHTML);
                i++;
            }

            escreveSumario(ebook, diretorioHTML, htmlCapitulo);

        } catch (IOException ex) {
            throw new IllegalStateException("Erro ao criar ebook HTML: " + arquivoSaida, ex);
        }

    }

    private void escreveSumario(Ebook ebook, Path diretorioHTML, Map<Capitulo, Path> capituloPath) throws IOException {
        String itensSumario = ebook.getCapitulos().stream().map(capitulo ->
            """
                    <li>
                    <a href="%s">%s</a>
                    </li>
                    """.formatted(capituloPath.get(capitulo).getFileName(), capitulo.getTitulo())
        ).collect(Collectors.joining());

        String sumarioHtml = """
                <!DOCTYPE html>
                <html lang="pt-BR">
                <head>
                <meta charset="UTF-8">
                <title>%s</title>
                <body>
                    <h1>%s</h1>
                    <h2>Por: %s</h2>
                    <ul>
                    %s
                    </ul>
                </body>
                </html>
                """.formatted(ebook.getTitulo(), ebook.getTitulo(), ebook.getAutor(), itensSumario);
        Path arquivoIndex = diretorioHTML.resolve("index.html");
        Files.writeString(arquivoIndex, sumarioHtml, StandardCharsets.UTF_8);
    }

    private String obterNomeArquivoHtml(int index, Capitulo capitulo) {
        String titulo = capitulo.getTitulo().toLowerCase().replaceAll("\\W", "");
        return "%02d-%s.html".formatted(index, titulo);
    }

    private void escreveArquivoHTML(Capitulo capitulo, Path arquivo) throws IOException {
        String html = """
                <!DOCTYPE html>
                <html lang="pt-BR">
                <head>
                <meta charset="UTF-8">
                <title>%s</title>
                <body>
                %s
                </body>
                </html>
                """.formatted(capitulo.getTitulo(), capitulo.getHtml());
        Files.writeString(arquivo, html, StandardCharsets.UTF_8);
    }
}
