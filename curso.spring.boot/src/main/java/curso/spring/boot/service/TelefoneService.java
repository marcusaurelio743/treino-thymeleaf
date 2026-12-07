package curso.spring.boot.service;

import java.util.List;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import curso.spring.boot.model.Telefone;
import curso.spring.boot.repository.TelefoneRepository;

@Service
public class TelefoneService {
	
	@Autowired
	private TelefoneRepository telefoneRepository;
	
	private Logger logger = Logger.getLogger(TelefoneService.class.getName());
	
	public Telefone salvar(Telefone telefone) {
		logger.info("Salvando Telefone");
		return telefoneRepository.save(telefone);
	}
	
	public List<Telefone> getTelefones(Long idUser){
		logger.info("buscando Telefones do usuario: "+idUser);
		
		return telefoneRepository.buscaTelefonesUser(idUser);
	}

	public void deletar(Long id) {
		logger.info("Deletando Telefone pelo id: "+id);
		telefoneRepository.deleteById(id);
	}
}
