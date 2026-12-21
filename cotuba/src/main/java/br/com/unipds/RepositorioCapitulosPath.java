package br.com.unipds;

import jakarta.enterprise.context.ApplicationScoped;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@ApplicationScoped
public class RepositorioCapitulosPath implements RepositorioCapitulos {
    @Override
    public List<Capitulo> buscar(Path diretorio) {
        try (var arquivos = Files.list(diretorio)) {
            var caminhos = arquivos
                    .filter(Files::isRegularFile)
                    .filter(arquivo -> arquivo.getFileName().toString().endsWith(".md"))
                    .sorted()
                    .toList();

            if (caminhos.isEmpty()) {
                throw new IllegalStateException("Não foram encontrados capítulos (arquivos .md) no diretório: " + diretorio.toAbsolutePath());
            }
            return caminhos.stream().map(this::lerCapitulo).toList();
        } catch (IOException ex) {
            throw new IllegalStateException("Erro tentando encontrar arquivos .md em " + diretorio.toAbsolutePath(), ex);
        }
    }

    private Capitulo lerCapitulo(Path arquivo) {
        try {
            var capitulo = new Capitulo();
            capitulo.setArquivoMarkdown(arquivo);
            capitulo.setConteudoMarkdown(Files.readString(arquivo));
            return capitulo;
        } catch (IOException ex) {
            throw new IllegalStateException("Erro ao ler o arquivo " + arquivo, ex);
        }
    }
}
