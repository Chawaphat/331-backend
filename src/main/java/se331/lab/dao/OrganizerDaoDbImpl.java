package se331.lab.dao;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import se331.lab.entity.Organizer;
import se331.lab.repository.OrgRepository;

import javax.swing.text.html.Option;
import java.util.Optional;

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
    public Page<Organizer> getOrgs(Pageable pageRequest) {
        return orgRepository.findAll(pageRequest);
    }

    @Override
    public Organizer getOrg(Long id) {
        return orgRepository.findById(id).orElse(null);
    }

    @Override
    public Optional<Organizer> findById(Long id) {
        return orgRepository.findById(id);
    }

    @Override
    public Organizer save(Organizer organizer) {
        return orgRepository.save(organizer);
    }
}
