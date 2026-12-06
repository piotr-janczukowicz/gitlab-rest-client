package io.github.piotr_janczukowicz.gitlab.api.projectimportexport;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectImportExportCreateProjectUpload(
        @Nullable String url, @Nullable GitLabProjectImportExportCreateProjectUploadHttpMethod httpMethod) {}
