package med.voll.api.controller;

import jakarta.validation.Valid;
import med.voll.api.medico.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicos")
public class MedicoController {
	
	@Autowired
	private MedicoRepository medicoRepository;


	@PostMapping
	public void cadastrar(@Valid @RequestBody DadosCadastroMedico dados) {
		medicoRepository.save(new Medico(dados));
		
	}

	@GetMapping
	public Page<DadosListagemMedico> listar(@PageableDefault(page = 0, size = 10, sort = {"nome"})Pageable paginacao){
		return medicoRepository.findAllByAtivoTrue(paginacao).map(DadosListagemMedico::new);
	}

	@PutMapping
	@Transactional
	public void atualizar(@RequestBody @Valid DadosAtualizacaomedico dados){
		Medico medico = medicoRepository.getReferenceById(dados.id());
		medico.atualizarInformacoes(dados);
	}

	@DeleteMapping("/{id}")
	@Transactional
	public void excluir(@PathVariable Long id){
		var medico = medicoRepository.getReferenceById(id);
		medico.excluir();
	}

}
