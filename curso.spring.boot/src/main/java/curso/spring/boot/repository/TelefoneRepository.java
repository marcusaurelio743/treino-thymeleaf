package curso.spring.boot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import curso.spring.boot.model.Telefone;

@Transactional
public interface TelefoneRepository extends JpaRepository<Telefone, Long> {

}
