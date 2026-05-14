package ni.edu.uam.veterinaria_api.controladores;

import ni.edu.uam.veterinaria_api.models.Dueno;
import ni.edu.uam.veterinaria_api.servicios.DuenoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/duenos")
public class DuenoController {

    private final DuenoService duenoService;

    public DuenoController(DuenoService duenoService) {
        this.duenoService = duenoService;
    }

    @GetMapping
    public List<Dueno> getAll() { return duenoService.getAll(); }

    @GetMapping("/{id}")
    public Dueno getById(@PathVariable Long id) { return duenoService.getById(id); }

    @PostMapping
    public Dueno save(@RequestBody Dueno dueno) { return duenoService.save(dueno); }

    @PutMapping("/{id}")
    public Dueno update(@PathVariable Long id, @RequestBody Dueno dueno) {
        dueno.setId(id);
        return duenoService.save(dueno);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { duenoService.delete(id); }
}