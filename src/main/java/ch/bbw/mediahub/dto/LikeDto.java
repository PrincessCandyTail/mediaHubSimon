package ch.bbw.mediahub.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class LikeDto {
    private Long id;
    private Long mediaId;
    private String username;
}
