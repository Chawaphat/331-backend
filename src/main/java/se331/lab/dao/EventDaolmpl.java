package se331.lab.dao;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import se331.lab.entity.Event;

import java.util.ArrayList;
import java.util.List;

@Repository
@Profile("manual")
public class EventDaolmpl implements EventDao {
    List<Event> eventList;

    @PostConstruct
    public void init() {
        eventList = new ArrayList<>();
        eventList.add(Event.builder()
                .id(123L)
                .category("animal welfare")
                .title("Cat Adoption Day")
                .description("Find your new feline friend at this event.")
                .location("Meow Town")
                .date("January 28, 2022")
                .time("12:00")
                .petAllowed(true)
                .organizer("Kat Laydee")
                .build());

        eventList.add(Event.builder()
                .id(456L)
                .category("food")
                .title("Community Gardening")
                .description("Join us as we tend to the community edible plants.")
                .location("Flora City")
                .date("March 14, 2022")
                .time("10:00")
                .petAllowed(true)
                .organizer("Fern Pollin")
                .build());

        eventList.add(Event.builder()
                .id(789L)
                .category("environment")
                .title("Beach Cleanup")
                .description("Help us clean the beach and protect marine life.")
                .location("Sandy Shore")
                .date("April 2, 2022")
                .time("08:30")
                .petAllowed(false)
                .organizer("Green Wave")
                .build());

        eventList.add(Event.builder()
                .id(1011L)
                .category("tech")
                .title("Spring Boot Intro Talk")
                .description("Getting started with Spring Boot and REST APIs.")
                .location("CMU SE Building")
                .date("May 20, 2022")
                .time("13:00")
                .petAllowed(false)
                .organizer("SE331")
                .build());

        eventList.add(Event.builder()
                .id(1213L)
                .category("market")
                .title("Farmers' Market")
                .description("Fresh local produce and artisan goods.")
                .location("Old Town Square")
                .date("June 5, 2022")
                .time("09:00")
                .petAllowed(true)
                .organizer("Local Roots")
                .build());

        eventList.add(Event.builder()
                .id(1415L)
                .category("charity")
                .title("Run for Kids")
                .description("5K charity run to support children's education.")
                .location("City Park")
                .date("July 10, 2022")
                .time("06:30")
                .petAllowed(false)
                .organizer("Hope Foundation")
                .build());
    }

    @Override
    public Integer getEventSize(){
        return eventList.size();
    }

    @Override
    public List<Event> getEvents(Integer pageSize,Integer page){
        int firstIndex = (page-1)* pageSize;
        return eventList.subList(firstIndex,firstIndex+pageSize);
    }

    @Override
    public Event getEvent(Long id){

        return eventList.stream().filter(event -> event.getId().equals(id)).findFirst().orElse(null);
    }

}
