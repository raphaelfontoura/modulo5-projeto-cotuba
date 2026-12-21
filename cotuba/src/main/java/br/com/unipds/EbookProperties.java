package br.com.unipds;

import jakarta.enterprise.context.ApplicationScoped;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

@ApplicationScoped
public class EbookProperties {

    public void ler(Path diretorioMd, Ebook ebook) {
        try(var reader = Files.newBufferedReader(diretorioMd.resolve("ebook.properties"), StandardCharsets.UTF_8)) {
            Properties properties = new Properties();
            properties.load(reader);
            var titulo = properties.getProperty("ebook.titulo", "Titulo");
            var autor = properties.getProperty("ebook.autor", "Autor");
            ebook.setTitulo(titulo);
            ebook.setAutor(autor);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
