package se331.lab.dao;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;
import se331.lab.entity.Organizer;
import se331.lab.repository.OrgRepository;

@Repository
@Profile("db")
@RequiredArgsConstructor
public class OrganizerDaoDbImpl implements OrganizerDao{
    final OrgRepository orgRepository;
    @Override
    public Integer getOrgSize() {
        return Math.toIntExact(orgRepository.count());
    }

    @Override
    public Page<Organizer> getOrgs(Integer pageSize, Integer page) {
        return orgRepository.findAll(PageRequest.of(page-1, pageSize));
    }

    @Override
    public Organizer getOrg(Long id) {
        return orgRepository.findById(id).orElse(null);
    }

    @Override
    public Organizer save(Organizer organizer) {
        return orgRepository.save(organizer);
    }
}
