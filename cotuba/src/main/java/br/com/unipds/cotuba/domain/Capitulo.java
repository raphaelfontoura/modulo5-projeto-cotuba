package br.com.unipds.cotuba.domain;

import org.jmolecules.ddd.annotation.Entity;
import org.jmolecules.ddd.annotation.Identity;

@Entity
public record Capitulo(
        @Identity String titulo,
        String html,
        Markdown markdown
) {
    public static class Builder {
        private String titulo;
        private String html;
        private Markdown markdown;

        public Builder titulo(String titulo) {
            this.titulo = titulo;
            return this;
        }
        public Builder html(String html) {
            this.html = html;
            return this;
        }
        public Builder markdown(Markdown markdown) {
            this.markdown = markdown;
            return this;
        }

        public Capitulo build() {
            return new Capitulo(titulo, html, markdown);
        }
    }
}
