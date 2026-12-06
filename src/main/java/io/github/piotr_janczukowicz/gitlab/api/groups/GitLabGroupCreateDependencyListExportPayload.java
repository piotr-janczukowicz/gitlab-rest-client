package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupCreateDependencyListExportPayload(
        @Nullable Boolean sendEmail, @Nullable GitLabGroupCreateDependencyListExportType exportType) {}
