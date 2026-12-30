package br.com.unipds.cotuba.adapters.ebook;

import br.com.unipds.cotuba.domain.FormatoEbook;
import jakarta.enterprise.util.AnnotationLiteral;

public class FormatoEbookFilter extends AnnotationLiteral<EbookQualifier> implements EbookQualifier {
    private final FormatoEbook formato;

    public FormatoEbookFilter(FormatoEbook formato) {
        this.formato = formato;
    }

    @Override
    public FormatoEbook value() {
        return formato;
    }

    public static FormatoEbookFilter of(FormatoEbook formato) {
        return new FormatoEbookFilter(formato);
    }
}
