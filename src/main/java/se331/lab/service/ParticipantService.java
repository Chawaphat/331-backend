package se331.lab.service;

import se331.lab.entity.Participant;

import java.util.List;

public interface ParticipantService {
    List<Participant> getAll();
    Participant getById(Long id);
    Participant save(Participant p);
}
