package ni.edu.uam.veterinaria_api.repository;

import ni.edu.uam.veterinaria_api.models.Dueno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DuenoRepo extends JpaRepository<Dueno, Long> {
}