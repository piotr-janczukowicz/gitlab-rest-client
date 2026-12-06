package io.github.piotr_janczukowicz.gitlab.api.resourcegroup;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectResourceGroupUpdatePayload(
        @Nullable GitLabProjectResourceGroupUpdateProcessMode processMode) {}
