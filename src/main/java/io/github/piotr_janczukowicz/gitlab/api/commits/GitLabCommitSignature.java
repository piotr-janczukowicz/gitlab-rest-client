package io.github.piotr_janczukowicz.gitlab.api.commits;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCommitSignature(
        @Nullable String signatureType,

        @Nullable Map<String, Object> signature,
        @Nullable String commitSource) {}
