package my.fpt.springboot3x.dto.request;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDto {
    private String id;
    private String username;
    @Size(min = 3, max = 50, message = "Password must be 3 char")
    private String password;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
}
