package co.edu.autonoma.reservasespaciosapi.repository;

import co.edu.autonoma.reservasespaciosapi.entity.RestriccionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RestriccionRepository extends JpaRepository<RestriccionEntity, Long> {

    @Query("select r from RestriccionEntity r where r.espacio.id = ?1 " +
            "and r.fechaInicio <= ?2 and r.fechiaFin >= ?3")
    List<RestriccionEntity> findByEspacioIdAndFechaInicioLessThanEqualAndFechaFinGreaterThanEqual(
            Long espacioId,
            LocalDateTime fechaFin,
            LocalDateTime fechaInicio
    );
}