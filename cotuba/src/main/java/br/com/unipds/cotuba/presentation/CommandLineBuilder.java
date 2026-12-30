package br.com.unipds.cotuba.presentation;

import br.com.unipds.cotuba.ports.in.ParametrosCotuba;
import br.com.unipds.cotuba.domain.FormatoEbook;
import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.CommandLineParser;
import org.apache.commons.cli.DefaultParser;
import org.apache.commons.cli.HelpFormatter;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.Options;
import org.apache.commons.cli.ParseException;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.Objects;

public class CommandLineBuilder {

    private final Options options;
    private final CommandLineParser cmdParser;
    private final HelpFormatter ajuda;
    private CommandLine cmd;
    private boolean modoVerboso;

    public CommandLineBuilder() {
        options = new Options();
        cmdParser = new DefaultParser();
        ajuda = new HelpFormatter();
    }

    public ParametrosCotuba builder(String[] args) {
        modoVerboso = false;
        var opcaoDeDiretorioDosMD = new Option("d", "dir", true,
                "Diretório que contém os arquivos md. Default: diretório atual.");
        options.addOption(opcaoDeDiretorioDosMD);

        var opcaoDeFormatoDoEbook = new Option("f", "format", true,
                "Formato de saída do ebook. Pode ser: pdf ou epub. Default: pdf");
        options.addOption(opcaoDeFormatoDoEbook);

        var opcaoDeArquivoDeSaida = new Option("o", "output", true,
                "Arquivo de saída do ebook. Default: book.{formato}.");
        options.addOption(opcaoDeArquivoDeSaida);

        var opcaoModoVerboso = new Option("v", "verbose", false,
                "Habilita modo verboso.");
        options.addOption(opcaoModoVerboso);

        try {
            cmd = cmdParser.parse(options, args);
        } catch (ParseException e) {
            System.err.println(e.getMessage());
            ajuda.printHelp("cotuba", options);
            throw new RuntimeException(e);
        }

        modoVerboso = cmd.hasOption("verbose");

        Path diretorioMarkdown = setNomeDiretorioMarkdown();

        FormatoEbook formatoEbook = setFormato();

        Path arquivoSaida = setArquivoSaida(formatoEbook);

        handleFile(arquivoSaida);

        return new ParametrosCotuba(diretorioMarkdown, formatoEbook, arquivoSaida, modoVerboso);
    }

    public boolean isModoVerboso() {
        return modoVerboso;
    }

    private Path setArquivoSaida(FormatoEbook formato) {
        String nomeDoArquivoDeSaidaDoEbook = cmd.getOptionValue("output");
        return Paths.get(Objects.requireNonNullElseGet(nomeDoArquivoDeSaidaDoEbook, () -> "book." + formato.name().toLowerCase()));
    }

    private FormatoEbook setFormato() {
        String nomeDoFormatoDoEbook = cmd.getOptionValue("format");

        if (nomeDoFormatoDoEbook != null) {
            try {
                return FormatoEbook.valueOf(nomeDoFormatoDoEbook.toUpperCase());
            } catch (IllegalArgumentException ex) {
                throw new IllegalStateException("Formato do ebook inválido: " + nomeDoFormatoDoEbook, ex);
            }

        } else {
            return FormatoEbook.PDF;
        }
    }

    private Path setNomeDiretorioMarkdown() {
        String nomeDoDiretorioDosMD = cmd.getOptionValue("dir");
        if (nomeDoDiretorioDosMD != null) {
            var diretorioDosMD = Paths.get(nomeDoDiretorioDosMD);
            if (!Files.isDirectory(diretorioDosMD)) {
                throw new IllegalArgumentException(nomeDoDiretorioDosMD + " não é um diretório.");
            }
            return diretorioDosMD;
        } else {
            return Paths.get("");
        }
    }

    private void handleFile(Path arquivoDeSaida) {
        try {
            if (Files.isDirectory(arquivoDeSaida)) {
                // deleta arquivos do diretório recursivamente
                try (var caminhos = Files.walk(arquivoDeSaida)) {
                    caminhos.sorted(Comparator.reverseOrder())
                            .map(Path::toFile).forEach(File::delete);
                }
            } else {
                Files.deleteIfExists(arquivoDeSaida);
            }
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

}
