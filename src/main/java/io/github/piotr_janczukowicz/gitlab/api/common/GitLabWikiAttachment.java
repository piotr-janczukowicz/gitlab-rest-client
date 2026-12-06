package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWikiAttachment(
        @Nullable String fileName,
        @Nullable String filePath,
        @Nullable String branch,
        @Nullable GitLabWikiAttachmentLink link) {}
