package br.com.unipds.cotuba.adapters.md;

import br.com.unipds.cotuba.domain.Markdown;
import br.com.unipds.cotuba.ports.out.RepositorioMarkdowns;
import jakarta.enterprise.context.ApplicationScoped;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@ApplicationScoped
public class RepositorioMarkdowsPath implements RepositorioMarkdowns {
    @Override
    public List<Markdown> buscar(Path diretorio) {
        try (var arquivos = Files.list(diretorio)) {
            var caminhos = arquivos
                    .filter(Files::isRegularFile)
                    .filter(arquivo -> arquivo.getFileName().toString().endsWith(".md"))
                    .sorted()
                    .toList();

            if (caminhos.isEmpty()) {
                throw new IllegalStateException("Não foram encontrados capítulos (arquivos .md) no diretório: " + diretorio.toAbsolutePath());
            }
            return caminhos.stream().map(this::lerMarkdown).toList();
        } catch (IOException ex) {
            throw new IllegalStateException("Erro tentando encontrar arquivos .md em " + diretorio.toAbsolutePath(), ex);
        }
    }

    private Markdown lerMarkdown(Path arquivo) {
        try {
            String fileName = arquivo.getFileName().toString();
            return new Markdown(fileName, Files.readString(arquivo));
        } catch (IOException ex) {
            throw new IllegalStateException("Erro ao ler o arquivo " + arquivo, ex);
        }
    }
}
