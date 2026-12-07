package curso.spring.boot.controller;

import java.util.List;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import curso.spring.boot.model.Pessoa;
import curso.spring.boot.model.Telefone;
import curso.spring.boot.service.PessoaService;
import curso.spring.boot.service.TelefoneService;

@Controller
public class ControllerPessoa {
	
	// caminho padrão que a aplicação vai redirecionar para o cadastro de pessoa
	private static  final String PATH="cadastro/cadastropessoa";
	private static  final String PATH_TELEFONES="cadastro/telefones";
	
	@Autowired
	private PessoaService pessoaService;
	@Autowired
	private TelefoneService telefoneService;
	
	private Logger logger = Logger.getLogger(ControllerPessoa.class.getName());
	
	@RequestMapping(method = RequestMethod.GET,value = "/cadastropessoa")
	public ModelAndView inicio() {
		ModelAndView modelAndView = new ModelAndView(PATH);
		Pessoa pessoaobj = new Pessoa();
		modelAndView.addObject("pessoaobj", pessoaobj);
		modelAndView.addObject("pessoas", pessoaService.listarPessoas());
		return modelAndView;
	}
	
	@PostMapping(value = "/salvarpessoa")
	public ModelAndView salvar(Pessoa pessoa) {
		pessoaService.salvar(pessoa);
		
		ModelAndView modelAndView = new ModelAndView(PATH);
		Pessoa pessoaobj = new Pessoa();
		modelAndView.addObject("pessoaobj", pessoaobj);
		modelAndView.addObject("pessoas", pessoaService.listarPessoas());
		return modelAndView;
	}
	
	@GetMapping(value = "/listarpessoas")
	public ModelAndView listarPessoas() {
		ModelAndView modelAndView = new ModelAndView(PATH);
		Pessoa pessoaobj = new Pessoa();
		modelAndView.addObject("pessoaobj", pessoaobj);
		modelAndView.addObject("pessoas", pessoaService.listarPessoas());
		return modelAndView;
		
	}
	@GetMapping(value = "/editarPessoa/{idPessoa}")
	public ModelAndView editar(@PathVariable ("idPessoa") Long idPessoa) {
		ModelAndView modelAndView = new ModelAndView(PATH);
		Pessoa pessoaobj = pessoaService.buscaPorId(idPessoa);
		modelAndView.addObject("pessoaobj", pessoaobj);
		modelAndView.addObject("pessoas", pessoaService.listarPessoas());
		return modelAndView;
		
	}
	@GetMapping(value = "/deletarPessoa/{idPessoa}")
	public ModelAndView deletar(@PathVariable("idPessoa") Long idPessoa) {
		ModelAndView modelAndView = new ModelAndView(PATH);
		pessoaService.deletar(idPessoa);
		modelAndView.addObject("pessoaobj", new Pessoa());
		modelAndView.addObject("pessoas", pessoaService.listarPessoas());
		return modelAndView;
	}
	
	@PostMapping(value = "/buscarPorNome")
	public ModelAndView buscaPorNome(@RequestParam("pesquisarNome") String pesquisarNome) {
		ModelAndView modelAndView = new ModelAndView(PATH);
		logger.info("resgatando o nome informado: "+pesquisarNome);
		
		modelAndView.addObject("pessoaobj", new Pessoa());
		modelAndView.addObject("pessoas", pessoaService.listarPessoaPorNome(pesquisarNome));
		return modelAndView;
	}
	@PostMapping(value = "**/telefones/{idPessoa}")
	public ModelAndView salvarTelefones(
			@PathVariable("idPessoa") Long idPessoa,
			@RequestParam("telefone") String telefone,
			@RequestParam("tipo") String tipo,
			@RequestParam(value = "id", required = false) Long id) {
		
		ModelAndView modelAndView = new ModelAndView(PATH_TELEFONES);
		
		//montar o objeto para salvar
		Pessoa pessoaobj = pessoaService.buscaPorId(idPessoa);
		Telefone telefoneUser = new Telefone();
		telefoneUser.setPessoa(pessoaobj);
		telefoneUser.setId(id);
		telefoneUser.setTelefone(telefone);
		telefoneUser.setTipo(tipo);
		
		telefoneService.salvar(telefoneUser);
		Telefone telefoneuser = new Telefone();
		logger.info("telefone: "+telefoneUser);
		List<Telefone> telefones = telefoneService.getTelefones(idPessoa);
		modelAndView.addObject("pessoaobj", pessoaobj);
		modelAndView.addObject("telefones", telefones);
		modelAndView.addObject("telefone",telefoneuser );
		
		return modelAndView;
		
	}
	
	@GetMapping(value = "/telefones/{idPessoa}")
	public ModelAndView carregarTelaTelefones(@PathVariable("idPessoa") Long idPessoa) {
		logger.info("carregando dados da pessoa para tela telefones:"+idPessoa);
		Pessoa pessoaobj = pessoaService.buscaPorId(idPessoa);
		List<Telefone> telefones = telefoneService.getTelefones(idPessoa);
		ModelAndView modelAndView = new ModelAndView(PATH_TELEFONES);
		Telefone telefone = new Telefone();
		modelAndView.addObject("pessoaobj", pessoaobj);
		modelAndView.addObject("telefones", telefones);
		modelAndView.addObject("telefone",telefone);
		
		return modelAndView;
		
	}
	@GetMapping(value="/deletarTelefone/{idPessoa}/{id}")
	public ModelAndView deletarTelefones(@PathVariable("idPessoa") Long idPessoa,
			@PathVariable("id") Long id) {
		
		ModelAndView modelAndView = new ModelAndView(PATH_TELEFONES);	
		telefoneService.deletar(id);
		List<Telefone> telefones = telefoneService.getTelefones(idPessoa);
		Pessoa pessoaobj = pessoaService.buscaPorId(idPessoa);
		logger.info("pessoaId: "+idPessoa);
		logger.info("IdFone: "+id);
		Telefone telefone = new Telefone();
		modelAndView.addObject("telefones", telefones);
		modelAndView.addObject("pessoaobj", pessoaobj);
		modelAndView.addObject("telefone",telefone );
		return modelAndView;
	}
	@GetMapping(value="/editarTelefone/{idPessoa}/{id}")
	public ModelAndView editarTelefone(@PathVariable("idPessoa") Long idPessoa,
			@PathVariable("id") Long id) {
		
		ModelAndView modelAndView = new ModelAndView(PATH_TELEFONES);	
		
		List<Telefone> telefones = telefoneService.getTelefones(idPessoa);
		Pessoa pessoaobj = pessoaService.buscaPorId(idPessoa);
		Telefone telefone = telefoneService.buscaPorId(id);
		logger.info("pessoaId: "+idPessoa);
		logger.info("IdFone: "+id);
		modelAndView.addObject("telefones", telefones);
		modelAndView.addObject("pessoaobj", pessoaobj);
		modelAndView.addObject("telefone", telefone);
		return modelAndView;
	}
}
