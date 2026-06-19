package ch.bbw.mediahub.security;

import ch.bbw.mediahub.entity.Group;
import ch.bbw.mediahub.entity.Media;
import ch.bbw.mediahub.repository.GroupRepository;
import ch.bbw.mediahub.repository.MediaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GroupSecurityService {

    private final GroupRepository groupRepository;
    private final MediaRepository mediaRepository;

    public boolean canViewMedia(Long mediaId, String username) {
        Media media = mediaRepository.findById(mediaId)
                .orElse(null);
        if (media == null)
            return false;
        Group group = media.getGroup();
        if (group == null)
            return false;
        return isMember(group.getId(), username);
    }

    public boolean isMember(Long groupId, String username) {

        Group group = groupRepository.findById(groupId)
                .orElse(null);

        if (group == null)
            return false;

        return group.getMembers().stream()
                .anyMatch(member ->
                        member.getUsername().equals(username));
    }


    public boolean isOwner(Long groupId, String username) {

        Group group = groupRepository.findById(groupId)
                .orElse(null);

        return group != null
                && group.getOwner().getUsername().equals(username);
    }
}
