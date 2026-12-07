package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNamespaceBasic;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWorkItemsLinkedWorkItem(
        @Nullable Long id,
        @Nullable String globalId,
        @Nullable Long iid,
        @Nullable String title,
        @Nullable String state,
        @Nullable Boolean confidential,
        @Nullable Boolean imported,
        @Nullable Boolean hidden,
        @Nullable Integer lockVersion,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Instant closedAt,
        @Nullable String titleHtml,
        @Nullable GitLabWorkItemsAuthor author,
        @Nullable String externalAuthor,
        @Nullable GitLabWorkItemsAuthor closedBy,
        @Nullable GitLabWorkItemsType workItemType,
        @Nullable GitLabNamespaceBasic namespace,
        @Nullable String createNoteEmail,
        @Nullable String duplicatedToWorkItemUrl,
        @Nullable String movedToWorkItemUrl,
        @Nullable Long movedToId,
        @Nullable String reference,
        @Nullable String webUrl,
        @Nullable String webPath,
        @Nullable GitLabWorkItemsPermissions userPermissions,
        @Nullable Integer userDiscussionsCount,
        @Nullable Boolean hasChildren,
        @Nullable GitLabWorkItemsFeaturesEntity features,
        @Nullable Long linkId,
        @Nullable GitLabWorkItemsLinkedWorkItemLinkType linkType,
        @Nullable Instant linkCreatedAt,
        @Nullable Instant linkUpdatedAt) {}
