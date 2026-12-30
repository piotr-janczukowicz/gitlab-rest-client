package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAwardEmoji;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDiscussion;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNote;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabResourceLabelEvent;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabTodo;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabListSpec;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
import io.github.piotr_janczukowicz.gitlab.client.RequiresTier;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabTierException;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPage;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageRequest;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public final class GitLabInstanceWorkItemsApi extends GitLabResourceApi {
    private static final String PARAM_DISCUSSIONID = "discussionId";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_ID = "id";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_NAMESPACES_WORK_ITEMS_FEATURE_FLAGS =
            PathTemplate.of("/namespaces/{id}/-/work_items/{work_item_iid}/feature_flags");
    private static final PathTemplate LIST_NAMESPACES_WORK_ITEMS_EMAIL_PARTICI =
            PathTemplate.of("/namespaces/{id}/-/work_items/{work_item_iid}/email_participants");
    private static final PathTemplate LIST_NAMESPACES_WORK_ITEMS_DISCUSSIONS_N =
            PathTemplate.of("/namespaces/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes");
    private static final PathTemplate GET_NAMESPACES_WORK_ITEMS_DISCUSSIONS_NO = PathTemplate.of(
            "/namespaces/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes/{note_id}");
    private static final PathTemplate LIST_NAMESPACES_WORK_ITEMS_DISCUSSIONS =
            PathTemplate.of("/namespaces/{id}/-/work_items/{work_item_iid}/discussions");
    private static final PathTemplate GET_NAMESPACES_WORK_ITEMS_DISCUSSION =
            PathTemplate.of("/namespaces/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}");
    private static final PathTemplate LIST_NAMESPACES_WORK_ITEMS_NOTES =
            PathTemplate.of("/namespaces/{id}/-/work_items/{work_item_iid}/notes");
    private static final PathTemplate GET_NAMESPACES_WORK_ITEMS_NOTE =
            PathTemplate.of("/namespaces/{id}/-/work_items/{work_item_iid}/notes/{note_id}");
    private static final PathTemplate LIST_NAMESPACES_WORK_ITEMS_CURRENT_USER =
            PathTemplate.of("/namespaces/{id}/-/work_items/{work_item_iid}/current_user_todos");
    private static final PathTemplate LIST_NAMESPACES_WORK_ITEMS_RELATED_MERGE =
            PathTemplate.of("/namespaces/{id}/-/work_items/{work_item_iid}/related_merge_requests");
    private static final PathTemplate LIST_NAMESPACES_WORK_ITEMS_RELATED_BRANC =
            PathTemplate.of("/namespaces/{id}/-/work_items/{work_item_iid}/related_branches");
    private static final PathTemplate LIST_NAMESPACES_WORK_ITEMS_CLOSING_MERGE =
            PathTemplate.of("/namespaces/{id}/-/work_items/{work_item_iid}/closing_merge_requests");
    private static final PathTemplate LIST_NAMESPACES_WORK_ITEMS_RESOURCE_LABE =
            PathTemplate.of("/namespaces/{id}/-/work_items/{work_item_iid}/resource_label_events");
    private static final PathTemplate GET_NAMESPACES_WORK_ITEMS_RESOURCE_LABEL =
            PathTemplate.of("/namespaces/{id}/-/work_items/{work_item_iid}/resource_label_events/{event_id}");
    private static final PathTemplate LIST_NAMESPACES_WORK_ITEMS_AWARD_EMOJI =
            PathTemplate.of("/namespaces/{id}/-/work_items/{work_item_iid}/award_emoji");
    private static final PathTemplate LIST_NAMESPACES_WORK_ITEMS_LINKED_RESOUR =
            PathTemplate.of("/namespaces/{id}/-/work_items/{work_item_iid}/linked_resources");
    private static final PathTemplate LIST_NAMESPACES_WORK_ITEMS_LINKED_ITEMS =
            PathTemplate.of("/namespaces/{id}/-/work_items/{work_item_iid}/linked_items");
    private static final PathTemplate LIST_NAMESPACES_WORK_ITEMS_CHILDREN =
            PathTemplate.of("/namespaces/{id}/-/work_items/{work_item_iid}/children");
    private static final PathTemplate CREATE_NAMESPACES_WORK_ITEMS_CHILDREN =
            PathTemplate.of("/namespaces/{id}/-/work_items/{work_item_iid}/children/{child_id}");
    private static final PathTemplate GET_NAMESPACES_WORK_ITEM =
            PathTemplate.of("/namespaces/{id}/-/work_items/{work_item_iid}");
    private static final PathTemplate LIST_NAMESPACES_WORK_ITEMS = PathTemplate.of("/namespaces/{id}/-/work_items");
    private static final JsonType<List<GitLabWorkItemsFeaturesFeatureFlag>> WORK_ITEMS_FEATURES_FEATURE_FLAG_LIST_TYPE =
            JsonTypes.listOf(GitLabWorkItemsFeaturesFeatureFlag.class);
    private static final JsonType<List<GitLabWorkItemsEmailParticipant>> WORK_ITEMS_EMAIL_PARTICIPANT_LIST_TYPE =
            JsonTypes.listOf(GitLabWorkItemsEmailParticipant.class);
    private static final JsonType<List<GitLabNote>> NOTE_LIST_TYPE = JsonTypes.listOf(GitLabNote.class);
    private static final JsonType<List<GitLabDiscussion>> DISCUSSION_LIST_TYPE =
            JsonTypes.listOf(GitLabDiscussion.class);
    private static final JsonType<List<GitLabTodo>> TODO_LIST_TYPE = JsonTypes.listOf(GitLabTodo.class);
    private static final JsonType<List<GitLabMergeRequestBasic>> MERGE_REQUEST_BASIC_LIST_TYPE =
            JsonTypes.listOf(GitLabMergeRequestBasic.class);
    private static final JsonType<List<GitLabWorkItemsFeaturesRelatedBranch>>
            WORK_ITEMS_FEATURES_RELATED_BRANCH_LIST_TYPE = JsonTypes.listOf(GitLabWorkItemsFeaturesRelatedBranch.class);
    private static final JsonType<List<GitLabWorkItemsFeaturesClosingMergeRequest>>
            WORK_ITEMS_FEATURES_CLOSING_MERGE_REQUEST_LIST_TYPE =
                    JsonTypes.listOf(GitLabWorkItemsFeaturesClosingMergeRequest.class);
    private static final JsonType<List<GitLabResourceLabelEvent>> RESOURCE_LABEL_EVENT_LIST_TYPE =
            JsonTypes.listOf(GitLabResourceLabelEvent.class);
    private static final JsonType<List<GitLabAwardEmoji>> AWARD_EMOJI_LIST_TYPE =
            JsonTypes.listOf(GitLabAwardEmoji.class);
    private static final JsonType<List<GitLabWorkItemsLinkedResource>> WORK_ITEMS_LINKED_RESOURCE_LIST_TYPE =
            JsonTypes.listOf(GitLabWorkItemsLinkedResource.class);
    private static final JsonType<List<GitLabWorkItemsLinkedWorkItem>> WORK_ITEMS_LINKED_WORK_ITEM_LIST_TYPE =
            JsonTypes.listOf(GitLabWorkItemsLinkedWorkItem.class);
    private static final JsonType<List<GitLabWorkItemBasic>> WORK_ITEM_BASIC_LIST_TYPE =
            JsonTypes.listOf(GitLabWorkItemBasic.class);
    private static final GitLabListSpec<GitLabWorkItemsFeaturesFeatureFlag> WORK_ITEMS_FEATURES_FEATURE_FLAG_SPEC =
            GitLabListSpec.pages(WORK_ITEMS_FEATURES_FEATURE_FLAG_LIST_TYPE);
    private static final GitLabListSpec<GitLabWorkItemsEmailParticipant> WORK_ITEMS_EMAIL_PARTICIPANT_SPEC =
            GitLabListSpec.pages(WORK_ITEMS_EMAIL_PARTICIPANT_LIST_TYPE);
    private static final GitLabListSpec<GitLabNote> NOTE_SPEC = GitLabListSpec.pages(NOTE_LIST_TYPE);
    private static final GitLabListSpec<GitLabDiscussion> DISCUSSION_SPEC = GitLabListSpec.pages(DISCUSSION_LIST_TYPE);
    private static final GitLabListSpec<GitLabTodo> TODO_SPEC = GitLabListSpec.pages(TODO_LIST_TYPE);
    private static final GitLabListSpec<GitLabMergeRequestBasic> MERGE_REQUEST_BASIC_SPEC =
            GitLabListSpec.pages(MERGE_REQUEST_BASIC_LIST_TYPE);
    private static final GitLabListSpec<GitLabWorkItemsFeaturesRelatedBranch> WORK_ITEMS_FEATURES_RELATED_BRANCH_SPEC =
            GitLabListSpec.pages(WORK_ITEMS_FEATURES_RELATED_BRANCH_LIST_TYPE);
    private static final GitLabListSpec<GitLabWorkItemsFeaturesClosingMergeRequest>
            WORK_ITEMS_FEATURES_CLOSING_MERGE_REQUEST_SPEC =
                    GitLabListSpec.pages(WORK_ITEMS_FEATURES_CLOSING_MERGE_REQUEST_LIST_TYPE);
    private static final GitLabListSpec<GitLabResourceLabelEvent> RESOURCE_LABEL_EVENT_SPEC =
            GitLabListSpec.pages(RESOURCE_LABEL_EVENT_LIST_TYPE);
    private static final GitLabListSpec<GitLabAwardEmoji> AWARD_EMOJI_SPEC =
            GitLabListSpec.pages(AWARD_EMOJI_LIST_TYPE);
    private static final GitLabListSpec<GitLabWorkItemsLinkedResource> WORK_ITEMS_LINKED_RESOURCE_SPEC =
            GitLabListSpec.pages(WORK_ITEMS_LINKED_RESOURCE_LIST_TYPE);
    private static final GitLabListSpec<GitLabWorkItemsLinkedWorkItem> WORK_ITEMS_LINKED_WORK_ITEM_SPEC =
            GitLabListSpec.pages(WORK_ITEMS_LINKED_WORK_ITEM_LIST_TYPE);
    private static final GitLabListSpec<GitLabWorkItemBasic> WORK_ITEM_BASIC_SPEC =
            GitLabListSpec.pages(WORK_ITEM_BASIC_LIST_TYPE);

    public GitLabInstanceWorkItemsApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * List namespaces work items feature flags ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/feature_flags}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabPage<GitLabWorkItemsFeaturesFeatureFlag> listNamespacesWorkItemsFeatureFlags(
            final String id, final long workItemIid) throws IOException {
        return listNamespacesWorkItemsFeatureFlags(
                id,
                workItemIid,
                GitLabInstanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items feature flags ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/feature_flags}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabPage<GitLabWorkItemsFeaturesFeatureFlag> listNamespacesWorkItemsFeatureFlags(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listNamespacesWorkItemsFeatureFlags(
                id, workItemIid, GitLabInstanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilter.empty(), request);
    }

    /**
     * List namespaces work items feature flags ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/feature_flags}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabPage<GitLabWorkItemsFeaturesFeatureFlag> listNamespacesWorkItemsFeatureFlags(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilter filter)
            throws IOException {
        return listNamespacesWorkItemsFeatureFlags(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items feature flags ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/feature_flags}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabPage<GitLabWorkItemsFeaturesFeatureFlag> listNamespacesWorkItemsFeatureFlags(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireTier(GitLabTier.PREMIUM, "getApiV4NamespacesIdDashWorkItemsWorkItemIidFeatureFlags");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_NAMESPACES_WORK_ITEMS_FEATURE_FLAGS,
                filter.toQueryParameters(),
                request,
                WORK_ITEMS_FEATURES_FEATURE_FLAG_SPEC,
                id,
                workItemIid);
    }

    /**
     * List namespaces work items email participants ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/email_participants}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsEmailParticipant> listNamespacesWorkItemsEmailParticipants(
            final String id, final long workItemIid) throws IOException {
        return listNamespacesWorkItemsEmailParticipants(
                id,
                workItemIid,
                GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items email participants ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/email_participants}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsEmailParticipant> listNamespacesWorkItemsEmailParticipants(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listNamespacesWorkItemsEmailParticipants(
                id,
                workItemIid,
                GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilter.empty(),
                request);
    }

    /**
     * List namespaces work items email participants ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/email_participants}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsEmailParticipant> listNamespacesWorkItemsEmailParticipants(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilter filter)
            throws IOException {
        return listNamespacesWorkItemsEmailParticipants(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items email participants ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/email_participants}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsEmailParticipant> listNamespacesWorkItemsEmailParticipants(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_NAMESPACES_WORK_ITEMS_EMAIL_PARTICI,
                filter.toQueryParameters(),
                request,
                WORK_ITEMS_EMAIL_PARTICIPANT_SPEC,
                id,
                workItemIid);
    }

    /**
     * List namespaces work items discussions notes ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param discussionId the discussion id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} or {@code discussionId} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabNote> listNamespacesWorkItemsDiscussionsNotes(
            final String id, final long workItemIid, final String discussionId) throws IOException {
        return listNamespacesWorkItemsDiscussionsNotes(
                id,
                workItemIid,
                discussionId,
                GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items discussions notes ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param discussionId the discussion id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} or {@code discussionId} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabNote> listNamespacesWorkItemsDiscussionsNotes(
            final String id, final long workItemIid, final String discussionId, final GitLabPageRequest request)
            throws IOException {
        return listNamespacesWorkItemsDiscussionsNotes(
                id,
                workItemIid,
                discussionId,
                GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilter.empty(),
                request);
    }

    /**
     * List namespaces work items discussions notes ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param discussionId the discussion id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} or {@code discussionId} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabNote> listNamespacesWorkItemsDiscussionsNotes(
            final String id,
            final long workItemIid,
            final String discussionId,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilter filter)
            throws IOException {
        return listNamespacesWorkItemsDiscussionsNotes(
                id, workItemIid, discussionId, filter, GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items discussions notes ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param discussionId the discussion id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} or {@code discussionId} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabNote> listNamespacesWorkItemsDiscussionsNotes(
            final String id,
            final long workItemIid,
            final String discussionId,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(discussionId, PARAM_DISCUSSIONID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_NAMESPACES_WORK_ITEMS_DISCUSSIONS_N,
                filter.toQueryParameters(),
                request,
                NOTE_SPEC,
                id,
                workItemIid,
                discussionId);
    }

    /**
     * Create namespaces work items discussions note ({@code POST
     * /namespaces/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param discussionId the discussion id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} or {@code discussionId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabNote createNamespacesWorkItemsDiscussionsNote(
            final String id,
            final long workItemIid,
            final String discussionId,
            final GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(discussionId, PARAM_DISCUSSIONID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_NAMESPACES_WORK_ITEMS_DISCUSSIONS_N, id, workItemIid, discussionId), payload),
                GitLabNote.class);
    }

    /**
     * Get namespaces work items discussions note ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes/{note_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param discussionId the discussion id
     * @param noteId the note id
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} or {@code discussionId} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabNote> getNamespacesWorkItemsDiscussionsNote(
            final String id, final long workItemIid, final String discussionId, final long noteId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(discussionId, PARAM_DISCUSSIONID);
        return caller.find(
                get(GET_NAMESPACES_WORK_ITEMS_DISCUSSIONS_NO, id, workItemIid, discussionId, noteId), GitLabNote.class);
    }

    /**
     * Update namespaces work items discussions note ({@code PUT
     * /namespaces/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes/{note_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param discussionId the discussion id
     * @param noteId the note id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} or {@code discussionId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabNote updateNamespacesWorkItemsDiscussionsNote(
            final String id,
            final long workItemIid,
            final String discussionId,
            final long noteId,
            final GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(discussionId, PARAM_DISCUSSIONID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(
                        put(GET_NAMESPACES_WORK_ITEMS_DISCUSSIONS_NO, id, workItemIid, discussionId, noteId), payload),
                GitLabNote.class);
    }

    /**
     * Update namespaces work items discussions note ({@code PUT
     * /namespaces/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes/{note_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param discussionId the discussion id
     * @param noteId the note id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} or {@code discussionId} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabNote updateNamespacesWorkItemsDiscussionsNote(
            final String id, final long workItemIid, final String discussionId, final long noteId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(discussionId, PARAM_DISCUSSIONID);
        return caller.fetch(
                put(GET_NAMESPACES_WORK_ITEMS_DISCUSSIONS_NO, id, workItemIid, discussionId, noteId), GitLabNote.class);
    }

    /**
     * Delete namespaces work items discussions note ({@code DELETE
     * /namespaces/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes/{note_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param discussionId the discussion id
     * @param noteId the note id
     * @throws IllegalArgumentException if {@code id} or {@code discussionId} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void deleteNamespacesWorkItemsDiscussionsNote(
            final String id, final long workItemIid, final String discussionId, final long noteId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(discussionId, PARAM_DISCUSSIONID);
        caller.send(delete(GET_NAMESPACES_WORK_ITEMS_DISCUSSIONS_NO, id, workItemIid, discussionId, noteId));
    }

    /**
     * List namespaces work items discussions ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}/discussions}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabDiscussion> listNamespacesWorkItemsDiscussions(final String id, final long workItemIid)
            throws IOException {
        return listNamespacesWorkItemsDiscussions(
                id,
                workItemIid,
                GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items discussions ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}/discussions}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabDiscussion> listNamespacesWorkItemsDiscussions(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listNamespacesWorkItemsDiscussions(
                id, workItemIid, GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilter.empty(), request);
    }

    /**
     * List namespaces work items discussions ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}/discussions}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabDiscussion> listNamespacesWorkItemsDiscussions(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilter filter)
            throws IOException {
        return listNamespacesWorkItemsDiscussions(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items discussions ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}/discussions}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabDiscussion> listNamespacesWorkItemsDiscussions(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_NAMESPACES_WORK_ITEMS_DISCUSSIONS,
                filter.toQueryParameters(),
                request,
                DISCUSSION_SPEC,
                id,
                workItemIid);
    }

    /**
     * Create namespaces work items discussion ({@code POST /namespaces/{id}/-/work_items/{work_item_iid}/discussions}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabDiscussion createNamespacesWorkItemsDiscussion(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_NAMESPACES_WORK_ITEMS_DISCUSSIONS, id, workItemIid), payload),
                GitLabDiscussion.class);
    }

    /**
     * Get namespaces work items discussion ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param discussionId the discussion id
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} or {@code discussionId} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabDiscussion> getNamespacesWorkItemsDiscussion(
            final String id, final long workItemIid, final String discussionId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(discussionId, PARAM_DISCUSSIONID);
        return caller.find(
                get(GET_NAMESPACES_WORK_ITEMS_DISCUSSION, id, workItemIid, discussionId), GitLabDiscussion.class);
    }

    /**
     * Update namespaces work items discussion ({@code PUT
     * /namespaces/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param discussionId the discussion id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} or {@code discussionId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabDiscussion updateNamespacesWorkItemsDiscussion(
            final String id,
            final long workItemIid,
            final String discussionId,
            final GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(discussionId, PARAM_DISCUSSIONID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_NAMESPACES_WORK_ITEMS_DISCUSSION, id, workItemIid, discussionId), payload),
                GitLabDiscussion.class);
    }

    /**
     * List namespaces work items notes ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}/notes}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabNote> listNamespacesWorkItemsNotes(final String id, final long workItemIid)
            throws IOException {
        return listNamespacesWorkItemsNotes(
                id,
                workItemIid,
                GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items notes ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}/notes}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabNote> listNamespacesWorkItemsNotes(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listNamespacesWorkItemsNotes(
                id, workItemIid, GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilter.empty(), request);
    }

    /**
     * List namespaces work items notes ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}/notes}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabNote> listNamespacesWorkItemsNotes(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilter filter)
            throws IOException {
        return listNamespacesWorkItemsNotes(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items notes ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}/notes}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabNote> listNamespacesWorkItemsNotes(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_NAMESPACES_WORK_ITEMS_NOTES, filter.toQueryParameters(), request, NOTE_SPEC, id, workItemIid);
    }

    /**
     * Create namespaces work items note ({@code POST /namespaces/{id}/-/work_items/{work_item_iid}/notes}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabNote createNamespacesWorkItemsNote(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsCreateNamespacesWorkItemsNotePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_NAMESPACES_WORK_ITEMS_NOTES, id, workItemIid), payload), GitLabNote.class);
    }

    /**
     * Get namespaces work items note ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}/notes/{note_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param noteId the note id
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabNote> getNamespacesWorkItemsNote(final String id, final long workItemIid, final long noteId)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.find(get(GET_NAMESPACES_WORK_ITEMS_NOTE, id, workItemIid, noteId), GitLabNote.class);
    }

    /**
     * Update namespaces work items note ({@code PUT /namespaces/{id}/-/work_items/{work_item_iid}/notes/{note_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param noteId the note id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabNote updateNamespacesWorkItemsNote(
            final String id,
            final long workItemIid,
            final long noteId,
            final GitLabInstanceWorkItemsUpdateNamespacesWorkItemsNotePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_NAMESPACES_WORK_ITEMS_NOTE, id, workItemIid, noteId), payload), GitLabNote.class);
    }

    /**
     * Delete namespaces work items note ({@code DELETE /namespaces/{id}/-/work_items/{work_item_iid}/notes/{note_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param noteId the note id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void deleteNamespacesWorkItemsNote(final String id, final long workItemIid, final long noteId)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(delete(GET_NAMESPACES_WORK_ITEMS_NOTE, id, workItemIid, noteId));
    }

    /**
     * List namespaces work items current user todos ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/current_user_todos}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabTodo> listNamespacesWorkItemsCurrentUserTodos(final String id, final long workItemIid)
            throws IOException {
        return listNamespacesWorkItemsCurrentUserTodos(
                id,
                workItemIid,
                GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items current user todos ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/current_user_todos}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabTodo> listNamespacesWorkItemsCurrentUserTodos(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listNamespacesWorkItemsCurrentUserTodos(
                id, workItemIid, GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilter.empty(), request);
    }

    /**
     * List namespaces work items current user todos ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/current_user_todos}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabTodo> listNamespacesWorkItemsCurrentUserTodos(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilter filter)
            throws IOException {
        return listNamespacesWorkItemsCurrentUserTodos(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items current user todos ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/current_user_todos}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabTodo> listNamespacesWorkItemsCurrentUserTodos(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_NAMESPACES_WORK_ITEMS_CURRENT_USER,
                filter.toQueryParameters(),
                request,
                TODO_SPEC,
                id,
                workItemIid);
    }

    /**
     * List namespaces work items related merge requests ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/related_merge_requests}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabMergeRequestBasic> listNamespacesWorkItemsRelatedMergeRequests(
            final String id, final long workItemIid) throws IOException {
        return listNamespacesWorkItemsRelatedMergeRequests(
                id,
                workItemIid,
                GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items related merge requests ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/related_merge_requests}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabMergeRequestBasic> listNamespacesWorkItemsRelatedMergeRequests(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listNamespacesWorkItemsRelatedMergeRequests(
                id,
                workItemIid,
                GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilter.empty(),
                request);
    }

    /**
     * List namespaces work items related merge requests ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/related_merge_requests}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabMergeRequestBasic> listNamespacesWorkItemsRelatedMergeRequests(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilter filter)
            throws IOException {
        return listNamespacesWorkItemsRelatedMergeRequests(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items related merge requests ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/related_merge_requests}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabMergeRequestBasic> listNamespacesWorkItemsRelatedMergeRequests(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_NAMESPACES_WORK_ITEMS_RELATED_MERGE,
                filter.toQueryParameters(),
                request,
                MERGE_REQUEST_BASIC_SPEC,
                id,
                workItemIid);
    }

    /**
     * List namespaces work items related branches ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/related_branches}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsFeaturesRelatedBranch> listNamespacesWorkItemsRelatedBranches(
            final String id, final long workItemIid) throws IOException {
        return listNamespacesWorkItemsRelatedBranches(
                id,
                workItemIid,
                GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items related branches ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/related_branches}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsFeaturesRelatedBranch> listNamespacesWorkItemsRelatedBranches(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listNamespacesWorkItemsRelatedBranches(
                id, workItemIid, GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilter.empty(), request);
    }

    /**
     * List namespaces work items related branches ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/related_branches}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsFeaturesRelatedBranch> listNamespacesWorkItemsRelatedBranches(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilter filter)
            throws IOException {
        return listNamespacesWorkItemsRelatedBranches(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items related branches ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/related_branches}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsFeaturesRelatedBranch> listNamespacesWorkItemsRelatedBranches(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_NAMESPACES_WORK_ITEMS_RELATED_BRANC,
                filter.toQueryParameters(),
                request,
                WORK_ITEMS_FEATURES_RELATED_BRANCH_SPEC,
                id,
                workItemIid);
    }

    /**
     * List namespaces work items closing merge requests ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/closing_merge_requests}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsFeaturesClosingMergeRequest> listNamespacesWorkItemsClosingMergeRequests(
            final String id, final long workItemIid) throws IOException {
        return listNamespacesWorkItemsClosingMergeRequests(
                id,
                workItemIid,
                GitLabInstanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items closing merge requests ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/closing_merge_requests}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsFeaturesClosingMergeRequest> listNamespacesWorkItemsClosingMergeRequests(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listNamespacesWorkItemsClosingMergeRequests(
                id,
                workItemIid,
                GitLabInstanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilter.empty(),
                request);
    }

    /**
     * List namespaces work items closing merge requests ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/closing_merge_requests}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsFeaturesClosingMergeRequest> listNamespacesWorkItemsClosingMergeRequests(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilter filter)
            throws IOException {
        return listNamespacesWorkItemsClosingMergeRequests(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items closing merge requests ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/closing_merge_requests}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsFeaturesClosingMergeRequest> listNamespacesWorkItemsClosingMergeRequests(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_NAMESPACES_WORK_ITEMS_CLOSING_MERGE,
                filter.toQueryParameters(),
                request,
                WORK_ITEMS_FEATURES_CLOSING_MERGE_REQUEST_SPEC,
                id,
                workItemIid);
    }

    /**
     * List namespaces work items resource label events ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/resource_label_events}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabResourceLabelEvent> listNamespacesWorkItemsResourceLabelEvents(
            final String id, final long workItemIid) throws IOException {
        return listNamespacesWorkItemsResourceLabelEvents(
                id,
                workItemIid,
                GitLabInstanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items resource label events ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/resource_label_events}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabResourceLabelEvent> listNamespacesWorkItemsResourceLabelEvents(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listNamespacesWorkItemsResourceLabelEvents(
                id,
                workItemIid,
                GitLabInstanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilter.empty(),
                request);
    }

    /**
     * List namespaces work items resource label events ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/resource_label_events}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabResourceLabelEvent> listNamespacesWorkItemsResourceLabelEvents(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilter filter)
            throws IOException {
        return listNamespacesWorkItemsResourceLabelEvents(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items resource label events ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/resource_label_events}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabResourceLabelEvent> listNamespacesWorkItemsResourceLabelEvents(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_NAMESPACES_WORK_ITEMS_RESOURCE_LABE,
                filter.toQueryParameters(),
                request,
                RESOURCE_LABEL_EVENT_SPEC,
                id,
                workItemIid);
    }

    /**
     * Get namespaces work items resource label event ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/resource_label_events/{event_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param eventId the event id
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabResourceLabelEvent> getNamespacesWorkItemsResourceLabelEvent(
            final String id, final long workItemIid, final long eventId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.find(
                get(GET_NAMESPACES_WORK_ITEMS_RESOURCE_LABEL, id, workItemIid, eventId),
                GitLabResourceLabelEvent.class);
    }

    /**
     * List namespaces work items award emoji ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}/award_emoji}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabAwardEmoji> listNamespacesWorkItemsAwardEmoji(final String id, final long workItemIid)
            throws IOException {
        return listNamespacesWorkItemsAwardEmoji(
                id,
                workItemIid,
                GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items award emoji ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}/award_emoji}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabAwardEmoji> listNamespacesWorkItemsAwardEmoji(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listNamespacesWorkItemsAwardEmoji(
                id, workItemIid, GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilter.empty(), request);
    }

    /**
     * List namespaces work items award emoji ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}/award_emoji}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabAwardEmoji> listNamespacesWorkItemsAwardEmoji(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilter filter)
            throws IOException {
        return listNamespacesWorkItemsAwardEmoji(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items award emoji ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}/award_emoji}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabAwardEmoji> listNamespacesWorkItemsAwardEmoji(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_NAMESPACES_WORK_ITEMS_AWARD_EMOJI,
                filter.toQueryParameters(),
                request,
                AWARD_EMOJI_SPEC,
                id,
                workItemIid);
    }

    /**
     * List namespaces work items linked resources ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/linked_resources}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsLinkedResource> listNamespacesWorkItemsLinkedResources(
            final String id, final long workItemIid) throws IOException {
        return listNamespacesWorkItemsLinkedResources(
                id,
                workItemIid,
                GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items linked resources ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/linked_resources}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsLinkedResource> listNamespacesWorkItemsLinkedResources(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listNamespacesWorkItemsLinkedResources(
                id, workItemIid, GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilter.empty(), request);
    }

    /**
     * List namespaces work items linked resources ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/linked_resources}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsLinkedResource> listNamespacesWorkItemsLinkedResources(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilter filter)
            throws IOException {
        return listNamespacesWorkItemsLinkedResources(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items linked resources ({@code GET
     * /namespaces/{id}/-/work_items/{work_item_iid}/linked_resources}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsLinkedResource> listNamespacesWorkItemsLinkedResources(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_NAMESPACES_WORK_ITEMS_LINKED_RESOUR,
                filter.toQueryParameters(),
                request,
                WORK_ITEMS_LINKED_RESOURCE_SPEC,
                id,
                workItemIid);
    }

    /**
     * List namespaces work items linked items ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}/linked_items}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsLinkedWorkItem> listNamespacesWorkItemsLinkedItems(
            final String id, final long workItemIid) throws IOException {
        return listNamespacesWorkItemsLinkedItems(
                id,
                workItemIid,
                GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items linked items ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}/linked_items}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsLinkedWorkItem> listNamespacesWorkItemsLinkedItems(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listNamespacesWorkItemsLinkedItems(
                id, workItemIid, GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilter.empty(), request);
    }

    /**
     * List namespaces work items linked items ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}/linked_items}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsLinkedWorkItem> listNamespacesWorkItemsLinkedItems(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilter filter)
            throws IOException {
        return listNamespacesWorkItemsLinkedItems(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items linked items ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}/linked_items}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsLinkedWorkItem> listNamespacesWorkItemsLinkedItems(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_NAMESPACES_WORK_ITEMS_LINKED_ITEMS,
                filter.toQueryParameters(),
                request,
                WORK_ITEMS_LINKED_WORK_ITEM_SPEC,
                id,
                workItemIid);
    }

    /**
     * List namespaces work items children ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}/children}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemBasic> listNamespacesWorkItemsChildren(final String id, final long workItemIid)
            throws IOException {
        return listNamespacesWorkItemsChildren(
                id,
                workItemIid,
                GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items children ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}/children}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemBasic> listNamespacesWorkItemsChildren(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listNamespacesWorkItemsChildren(
                id, workItemIid, GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilter.empty(), request);
    }

    /**
     * List namespaces work items children ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}/children}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemBasic> listNamespacesWorkItemsChildren(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilter filter)
            throws IOException {
        return listNamespacesWorkItemsChildren(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items children ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}/children}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemBasic> listNamespacesWorkItemsChildren(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_NAMESPACES_WORK_ITEMS_CHILDREN,
                filter.toQueryParameters(),
                request,
                WORK_ITEM_BASIC_SPEC,
                id,
                workItemIid);
    }

    /**
     * Create namespaces work items children ({@code POST
     * /namespaces/{id}/-/work_items/{work_item_iid}/children/{child_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param childId the child id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabWorkItemBasic createNamespacesWorkItemsChildren(
            final String id, final long workItemIid, final long childId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(
                post(CREATE_NAMESPACES_WORK_ITEMS_CHILDREN, id, workItemIid, childId), GitLabWorkItemBasic.class);
    }

    /**
     * Update namespaces work items children ({@code PUT
     * /namespaces/{id}/-/work_items/{work_item_iid}/children/{child_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param childId the child id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabWorkItemBasic updateNamespacesWorkItemsChildren(
            final String id,
            final long workItemIid,
            final long childId,
            final GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(CREATE_NAMESPACES_WORK_ITEMS_CHILDREN, id, workItemIid, childId), payload),
                GitLabWorkItemBasic.class);
    }

    /**
     * Update namespaces work items children ({@code PUT
     * /namespaces/{id}/-/work_items/{work_item_iid}/children/{child_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param childId the child id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabWorkItemBasic updateNamespacesWorkItemsChildren(
            final String id, final long workItemIid, final long childId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(
                put(CREATE_NAMESPACES_WORK_ITEMS_CHILDREN, id, workItemIid, childId), GitLabWorkItemBasic.class);
    }

    /**
     * Delete namespaces work items children ({@code DELETE
     * /namespaces/{id}/-/work_items/{work_item_iid}/children/{child_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param childId the child id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void deleteNamespacesWorkItemsChildren(final String id, final long workItemIid, final long childId)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(delete(CREATE_NAMESPACES_WORK_ITEMS_CHILDREN, id, workItemIid, childId));
    }

    /**
     * Get namespaces work item ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabWorkItemBasic> getNamespacesWorkItem(final String id, final long workItemIid)
            throws IOException {
        return getNamespacesWorkItem(id, workItemIid, GitLabInstanceWorkItemsGetNamespacesWorkItemFilter.empty());
    }

    /**
     * Get namespaces work item ({@code GET /namespaces/{id}/-/work_items/{work_item_iid}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param filter the optional query parameters
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabWorkItemBasic> getNamespacesWorkItem(
            final String id, final long workItemIid, final GitLabInstanceWorkItemsGetNamespacesWorkItemFilter filter)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        return caller.find(
                get(GET_NAMESPACES_WORK_ITEM, id, workItemIid).withQuery(filter.toQueryParameters()),
                GitLabWorkItemBasic.class);
    }

    /**
     * Update namespaces work item ({@code PATCH /namespaces/{id}/-/work_items/{work_item_iid}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabWorkItemBasic updateNamespacesWorkItem(
            final String id,
            final long workItemIid,
            final GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_NAMESPACES_WORK_ITEM, id, workItemIid), payload), GitLabWorkItemBasic.class);
    }

    /**
     * Update namespaces work item ({@code PATCH /namespaces/{id}/-/work_items/{work_item_iid}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabWorkItemBasic updateNamespacesWorkItem(final String id, final long workItemIid) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(patch(GET_NAMESPACES_WORK_ITEM, id, workItemIid), GitLabWorkItemBasic.class);
    }

    /**
     * Delete namespaces work item ({@code DELETE /namespaces/{id}/-/work_items/{work_item_iid}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void deleteNamespacesWorkItem(final String id, final long workItemIid) throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(delete(GET_NAMESPACES_WORK_ITEM, id, workItemIid));
    }

    /**
     * List namespaces work items ({@code GET /namespaces/{id}/-/work_items}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemBasic> listNamespacesWorkItems(final String id) throws IOException {
        return listNamespacesWorkItems(
                id, GitLabInstanceWorkItemsListNamespacesWorkItemsFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items ({@code GET /namespaces/{id}/-/work_items}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemBasic> listNamespacesWorkItems(final String id, final GitLabPageRequest request)
            throws IOException {
        return listNamespacesWorkItems(id, GitLabInstanceWorkItemsListNamespacesWorkItemsFilter.empty(), request);
    }

    /**
     * List namespaces work items ({@code GET /namespaces/{id}/-/work_items}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemBasic> listNamespacesWorkItems(
            final String id, final GitLabInstanceWorkItemsListNamespacesWorkItemsFilter filter) throws IOException {
        return listNamespacesWorkItems(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List namespaces work items ({@code GET /namespaces/{id}/-/work_items}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemBasic> listNamespacesWorkItems(
            final String id,
            final GitLabInstanceWorkItemsListNamespacesWorkItemsFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_NAMESPACES_WORK_ITEMS, filter.toQueryParameters(), request, WORK_ITEM_BASIC_SPEC, id);
    }

    /**
     * Create namespaces work item ({@code POST /namespaces/{id}/-/work_items}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabWorkItemBasic createNamespacesWorkItem(
            final String id, final GitLabInstanceWorkItemsCreateNamespacesWorkItemPayload payload) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST_NAMESPACES_WORK_ITEMS, id), payload), GitLabWorkItemBasic.class);
    }
}
