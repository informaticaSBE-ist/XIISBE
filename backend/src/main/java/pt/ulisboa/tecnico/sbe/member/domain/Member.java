package pt.ulisboa.tecnico.sbe.member.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "members")
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private Department department;

    private boolean coordinator;

    private String photo; // nome do ficheiro, ex.: inf_sarasilva.jpg

    protected Member() {}

    public Member(String name, Department department, boolean coordinator, String photo) {
        this.name = name;
        this.department = department;
        this.coordinator = coordinator;
        this.photo = photo;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public Department getDepartment() { return department; }
    public boolean isCoordinator() { return coordinator; }
    public String getPhoto() { return photo; }
}