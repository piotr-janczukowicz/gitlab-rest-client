package io.github.piotr_janczukowicz.gitlab.api.pagessettings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPagesSettingsUpdatePayload(
        @Nullable Boolean pagesUniqueDomainEnabled,
        @Nullable Boolean pagesHttpsOnly,
        @Nullable String pagesPrimaryDomain) {}
