package se331.lab.util;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import se331.lab.entity.*;
import se331.lab.rest.security.user.Role;
import se331.lab.rest.security.user.User;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Mapper
public interface LabMapper {
    LabMapper INSTANCE = Mappers.getMapper(LabMapper.class);
    EventDTO getEventDto(Event event) ;
    List<EventDTO> getEventDto(List<Event> events);

    OrganizerDTO getOrganizerDto(Organizer organizer);
    List<OrganizerDTO> getOrganizerDto(List<Organizer> organizers);

    ParticipantDTO getParticipantDto(Participant participant);
    List<ParticipantDTO> getParticipantDto(List<Participant> participants);

    EventItemDTO eventToItem(Event e);
    List<EventItemDTO> eventToItem(List<Event> e);

    @Mapping(target = "roles",source = "user.roles")
    OrganizerAUTHDTO getOrganizerAuthDto(Organizer organizer);



}
