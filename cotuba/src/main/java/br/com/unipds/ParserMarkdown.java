package br.com.unipds;

import jakarta.enterprise.context.ApplicationScoped;
import org.commonmark.node.AbstractVisitor;
import org.commonmark.node.Heading;
import org.commonmark.node.Text;
import org.commonmark.parser.Parser;
import org.commonmark.renderer.html.HtmlRenderer;

@ApplicationScoped
public class ParserMarkdown {
    private final Parser parser = Parser.builder().build();
    private final HtmlRenderer renderer = HtmlRenderer.builder().build();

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
            capituloBuilder.html(renderer.render(document));
            capituloBuilder.markdown(markdown);
            return capituloBuilder.build();
        } catch (Exception ex) {
            throw new IllegalStateException("Erro ao renderizar para HTML o arquivo " + markdown.arquivo(), ex);
        }
    }
}
