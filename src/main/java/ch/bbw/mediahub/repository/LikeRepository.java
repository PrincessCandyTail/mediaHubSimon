package ch.bbw.mediahub.repository;

import ch.bbw.mediahub.entity.Account;
import ch.bbw.mediahub.entity.Like;
import ch.bbw.mediahub.entity.Media;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LikeRepository extends JpaRepository<Like, Long> {
    List<Like> findByMedia(Media media);
    boolean existsByMediaAndAccount(Media media, Account account);
    void deleteByMediaAndAccount(Media media, Account account);
}
