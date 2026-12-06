package io.github.piotr_janczukowicz.gitlab.api.groupimportandexport;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupImportAndExportCreateExportRelationPayload(
        @Nullable Boolean batched) {}
