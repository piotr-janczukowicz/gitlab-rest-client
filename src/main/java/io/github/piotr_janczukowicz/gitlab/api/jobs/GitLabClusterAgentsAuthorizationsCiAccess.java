package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectIdentity;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabClusterAgentsAuthorizationsCiAccess(
        @Nullable Long id,
        @Nullable GitLabProjectIdentity configProject,

        @Nullable Map<String, Object> configuration) {}
