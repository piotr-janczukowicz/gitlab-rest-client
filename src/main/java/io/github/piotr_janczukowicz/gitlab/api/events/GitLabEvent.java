package io.github.piotr_janczukowicz.gitlab.api.events;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNote;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabWikiPageBasic;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabEvent(
        @Nullable Long id,
        @Nullable Long projectId,
        @Nullable String actionName,
        @Nullable Long targetId,
        @Nullable Long targetIid,
        @Nullable String targetType,
        @Nullable Long authorId,
        @Nullable String targetTitle,

        @Nullable Instant createdAt,
        @Nullable GitLabNote note,
        @Nullable GitLabUserBasic author,
        @Nullable GitLabWikiPageBasic wikiPage,
        @Nullable Boolean imported,
        @Nullable String importedFrom,
        @Nullable GitLabPushEventPayload pushData,
        @Nullable String authorUsername) {}
