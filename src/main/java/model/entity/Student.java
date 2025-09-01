package model.entity;

import lombok.*;

@ToString
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    private String fullName;
    private String email;
    private String gender;
    private String course;

}
