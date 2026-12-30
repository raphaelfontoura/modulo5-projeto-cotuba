package br.com.unipds.cotuba.application;

import br.com.unipds.cotuba.domain.Capitulo;
import br.com.unipds.cotuba.domain.Ebook;
import br.com.unipds.cotuba.ports.in.CotubaUseCase;
import br.com.unipds.cotuba.ports.in.ParametrosCotuba;
import br.com.unipds.cotuba.ports.out.LerPropriedadesEbook;
import br.com.unipds.cotuba.ports.out.RenderizadorMarkdown;
import br.com.unipds.cotuba.ports.out.GenerateEbook;
import br.com.unipds.cotuba.ports.out.SelecionadorGeradorEbook;
import br.com.unipds.cotuba.ports.out.RepositorioMarkdowns;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.jmolecules.ddd.annotation.Service;

import java.util.List;

@Service
@ApplicationScoped
public class CotubaService implements CotubaUseCase {

    private final RepositorioMarkdowns repositorio;
    private final RenderizadorMarkdown parserMarkdown;
    private final LerPropriedadesEbook ebookProperties;
    private final SelecionadorGeradorEbook selecionadorGerador;

    @Inject
    public CotubaService(RepositorioMarkdowns repositorio,
                         RenderizadorMarkdown parserMarkdown,
                         LerPropriedadesEbook ebookProperties,
                         SelecionadorGeradorEbook selecionadorGerador) {
        this.repositorio = repositorio;
        this.parserMarkdown = parserMarkdown;
        this.ebookProperties = ebookProperties;
        this.selecionadorGerador = selecionadorGerador;
    }

    @Override
    public void executar(ParametrosCotuba parametrosCotuba) {

        var diretorioDosMD = parametrosCotuba.diretorioDosMD();
        var formato = parametrosCotuba.formato();
        var arquivoDeSaida = parametrosCotuba.arquivoDeSaida();

        var markdowns = repositorio.buscar(diretorioDosMD);

        List<Capitulo> capitulos = markdowns.stream().map(parserMarkdown::render).toList();

        var propriedadesEbook = ebookProperties.ler(diretorioDosMD);

        var ebook = new Ebook.Builder()
                .titulo(propriedadesEbook.titulo())
                .autor(propriedadesEbook.autor())
                .formato(formato)
                .capitulos(capitulos).builder();

        try {
            GenerateEbook generateEbook = selecionadorGerador.selecionar(formato);
            generateEbook.generate(ebook, arquivoDeSaida);
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Formato do ebook inválido: " + formato);
        }

        System.out.println("Arquivo gerado com sucesso: " + arquivoDeSaida);
    }
}
