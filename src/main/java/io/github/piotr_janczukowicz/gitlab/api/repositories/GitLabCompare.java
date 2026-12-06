package io.github.piotr_janczukowicz.gitlab.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommit;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDiff;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCompare(
        @Nullable GitLabCommit commit,
        @Nullable List<GitLabCommit> commits,
        @Nullable List<GitLabDiff> diffs,
        @Nullable Boolean compareTimeout,
        @Nullable Boolean compareSameRef,
        @Nullable String webUrl) {}
