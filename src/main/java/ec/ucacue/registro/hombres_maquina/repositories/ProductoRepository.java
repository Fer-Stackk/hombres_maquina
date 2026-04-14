package ec.ucacue.registro.hombres_maquina.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import ec.ucacue.registro.hombres_maquina.models.Producto;



public interface ProductoRepository extends JpaRepository<Producto, Long> {
    
}
    