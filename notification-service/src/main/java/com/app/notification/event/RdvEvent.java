package com.app.notification.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RdvEvent {
    private Integer id;
    private Integer patientId;
    private Integer medecinId;
    private LocalDateTime date;
}
