package unicesumar.clienteprodutos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import unicesumar.clienteprodutos.models.ClienteModel;

public interface ClienteRepository extends JpaRepository<ClienteModel, Long> {
}
