package io.github.piotr_janczukowicz.gitlab.api.projectrelationsexport;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRelationsExportCreatePayload(
        @Nullable Boolean batched) {}
