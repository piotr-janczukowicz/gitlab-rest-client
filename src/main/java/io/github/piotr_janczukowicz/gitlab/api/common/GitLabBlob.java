package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitLabBlob(
        @Nullable String basename,
        @Nullable String data,
        @Nullable String path,
        @Nullable String filename,
        @Nullable String id,
        @Nullable String ref,
        @Nullable Integer startline,
        @Nullable Long projectId,
        @Nullable Long groupId)
        implements GitLabProjectSearchListItem {}
