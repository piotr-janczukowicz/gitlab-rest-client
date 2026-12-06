package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAiSuggestedReviewer(
        @Nullable GitLabUserBasic user,
        @Nullable String reason,

        @Nullable Map<String, Object> approvalRule,
        @Nullable Instant createdAt) {}
