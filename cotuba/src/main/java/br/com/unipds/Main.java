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
            var parametrosCotuba = CommandLineBuilder.builder(args);

            var cotubaService = new CotubaService();
            cotubaService.executar(parametrosCotuba);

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