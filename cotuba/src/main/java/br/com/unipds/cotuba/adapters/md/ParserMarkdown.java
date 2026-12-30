package br.com.unipds.cotuba.adapters.md;

import br.com.unipds.cotuba.domain.Capitulo;
import br.com.unipds.cotuba.domain.Markdown;
import br.com.unipds.cotuba.ports.out.RenderizadorMarkdown;
import jakarta.enterprise.context.ApplicationScoped;
import org.commonmark.node.AbstractVisitor;
import org.commonmark.node.Heading;
import org.commonmark.node.Text;
import org.commonmark.parser.Parser;
import org.commonmark.renderer.html.HtmlRenderer;

@ApplicationScoped
public class ParserMarkdown implements RenderizadorMarkdown {
    private final Parser parser = Parser.builder().build();
    private final HtmlRenderer renderer = HtmlRenderer.builder().build();

    @Override
    public Capitulo render(Markdown markdown) {
        try {
            var document = parser.parse(markdown.conteudo());
            var capituloBuilder = new Capitulo.Builder();
            document.accept(new AbstractVisitor() {
                @Override
                public void visit(Heading heading) {
                    if (heading.getLevel() == 1) {
                        capituloBuilder.titulo(((Text) heading.getFirstChild()).getLiteral());
                    }
                }
            });
            return capituloBuilder.html(renderer.render(document))
                    .markdown(markdown)
                    .build();
        } catch (Exception ex) {
            throw new IllegalStateException("Erro ao renderizar para HTML o arquivo " + markdown.nomeArquivo(), ex);
        }
    }
}
