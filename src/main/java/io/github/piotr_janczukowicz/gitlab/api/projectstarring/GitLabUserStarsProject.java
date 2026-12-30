package io.github.piotr_janczukowicz.gitlab.api.projectstarring;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUserStarsProject(
        @Nullable Instant starredSince, @Nullable GitLabUserBasic user) {}
