package io.github.piotr_janczukowicz.gitlab.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabRepositoryHealthBitmap(
        @Nullable Boolean hasHashCache,
        @Nullable Boolean hasLookupTable,
        @Nullable Integer version) {}
