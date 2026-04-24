package co.unbosque.msventas.BO;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import co.unbosque.msventas.DAO.DetalleVentaDAO;
import co.unbosque.msventas.DTO.DetalleVenta;

@RestController
@CrossOrigin(origins = "*")
public class DetalleVentaBO {

    @Autowired
    DetalleVentaDAO detalleVentaDAO;

    @GetMapping("/detalleventas/listar")
    public List<DetalleVenta> listar() {
        return detalleVentaDAO.findAll();
    }

    @PostMapping("/detalleventas/guardar")
    public void guardar(@RequestBody DetalleVenta detalleVenta) {
        detalleVentaDAO.save(detalleVenta);
    }

    @PutMapping("/detalleventas/actualizar")
    public void actualizar(@RequestBody DetalleVenta detalleVenta) {
        detalleVentaDAO.save(detalleVenta);
    }

    @DeleteMapping("/detalleventas/eliminar/{id}")
    public void eliminar(@PathVariable String id) {
        detalleVentaDAO.deleteById(id);
    }
}