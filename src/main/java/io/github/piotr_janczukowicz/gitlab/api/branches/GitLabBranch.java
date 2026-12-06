package io.github.piotr_janczukowicz.gitlab.api.branches;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommit;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabBranch(
        @Nullable String name,
        @Nullable GitLabCommit commit,
        @Nullable Boolean merged,
        @JsonProperty("protected") @Nullable Boolean isProtected,
        @Nullable Boolean developersCanPush,
        @Nullable Boolean developersCanMerge,
        @Nullable Boolean canPush,
        @JsonProperty("default") @Nullable Boolean isDefault,
        @Nullable String webUrl) {}
