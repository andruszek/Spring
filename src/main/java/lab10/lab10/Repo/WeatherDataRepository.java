package lab10.lab10.Repo;

import lab10.lab10.ClassesDB.Location;
import lab10.lab10.ClassesDB.WeatherData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.Date;

@RepositoryRestResource(path = "weather")
public interface WeatherDataRepository extends CrudRepository<WeatherData, Integer> {
    Page<WeatherData> findByDateOrLocation(@DateTimeFormat(pattern = "yyyy-MM-dd") Date date, Location location, Pageable pageable);}
