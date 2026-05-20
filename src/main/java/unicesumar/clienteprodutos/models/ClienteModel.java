package unicesumar.clienteprodutos.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name="TBL_CLIENTE")
@Data
public class ClienteModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String cliente;

    @OneToMany(cascade =  CascadeType.ALL,  fetch = FetchType.EAGER)
    private List<ProductModel> products;
}
