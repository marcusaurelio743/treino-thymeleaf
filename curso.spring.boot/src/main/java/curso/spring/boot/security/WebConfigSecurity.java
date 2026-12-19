package curso.spring.boot.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
public class WebConfigSecurity extends WebSecurityConfigurerAdapter {
	@Autowired
	private ImplementacaoUserService implementacaoUserService;
	
	
	@Override//configura a solicitação  de acesso http
	protected void configure(HttpSecurity http) throws Exception {
		http.csrf()
		.disable()//desabilitar algumas cnfigurações padroes de memoria
		.authorizeRequests()//permite restringir acesso
		.antMatchers(HttpMethod.GET,"/").permitAll()//qualquer usuario acessa o sistema
		.anyRequest().authenticated()
		.and().formLogin().permitAll()//permite qualquer usuario
		.and().logout()//mapeia url de logout e invalida usuario autenticado
		.logoutRequestMatcher(new AntPathRequestMatcher("/logout"));
	}
	
	@Override//cria autenticação em memoria do usuario
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {
		
		auth.userDetailsService(implementacaoUserService)
		
			.passwordEncoder(new BCryptPasswordEncoder());
			
			
			
		/*auth.inMemoryAuthentication().passwordEncoder(NoOpPasswordEncoder.getInstance())
		.withUser("Marcus")
		.password("admin")
		.roles("ADMIN");*/
	}
	
	@Override//ignora a url especifica
	public void configure(WebSecurity web) throws Exception {
		web.ignoring().antMatchers("/bootstrap-4.6.2-dist/**");
	}

}
