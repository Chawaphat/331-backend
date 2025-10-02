package se331.lab.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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
    public List<Organizer> getAllOrgs() {
        return orgDao.getOrgs(Pageable.unpaged()).getContent();
    }
    @Override
    public Page<Organizer> getOrgs(Integer pageSize, Integer page) {
        int pageIndex = (page == null || page < 1) ? 0 : page - 1;
        int size = (pageSize == null || pageSize < 1) ? 3 : pageSize; // ตั้ง default
        return orgDao.getOrgs(PageRequest.of(pageIndex, size));
    }

    @Override
    public Organizer getOrg(Long id) {
        return orgDao.getOrg(id);
    }

    @Override
    public Organizer save(Organizer organizer){

        return orgDao.save(organizer);
    }
}
