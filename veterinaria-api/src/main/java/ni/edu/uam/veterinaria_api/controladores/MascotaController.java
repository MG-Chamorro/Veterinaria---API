package ni.edu.uam.veterinaria_api.controladores;

import ni.edu.uam.veterinaria_api.models.Mascota;
import ni.edu.uam.veterinaria_api.servicios.MascotaService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/mascotas")
public class MascotaController {

    private final MascotaService mascotaService;

    public MascotaController(MascotaService mascotaService) {
        this.mascotaService = mascotaService;
    }

    @GetMapping
    public List<Mascota> getAll() { return mascotaService.getAll(); }

    @GetMapping("/{id}")
    public Mascota getById(@PathVariable Long id) { return mascotaService.getById(id); }

    @GetMapping("/dueno/{duenoId}")
    public List<Mascota> getByDueno(@PathVariable Long duenoId) {
        return mascotaService.getByDueno(duenoId);
    }

    @PostMapping
    public Mascota save(@RequestBody Mascota mascota, @RequestParam Long duenoId) {
        return mascotaService.save(mascota, duenoId);
    }

    @PutMapping("/{id}")
    public Mascota update(@PathVariable Long id, @RequestBody Mascota mascota, @RequestParam Long duenoId) {
        mascota.setId(id);
        return mascotaService.save(mascota, duenoId);
    }

    @PostMapping("/varias")
    public List<Mascota> saveVarias(@RequestBody List<Mascota> mascotas, @RequestParam Long duenoId) {
        return mascotaService.saveVarias(mascotas, duenoId);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { mascotaService.delete(id); }
}