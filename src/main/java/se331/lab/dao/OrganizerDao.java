package se331.lab.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import se331.lab.entity.Organizer;

import java.util.Optional;

public interface OrganizerDao {
    Integer getOrgSize();
    Page<Organizer> getOrgs(Pageable pageRequest);
    Optional<Organizer> findById(Long id);
    Organizer getOrg(Long id);
    Organizer save(Organizer organizer);
}

