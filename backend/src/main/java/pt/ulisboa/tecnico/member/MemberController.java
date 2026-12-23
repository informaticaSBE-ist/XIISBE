package pt.ulisboa.tecnico.sbe.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pt.ulisboa.tecnico.sbe.member.dto.MemberDto;

import java.util.List;

@RestController
public class MemberController {
    @Autowired
    private MemberService memberService;

    @GetMapping("/members")
    public List<MemberDto> getMembers() {
        return memberService.getMembers();
    }
}