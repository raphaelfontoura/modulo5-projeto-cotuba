# Arquitetura Cotubify

Cotubify é uma plataforma de publicação e venda de livros digitais. 

Autores podem publicar suas obras usando arquivos Markdown armazenados em repositórios de provedores externos, como GitHub ou GitLab. 

Leitores podem acessar a loja on-line, explorar o catálogo e comprar e-books.

## Diagrama de Contexto

```mermaid
C4Context

title Diagrama de Contexto — Cotubify

Person(leitor, "Leitor", "Explora o catálogo, compra e-books e baixa seus arquivos.")
Person(autor, "Autor", "Configura sua conta e seus livros, acompanha vendas e solicita saques.")

System(cotubify, "Plataforma Cotubify", "Permite que autores publiquem livros digitais e que leitores os encontrem e comprem.")

System_Ext(pagamento, "Gateway de Pagamento", "Processa pagamentos de compras via Pix e cartão de crédito.")
System_Ext(email, "Sistema de E-mail Externo", "Entrega recibos e notificações aos usuários.")
System_Ext(repositorio, "Provedor de Repositório", "Hospeda os arquivos Markdown dos livros, por exemplo, no GitHub ou GitLab.")

Rel(leitor, cotubify, "Explora o catálogo, compra e-books e baixa arquivos")
Rel(autor, cotubify, "Gerencia conta e livros, acompanha vendas e solicita saques")

Rel(cotubify, pagamento, "Solicita processamento de pagamentos (Pix e C.Crédito) e saques (Pix)")

Rel(cotubify, repositorio, "Obtém os arquivos-fonte dos livros")

Rel(cotubify, email, "Solicita o envio de recibos e notificações")

```

## Diagrama de Container

```mermaid
C4Container

title Diagrama de Containder - Cotubify

Person(leitor, "Leitor", "Navega pelo catálogo e compra e-books.")
Person(autor, "Autor", "Publica e edita livros e acompanha as vendas.")

System_Boundary(cotubify, "Plataforma Cotubify") {
    Container(web, "Aplicação Web Frontend", "Aplicação web", "Interface acessada pelo Autor e pelo Leitor no navegador.")
    Container(api, "API Principal", "Java, Spring Boot", "Gerencia contas, catálogo, compras e saldo/ledger dos autores.")
    Container(gerador, "Serviço Gerador de Ebooks", "Java, Spring Boot; API REST", "Clona o repositório do autor e executa o motor Cotuba para gerar PDF e EPUB.")
    ContainerDb(banco, "Banco de Dados Relacional", "PostgreSQL", "Armazena usuários, metadados dos livros, transações e ledger dos autores.")
    ContainerDb(storage, "Armazenamento de Arquivos", "Object Storage compatível com AWS S3", "Armazena capas em alta resolução e arquivos PDF/EPUB para download.")
}

System_Ext(pagamento, "Gateway de Pagamento", "Processa compras via Pix e cartão de crédito.")
System_Ext(email, "Sistema de E-mail Externo", "Envia recibos e notificações.")
System_Ext(repositorio, "Repositório do Autor", "Hospeda os fontes Markdown do livro (por exemplo, GitHub ou GitLab).")

Rel(leitor, web, "Navega pelo catálogo e compra e-books", "HTTPS")
Rel(autor, web, "Publica/edita livros e acompanha vendas", "HTTPS")
Rel(web, api, "Solicita dados e operações da plataforma", "HTTPS/JSON (REST)")
Rel(api, banco, "Lê e grava dados de negócio", "JDBC/SQL")
Rel(api, gerador, "Solicita a geração/atualização de e-books", "HTTPS/JSON (API REST)")
Rel(gerador, repositorio, "Clona o repositório e lê os fontes Markdown", "HTTPS ou SSH (Git)")
Rel(gerador, storage, "Armazena os PDFs e EPUBs gerados", "HTTPS (API S3)")
Rel(api, storage, "Armazena/consulta capas e disponibiliza arquivos para download", "HTTPS (API S3)")
Rel(leitor, storage, "Baixa arquivos de e-books", "HTTPS")
Rel(api, pagamento, "Processa cobranças de compras via Pix e cartão", "HTTPS/JSON (API do gateway)")
Rel(api, email, "Envia recibos e notificações", "HTTPS/JSON (API de e-mail)")

```
