package pt.ulisboa.tecnico.sbe.member.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pt.ulisboa.tecnico.sbe.member.domain.Member;

public interface MemberRepository extends JpaRepository<Member, Long> {}