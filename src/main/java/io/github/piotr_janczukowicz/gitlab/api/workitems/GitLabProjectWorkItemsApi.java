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

public final class GitLabProjectWorkItemsApi extends GitLabResourceApi {
    private static final String PARAM_DISCUSSIONID = "discussionId";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_ID = "id";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_WORK_ITEMS_FEATURE_FLAGS =
            PathTemplate.of("/projects/{id}/-/work_items/{work_item_iid}/feature_flags");
    private static final PathTemplate LIST_WORK_ITEMS_EMAIL_PARTICIPANTS =
            PathTemplate.of("/projects/{id}/-/work_items/{work_item_iid}/email_participants");
    private static final PathTemplate LIST_WORK_ITEMS_DISCUSSIONS_NOTES =
            PathTemplate.of("/projects/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes");
    private static final PathTemplate GET_WORK_ITEMS_DISCUSSIONS_NOTE =
            PathTemplate.of("/projects/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes/{note_id}");
    private static final PathTemplate LIST_WORK_ITEMS_DISCUSSIONS =
            PathTemplate.of("/projects/{id}/-/work_items/{work_item_iid}/discussions");
    private static final PathTemplate GET_WORK_ITEMS_DISCUSSION =
            PathTemplate.of("/projects/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}");
    private static final PathTemplate LIST_WORK_ITEMS_NOTES =
            PathTemplate.of("/projects/{id}/-/work_items/{work_item_iid}/notes");
    private static final PathTemplate GET_WORK_ITEMS_NOTE =
            PathTemplate.of("/projects/{id}/-/work_items/{work_item_iid}/notes/{note_id}");
    private static final PathTemplate LIST_WORK_ITEMS_CURRENT_USER_TODOS =
            PathTemplate.of("/projects/{id}/-/work_items/{work_item_iid}/current_user_todos");
    private static final PathTemplate LIST_WORK_ITEMS_RELATED_MERGE_REQUESTS =
            PathTemplate.of("/projects/{id}/-/work_items/{work_item_iid}/related_merge_requests");
    private static final PathTemplate LIST_WORK_ITEMS_RELATED_BRANCHES =
            PathTemplate.of("/projects/{id}/-/work_items/{work_item_iid}/related_branches");
    private static final PathTemplate LIST_WORK_ITEMS_CLOSING_MERGE_REQUESTS =
            PathTemplate.of("/projects/{id}/-/work_items/{work_item_iid}/closing_merge_requests");
    private static final PathTemplate LIST_WORK_ITEMS_RESOURCE_LABEL_EVENTS =
            PathTemplate.of("/projects/{id}/-/work_items/{work_item_iid}/resource_label_events");
    private static final PathTemplate GET_WORK_ITEMS_RESOURCE_LABEL_EVENT =
            PathTemplate.of("/projects/{id}/-/work_items/{work_item_iid}/resource_label_events/{event_id}");
    private static final PathTemplate LIST_WORK_ITEMS_AWARD_EMOJI =
            PathTemplate.of("/projects/{id}/-/work_items/{work_item_iid}/award_emoji");
    private static final PathTemplate LIST_WORK_ITEMS_LINKED_RESOURCES =
            PathTemplate.of("/projects/{id}/-/work_items/{work_item_iid}/linked_resources");
    private static final PathTemplate LIST_WORK_ITEMS_LINKED_ITEMS =
            PathTemplate.of("/projects/{id}/-/work_items/{work_item_iid}/linked_items");
    private static final PathTemplate LIST_WORK_ITEMS_CHILDREN =
            PathTemplate.of("/projects/{id}/-/work_items/{work_item_iid}/children");
    private static final PathTemplate CREATE_WORK_ITEMS_CHILDREN =
            PathTemplate.of("/projects/{id}/-/work_items/{work_item_iid}/children/{child_id}");
    private static final PathTemplate GET_WORK_ITEM = PathTemplate.of("/projects/{id}/-/work_items/{work_item_iid}");
    private static final PathTemplate LIST_WORK_ITEMS = PathTemplate.of("/projects/{id}/-/work_items");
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

    public GitLabProjectWorkItemsApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * List work items feature flags ({@code GET /projects/{id}/-/work_items/{work_item_iid}/feature_flags}).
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
    public GitLabPage<GitLabWorkItemsFeaturesFeatureFlag> listWorkItemsFeatureFlags(
            final String id, final long workItemIid) throws IOException {
        return listWorkItemsFeatureFlags(
                id,
                workItemIid,
                GitLabProjectWorkItemsListWorkItemsFeatureFlagsFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List work items feature flags ({@code GET /projects/{id}/-/work_items/{work_item_iid}/feature_flags}).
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
    public GitLabPage<GitLabWorkItemsFeaturesFeatureFlag> listWorkItemsFeatureFlags(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listWorkItemsFeatureFlags(
                id, workItemIid, GitLabProjectWorkItemsListWorkItemsFeatureFlagsFilter.empty(), request);
    }

    /**
     * List work items feature flags ({@code GET /projects/{id}/-/work_items/{work_item_iid}/feature_flags}).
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
    public GitLabPage<GitLabWorkItemsFeaturesFeatureFlag> listWorkItemsFeatureFlags(
            final String id, final long workItemIid, final GitLabProjectWorkItemsListWorkItemsFeatureFlagsFilter filter)
            throws IOException {
        return listWorkItemsFeatureFlags(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List work items feature flags ({@code GET /projects/{id}/-/work_items/{work_item_iid}/feature_flags}).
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
    public GitLabPage<GitLabWorkItemsFeaturesFeatureFlag> listWorkItemsFeatureFlags(
            final String id,
            final long workItemIid,
            final GitLabProjectWorkItemsListWorkItemsFeatureFlagsFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireTier(GitLabTier.PREMIUM, "getApiV4ProjectsIdDashWorkItemsWorkItemIidFeatureFlags");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_WORK_ITEMS_FEATURE_FLAGS,
                filter.toQueryParameters(),
                request,
                WORK_ITEMS_FEATURES_FEATURE_FLAG_SPEC,
                id,
                workItemIid);
    }

    /**
     * List work items email participants ({@code GET /projects/{id}/-/work_items/{work_item_iid}/email_participants}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsEmailParticipant> listWorkItemsEmailParticipants(
            final String id, final long workItemIid) throws IOException {
        return listWorkItemsEmailParticipants(
                id,
                workItemIid,
                GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List work items email participants ({@code GET /projects/{id}/-/work_items/{work_item_iid}/email_participants}).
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
    public GitLabPage<GitLabWorkItemsEmailParticipant> listWorkItemsEmailParticipants(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listWorkItemsEmailParticipants(
                id, workItemIid, GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilter.empty(), request);
    }

    /**
     * List work items email participants ({@code GET /projects/{id}/-/work_items/{work_item_iid}/email_participants}).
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
    public GitLabPage<GitLabWorkItemsEmailParticipant> listWorkItemsEmailParticipants(
            final String id,
            final long workItemIid,
            final GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilter filter)
            throws IOException {
        return listWorkItemsEmailParticipants(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List work items email participants ({@code GET /projects/{id}/-/work_items/{work_item_iid}/email_participants}).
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
    public GitLabPage<GitLabWorkItemsEmailParticipant> listWorkItemsEmailParticipants(
            final String id,
            final long workItemIid,
            final GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_WORK_ITEMS_EMAIL_PARTICIPANTS,
                filter.toQueryParameters(),
                request,
                WORK_ITEMS_EMAIL_PARTICIPANT_SPEC,
                id,
                workItemIid);
    }

    /**
     * List work items discussions notes ({@code GET
     * /projects/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param discussionId the discussion id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} or {@code discussionId} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabNote> listWorkItemsDiscussionsNotes(
            final String id, final long workItemIid, final String discussionId) throws IOException {
        return listWorkItemsDiscussionsNotes(
                id,
                workItemIid,
                discussionId,
                GitLabProjectWorkItemsListWorkItemsDiscussionsNotesFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List work items discussions notes ({@code GET
     * /projects/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes}).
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
    public GitLabPage<GitLabNote> listWorkItemsDiscussionsNotes(
            final String id, final long workItemIid, final String discussionId, final GitLabPageRequest request)
            throws IOException {
        return listWorkItemsDiscussionsNotes(
                id,
                workItemIid,
                discussionId,
                GitLabProjectWorkItemsListWorkItemsDiscussionsNotesFilter.empty(),
                request);
    }

    /**
     * List work items discussions notes ({@code GET
     * /projects/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes}).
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
    public GitLabPage<GitLabNote> listWorkItemsDiscussionsNotes(
            final String id,
            final long workItemIid,
            final String discussionId,
            final GitLabProjectWorkItemsListWorkItemsDiscussionsNotesFilter filter)
            throws IOException {
        return listWorkItemsDiscussionsNotes(id, workItemIid, discussionId, filter, GitLabPageRequest.byPage());
    }

    /**
     * List work items discussions notes ({@code GET
     * /projects/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes}).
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
    public GitLabPage<GitLabNote> listWorkItemsDiscussionsNotes(
            final String id,
            final long workItemIid,
            final String discussionId,
            final GitLabProjectWorkItemsListWorkItemsDiscussionsNotesFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(discussionId, PARAM_DISCUSSIONID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_WORK_ITEMS_DISCUSSIONS_NOTES,
                filter.toQueryParameters(),
                request,
                NOTE_SPEC,
                id,
                workItemIid,
                discussionId);
    }

    /**
     * Create work items discussions note ({@code POST
     * /projects/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes}).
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
    public GitLabNote createWorkItemsDiscussionsNote(
            final String id,
            final long workItemIid,
            final String discussionId,
            final GitLabProjectWorkItemsCreateWorkItemsDiscussionsNotePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(discussionId, PARAM_DISCUSSIONID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_WORK_ITEMS_DISCUSSIONS_NOTES, id, workItemIid, discussionId), payload),
                GitLabNote.class);
    }

    /**
     * Get work items discussions note ({@code GET
     * /projects/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes/{note_id}}).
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
    public Optional<GitLabNote> getWorkItemsDiscussionsNote(
            final String id, final long workItemIid, final String discussionId, final long noteId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(discussionId, PARAM_DISCUSSIONID);
        return caller.find(
                get(GET_WORK_ITEMS_DISCUSSIONS_NOTE, id, workItemIid, discussionId, noteId), GitLabNote.class);
    }

    /**
     * Update work items discussions note ({@code PUT
     * /projects/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes/{note_id}}).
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
    public GitLabNote updateWorkItemsDiscussionsNote(
            final String id,
            final long workItemIid,
            final String discussionId,
            final long noteId,
            final GitLabProjectWorkItemsUpdateWorkItemsDiscussionsNotePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(discussionId, PARAM_DISCUSSIONID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_WORK_ITEMS_DISCUSSIONS_NOTE, id, workItemIid, discussionId, noteId), payload),
                GitLabNote.class);
    }

    /**
     * Update work items discussions note ({@code PUT
     * /projects/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes/{note_id}}).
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
    public GitLabNote updateWorkItemsDiscussionsNote(
            final String id, final long workItemIid, final String discussionId, final long noteId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(discussionId, PARAM_DISCUSSIONID);
        return caller.fetch(
                put(GET_WORK_ITEMS_DISCUSSIONS_NOTE, id, workItemIid, discussionId, noteId), GitLabNote.class);
    }

    /**
     * Delete work items discussions note ({@code DELETE
     * /projects/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}/notes/{note_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param discussionId the discussion id
     * @param noteId the note id
     * @throws IllegalArgumentException if {@code id} or {@code discussionId} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void deleteWorkItemsDiscussionsNote(
            final String id, final long workItemIid, final String discussionId, final long noteId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(discussionId, PARAM_DISCUSSIONID);
        caller.send(delete(GET_WORK_ITEMS_DISCUSSIONS_NOTE, id, workItemIid, discussionId, noteId));
    }

    /**
     * List work items discussions ({@code GET /projects/{id}/-/work_items/{work_item_iid}/discussions}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabDiscussion> listWorkItemsDiscussions(final String id, final long workItemIid)
            throws IOException {
        return listWorkItemsDiscussions(
                id,
                workItemIid,
                GitLabProjectWorkItemsListWorkItemsDiscussionsFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List work items discussions ({@code GET /projects/{id}/-/work_items/{work_item_iid}/discussions}).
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
    public GitLabPage<GitLabDiscussion> listWorkItemsDiscussions(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listWorkItemsDiscussions(
                id, workItemIid, GitLabProjectWorkItemsListWorkItemsDiscussionsFilter.empty(), request);
    }

    /**
     * List work items discussions ({@code GET /projects/{id}/-/work_items/{work_item_iid}/discussions}).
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
    public GitLabPage<GitLabDiscussion> listWorkItemsDiscussions(
            final String id, final long workItemIid, final GitLabProjectWorkItemsListWorkItemsDiscussionsFilter filter)
            throws IOException {
        return listWorkItemsDiscussions(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List work items discussions ({@code GET /projects/{id}/-/work_items/{work_item_iid}/discussions}).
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
    public GitLabPage<GitLabDiscussion> listWorkItemsDiscussions(
            final String id,
            final long workItemIid,
            final GitLabProjectWorkItemsListWorkItemsDiscussionsFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_WORK_ITEMS_DISCUSSIONS, filter.toQueryParameters(), request, DISCUSSION_SPEC, id, workItemIid);
    }

    /**
     * Create work items discussion ({@code POST /projects/{id}/-/work_items/{work_item_iid}/discussions}).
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
    public GitLabDiscussion createWorkItemsDiscussion(
            final String id,
            final long workItemIid,
            final GitLabProjectWorkItemsCreateWorkItemsDiscussionPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_WORK_ITEMS_DISCUSSIONS, id, workItemIid), payload), GitLabDiscussion.class);
    }

    /**
     * Get work items discussion ({@code GET /projects/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param discussionId the discussion id
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} or {@code discussionId} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabDiscussion> getWorkItemsDiscussion(
            final String id, final long workItemIid, final String discussionId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(discussionId, PARAM_DISCUSSIONID);
        return caller.find(get(GET_WORK_ITEMS_DISCUSSION, id, workItemIid, discussionId), GitLabDiscussion.class);
    }

    /**
     * Update work items discussion ({@code PUT
     * /projects/{id}/-/work_items/{work_item_iid}/discussions/{discussion_id}}).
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
    public GitLabDiscussion updateWorkItemsDiscussion(
            final String id,
            final long workItemIid,
            final String discussionId,
            final GitLabProjectWorkItemsUpdateWorkItemsDiscussionPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(discussionId, PARAM_DISCUSSIONID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_WORK_ITEMS_DISCUSSION, id, workItemIid, discussionId), payload),
                GitLabDiscussion.class);
    }

    /**
     * List work items notes ({@code GET /projects/{id}/-/work_items/{work_item_iid}/notes}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabNote> listWorkItemsNotes(final String id, final long workItemIid) throws IOException {
        return listWorkItemsNotes(
                id, workItemIid, GitLabProjectWorkItemsListWorkItemsNotesFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List work items notes ({@code GET /projects/{id}/-/work_items/{work_item_iid}/notes}).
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
    public GitLabPage<GitLabNote> listWorkItemsNotes(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listWorkItemsNotes(id, workItemIid, GitLabProjectWorkItemsListWorkItemsNotesFilter.empty(), request);
    }

    /**
     * List work items notes ({@code GET /projects/{id}/-/work_items/{work_item_iid}/notes}).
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
    public GitLabPage<GitLabNote> listWorkItemsNotes(
            final String id, final long workItemIid, final GitLabProjectWorkItemsListWorkItemsNotesFilter filter)
            throws IOException {
        return listWorkItemsNotes(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List work items notes ({@code GET /projects/{id}/-/work_items/{work_item_iid}/notes}).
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
    public GitLabPage<GitLabNote> listWorkItemsNotes(
            final String id,
            final long workItemIid,
            final GitLabProjectWorkItemsListWorkItemsNotesFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_WORK_ITEMS_NOTES, filter.toQueryParameters(), request, NOTE_SPEC, id, workItemIid);
    }

    /**
     * Create work items note ({@code POST /projects/{id}/-/work_items/{work_item_iid}/notes}).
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
    public GitLabNote createWorkItemsNote(
            final String id, final long workItemIid, final GitLabProjectWorkItemsCreateWorkItemsNotePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST_WORK_ITEMS_NOTES, id, workItemIid), payload), GitLabNote.class);
    }

    /**
     * Get work items note ({@code GET /projects/{id}/-/work_items/{work_item_iid}/notes/{note_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param noteId the note id
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabNote> getWorkItemsNote(final String id, final long workItemIid, final long noteId)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.find(get(GET_WORK_ITEMS_NOTE, id, workItemIid, noteId), GitLabNote.class);
    }

    /**
     * Update work items note ({@code PUT /projects/{id}/-/work_items/{work_item_iid}/notes/{note_id}}).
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
    public GitLabNote updateWorkItemsNote(
            final String id,
            final long workItemIid,
            final long noteId,
            final GitLabProjectWorkItemsUpdateWorkItemsNotePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(GET_WORK_ITEMS_NOTE, id, workItemIid, noteId), payload), GitLabNote.class);
    }

    /**
     * Delete work items note ({@code DELETE /projects/{id}/-/work_items/{work_item_iid}/notes/{note_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param noteId the note id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void deleteWorkItemsNote(final String id, final long workItemIid, final long noteId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(delete(GET_WORK_ITEMS_NOTE, id, workItemIid, noteId));
    }

    /**
     * List work items current user todos ({@code GET /projects/{id}/-/work_items/{work_item_iid}/current_user_todos}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabTodo> listWorkItemsCurrentUserTodos(final String id, final long workItemIid)
            throws IOException {
        return listWorkItemsCurrentUserTodos(
                id,
                workItemIid,
                GitLabProjectWorkItemsListWorkItemsCurrentUserTodosFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List work items current user todos ({@code GET /projects/{id}/-/work_items/{work_item_iid}/current_user_todos}).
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
    public GitLabPage<GitLabTodo> listWorkItemsCurrentUserTodos(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listWorkItemsCurrentUserTodos(
                id, workItemIid, GitLabProjectWorkItemsListWorkItemsCurrentUserTodosFilter.empty(), request);
    }

    /**
     * List work items current user todos ({@code GET /projects/{id}/-/work_items/{work_item_iid}/current_user_todos}).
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
    public GitLabPage<GitLabTodo> listWorkItemsCurrentUserTodos(
            final String id,
            final long workItemIid,
            final GitLabProjectWorkItemsListWorkItemsCurrentUserTodosFilter filter)
            throws IOException {
        return listWorkItemsCurrentUserTodos(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List work items current user todos ({@code GET /projects/{id}/-/work_items/{work_item_iid}/current_user_todos}).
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
    public GitLabPage<GitLabTodo> listWorkItemsCurrentUserTodos(
            final String id,
            final long workItemIid,
            final GitLabProjectWorkItemsListWorkItemsCurrentUserTodosFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_WORK_ITEMS_CURRENT_USER_TODOS, filter.toQueryParameters(), request, TODO_SPEC, id, workItemIid);
    }

    /**
     * List work items related merge requests ({@code GET
     * /projects/{id}/-/work_items/{work_item_iid}/related_merge_requests}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabMergeRequestBasic> listWorkItemsRelatedMergeRequests(
            final String id, final long workItemIid) throws IOException {
        return listWorkItemsRelatedMergeRequests(
                id,
                workItemIid,
                GitLabProjectWorkItemsListWorkItemsRelatedMergeRequestsFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List work items related merge requests ({@code GET
     * /projects/{id}/-/work_items/{work_item_iid}/related_merge_requests}).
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
    public GitLabPage<GitLabMergeRequestBasic> listWorkItemsRelatedMergeRequests(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listWorkItemsRelatedMergeRequests(
                id, workItemIid, GitLabProjectWorkItemsListWorkItemsRelatedMergeRequestsFilter.empty(), request);
    }

    /**
     * List work items related merge requests ({@code GET
     * /projects/{id}/-/work_items/{work_item_iid}/related_merge_requests}).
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
    public GitLabPage<GitLabMergeRequestBasic> listWorkItemsRelatedMergeRequests(
            final String id,
            final long workItemIid,
            final GitLabProjectWorkItemsListWorkItemsRelatedMergeRequestsFilter filter)
            throws IOException {
        return listWorkItemsRelatedMergeRequests(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List work items related merge requests ({@code GET
     * /projects/{id}/-/work_items/{work_item_iid}/related_merge_requests}).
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
    public GitLabPage<GitLabMergeRequestBasic> listWorkItemsRelatedMergeRequests(
            final String id,
            final long workItemIid,
            final GitLabProjectWorkItemsListWorkItemsRelatedMergeRequestsFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_WORK_ITEMS_RELATED_MERGE_REQUESTS,
                filter.toQueryParameters(),
                request,
                MERGE_REQUEST_BASIC_SPEC,
                id,
                workItemIid);
    }

    /**
     * List work items related branches ({@code GET /projects/{id}/-/work_items/{work_item_iid}/related_branches}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsFeaturesRelatedBranch> listWorkItemsRelatedBranches(
            final String id, final long workItemIid) throws IOException {
        return listWorkItemsRelatedBranches(
                id,
                workItemIid,
                GitLabProjectWorkItemsListWorkItemsRelatedBranchesFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List work items related branches ({@code GET /projects/{id}/-/work_items/{work_item_iid}/related_branches}).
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
    public GitLabPage<GitLabWorkItemsFeaturesRelatedBranch> listWorkItemsRelatedBranches(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listWorkItemsRelatedBranches(
                id, workItemIid, GitLabProjectWorkItemsListWorkItemsRelatedBranchesFilter.empty(), request);
    }

    /**
     * List work items related branches ({@code GET /projects/{id}/-/work_items/{work_item_iid}/related_branches}).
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
    public GitLabPage<GitLabWorkItemsFeaturesRelatedBranch> listWorkItemsRelatedBranches(
            final String id,
            final long workItemIid,
            final GitLabProjectWorkItemsListWorkItemsRelatedBranchesFilter filter)
            throws IOException {
        return listWorkItemsRelatedBranches(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List work items related branches ({@code GET /projects/{id}/-/work_items/{work_item_iid}/related_branches}).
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
    public GitLabPage<GitLabWorkItemsFeaturesRelatedBranch> listWorkItemsRelatedBranches(
            final String id,
            final long workItemIid,
            final GitLabProjectWorkItemsListWorkItemsRelatedBranchesFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_WORK_ITEMS_RELATED_BRANCHES,
                filter.toQueryParameters(),
                request,
                WORK_ITEMS_FEATURES_RELATED_BRANCH_SPEC,
                id,
                workItemIid);
    }

    /**
     * List work items closing merge requests ({@code GET
     * /projects/{id}/-/work_items/{work_item_iid}/closing_merge_requests}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsFeaturesClosingMergeRequest> listWorkItemsClosingMergeRequests(
            final String id, final long workItemIid) throws IOException {
        return listWorkItemsClosingMergeRequests(
                id,
                workItemIid,
                GitLabProjectWorkItemsListWorkItemsClosingMergeRequestsFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List work items closing merge requests ({@code GET
     * /projects/{id}/-/work_items/{work_item_iid}/closing_merge_requests}).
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
    public GitLabPage<GitLabWorkItemsFeaturesClosingMergeRequest> listWorkItemsClosingMergeRequests(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listWorkItemsClosingMergeRequests(
                id, workItemIid, GitLabProjectWorkItemsListWorkItemsClosingMergeRequestsFilter.empty(), request);
    }

    /**
     * List work items closing merge requests ({@code GET
     * /projects/{id}/-/work_items/{work_item_iid}/closing_merge_requests}).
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
    public GitLabPage<GitLabWorkItemsFeaturesClosingMergeRequest> listWorkItemsClosingMergeRequests(
            final String id,
            final long workItemIid,
            final GitLabProjectWorkItemsListWorkItemsClosingMergeRequestsFilter filter)
            throws IOException {
        return listWorkItemsClosingMergeRequests(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List work items closing merge requests ({@code GET
     * /projects/{id}/-/work_items/{work_item_iid}/closing_merge_requests}).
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
    public GitLabPage<GitLabWorkItemsFeaturesClosingMergeRequest> listWorkItemsClosingMergeRequests(
            final String id,
            final long workItemIid,
            final GitLabProjectWorkItemsListWorkItemsClosingMergeRequestsFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_WORK_ITEMS_CLOSING_MERGE_REQUESTS,
                filter.toQueryParameters(),
                request,
                WORK_ITEMS_FEATURES_CLOSING_MERGE_REQUEST_SPEC,
                id,
                workItemIid);
    }

    /**
     * List work items resource label events ({@code GET
     * /projects/{id}/-/work_items/{work_item_iid}/resource_label_events}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabResourceLabelEvent> listWorkItemsResourceLabelEvents(
            final String id, final long workItemIid) throws IOException {
        return listWorkItemsResourceLabelEvents(
                id,
                workItemIid,
                GitLabProjectWorkItemsListWorkItemsResourceLabelEventsFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List work items resource label events ({@code GET
     * /projects/{id}/-/work_items/{work_item_iid}/resource_label_events}).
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
    public GitLabPage<GitLabResourceLabelEvent> listWorkItemsResourceLabelEvents(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listWorkItemsResourceLabelEvents(
                id, workItemIid, GitLabProjectWorkItemsListWorkItemsResourceLabelEventsFilter.empty(), request);
    }

    /**
     * List work items resource label events ({@code GET
     * /projects/{id}/-/work_items/{work_item_iid}/resource_label_events}).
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
    public GitLabPage<GitLabResourceLabelEvent> listWorkItemsResourceLabelEvents(
            final String id,
            final long workItemIid,
            final GitLabProjectWorkItemsListWorkItemsResourceLabelEventsFilter filter)
            throws IOException {
        return listWorkItemsResourceLabelEvents(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List work items resource label events ({@code GET
     * /projects/{id}/-/work_items/{work_item_iid}/resource_label_events}).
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
    public GitLabPage<GitLabResourceLabelEvent> listWorkItemsResourceLabelEvents(
            final String id,
            final long workItemIid,
            final GitLabProjectWorkItemsListWorkItemsResourceLabelEventsFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_WORK_ITEMS_RESOURCE_LABEL_EVENTS,
                filter.toQueryParameters(),
                request,
                RESOURCE_LABEL_EVENT_SPEC,
                id,
                workItemIid);
    }

    /**
     * Get work items resource label event ({@code GET
     * /projects/{id}/-/work_items/{work_item_iid}/resource_label_events/{event_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param eventId the event id
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabResourceLabelEvent> getWorkItemsResourceLabelEvent(
            final String id, final long workItemIid, final long eventId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.find(
                get(GET_WORK_ITEMS_RESOURCE_LABEL_EVENT, id, workItemIid, eventId), GitLabResourceLabelEvent.class);
    }

    /**
     * List work items award emoji ({@code GET /projects/{id}/-/work_items/{work_item_iid}/award_emoji}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabAwardEmoji> listWorkItemsAwardEmoji(final String id, final long workItemIid)
            throws IOException {
        return listWorkItemsAwardEmoji(
                id,
                workItemIid,
                GitLabProjectWorkItemsListWorkItemsAwardEmojiFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List work items award emoji ({@code GET /projects/{id}/-/work_items/{work_item_iid}/award_emoji}).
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
    public GitLabPage<GitLabAwardEmoji> listWorkItemsAwardEmoji(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listWorkItemsAwardEmoji(
                id, workItemIid, GitLabProjectWorkItemsListWorkItemsAwardEmojiFilter.empty(), request);
    }

    /**
     * List work items award emoji ({@code GET /projects/{id}/-/work_items/{work_item_iid}/award_emoji}).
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
    public GitLabPage<GitLabAwardEmoji> listWorkItemsAwardEmoji(
            final String id, final long workItemIid, final GitLabProjectWorkItemsListWorkItemsAwardEmojiFilter filter)
            throws IOException {
        return listWorkItemsAwardEmoji(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List work items award emoji ({@code GET /projects/{id}/-/work_items/{work_item_iid}/award_emoji}).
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
    public GitLabPage<GitLabAwardEmoji> listWorkItemsAwardEmoji(
            final String id,
            final long workItemIid,
            final GitLabProjectWorkItemsListWorkItemsAwardEmojiFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_WORK_ITEMS_AWARD_EMOJI, filter.toQueryParameters(), request, AWARD_EMOJI_SPEC, id, workItemIid);
    }

    /**
     * List work items linked resources ({@code GET /projects/{id}/-/work_items/{work_item_iid}/linked_resources}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsLinkedResource> listWorkItemsLinkedResources(
            final String id, final long workItemIid) throws IOException {
        return listWorkItemsLinkedResources(
                id,
                workItemIid,
                GitLabProjectWorkItemsListWorkItemsLinkedResourcesFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List work items linked resources ({@code GET /projects/{id}/-/work_items/{work_item_iid}/linked_resources}).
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
    public GitLabPage<GitLabWorkItemsLinkedResource> listWorkItemsLinkedResources(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listWorkItemsLinkedResources(
                id, workItemIid, GitLabProjectWorkItemsListWorkItemsLinkedResourcesFilter.empty(), request);
    }

    /**
     * List work items linked resources ({@code GET /projects/{id}/-/work_items/{work_item_iid}/linked_resources}).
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
    public GitLabPage<GitLabWorkItemsLinkedResource> listWorkItemsLinkedResources(
            final String id,
            final long workItemIid,
            final GitLabProjectWorkItemsListWorkItemsLinkedResourcesFilter filter)
            throws IOException {
        return listWorkItemsLinkedResources(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List work items linked resources ({@code GET /projects/{id}/-/work_items/{work_item_iid}/linked_resources}).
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
    public GitLabPage<GitLabWorkItemsLinkedResource> listWorkItemsLinkedResources(
            final String id,
            final long workItemIid,
            final GitLabProjectWorkItemsListWorkItemsLinkedResourcesFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_WORK_ITEMS_LINKED_RESOURCES,
                filter.toQueryParameters(),
                request,
                WORK_ITEMS_LINKED_RESOURCE_SPEC,
                id,
                workItemIid);
    }

    /**
     * List work items linked items ({@code GET /projects/{id}/-/work_items/{work_item_iid}/linked_items}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemsLinkedWorkItem> listWorkItemsLinkedItems(final String id, final long workItemIid)
            throws IOException {
        return listWorkItemsLinkedItems(
                id,
                workItemIid,
                GitLabProjectWorkItemsListWorkItemsLinkedItemsFilter.empty(),
                GitLabPageRequest.byPage());
    }

    /**
     * List work items linked items ({@code GET /projects/{id}/-/work_items/{work_item_iid}/linked_items}).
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
    public GitLabPage<GitLabWorkItemsLinkedWorkItem> listWorkItemsLinkedItems(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listWorkItemsLinkedItems(
                id, workItemIid, GitLabProjectWorkItemsListWorkItemsLinkedItemsFilter.empty(), request);
    }

    /**
     * List work items linked items ({@code GET /projects/{id}/-/work_items/{work_item_iid}/linked_items}).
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
    public GitLabPage<GitLabWorkItemsLinkedWorkItem> listWorkItemsLinkedItems(
            final String id, final long workItemIid, final GitLabProjectWorkItemsListWorkItemsLinkedItemsFilter filter)
            throws IOException {
        return listWorkItemsLinkedItems(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List work items linked items ({@code GET /projects/{id}/-/work_items/{work_item_iid}/linked_items}).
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
    public GitLabPage<GitLabWorkItemsLinkedWorkItem> listWorkItemsLinkedItems(
            final String id,
            final long workItemIid,
            final GitLabProjectWorkItemsListWorkItemsLinkedItemsFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_WORK_ITEMS_LINKED_ITEMS,
                filter.toQueryParameters(),
                request,
                WORK_ITEMS_LINKED_WORK_ITEM_SPEC,
                id,
                workItemIid);
    }

    /**
     * List work items children ({@code GET /projects/{id}/-/work_items/{work_item_iid}/children}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemBasic> listWorkItemsChildren(final String id, final long workItemIid)
            throws IOException {
        return listWorkItemsChildren(
                id, workItemIid, GitLabProjectWorkItemsListWorkItemsChildrenFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List work items children ({@code GET /projects/{id}/-/work_items/{work_item_iid}/children}).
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
    public GitLabPage<GitLabWorkItemBasic> listWorkItemsChildren(
            final String id, final long workItemIid, final GitLabPageRequest request) throws IOException {
        return listWorkItemsChildren(
                id, workItemIid, GitLabProjectWorkItemsListWorkItemsChildrenFilter.empty(), request);
    }

    /**
     * List work items children ({@code GET /projects/{id}/-/work_items/{work_item_iid}/children}).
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
    public GitLabPage<GitLabWorkItemBasic> listWorkItemsChildren(
            final String id, final long workItemIid, final GitLabProjectWorkItemsListWorkItemsChildrenFilter filter)
            throws IOException {
        return listWorkItemsChildren(id, workItemIid, filter, GitLabPageRequest.byPage());
    }

    /**
     * List work items children ({@code GET /projects/{id}/-/work_items/{work_item_iid}/children}).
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
    public GitLabPage<GitLabWorkItemBasic> listWorkItemsChildren(
            final String id,
            final long workItemIid,
            final GitLabProjectWorkItemsListWorkItemsChildrenFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_WORK_ITEMS_CHILDREN, filter.toQueryParameters(), request, WORK_ITEM_BASIC_SPEC, id, workItemIid);
    }

    /**
     * Create work items children ({@code POST /projects/{id}/-/work_items/{work_item_iid}/children/{child_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param childId the child id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabWorkItemBasic createWorkItemsChildren(final String id, final long workItemIid, final long childId)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(post(CREATE_WORK_ITEMS_CHILDREN, id, workItemIid, childId), GitLabWorkItemBasic.class);
    }

    /**
     * Update work items children ({@code PUT /projects/{id}/-/work_items/{work_item_iid}/children/{child_id}}).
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
    public GitLabWorkItemBasic updateWorkItemsChildren(
            final String id,
            final long workItemIid,
            final long childId,
            final GitLabProjectWorkItemsUpdateWorkItemsChildrenPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(CREATE_WORK_ITEMS_CHILDREN, id, workItemIid, childId), payload),
                GitLabWorkItemBasic.class);
    }

    /**
     * Update work items children ({@code PUT /projects/{id}/-/work_items/{work_item_iid}/children/{child_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param childId the child id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabWorkItemBasic updateWorkItemsChildren(final String id, final long workItemIid, final long childId)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(put(CREATE_WORK_ITEMS_CHILDREN, id, workItemIid, childId), GitLabWorkItemBasic.class);
    }

    /**
     * Delete work items children ({@code DELETE /projects/{id}/-/work_items/{work_item_iid}/children/{child_id}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @param childId the child id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void deleteWorkItemsChildren(final String id, final long workItemIid, final long childId)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(delete(CREATE_WORK_ITEMS_CHILDREN, id, workItemIid, childId));
    }

    /**
     * Get work item ({@code GET /projects/{id}/-/work_items/{work_item_iid}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabWorkItemBasic> getWorkItem(final String id, final long workItemIid) throws IOException {
        return getWorkItem(id, workItemIid, GitLabProjectWorkItemsGetWorkItemFilter.empty());
    }

    /**
     * Get work item ({@code GET /projects/{id}/-/work_items/{work_item_iid}}).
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
    public Optional<GitLabWorkItemBasic> getWorkItem(
            final String id, final long workItemIid, final GitLabProjectWorkItemsGetWorkItemFilter filter)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        return caller.find(
                get(GET_WORK_ITEM, id, workItemIid).withQuery(filter.toQueryParameters()), GitLabWorkItemBasic.class);
    }

    /**
     * Update work item ({@code PATCH /projects/{id}/-/work_items/{work_item_iid}}).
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
    public GitLabWorkItemBasic updateWorkItem(
            final String id, final long workItemIid, final GitLabProjectWorkItemsUpdateWorkItemPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(patch(GET_WORK_ITEM, id, workItemIid), payload), GitLabWorkItemBasic.class);
    }

    /**
     * Update work item ({@code PATCH /projects/{id}/-/work_items/{work_item_iid}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabWorkItemBasic updateWorkItem(final String id, final long workItemIid) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(patch(GET_WORK_ITEM, id, workItemIid), GitLabWorkItemBasic.class);
    }

    /**
     * Delete work item ({@code DELETE /projects/{id}/-/work_items/{work_item_iid}}).
     *
     * @param id the id
     * @param workItemIid the work item iid
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void deleteWorkItem(final String id, final long workItemIid) throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(delete(GET_WORK_ITEM, id, workItemIid));
    }

    /**
     * List work items ({@code GET /projects/{id}/-/work_items}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemBasic> listWorkItems(final String id) throws IOException {
        return listWorkItems(id, GitLabProjectWorkItemsListWorkItemsFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List work items ({@code GET /projects/{id}/-/work_items}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemBasic> listWorkItems(final String id, final GitLabPageRequest request)
            throws IOException {
        return listWorkItems(id, GitLabProjectWorkItemsListWorkItemsFilter.empty(), request);
    }

    /**
     * List work items ({@code GET /projects/{id}/-/work_items}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabWorkItemBasic> listWorkItems(
            final String id, final GitLabProjectWorkItemsListWorkItemsFilter filter) throws IOException {
        return listWorkItems(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List work items ({@code GET /projects/{id}/-/work_items}).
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
    public GitLabPage<GitLabWorkItemBasic> listWorkItems(
            final String id, final GitLabProjectWorkItemsListWorkItemsFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_WORK_ITEMS, filter.toQueryParameters(), request, WORK_ITEM_BASIC_SPEC, id);
    }

    /**
     * Create work item ({@code POST /projects/{id}/-/work_items}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabWorkItemBasic createWorkItem(
            final String id, final GitLabProjectWorkItemsCreateWorkItemPayload payload) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST_WORK_ITEMS, id), payload), GitLabWorkItemBasic.class);
    }
}
