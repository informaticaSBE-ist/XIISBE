package pt.ulisboa.tecnico.sbe.member.dto;

import pt.ulisboa.tecnico.sbe.member.domain.Department;
import pt.ulisboa.tecnico.sbe.member.domain.Member;

public record MemberDto(Long id, String name, Department department,
                        boolean coordinator, String photo) {
    public MemberDto(Member m) {
        this(m.getId(), m.getName(), m.getDepartment(), m.isCoordinator(), m.getPhoto());
    }
}