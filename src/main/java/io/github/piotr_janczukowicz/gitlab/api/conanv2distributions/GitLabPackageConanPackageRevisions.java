package io.github.piotr_janczukowicz.gitlab.api.conanv2distributions;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPackageConanPackageRevisions(
        @JsonProperty("packageReference") @Nullable String packageReference,
        @Nullable List<GitLabPackageConanRevision> revisions) {}
