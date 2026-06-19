package ch.bbw.mediahub.controller;

import ch.bbw.mediahub.dto.LikeStatsDto;
import ch.bbw.mediahub.entity.Account;
import ch.bbw.mediahub.entity.Media;
import ch.bbw.mediahub.entity.MediaStatus;
import ch.bbw.mediahub.repository.AccountRepository;
import ch.bbw.mediahub.repository.MediaRepository;
import ch.bbw.mediahub.service.LikeService;
import ch.bbw.mediahub.service.MediaAccessService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/media")
public class MediaController {

    private final LikeService likeService;
    private final AccountRepository accountRepository;
    private final MediaRepository mediaRepository;
    private final MediaAccessService mediaAccessService;

    public MediaController(LikeService likeService, AccountRepository accountRepository,
                           MediaRepository mediaRepository, MediaAccessService mediaAccessService) {
        this.likeService = likeService;
        this.accountRepository = accountRepository;
        this.mediaRepository = mediaRepository;
        this.mediaAccessService = mediaAccessService;
    }

    @PostMapping("/{mediaId}/like")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> toggleLike(@PathVariable Long mediaId, Authentication auth) {
        likeService.toggleLike(mediaId, getCurrentUser(auth));
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{mediaId}/likes/stats")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<LikeStatsDto> getLikeStats(@PathVariable Long mediaId, Authentication auth) {
        return ResponseEntity.ok(likeService.getLikeStats(mediaId, getCurrentUser(auth)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> getMedia(@PathVariable Long id, Authentication auth) {
        Media media = mediaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medium nicht gefunden"));

        Account currentUser = getCurrentUser(auth);
        mediaAccessService.checkAccess(currentUser, media);

        return ResponseEntity.ok(media);
    }

    @PutMapping("/{id}/publish")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> publishMedia(@PathVariable Long id, Authentication auth) {
        Media media = mediaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medium nicht gefunden"));

        Account currentUser = getCurrentUser(auth);

        if (!media.getGroup().getOwner().equals(currentUser)) {
            throw new AccessDeniedException("Nur Owner kann das Medium veröffentlichen");
        }

        if (media.getStatus() == MediaStatus.PUBLIZIERT) {
            return ResponseEntity.badRequest().body("Medium bereits veröffentlicht");
        }

        media.setStatus(MediaStatus.PUBLIZIERT);
        mediaRepository.save(media);

        return ResponseEntity.ok().build();

    }

    private Account getCurrentUser(Authentication auth) {
        return accountRepository.findAccountByUsername(auth.getName()).orElseThrow();
    }
}
