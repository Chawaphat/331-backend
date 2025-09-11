package se331.lab.dao;

import se331.lab.entity.Organizer;

import java.util.List;

public interface OrganizerDao {
    Integer getOrgSize();
    List<Organizer> getOrgs(Integer pageSize, Integer page);
    Organizer getOrg(Long id);
}

