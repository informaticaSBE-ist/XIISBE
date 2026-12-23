package pt.ulisboa.tecnico.sbe.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import pt.ulisboa.tecnico.sbe.member.domain.Member;
import pt.ulisboa.tecnico.sbe.member.dto.MemberDto;
import pt.ulisboa.tecnico.sbe.member.repository.MemberRepository;

import java.util.Comparator;
import java.util.List;

@Service
public class MemberService {
    @Autowired
    private MemberRepository memberRepository;

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public List<MemberDto> getMembers() {
        return memberRepository.findAll().stream()
                .sorted(Comparator.comparing(Member::getId))
                .map(MemberDto::new)
                .toList();
    }
}