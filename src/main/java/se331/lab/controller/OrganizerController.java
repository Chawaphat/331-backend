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

@Controller
@RequiredArgsConstructor
public class OrganizerController {
    final OrganizerService orgService;
    @GetMapping("organizer")
    public ResponseEntity<?> getOrgLists(@RequestParam(value = "_limit",required = false)Integer perPage,
                                           @RequestParam(value = "_page",required = false)Integer page){
        Page<Organizer> pageOutput = orgService.getOrgs(perPage, page);
        HttpHeaders responseHeader = new HttpHeaders();
        responseHeader.set("x-total-count",String.valueOf(pageOutput.getTotalElements()));
        return new ResponseEntity<>(pageOutput.getContent(),responseHeader,HttpStatus.OK);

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
