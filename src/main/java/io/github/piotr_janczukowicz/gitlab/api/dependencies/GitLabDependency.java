package io.github.piotr_janczukowicz.gitlab.api.dependencies;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDependency(
        @Nullable String name,
        @Nullable String version,
        @Nullable String packageManager,
        @Nullable String dependencyFilePath,
        @Nullable List<GitLabDependencyEntityVulnerabilityEntity> vulnerabilities,
        @Nullable List<GitLabDependencyEntityLicenseEntity> licenses,
        @Nullable Boolean malware) {}
