package br.com.unipds.cotuba.domain;

import org.jmolecules.ddd.annotation.AggregateRoot;
import org.jmolecules.ddd.annotation.Identity;

import java.util.ArrayList;
import java.util.List;

@AggregateRoot
public record Ebook(
        @Identity String titulo,
        String autor,
        FormatoEbook formato,
        List<Capitulo> capitulos
) {
    public static class Builder {
        private String titulo;
        private String autor;
        private FormatoEbook formato;
        private List<Capitulo> capitulos = new ArrayList<>();

        public Builder titulo(String titulo) {
            this.titulo = titulo;
            return this;
        }
        public Builder autor(String autor) {
            this.autor = autor;
            return this;
        }
        public Builder formato(FormatoEbook formato) {
            this.formato = formato;
            return this;
        }
        public Builder capitulos(List<Capitulo> capitulos){
            this.capitulos = capitulos;
            return this;
        }

        public Ebook builder() {
            return new Ebook(titulo, autor, formato, capitulos);
        }
    }

}
