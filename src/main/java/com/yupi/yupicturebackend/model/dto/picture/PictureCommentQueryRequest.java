package com.yupi.yupicturebackend.model.dto.picture;



import com.yupi.yupicturebackend.common.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class PictureCommentQueryRequest extends PageRequest {
    Long pictureId;
    Long targetId;
}
