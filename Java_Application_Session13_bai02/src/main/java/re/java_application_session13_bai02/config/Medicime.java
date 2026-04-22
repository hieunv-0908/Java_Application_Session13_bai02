package re.java_application_session13_bai02.config;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "medicime")
public class Medicime {
    @Id
    private long id;
    private String name;
    private double price;
    private String description;
}
