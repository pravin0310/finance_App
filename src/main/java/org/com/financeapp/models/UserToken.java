package org.com.financeapp.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class UserToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String token;

    private String deviceId;     // UNIQUE device identifier
    private String deviceType;   // MOBILE, WEB, TABLET etc.
    private String ipAddress;
    private String userAgent;

    private boolean active = true;

    private LocalDateTime expiryDate;
    private LocalDateTime creationDate;

    @PrePersist
    public void prePersist() {
        creationDate = LocalDateTime.now();
        expiryDate = creationDate.plusHours(1);
    }

}
