package org.example.DTOs;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class CustomerDTO {
    private String code;
    private String name;
    private String address;
    private String email;
    private String phoneNumber;
}
