package co.unbosque.msventas.BO;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import co.unbosque.msventas.DAO.VentaDAO;
import co.unbosque.msventas.DTO.Venta;

@RestController
@CrossOrigin(origins = "*")
public class VentaBO {

    @Autowired
    VentaDAO ventaDAO;

    @GetMapping("/ventas/listar")
    public List<Venta> listar() {
        return ventaDAO.findAll();
    }

    @PostMapping("/ventas/guardar")
    public void guardar(@RequestBody Venta venta) {
        ventaDAO.save(venta);
    }

    @PutMapping("/ventas/actualizar")
    public void actualizar(@RequestBody Venta venta) {
        ventaDAO.save(venta);
    }

    @DeleteMapping("/ventas/eliminar/{id}")
    public void eliminar(@PathVariable String id) {
        ventaDAO.deleteById(id);
    }
}