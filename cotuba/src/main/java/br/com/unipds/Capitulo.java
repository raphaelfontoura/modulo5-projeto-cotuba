package br.com.unipds;

import java.nio.file.Path;

public class Capitulo {
    private String titulo;
    private String html;
    private String conteudoMarkdown;
    private Path arquivoMarkdown;

    public String getConteudoMarkdown() {
        return conteudoMarkdown;
    }

    public void setConteudoMarkdown(String conteudoMarkdown) {
        this.conteudoMarkdown = conteudoMarkdown;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getHtml() {
        return html;
    }

    public void setHtml(String html) {
        this.html = html;
    }

    public Path getArquivoMarkdown() {
        return arquivoMarkdown;
    }

    public void setArquivoMarkdown(Path arquivoMarkdown) {
        this.arquivoMarkdown = arquivoMarkdown;
    }
}
