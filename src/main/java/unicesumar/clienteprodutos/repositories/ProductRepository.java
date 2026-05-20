package unicesumar.clienteprodutos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import unicesumar.clienteprodutos.models.ProductModel;

public interface ProductRepository extends JpaRepository<ProductModel, Long> {
}
