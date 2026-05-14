package ni.edu.uam.veterinaria_api.repository;

import ni.edu.uam.veterinaria_api.models.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MascotaRepo extends JpaRepository<Mascota, Long> {
    List<Mascota> findByDuenoId(Long duenoId);
}