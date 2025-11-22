package med.voll.api.controller;

import jakarta.validation.Valid;
import med.voll.api.paciente.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("paciente")
public class PacienteController {

	private PacienteRepository pacienteRepository;
	
	public void cadastro(@RequestBody DadosCadastroPaciente dados) {
		pacienteRepository.save(new Paciente(dados));
	}

	@GetMapping
	public Page<DadosListagemPaciente> listar(@PageableDefault(page = 0, size = 10, sort = {"nome"})Pageable paginacao){
		return pacienteRepository.findAll(paginacao).map(DadosListagemPaciente :: new);
	}

	@Transactional
	@PutMapping
	public void atualizar(@RequestBody @Valid DadosAtualizacaoPaciente dados){
		Paciente paciente = pacienteRepository.getReferenceById(dados.id());
		paciente.atualizarInformacoes(dados);
	}

	@Transactional
	@DeleteMapping("/{id}")
	public void excluir(@PathVariable Long id){
		var paciente = pacienteRepository.getReferenceById(id);
		paciente.excluir();
	}
}
