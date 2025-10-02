package se331.lab.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import se331.lab.entity.Event;
import se331.lab.entity.Organizer;
import se331.lab.service.EventService;
import se331.lab.service.OrganizerService;
import se331.lab.util.LabMapper;

@Controller
@RequiredArgsConstructor
public class OrganizerController {
    final OrganizerService orgService;
    private final OrganizerService organizerService;

    @GetMapping("/organizers")
    ResponseEntity<?>  getOrganizers()
    {
        return ResponseEntity.ok(LabMapper.INSTANCE.getOrganizerDto(organizerService.getAllOrgs()));
    }

    @GetMapping("/organizer")
    public ResponseEntity<?> getOrgLists(
            @RequestParam(value = "_limit", required = false) Integer perPage,
            @RequestParam(value = "_page", required = false) Integer page) {

        perPage = (perPage == null) ? 3 : perPage;
        page    = (page == null) ? 1 : page;

        var pageOutput = organizerService.getOrgs(perPage, page);

        var headers = new HttpHeaders();
        headers.set("x-total-count", String.valueOf(pageOutput.getTotalElements()));

        // ✅ แปลงเป็น DTO (จะไม่มี ownEvents โผล่)
        return new ResponseEntity<>(
                LabMapper.INSTANCE.getOrganizerDto(pageOutput.getContent()),
                headers,
                HttpStatus.OK
        );
    }

    @GetMapping("organizer/{id}")
    public ResponseEntity<?> getOrg(@PathVariable("id")Long id){
        Organizer output = orgService.getOrg(id);

        if (output != null) {
            return ResponseEntity.ok(output);
        }else{
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"The given id is not found");
        }
    }

    @PostMapping("/organizer")
    public ResponseEntity<?> addOrg(@RequestBody Organizer org){
        Organizer output = orgService.save(org);
        return ResponseEntity.ok(output);
    }
}
