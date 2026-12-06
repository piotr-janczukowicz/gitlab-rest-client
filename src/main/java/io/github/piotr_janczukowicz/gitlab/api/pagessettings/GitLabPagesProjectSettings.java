package io.github.piotr_janczukowicz.gitlab.api.pagessettings;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPagesProjectSettings(
        @Nullable String url,
        @Nullable List<GitLabPagesDeployments> deployments,
        @Nullable Boolean isUniqueDomainEnabled,
        @Nullable Boolean forceHttps,
        @Nullable String pagesPrimaryDomain) {}
