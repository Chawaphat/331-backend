package se331.lab.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import se331.lab.entity.ParticipantDTO;
import se331.lab.service.ParticipantService;
import se331.lab.util.LabMapper;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ParticipantController {

    private final ParticipantService participantService;

    @GetMapping("/participants")
    public List<ParticipantDTO> list() {
        return LabMapper.INSTANCE.getParticipantDto(participantService.getAll());
    }

    @GetMapping("/participants/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        var p = participantService.getById(id);
        if (p == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not found");
        return ResponseEntity.ok(LabMapper.INSTANCE.getParticipantDto(p));
    }
}
