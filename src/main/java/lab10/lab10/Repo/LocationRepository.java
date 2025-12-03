package lab10.lab10.Repo;

import lab10.lab10.ClassesDB.Location;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.Optional;

@RepositoryRestResource(path = "location")
public interface LocationRepository extends CrudRepository<Location, Integer> {

    Page<Location> findByCountry(String country, Pageable pageable);
    Optional<Location> findByName(String name);
}
