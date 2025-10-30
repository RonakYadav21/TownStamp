
package com.townstamp.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "vibes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vibe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;
    
    @Column(name = "image_url")
    private String imageUrl; // ✅ store Cloudinary image URL
    // One vibe can have many venue types
    @OneToMany(mappedBy = "vibe", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<VenueType> venueTypes;
}
