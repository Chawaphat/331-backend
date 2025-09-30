package se331.lab.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "organizer")
public class Organizer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Exclude
    private Long id;        // PK auto-increment

    @Column(nullable = false)
    private String name;

    private String address;

    @ElementCollection
    List<String> images;

    @OneToMany (mappedBy = "organizer")
    @Builder.Default
    List<Event> ownEvents = new ArrayList<>();

}
