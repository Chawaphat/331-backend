//package se331.lab.dao;
//
//import jakarta.annotation.PostConstruct;
//import org.springframework.context.annotation.Profile;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageImpl;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.stereotype.Repository;
//import se331.lab.entity.Organizer;
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Repository
//@Profile("manual")
//public class OrganizerDaoImpl implements OrganizerDao {
//    List<Organizer> orgList;
//
//    @PostConstruct
//    public void init() {
//        orgList = new ArrayList<>();
//        orgList.add(Organizer.builder()
//                .id(123L)
//                .name("animal welfare")
//                .address("NewYork")
//                .build());
//
//        orgList.add(Organizer.builder()
//                .id(456L)
//                .name("food welfare")
//                .address("USA")
//                .build());
//
//        orgList.add(Organizer.builder()
//                .id(789L)
//                .name("environment welfare")
//                .address("Cicago")
//                .build());
//
//        orgList.add(Organizer.builder()
//                .id(112L)
//                .name("shopping welfare")
//                .address("Xavier")
//                .build());
//
//        orgList.add(Organizer.builder()
//                .id(211L)
//                .name("Game welfare")
//                .address("WHYME")
//                .build());
//    }
//
//    @Override
//    public Integer getOrgSize(){
//        return orgList.size();
//    }
//
//    @Override
//    public Page<Organizer> getOrgs(Integer pageSize, Integer page){
//        int firstIndex = (page-1)* pageSize;
//        return new PageImpl<Organizer>(orgList.subList(firstIndex,firstIndex+pageSize), PageRequest.of(page,pageSize),orgList.size());
//    }
//
//    @Override
//    public Organizer getOrg(Long id){
//
//        return orgList.stream().filter(event -> event.getId().equals(id)).findFirst().orElse(null);
//    }
//
//    @Override
//    public Organizer save(Organizer organizer){
//        organizer.setId(orgList.get((int) (orgList.size()-1.)).getId()+1);
//        orgList.add(organizer);
//        return organizer;
//
//    }
//}
