package ch.bbw.mediahub.service;

import ch.bbw.mediahub.dto.LikeStatsDto;
import ch.bbw.mediahub.entity.Account;
import ch.bbw.mediahub.entity.Like;
import ch.bbw.mediahub.entity.Media;
import ch.bbw.mediahub.repository.AccountRepository;
import ch.bbw.mediahub.repository.LikeRepository;
import ch.bbw.mediahub.repository.MediaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LikeService {
    private final LikeRepository likeRepository;
    private final MediaRepository mediaRepository;


    public LikeService(LikeRepository likeRepository, MediaRepository mediaRepository,
                       AccountRepository accountRepository) {
        this.likeRepository = likeRepository;
        this.mediaRepository = mediaRepository;
    }

    public void toggleLike(Long mediaId, Account currentUser) {
        Media media = mediaRepository.findById(mediaId)
                .orElseThrow(() -> new RuntimeException("Medium nicht gefunden"));

        if (likeRepository.existsByMediaAndAccount(media, currentUser)) {
            likeRepository.deleteByMediaAndAccount(media, currentUser);
        } else {
            Like like = new Like();
            like.setMedia(media);
            like.setAccount(currentUser);
            likeRepository.save(like);
        }
    }

    public LikeStatsDto getLikeStats(Long mediaId, Account currentUser) {
        Media media = mediaRepository.findById(mediaId)
                .orElseThrow(() -> new RuntimeException("Medium nicht gefunden"));

        List<Like> likes = likeRepository.findByMedia(media);
        long likeCount = likes.size();

        List<String> likedByUsers = null;
        if (media.getGroup().getOwner().getId().equals(currentUser.getId())) {
            likedByUsers = likes.stream()
                    .map(like -> like.getAccount().getUsername())
                    .collect(Collectors.toList());
        }

        return new LikeStatsDto(mediaId, likeCount, likedByUsers);
    }
}