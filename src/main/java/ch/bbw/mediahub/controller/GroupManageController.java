package ch.bbw.mediahub.controller;

import ch.bbw.mediahub.entity.Account;
import ch.bbw.mediahub.entity.Group;
import ch.bbw.mediahub.repository.AccountRepository;
import ch.bbw.mediahub.repository.GroupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/groups")
@RequiredArgsConstructor
public class GroupManageController {

    private final GroupRepository groupRepository;
    private final AccountRepository accountRepository;


    @PostMapping("{groupId}/invite/users/{userId}")
    @PreAuthorize("@groupSecurityService.isOwner(#groupId, authentication.name)")
    public ResponseEntity<Void> inviteMember(
            @PathVariable Long groupId,
            @PathVariable Long userId) {

        Group group = groupRepository.findById(groupId)
                .orElseThrow();

        Account user = accountRepository.findById(userId)
                .orElseThrow();

        if (!group.getMembers().contains(user)) {
            group.getMembers().add(user);
            groupRepository.save(group);
        }

        return ResponseEntity.ok().build();
    }


    @DeleteMapping("{groupId}/remove/users/{userId}")
    @PreAuthorize("@groupSecurityService.isOwner(#groupId, authentication.name)")
    public ResponseEntity<Void> removeMember(
            @PathVariable Long groupId,
            @PathVariable Long userId) {

        Group group = groupRepository.findById(groupId)
                .orElseThrow();

        group.getMembers()
                .removeIf(member ->
                        member.getId().equals(userId));

        groupRepository.save(group);

        return ResponseEntity.ok().build();
    }
}
