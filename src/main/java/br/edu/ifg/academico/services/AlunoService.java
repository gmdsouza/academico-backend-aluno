package br.edu.ifg.academico.services;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.ifg.academico.entities.Aluno;
import br.edu.ifg.academico.repositories.AlunoRepository;
import br.edu.ifg.academico.services.exceptions.ResourceNotFoundException;

@Service
public class AlunoService {

    private final AlunoRepository repository;

    public AlunoService(AlunoRepository repository) {
        this.repository = repository;
    }

    public List<Aluno> findAll() {
        return repository.findAll();
    }

    public Aluno findById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));
    }

    public Aluno insert(Aluno aluno) {
        return repository.save(aluno);
    }

    public Aluno update(Integer id, Aluno aluno) {
        Aluno entity = findById(id);
        updateData(entity, aluno);
        return repository.save(entity);
    }

    public void delete(Integer id) {
        findById(id);
        repository.deleteById(id);
    }

    private void updateData(Aluno entity, Aluno aluno) {
        entity.setNome(aluno.getNome());
        entity.setSexo(aluno.getSexo());
        entity.setDt_nasc(aluno.getDt_nasc());
    }
}