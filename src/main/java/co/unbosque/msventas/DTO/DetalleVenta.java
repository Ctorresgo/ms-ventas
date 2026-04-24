package co.unbosque.msventas.DTO;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "detalle_ventas")
public class DetalleVenta {

    @Id
    private String id;
    
    private Long codigoVenta;
    private Long codigoProducto;
    private Integer cantidadProducto;
    private Double valorVenta;
    private Double valorTotal;
    private Double valorIva;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Long getCodigoVenta() { return codigoVenta; }
    public void setCodigoVenta(Long codigoVenta) { this.codigoVenta = codigoVenta; }
    public Long getCodigoProducto() { return codigoProducto; }
    public void setCodigoProducto(Long codigoProducto) { this.codigoProducto = codigoProducto; }
    public Integer getCantidadProducto() { return cantidadProducto; }
    public void setCantidadProducto(Integer cantidadProducto) { this.cantidadProducto = cantidadProducto; }
    public Double getValorVenta() { return valorVenta; }
    public void setValorVenta(Double valorVenta) { this.valorVenta = valorVenta; }
    public Double getValorTotal() { return valorTotal; }
    public void setValorTotal(Double valorTotal) { this.valorTotal = valorTotal; }
    public Double getValorIva() { return valorIva; }
    public void setValorIva(Double valorIva) { this.valorIva = valorIva; }
}