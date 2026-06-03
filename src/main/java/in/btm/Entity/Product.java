package in.btm.Entity;

//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.Table;
//import jakarta.validation.constraints.DecimalMin;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@javax.persistence.Entity
@javax.persistence.Table
public class Product {

    @javax.persistence.Id
    @javax.persistence.GeneratedValue(strategy = javax.persistence.GenerationType.IDENTITY)
    private Integer productId;

    @javax.persistence.Column
    @javax.validation.constraints.NotBlank(message = "productName is mandatory")
    private String productName;

    @javax.persistence.Column
    @javax.validation.constraints.NotNull(message = "price is mandatory")
    @javax.validation.constraints.DecimalMin(value = "0.0", inclusive = false, message = "price must be greater than 0")
    private Double price;
}
