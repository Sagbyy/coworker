package fr.esgi.coworkers.member.infrastructure.rest;

import fr.esgi.coworkers.member.application.model.CreateMemberRequest;
import fr.esgi.coworkers.member.application.model.UpdateMemberRequest;
import fr.esgi.coworkers.member.application.usecases.*;
import fr.esgi.coworkers.member.infrastructure.rest.dto.MemberDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {
    private final CreateMember createMember;
    private final GetMember getMember;
    private final GetAllMembers getAllMembers;
    private final UpdateMember updateMember;
    private final DeleteMember deleteMember;

    MemberController(
            CreateMember createMember,
            GetMember getMember,
            GetAllMembers getAllMembers,
            UpdateMember updateMember,
            DeleteMember deleteMember
    ) {
        this.createMember = createMember;
        this.getMember = getMember;
        this.getAllMembers = getAllMembers;
        this.updateMember = updateMember;
        this.deleteMember = deleteMember;
    }

    @PostMapping
    ResponseEntity<MemberDTO> createMember(@Valid @RequestBody CreateMemberRequest request) {
        var member = createMember.handle(request);
        var dto = MemberDTO.from(member);
        return ResponseEntity.created(URI.create("/api/members/" + dto.id())).body(dto);
    }

    @GetMapping
    ResponseEntity<List<MemberDTO>> getAllMembers() {
        var members = getAllMembers.handle().stream()
                .map(MemberDTO::from)
                .toList();
        return ResponseEntity.ok(members);
    }

    @GetMapping("/{memberId}")
    ResponseEntity<MemberDTO> getMember(@PathVariable Long memberId) {
        var member = getMember.handle(memberId);
        return ResponseEntity.ok(MemberDTO.from(member));
    }

    @PutMapping("/{memberId}")
    ResponseEntity<MemberDTO> updateMember(@PathVariable Long memberId,
                                           @Valid @RequestBody UpdateMemberRequest request) {
        var member = updateMember.handle(memberId, request);
        return ResponseEntity.ok(MemberDTO.from(member));
    }

    @DeleteMapping("/{memberId}")
    ResponseEntity<Void> deleteMember(@PathVariable Long memberId) {
        deleteMember.handle(memberId);
        return ResponseEntity.noContent().build();
    }
}
