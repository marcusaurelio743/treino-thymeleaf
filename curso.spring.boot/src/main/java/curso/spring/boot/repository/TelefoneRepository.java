package curso.spring.boot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import curso.spring.boot.model.Telefone;

@Transactional
@Repository
public interface TelefoneRepository extends JpaRepository<Telefone, Long> {
	@Query("select t from Telefone t where t.pessoa.id = ?1")
	public List<Telefone> buscaTelefonesUser(Long id);

}
