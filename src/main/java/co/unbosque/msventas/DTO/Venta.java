package co.unbosque.msventas.DTO;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "ventas")
public class Venta {

    @Id
    private String id;
    
    private Long codigoVenta;
    private Long cedulaCliente;
    private Long cedulaUsuario;
    private Double totalVenta;
    private Double ivaVenta;
    private Double valorVenta;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Long getCodigoVenta() { return codigoVenta; }
    public void setCodigoVenta(Long codigoVenta) { this.codigoVenta = codigoVenta; }
    public Long getCedulaCliente() { return cedulaCliente; }
    public void setCedulaCliente(Long cedulaCliente) { this.cedulaCliente = cedulaCliente; }
    public Long getCedulaUsuario() { return cedulaUsuario; }
    public void setCedulaUsuario(Long cedulaUsuario) { this.cedulaUsuario = cedulaUsuario; }
    public Double getTotalVenta() { return totalVenta; }
    public void setTotalVenta(Double totalVenta) { this.totalVenta = totalVenta; }
    public Double getIvaVenta() { return ivaVenta; }
    public void setIvaVenta(Double ivaVenta) { this.ivaVenta = ivaVenta; }
    public Double getValorVenta() { return valorVenta; }
    public void setValorVenta(Double valorVenta) { this.valorVenta = valorVenta; }
}