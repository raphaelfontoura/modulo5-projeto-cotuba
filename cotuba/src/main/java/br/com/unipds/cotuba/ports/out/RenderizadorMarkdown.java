package br.com.unipds.cotuba.ports.out;

import br.com.unipds.cotuba.domain.Capitulo;
import br.com.unipds.cotuba.domain.Markdown;

public interface RenderizadorMarkdown {
    Capitulo render(Markdown markdown);
}
