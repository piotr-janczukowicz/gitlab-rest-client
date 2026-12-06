package io.github.piotr_janczukowicz.gitlab.api.projectsecuritysettings;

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

public final class GitLabProjectSecuritySettingsApi extends GitLabResourceApi {
    private static final String PARAM_ID = "id";
    private static final PathTemplate CALL = PathTemplate.of("/projects/{id}/security_settings");

    public GitLabProjectSecuritySettingsApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Call ({@code GET /projects/{id}/security_settings}).
     *
     * @param id the id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public void call(final String id) throws IOException {
        requireTier(GitLabTier.ULTIMATE, "getApiV4ProjectsIdSecuritySettings");
        requireNotBlank(id, PARAM_ID);
        caller.send(get(CALL, id));
    }

    /**
     * Update ({@code PUT /projects/{id}/security_settings}).
     *
     * @param id the id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public void update(final String id, final GitLabProjectSecuritySettingsUpdatePayload payload) throws IOException {
        requireTier(GitLabTier.ULTIMATE, "putApiV4ProjectsIdSecuritySettings");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, "payload");
        caller.send(caller.json(put(CALL, id), payload));
    }

    /**
     * Update ({@code PUT /projects/{id}/security_settings}).
     *
     * @param id the id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public void update(final String id) throws IOException {
        requireTier(GitLabTier.ULTIMATE, "putApiV4ProjectsIdSecuritySettings");
        requireNotBlank(id, PARAM_ID);
        caller.send(put(CALL, id));
    }
}
