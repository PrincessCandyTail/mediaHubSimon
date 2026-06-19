package ch.bbw.mediahub.controller;

import ch.bbw.mediahub.dto.LikeStatsDto;
import ch.bbw.mediahub.entity.Account;
import ch.bbw.mediahub.repository.AccountRepository;
import ch.bbw.mediahub.service.LikeService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/media")

public class MediaController {

    private final LikeService likeService;
    private final AccountRepository accountRepository;

    public MediaController(LikeService likeService, AccountRepository accountRepository) {
        this.likeService = likeService;
        this.accountRepository = accountRepository;
    }

    @PostMapping("/{mediaId}/like")
    public ResponseEntity<?> toggleLike(@PathVariable Long mediaId, Authentication auth) {
        likeService.toggleLike(mediaId, getCurrentUser(auth));
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{mediaId}/likes/stats")
    public ResponseEntity<LikeStatsDto> getLikeStats(@PathVariable Long mediaId, Authentication auth) {
        return ResponseEntity.ok(likeService.getLikeStats(mediaId, getCurrentUser(auth)));
    }

    private Account getCurrentUser(Authentication auth) {
        return accountRepository.findAccountByUsername(auth.getName()).orElseThrow();
    }

}
