package io.github.piotr_janczukowicz.gitlab.api.metadata;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMetadata(
        @Nullable String version,
        @Nullable String revision,
        @Nullable GitLabMetadataKas kas,
        @Nullable Boolean enterprise,
        @Nullable String plan) {}
