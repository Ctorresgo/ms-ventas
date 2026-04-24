package co.unbosque.msventas.DAO;

import org.springframework.data.mongodb.repository.MongoRepository;
import co.unbosque.msventas.DTO.DetalleVenta;

public interface DetalleVentaDAO extends MongoRepository<DetalleVenta, String> {

}