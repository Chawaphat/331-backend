package se331.lab.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import se331.lab.dao.OrganizerDao;
import se331.lab.entity.Organizer;

import java.util.List;
@Service
@RequiredArgsConstructor
public class OrganizerServiceImpl implements OrganizerService {
    final OrganizerDao orgDao;

    @Override
    public Integer getOrgSize() {
        return orgDao.getOrgSize();
    }

    @Override
    public List<Organizer> getOrgs(Integer pageSize, Integer page) {
        return orgDao.getOrgs(pageSize, page);
    }

    @Override
    public Organizer getOrg(Long id) {
        return orgDao.getOrg(id);
    }
}
