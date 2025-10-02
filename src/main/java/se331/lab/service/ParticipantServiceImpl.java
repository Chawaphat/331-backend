package se331.lab.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import se331.lab.entity.Participant;
import se331.lab.repository.ParticipantRepository;

import java.util.List;

@Service
@RequiredArgsConstructor

public class ParticipantServiceImpl implements ParticipantService {
    private final ParticipantRepository repo;

    @Override public List<Participant> getAll() { return repo.findAll(); }
    @Override public Participant getById(Long id) { return repo.findById(id).orElse(null); }
    @Override public Participant save(Participant p) { return repo.save(p); }
}
