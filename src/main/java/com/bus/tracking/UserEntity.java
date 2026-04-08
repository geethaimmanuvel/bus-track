import jakarta.persistence.*;
@Entity
@Table(name = "users")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String password;
    private String biodata; // Stores "Name: John Doe | Age: 22..."

    // Add Getters and Setters here
}
