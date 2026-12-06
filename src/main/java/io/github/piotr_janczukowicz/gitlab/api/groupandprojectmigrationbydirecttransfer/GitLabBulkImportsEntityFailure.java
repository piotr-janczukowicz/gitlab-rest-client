package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabBulkImportsEntityFailure(
        @Nullable String relation,
        @Nullable String exceptionMessage,
        @Nullable String exceptionClass,
        @Nullable String correlationIdValue,
        @Nullable String sourceUrl,
        @Nullable String sourceTitle) {}
