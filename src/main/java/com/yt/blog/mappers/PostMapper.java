package com.yt.blog.mappers;

import com.yt.blog.domain.CreatePostRequest;
import com.yt.blog.domain.UpdatePostRequest;
import com.yt.blog.domain.dtos.CreatePostRequestDto;
import com.yt.blog.domain.dtos.PostDto;
import com.yt.blog.domain.dtos.UpdatePostRequestDto;
import com.yt.blog.domain.entities.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PostMapper {
    @Mapping(target = "author", source = "author")
    @Mapping(target = "category", source = "category")
    @Mapping(target ="tags", source = "tags")
    PostDto toDto(Post post);
    CreatePostRequest toCreatePostRequest(CreatePostRequestDto dto);
    UpdatePostRequest toUpdatePostRequest(UpdatePostRequestDto dto);
}
