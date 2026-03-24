package com.eb.gerenciamentoprojetos.repository;

import com.eb.gerenciamentoprojetos.entity.Projeto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjetoRepository extends JpaRepository<Projeto, Long> {
}
