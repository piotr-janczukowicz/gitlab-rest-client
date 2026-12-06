package io.github.piotr_janczukowicz.gitlab.api.discussions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNote;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDiscussion(
        @Nullable String id,
        @Nullable Boolean individualNote,
        @Nullable Boolean resolvable,
        @Nullable Boolean resolved,
        @Nullable List<GitLabNote> notes) {}
