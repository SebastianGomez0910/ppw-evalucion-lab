package ec.edu.ups.icc.labevaluation.supplies.entities;

import ec.edu.ups.icc.labevaluation.core.entities.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "supplies")
public class SupplyEntity extends BaseEntity{
    
    private String namne;
    private String description;
    private Integer quantity;
    private Integer minimunStock;
    private Double unitPrice;
    
    public SupplyEntity() {
    }

    public SupplyEntity(String namne, String description, Integer quantity, Integer minimunStock, Double unitPrice) {
        this.namne = namne;
        this.description = description;
        this.quantity = quantity;
        this.minimunStock = minimunStock;
        this.unitPrice = unitPrice;
    }

    public String getNamne() {
        return namne;
    }

    public void setNamne(String namne) {
        this.namne = namne;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Integer getMinimunStock() {
        return minimunStock;
    }

    public void setMinimunStock(Integer minimunStock) {
        this.minimunStock = minimunStock;
    }

    public Double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }
}
