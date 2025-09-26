package se331.lab.dao;

import org.springframework.data.domain.Page;
import se331.lab.entity.Organizer;

public interface OrganizerDao {
    Integer getOrgSize();
    Page<Organizer> getOrgs(Integer pageSize, Integer page);
    Organizer getOrg(Long id);
    Organizer save(Organizer organizer);
}

