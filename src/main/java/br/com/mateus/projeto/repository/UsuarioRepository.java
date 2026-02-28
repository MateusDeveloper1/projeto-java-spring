package br.com.mateus.projeto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.mateus.projeto.entity.UsuarioEntity;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {

}
