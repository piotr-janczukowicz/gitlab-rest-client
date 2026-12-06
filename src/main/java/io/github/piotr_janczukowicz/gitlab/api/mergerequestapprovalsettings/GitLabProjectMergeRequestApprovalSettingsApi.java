package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovalsettings;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
import io.github.piotr_janczukowicz.gitlab.client.RequiresTier;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabTierException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitLabProjectMergeRequestApprovalSettingsApi extends GitLabResourceApi {
    private static final String PARAM_ID = "id";
    private static final PathTemplate GET = PathTemplate.of("/projects/{id}/merge_request_approval_setting");

    public GitLabProjectMergeRequestApprovalSettingsApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Get ({@code GET /projects/{id}/merge_request_approval_setting}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabMergeRequestApprovalSetting get(final String id) throws IOException {
        requireTier(GitLabTier.PREMIUM, "getApiV4ProjectsIdMergeRequestApprovalSetting");
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(get(GET, id), GitLabMergeRequestApprovalSetting.class);
    }

    /**
     * Update ({@code PUT /projects/{id}/merge_request_approval_setting}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabMergeRequestApprovalSetting update(
            final String id, final GitLabProjectMergeRequestApprovalSettingsUpdatePayload payload) throws IOException {
        requireTier(GitLabTier.PREMIUM, "putApiV4ProjectsIdMergeRequestApprovalSetting");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(put(GET, id), payload), GitLabMergeRequestApprovalSetting.class);
    }

    /**
     * Update ({@code PUT /projects/{id}/merge_request_approval_setting}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabMergeRequestApprovalSetting update(final String id) throws IOException {
        requireTier(GitLabTier.PREMIUM, "putApiV4ProjectsIdMergeRequestApprovalSetting");
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(put(GET, id), GitLabMergeRequestApprovalSetting.class);
    }
}
