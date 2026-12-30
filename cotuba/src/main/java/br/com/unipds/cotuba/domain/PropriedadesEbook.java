package br.com.unipds.cotuba.domain;

import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
public record PropriedadesEbook(String titulo, String autor) {
}
