package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWorkItemsFeaturesTimeTrackingTimelog(
        @Nullable Long id,
        @Nullable Instant spentAt,
        @Nullable Integer timeSpent,
        @Nullable GitLabUserBasic user,
        @Nullable String summary) {}
