package se331.lab.dao;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;
import se331.lab.entity.Event;
import se331.lab.entity.Organizer;

import java.util.ArrayList;
import java.util.List;
@Repository
public class OrganizerDaoImpl implements OrganizerDao {
    List<Organizer> orgList;

    @PostConstruct
    public void init() {
        orgList = new ArrayList<>();
        orgList.add(Organizer.builder()
                .id(123L)
                .name("animal welfare")
                .address("NewYork")
                .build());

        orgList.add(Organizer.builder()
                .id(456L)
                .name("food welfare")
                .address("USA")
                .build());

        orgList.add(Organizer.builder()
                .id(789L)
                .name("environment welfare")
                .address("Cicago")
                .build());

        orgList.add(Organizer.builder()
                .id(112L)
                .name("shopping welfare")
                .address("Xavier")
                .build());

        orgList.add(Organizer.builder()
                .id(211L)
                .name("Game welfare")
                .address("WHYME")
                .build());
    }

    @Override
    public Integer getOrgSize(){
        return orgList.size();
    }

    @Override
    public List<Organizer> getOrgs(Integer pageSize,Integer page){
        int firstIndex = (page-1)* pageSize;
        return orgList.subList(firstIndex,firstIndex+pageSize);
    }

    @Override
    public Organizer getOrg(Long id){

        return orgList.stream().filter(event -> event.getId().equals(id)).findFirst().orElse(null);
    }
}
