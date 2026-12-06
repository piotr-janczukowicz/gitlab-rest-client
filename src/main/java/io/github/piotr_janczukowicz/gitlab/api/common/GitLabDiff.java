package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDiff(
        @Nullable String diff,
        @Nullable Boolean collapsed,
        @Nullable Boolean tooLarge,
        @Nullable String newPath,
        @Nullable String oldPath,
        @Nullable String aMode,
        @Nullable String bMode,
        @Nullable Boolean newFile,
        @Nullable Boolean renamedFile,
        @Nullable Boolean deletedFile,
        @Nullable Boolean generatedFile) {}
