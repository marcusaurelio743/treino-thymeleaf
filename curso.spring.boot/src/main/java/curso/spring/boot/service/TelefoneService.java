package curso.spring.boot.service;

import java.util.List;
import java.util.logging.Logger;

import javax.management.RuntimeErrorException;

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
		
		Telefone obj;
		
		if(telefone.getId() !=null) {
			obj = buscaPorId(telefone.getId());
			if(obj == null) {
				throw new RuntimeErrorException(null, "Telefone não encontrado!!");
			}
		}else {
			obj = new Telefone();
		}
		
		obj.setPessoa(telefone.getPessoa());
		obj.setTelefone(telefone.getTelefone());
		obj.setTipo(telefone.getTipo());
		return telefoneRepository.save(obj);
	}
	
	public List<Telefone> getTelefones(Long idUser){
		logger.info("buscando Telefones do usuario: "+idUser);
		
		return telefoneRepository.buscaTelefonesUser(idUser);
	}

	public void deletar(Long id) {
		logger.info("Deletando Telefone pelo id: "+id);
		telefoneRepository.deleteById(id);
	}

	public Telefone buscaPorId(Long id) {
		logger.info("buscando Telefone pelo id: "+id);
		return telefoneRepository.findById(id).orElse(null);
	}
}
