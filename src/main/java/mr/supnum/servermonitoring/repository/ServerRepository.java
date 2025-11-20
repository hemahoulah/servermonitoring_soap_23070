package mr.supnum.servermonitoring.repository;

import mr.supnum.servermonitoring.model.Server;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServerRepository extends JpaRepository<Server, Long> {
}
