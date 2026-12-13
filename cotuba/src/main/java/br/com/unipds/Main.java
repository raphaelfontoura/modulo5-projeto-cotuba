package br.com.unipds;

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
        try {
            parametrosCotuba = commandLineBuilder.builder(args);

            var cotubaService = new CotubaService();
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
