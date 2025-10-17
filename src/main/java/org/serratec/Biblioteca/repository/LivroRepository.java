package org.serratec.Biblioteca.repository;

import org.serratec.Biblioteca.domain.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository <Livro,Long>{

}
