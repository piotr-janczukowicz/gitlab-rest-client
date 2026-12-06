package io.github.piotr_janczukowicz.gitlab.api.orbit;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOrbitSkillCollection(
        @Nullable List<GitLabOrbitSkillSummary> skills,
        @Nullable String serverVersion) {}
