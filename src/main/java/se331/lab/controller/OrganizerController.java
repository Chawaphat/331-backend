package se331.lab.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import se331.lab.entity.Event;
import se331.lab.entity.Organizer;
import se331.lab.service.EventService;
import se331.lab.service.OrganizerService;

import java.util.List;
import java.util.ArrayList;
@Controller
@RequiredArgsConstructor
public class OrganizerController {
    final OrganizerService orgService;
    @GetMapping("organizer")
    public ResponseEntity<?> getOrgLists(@RequestParam(value = "_limit",required = false)Integer perPage,
                                           @RequestParam(value = "_page",required = false)Integer page){
        List<Organizer> output = null;
        Integer orgSize = orgService.getOrgSize();
        HttpHeaders responseHeader = new HttpHeaders();
        responseHeader.set("x-total-count",String.valueOf(orgSize));
        try{
            output = orgService.getOrgs(perPage,page);
            return new ResponseEntity<>(output,responseHeader, HttpStatus.OK);
        }catch (IndexOutOfBoundsException ex){
            return new ResponseEntity<>(output,responseHeader,HttpStatus.OK);
        }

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
}
