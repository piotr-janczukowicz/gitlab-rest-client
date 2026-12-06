package io.github.piotr_janczukowicz.gitlab.api.branches;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectBranchesProtectPayload(
        @Nullable Boolean developersCanPush, @Nullable Boolean developersCanMerge) {}
