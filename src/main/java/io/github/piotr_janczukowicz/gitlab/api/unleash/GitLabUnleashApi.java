package io.github.piotr_janczukowicz.gitlab.api.unleash;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class GitLabUnleashApi extends GitLabResourceApi {
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_PROJECTID = "projectId";
    private static final PathTemplate CALL = PathTemplate.of("/feature_flags/unleash/{project_id}");
    private static final PathTemplate GET_FEATURES = PathTemplate.of("/feature_flags/unleash/{project_id}/features");
    private static final PathTemplate GET_CLIENT_FEATURES =
            PathTemplate.of("/feature_flags/unleash/{project_id}/client/features");
    private static final PathTemplate REGISTER_CLIENT =
            PathTemplate.of("/feature_flags/unleash/{project_id}/client/register");
    private static final PathTemplate CREATE_CLIENT_METRIC =
            PathTemplate.of("/feature_flags/unleash/{project_id}/client/metrics");

    public GitLabUnleashApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Call ({@code GET /feature_flags/unleash/{project_id}}).
     *
     * @param projectId the project id
     * @throws IllegalArgumentException if {@code projectId} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void call(final String projectId) throws IOException {
        call(projectId, GitLabUnleashCallFilter.empty());
    }

    /**
     * Call ({@code GET /feature_flags/unleash/{project_id}}).
     *
     * @param projectId the project id
     * @param filter the optional query parameters
     * @throws IllegalArgumentException if {@code projectId} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void call(final String projectId, final GitLabUnleashCallFilter filter) throws IOException {
        requireNotBlank(projectId, PARAM_PROJECTID);
        requireNonNull(filter, PARAM_FILTER);
        caller.send(get(CALL, projectId).withQuery(filter.toQueryParameters()));
    }

    /**
     * Get features ({@code GET /feature_flags/unleash/{project_id}/features}).
     *
     * @param projectId the project id
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code projectId} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public Optional<GitLabUnleashClientFeatureFlags> getFeatures(final String projectId) throws IOException {
        return getFeatures(projectId, GitLabUnleashGetFeaturesFilter.empty());
    }

    /**
     * Get features ({@code GET /feature_flags/unleash/{project_id}/features}).
     *
     * @param projectId the project id
     * @param filter the optional query parameters
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code projectId} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public Optional<GitLabUnleashClientFeatureFlags> getFeatures(
            final String projectId, final GitLabUnleashGetFeaturesFilter filter) throws IOException {
        requireNotBlank(projectId, PARAM_PROJECTID);
        requireNonNull(filter, PARAM_FILTER);
        return caller.find(
                get(GET_FEATURES, projectId).withQuery(filter.toQueryParameters()),
                GitLabUnleashClientFeatureFlags.class);
    }

    /**
     * Get client features ({@code GET /feature_flags/unleash/{project_id}/client/features}).
     *
     * @param projectId the project id
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code projectId} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabUnleashClientFeatureFlags> getClientFeatures(final String projectId) throws IOException {
        return getClientFeatures(projectId, GitLabUnleashGetClientFeaturesFilter.empty());
    }

    /**
     * Get client features ({@code GET /feature_flags/unleash/{project_id}/client/features}).
     *
     * @param projectId the project id
     * @param filter the optional query parameters
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code projectId} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabUnleashClientFeatureFlags> getClientFeatures(
            final String projectId, final GitLabUnleashGetClientFeaturesFilter filter) throws IOException {
        requireNotBlank(projectId, PARAM_PROJECTID);
        requireNonNull(filter, PARAM_FILTER);
        return caller.find(
                get(GET_CLIENT_FEATURES, projectId).withQuery(filter.toQueryParameters()),
                GitLabUnleashClientFeatureFlags.class);
    }

    /**
     * Register client ({@code POST /feature_flags/unleash/{project_id}/client/register}).
     *
     * @param projectId the project id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code projectId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void registerClient(final String projectId, final GitLabUnleashRegisterClientPayload payload)
            throws IOException {
        requireNotBlank(projectId, PARAM_PROJECTID);
        requireNonNull(payload, "payload");
        caller.send(caller.json(post(REGISTER_CLIENT, projectId), payload));
    }

    /**
     * Register client ({@code POST /feature_flags/unleash/{project_id}/client/register}).
     *
     * @param projectId the project id
     * @throws IllegalArgumentException if {@code projectId} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void registerClient(final String projectId) throws IOException {
        requireNotBlank(projectId, PARAM_PROJECTID);
        caller.send(post(REGISTER_CLIENT, projectId));
    }

    /**
     * Create client metric ({@code POST /feature_flags/unleash/{project_id}/client/metrics}).
     *
     * @param projectId the project id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code projectId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void createClientMetric(final String projectId, final GitLabUnleashCreateClientMetricPayload payload)
            throws IOException {
        requireNotBlank(projectId, PARAM_PROJECTID);
        requireNonNull(payload, "payload");
        caller.send(caller.json(post(CREATE_CLIENT_METRIC, projectId), payload));
    }

    /**
     * Create client metric ({@code POST /feature_flags/unleash/{project_id}/client/metrics}).
     *
     * @param projectId the project id
     * @throws IllegalArgumentException if {@code projectId} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void createClientMetric(final String projectId) throws IOException {
        requireNotBlank(projectId, PARAM_PROJECTID);
        caller.send(post(CREATE_CLIENT_METRIC, projectId));
    }
}
