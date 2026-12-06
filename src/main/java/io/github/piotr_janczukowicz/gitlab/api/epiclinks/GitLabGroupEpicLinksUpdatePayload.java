package io.github.piotr_janczukowicz.gitlab.api.epiclinks;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupEpicLinksUpdatePayload(
        @Nullable Long moveBeforeId, @Nullable Long moveAfterId) {}
