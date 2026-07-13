package org.zerock.baknupage.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class photo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String imagepath;

    @Column(nullable = false)
    private LocalDateTime updatedate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member")
    private member member;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Phototype type;
}