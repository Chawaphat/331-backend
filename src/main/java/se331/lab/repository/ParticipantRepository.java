package se331.lab.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se331.lab.entity.Organizer;
import se331.lab.entity.Participant;
import se331.lab.entity.ParticipantItemDTO;

import java.util.List;

public interface ParticipantRepository extends JpaRepository<Participant,Long>{
    List<Participant> findAll();
}
