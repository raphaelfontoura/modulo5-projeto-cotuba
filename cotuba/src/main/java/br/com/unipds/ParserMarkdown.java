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

    public void render(Capitulo capitulo) {
        try {
            var document = parser.parse(capitulo.getConteudoMarkdown());
            document.accept(new AbstractVisitor() {
                @Override
                public void visit(Heading heading) {
                    if (heading.getLevel() == 1) {
                        capitulo.setTitulo(((Text) heading.getFirstChild()).getLiteral());
                    }
                }
            });
            capitulo.setHtml(renderer.render(document));
        } catch (Exception ex) {
            throw new IllegalStateException("Erro ao renderizar para HTML o arquivo " + capitulo.getArquivoMarkdown(), ex);
        }
    }
}
