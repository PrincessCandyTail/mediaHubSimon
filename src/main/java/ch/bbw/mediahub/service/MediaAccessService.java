package ch.bbw.mediahub.service;

import ch.bbw.mediahub.entity.Account;
import ch.bbw.mediahub.entity.Media;
import ch.bbw.mediahub.entity.MediaStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

@Service
public class MediaAccessService {

    public boolean darfSehen(Account user, Media media) {
        if (media.getStatus() == MediaStatus.PUBLIZIERT) {
            return true;
        }

        return media.getGroup().getOwner().equals(user) ||
                user.getRole().equals("ROLE_COACH");
    }

    public void checkAccess(Account user, Media media) {
        if (!darfSehen(user, media)) {
            throw new AccessDeniedException("Access Denied");
        }
    }
}