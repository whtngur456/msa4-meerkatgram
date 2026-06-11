package com.msa4meerkatgram.domain.post.requests;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Getter
@NoArgsConstructor
@ToString
public class PostCreateReq {
    private String content;
    private String image;
}
