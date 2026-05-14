package ni.edu.uam.veterinaria_api.servicios;

import ni.edu.uam.veterinaria_api.models.Dueno;
import ni.edu.uam.veterinaria_api.repository.DuenoRepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DuenoService {

    private final DuenoRepo duenoRepo;

    public DuenoService(DuenoRepo duenoRepo) {
        this.duenoRepo = duenoRepo;
    }

    public List<Dueno> getAll() { return duenoRepo.findAll(); }
    public Dueno getById(Long id) { return duenoRepo.findById(id).orElse(null); }
    public Dueno save(Dueno d) { return duenoRepo.save(d); }
    public void delete(Long id) { duenoRepo.deleteById(id); }
}