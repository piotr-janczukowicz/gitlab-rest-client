package io.github.piotr_janczukowicz.gitlab.api.dependencylistexports;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDependencyListExportsCreatePayload(
        @Nullable Boolean sendEmail,
        @Nullable GitLabDependencyListExportsCreateExportType exportType,
        @Nullable Boolean separateComponentGroupAndName) {}
