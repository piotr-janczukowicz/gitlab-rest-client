package io.github.piotr_janczukowicz.gitlab.api.importrepositoryfromgithub;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabImportRepositoryFromGitHubCancelPayload(long projectId) {}
