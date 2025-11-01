package br.eti.kge.helloapi1.repositories;

import br.eti.kge.helloapi1.domain.model.Cliente;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author KGe
 */

public interface ClienteRepository extends JpaRepository<Cliente, Long>{
    Optional<Cliente> findById(long id);
}
