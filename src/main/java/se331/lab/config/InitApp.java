package se331.lab.config;

import io.jsonwebtoken.security.Password;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import se331.lab.Application;
import se331.lab.entity.Event;
import se331.lab.entity.Organizer;
import se331.lab.entity.Participant;
import se331.lab.repository.EventRepository;
import se331.lab.repository.OrgRepository;
import se331.lab.repository.ParticipantRepository;
import se331.lab.rest.security.user.Role;
import se331.lab.rest.security.user.User;
import se331.lab.rest.security.user.UserRepository;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor

public class InitApp implements ApplicationListener<ApplicationReadyEvent> {
    final EventRepository eventRepository;
    final OrgRepository orgRepository;
    final ParticipantRepository participantRepository;
    final UserRepository userRepository;
    @Override
    @Transactional
    public void onApplicationEvent(ApplicationReadyEvent applicationReadyEvent) {

        Organizer org1,org2,org3;
        org1 = orgRepository.save(Organizer.builder()
                .name("CAMT")
                .address("THA")
                .build());
        org2 = orgRepository.save(Organizer.builder()
                .name("CMU")
                .address("THA")
                .build());
        org3 = orgRepository.save(Organizer.builder()
                .name("CHIANG MAI").address("THA")
                .build());

        Event tempEvent;
        tempEvent = eventRepository.save(Event.builder()
                .category("Academic")
                .title("Midterm Exam")
                .description("A time for taking the exam")
                .location("CAMT Building")
                .date("3rd Sept")
                .time("3.00–4.00 p.m.")
                .petAllowed(false)
                .organizer(org1)
                .build());
        org1.getOwnEvents().add(tempEvent);

        tempEvent = eventRepository.save(Event.builder()
                .category("Academic")
                .title("Commencement Day")
                .description("A time for celebration")
                .location("CMU Convention hall")
                .date("21th Jan")
                .time("8.00am–4.00 pm.")
                .petAllowed(false)
                .organizer(org1)
                .build());
        org1.getOwnEvents().add(tempEvent);

        tempEvent = eventRepository.save(Event.builder()
                .category("Cultural")
                .title("Loy Krathong")
                .description("A time for Krathong")
                .location("Ping River")
                .date("21th Nov")
                .time("8.00–10.00 pm.")
                .petAllowed(false)
                .organizer(org2)
                .build());
        org2.getOwnEvents().add(tempEvent);

        eventRepository.save(Event.builder()
                .category("Cultural")
                .title("Songkran")
                .description("Let's Play Water")
                .location("Chiang Mai Moat")
                .date("13th April")
                .time("10.00am – 6.00 pm.")
                .petAllowed(true)
                .organizer(org3)
                .build());
        org3.getOwnEvents().add(tempEvent);

        orgRepository.save(Organizer.builder()
                .name("animal welfare")
                .address("NewYork")
                .build());

        orgRepository.save(Organizer.builder()
                .name("food welfare")
                .address("USA")
                .build());

        orgRepository.save(Organizer.builder()
                .name("shopping welfare")
                .address("THA")
                .build());

        var events = eventRepository.findAll();
        if (events.size() < 3) return;
        Event ev1 = events.get(0);
        Event ev2 = events.get(1);
        Event ev3 = events.get(2);

        Participant a = participantRepository.save(Participant.builder().name("Alice").telNo("090-111-1111").build());
        Participant b = participantRepository.save(Participant.builder().name("Bob").telNo("090-222-2222").build());
        Participant c = participantRepository.save(Participant.builder().name("Cathy").telNo("090-333-3333").build());
        Participant d = participantRepository.save(Participant.builder().name("Dan").telNo("090-444-4444").build());
        Participant e5= participantRepository.save(Participant.builder().name("Eve").telNo("090-555-5555").build());

        attend(a, ev1, ev2, ev3);
        attend(b, ev1, ev2, ev3);
        attend(c, ev1, ev2, ev3);
        attend(d, ev1, ev2);
        attend(e5, ev2, ev3);

        participantRepository.saveAll(List.of(a, b, c, d, e5));
        eventRepository.saveAll(List.of(ev1, ev2, ev3));

        addUser();
        org1.setUser(user1);
        user1.setOrganizer(org1);
        org2.setUser(user2);
        user2.setOrganizer(org2);
        org3.setUser(user3);
        user3.setOrganizer(org3);
    }

    private static <T> List<T> safe(List<T> in) { return (in != null) ? in : new ArrayList<>(); }

    private void attend(Participant p, Event... events) {
        p.setEventHistory(safe(p.getEventHistory()));
        for (Event e : events) {
            e.setParticipants(safe(e.getParticipants()));
            if (!p.getEventHistory().contains(e)) p.getEventHistory().add(e);
            if (!e.getParticipants().contains(p)) e.getParticipants().add(p);
        }
    }

    User user1,user2,user3;
    private void addUser(){
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        user1 = User.builder()
                .username("admin")
                .password(encoder.encode("admin"))
                .firstname("admin")
                .lastname("admin")
                .email("admin@admin.com")
                .enabled(true).build();

        user2 = User.builder()
                .username("user")
                .password(encoder.encode("user"))
                .firstname("user")
                .lastname("user")
                .email("enable@user.com")
                .enabled(true).build();

        user3 = User.builder()
                .username("disableUser")
                .password(encoder.encode("disableUser"))
                .firstname("disableUser")
                .lastname("disableUser")
                .email("disableUser@user.com")
                .enabled(false).build();

        user1.getRoles().add(Role.ROLE_USER);
        user1.getRoles().add(Role.ROLE_ADMIN);

        user2.getRoles().add(Role.ROLE_USER);
        user3.getRoles().add(Role.ROLE_USER);
        userRepository.saveAll(List.of(user1, user2, user3));
    }


}
