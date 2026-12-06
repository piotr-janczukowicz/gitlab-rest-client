package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMergeRequestsStatusCheckResponseExternalStatusCheck(
        @Nullable Long id, @Nullable String name, @Nullable String externalUrl) {}
