package br.com.unipds.cotuba.presentation;

import br.com.unipds.cotuba.ports.in.CotubaUseCase;
import br.com.unipds.cotuba.ports.in.ParametrosCotuba;
import jakarta.enterprise.inject.se.SeContainer;
import jakarta.enterprise.inject.se.SeContainerInitializer;

public class Main {

    void main(String[] args) {
        int exitCode = executar(args);
        if (exitCode != 0) {
            System.exit(exitCode);
        }
    }

    int executar(String[] args) {

        var commandLineBuilder = new CommandLineBuilder();
        ParametrosCotuba parametrosCotuba = null;
        try(SeContainer container = SeContainerInitializer.newInstance().initialize()) {
            parametrosCotuba = commandLineBuilder.builder(args);
            var cotubaService = container.select(CotubaUseCase.class).get();
            cotubaService.executar(parametrosCotuba);
            return 0;

        } catch (Exception ex) {
            System.err.println(ex.getMessage());
            if (parametrosCotuba != null ? parametrosCotuba.verboso() : commandLineBuilder.isModoVerboso()) {
                System.err.println();
                ex.printStackTrace();
            }
            return 1;
        }
    }


}
