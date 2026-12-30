package br.com.unipds.cotuba.adapters.config;

import br.com.unipds.cotuba.domain.PropriedadesEbook;
import br.com.unipds.cotuba.ports.out.LerPropriedadesEbook;
import jakarta.enterprise.context.ApplicationScoped;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

@ApplicationScoped
public class EbookProperties implements LerPropriedadesEbook {

    @Override
    public PropriedadesEbook ler(Path diretorioMd) {
        try(var reader = Files.newBufferedReader(diretorioMd.resolve("ebook.properties"), StandardCharsets.UTF_8)) {
            Properties properties = new Properties();
            properties.load(reader);
            var titulo = properties.getProperty("ebook.titulo", "Titulo");
            var autor = properties.getProperty("ebook.autor", "Autor");
            return new PropriedadesEbook(titulo, autor);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
