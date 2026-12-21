package pt.ulisboa.tecnico.sbe.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import pt.ulisboa.tecnico.sbe.member.domain.Department;
import pt.ulisboa.tecnico.sbe.member.domain.Member;
import pt.ulisboa.tecnico.sbe.member.repository.MemberRepository;
import pt.ulisboa.tecnico.sbe.person.domain.Person;
import pt.ulisboa.tecnico.sbe.person.dto.PersonDto;
import pt.ulisboa.tecnico.sbe.person.repository.PersonRepository;

/**
 * Seeds demo data on startup, so the frontend has something to show.
 *
 * DEV CONVENIENCE ONLY
 */
@Component
public class DataInitializer implements CommandLineRunner {
    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);

    private final PersonRepository personRepository;
    private final MemberRepository memberRepository;

    public DataInitializer(PersonRepository personRepository, MemberRepository memberRepository) {
        this.personRepository = personRepository;
        this.memberRepository = memberRepository;
    }

    @Override
    public void run(String... args) {
        seed("André Sá", "andre.sa@tecnico.ulisboa.pt");
        seed("Luís Moleiro", "luis.moleiro@tecnico.ulisboa.pt");
        seedMembers();
    }

    private void seed(String name, String email) {
        if (personRepository.existsByEmail(email)) {
            return;
        }

        PersonDto personDto = new PersonDto();
        personDto.setName(name);
        personDto.setEmail(email);
        personRepository.save(new Person(personDto));
        logger.info("Seeded demo person: {}", email);
    }

    private void seedMembers() {
        if (memberRepository.count() > 0) {
            return;
        }

        memberRepository.save(new Member("Beatriz Albuquerque", Department.COORDENACAO_GERAL, false, "coo_beatrizalbuquerque.jpg"));
        memberRepository.save(new Member("André Sá", Department.INFORMATICA, true, "inf_andresa.jpg"));
        memberRepository.save(new Member("Maria Mourisca", Department.INFORMATICA, true, "inf_mariamourisca.jpg"));
        memberRepository.save(new Member("Sara Silva", Department.INFORMATICA, false, "inf_sarasilva.jpg"));
        logger.info("Seeded demo members");
    }
}