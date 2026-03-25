package Einheit2.lecturer;

import lombok.Builder;
import lombok.Data;

@Data
@Builder

public class Lecturer {

    private int id;
    private String name;
    private String email;
}
