package io.github.piotr_janczukowicz.gitlab.api.codesuggestions;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCodeSuggestionsDirectAccessPayload(
        @Nullable String projectPath) {}
