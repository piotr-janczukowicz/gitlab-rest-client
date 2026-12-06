package io.github.piotr_janczukowicz.gitlab.api.orbit;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOrbitSkill(
        @Nullable String name,
        @Nullable String version,
        @Nullable String compatibility,
        @Nullable String serverVersion,
        @Nullable List<GitLabOrbitSkillFile> files) {}
