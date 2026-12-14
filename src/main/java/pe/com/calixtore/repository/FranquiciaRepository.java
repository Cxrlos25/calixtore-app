package pe.com.calixtore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import pe.com.calixtore.entity.FranquiciaEntity;

public interface FranquiciaRepository extends JpaRepository<FranquiciaEntity, Integer> {

    List<FranquiciaEntity> findByEstadoTrue();

    List<FranquiciaEntity> findByFormatoIdFormatoAndEstadoTrue(Integer idFormato);

    boolean existsByFormatoIdFormatoAndNombreIgnoreCase(
        Integer idFormato, String nombre);

    boolean existsByFormatoIdFormatoAndNombreIgnoreCaseAndIdFranquiciaNot(
        Integer idFormato, String nombre, Integer idFranquicia);

    boolean existsByFormatoIdFormatoAndEstadoTrue(Integer idFormato);
}
