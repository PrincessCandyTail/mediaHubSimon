package ch.bbw.mediahub.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class LikeStatsDto {
    private Long mediaId;
    private Long likeCount;
    private List<String> likedByUsers;
}
