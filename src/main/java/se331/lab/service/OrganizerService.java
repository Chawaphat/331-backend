package se331.lab.service;
import org.springframework.data.domain.Page;
import se331.lab.entity.Organizer;

import java.util.List;

public interface OrganizerService {
    Integer getOrgSize();
    List<Organizer> getAllOrgs();
    Page<Organizer> getOrgs(Integer pageSize, Integer page);
    Organizer getOrg(Long id);
    Organizer save(Organizer organizer);
}

