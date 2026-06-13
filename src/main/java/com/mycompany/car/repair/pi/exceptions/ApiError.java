package com.mycompany.car.repair.pi.exceptions;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ApiError {
    private int status;
    private String mensagem;
    private String path;
    private LocalDateTime timestamp;
}
