package curso.spring.boot.security;

import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import curso.spring.boot.model.Usuario;
import curso.spring.boot.repository.UsuarioRepository;


@Service
public class ImplementacaoUserService implements UserDetailsService {
	@Autowired
	private UsuarioRepository usuarioRepository;
	private Logger logger = Logger.getLogger(ImplementacaoUserService.class.getName());
	

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		//logger.info("senha admin "+ new  BCryptPasswordEncoder().encode("admin"));
		Usuario usuario = usuarioRepository.findByUserLogin(username);
		
		if(usuario == null) {
			new UsernameNotFoundException("Usuario não foi encontrado!!!");
		}
		return usuario;
	}

}
