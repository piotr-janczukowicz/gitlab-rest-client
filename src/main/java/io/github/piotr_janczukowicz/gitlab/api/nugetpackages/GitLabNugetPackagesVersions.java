package io.github.piotr_janczukowicz.gitlab.api.nugetpackages;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabNugetPackagesVersions(@Nullable List<String> versions) {}
