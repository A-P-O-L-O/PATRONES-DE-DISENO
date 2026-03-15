package atuendos.repository;

import atuendos.entity.Prenda;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrendaRepository extends JpaRepository<Prenda,String> {
}
