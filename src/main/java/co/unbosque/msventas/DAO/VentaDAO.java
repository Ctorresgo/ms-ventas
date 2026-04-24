package co.unbosque.msventas.DAO;

import org.springframework.data.mongodb.repository.MongoRepository;
import co.unbosque.msventas.DTO.Venta;

public interface VentaDAO extends MongoRepository<Venta, String> {

}