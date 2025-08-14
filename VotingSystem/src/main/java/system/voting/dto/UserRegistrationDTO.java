package system.voting.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRegistrationDTO {
    private String fullName;
    private LocalDate dateofbirt;
    private String gender;
    private String username;
    private String passwordp;
    private String emailId;
    private int roleId;
}
