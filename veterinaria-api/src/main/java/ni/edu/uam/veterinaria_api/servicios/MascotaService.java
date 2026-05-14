package ni.edu.uam.veterinaria_api.servicios;

import ni.edu.uam.veterinaria_api.models.Dueno;
import ni.edu.uam.veterinaria_api.models.Mascota;
import ni.edu.uam.veterinaria_api.repository.DuenoRepo;
import ni.edu.uam.veterinaria_api.repository.MascotaRepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MascotaService {

    private final MascotaRepo mascotaRepo;
    private final DuenoRepo duenoRepo;

    public MascotaService(MascotaRepo mascotaRepo, DuenoRepo duenoRepo) {
        this.mascotaRepo = mascotaRepo;
        this.duenoRepo = duenoRepo;
    }

    public List<Mascota> getAll() { return mascotaRepo.findAll(); }
    public Mascota getById(Long id) { return mascotaRepo.findById(id).orElse(null); }
    public List<Mascota> getByDueno(Long duenoId) { return mascotaRepo.findByDuenoId(duenoId); }

    public Mascota save(Mascota mascota, Long duenoId) {
        Dueno dueno = duenoRepo.findById(duenoId).orElseThrow(
                () -> new RuntimeException("Dueño no encontrado con id: " + duenoId));
        mascota.setDueno(dueno);
        return mascotaRepo.save(mascota);
    }

    public List<Mascota> saveVarias(List<Mascota> mascotas, Long duenoId) {
        Dueno dueno = duenoRepo.findById(duenoId).orElseThrow(() -> new RuntimeException("Dueño no encontrado con id: " + duenoId));

        for (Mascota m : mascotas) {
            m.setDueno(dueno);
        }
        return mascotaRepo.saveAll(mascotas);
    }

    public void delete(Long id) { mascotaRepo.deleteById(id); }
}