package br.com.unipds.cotuba.application.dto;

import br.com.unipds.cotuba.domain.FormatoEbook;

import java.nio.file.Path;

public record ParametrosCotuba(
        Path diretorioDosMD,
        FormatoEbook formato,
        Path arquivoDeSaida,
        boolean verboso
) {
    ParametrosCotuba(Path diretorioDosMD,
                     FormatoEbook formato,
                     Path arquivoDeSaida) {
        this(diretorioDosMD, formato, arquivoDeSaida, false);
    }
}
