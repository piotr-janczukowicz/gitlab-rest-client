package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIntegration;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIntegrationBasic;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
import io.github.piotr_janczukowicz.gitlab.client.RequiresTier;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabTierException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public final class GitLabGroupIntegrationsApi extends GitLabResourceApi {
    private static final String PARAM_ID = "id";
    private static final String PARAM_PAYLOAD = "payload";
    private static final PathTemplate LIST = PathTemplate.of("/groups/{id}/integrations");
    private static final PathTemplate APPLE_APP_STORE = PathTemplate.of("/groups/{id}/integrations/apple-app-store");
    private static final PathTemplate ASANA = PathTemplate.of("/groups/{id}/integrations/asana");
    private static final PathTemplate ASSEMBLA = PathTemplate.of("/groups/{id}/integrations/assembla");
    private static final PathTemplate BAMBOO = PathTemplate.of("/groups/{id}/integrations/bamboo");
    private static final PathTemplate BUGZILLA = PathTemplate.of("/groups/{id}/integrations/bugzilla");
    private static final PathTemplate BUILDKITE = PathTemplate.of("/groups/{id}/integrations/buildkite");
    private static final PathTemplate CAMPFIRE = PathTemplate.of("/groups/{id}/integrations/campfire");
    private static final PathTemplate CONFLUENCE = PathTemplate.of("/groups/{id}/integrations/confluence");
    private static final PathTemplate CUSTOM_ISSUE_TRACKER =
            PathTemplate.of("/groups/{id}/integrations/custom-issue-tracker");
    private static final PathTemplate DATADOG = PathTemplate.of("/groups/{id}/integrations/datadog");
    private static final PathTemplate DIFFBLUE_COVER = PathTemplate.of("/groups/{id}/integrations/diffblue-cover");
    private static final PathTemplate DISCORD = PathTemplate.of("/groups/{id}/integrations/discord");
    private static final PathTemplate DRONE_CI = PathTemplate.of("/groups/{id}/integrations/drone-ci");
    private static final PathTemplate EMAILS_ON_PUSH = PathTemplate.of("/groups/{id}/integrations/emails-on-push");
    private static final PathTemplate EXTERNAL_WIKI = PathTemplate.of("/groups/{id}/integrations/external-wiki");
    private static final PathTemplate GITLAB_SLACK_APPLICATION =
            PathTemplate.of("/groups/{id}/integrations/gitlab-slack-application");
    private static final PathTemplate GOOGLE_PLAY = PathTemplate.of("/groups/{id}/integrations/google-play");
    private static final PathTemplate HANGOUTS_CHAT = PathTemplate.of("/groups/{id}/integrations/hangouts-chat");
    private static final PathTemplate HARBOR = PathTemplate.of("/groups/{id}/integrations/harbor");
    private static final PathTemplate IRKER = PathTemplate.of("/groups/{id}/integrations/irker");
    private static final PathTemplate JENKINS = PathTemplate.of("/groups/{id}/integrations/jenkins");
    private static final PathTemplate JIRA = PathTemplate.of("/groups/{id}/integrations/jira");
    private static final PathTemplate JIRA_CLOUD_APP = PathTemplate.of("/groups/{id}/integrations/jira-cloud-app");
    private static final PathTemplate LINEAR = PathTemplate.of("/groups/{id}/integrations/linear");
    private static final PathTemplate MATRIX = PathTemplate.of("/groups/{id}/integrations/matrix");
    private static final PathTemplate MATTERMOST_SLASH_COMMANDS =
            PathTemplate.of("/groups/{id}/integrations/mattermost-slash-commands");
    private static final PathTemplate PACKAGIST = PathTemplate.of("/groups/{id}/integrations/packagist");
    private static final PathTemplate PHORGE = PathTemplate.of("/groups/{id}/integrations/phorge");
    private static final PathTemplate PIPELINES_EMAIL = PathTemplate.of("/groups/{id}/integrations/pipelines-email");
    private static final PathTemplate PIVOTALTRACKER = PathTemplate.of("/groups/{id}/integrations/pivotaltracker");
    private static final PathTemplate PUMBLE = PathTemplate.of("/groups/{id}/integrations/pumble");
    private static final PathTemplate PUSHOVER = PathTemplate.of("/groups/{id}/integrations/pushover");
    private static final PathTemplate REDMINE = PathTemplate.of("/groups/{id}/integrations/redmine");
    private static final PathTemplate EWM = PathTemplate.of("/groups/{id}/integrations/ewm");
    private static final PathTemplate YOUTRACK = PathTemplate.of("/groups/{id}/integrations/youtrack");
    private static final PathTemplate CLICKUP = PathTemplate.of("/groups/{id}/integrations/clickup");
    private static final PathTemplate SLACK = PathTemplate.of("/groups/{id}/integrations/slack");
    private static final PathTemplate MICROSOFT_TEAMS = PathTemplate.of("/groups/{id}/integrations/microsoft-teams");
    private static final PathTemplate MATTERMOST = PathTemplate.of("/groups/{id}/integrations/mattermost");
    private static final PathTemplate TEAMCITY = PathTemplate.of("/groups/{id}/integrations/teamcity");
    private static final PathTemplate TELEGRAM = PathTemplate.of("/groups/{id}/integrations/telegram");
    private static final PathTemplate UNIFY_CIRCUIT = PathTemplate.of("/groups/{id}/integrations/unify-circuit");
    private static final PathTemplate WEBEX_TEAMS = PathTemplate.of("/groups/{id}/integrations/webex-teams");
    private static final PathTemplate ZENTAO = PathTemplate.of("/groups/{id}/integrations/zentao");
    private static final PathTemplate SQUASH_TM = PathTemplate.of("/groups/{id}/integrations/squash-tm");
    private static final PathTemplate GITHUB = PathTemplate.of("/groups/{id}/integrations/github");
    private static final PathTemplate GIT_GUARDIAN = PathTemplate.of("/groups/{id}/integrations/git-guardian");
    private static final PathTemplate GOOGLE_CLOUD_PLATFORM_ARTIFACT_REGISTRY =
            PathTemplate.of("/groups/{id}/integrations/google-cloud-platform-artifact-registry");
    private static final PathTemplate GOOGLE_CLOUD_PLATFORM_WORKLOAD_IDENTITY =
            PathTemplate.of("/groups/{id}/integrations/google-cloud-platform-workload-identity-federation");
    private static final PathTemplate WORKDAY = PathTemplate.of("/groups/{id}/integrations/workday");
    private static final PathTemplate MOCK_CI = PathTemplate.of("/groups/{id}/integrations/mock-ci");
    private static final PathTemplate MOCK_MONITORING = PathTemplate.of("/groups/{id}/integrations/mock-monitoring");
    private static final PathTemplate GET = PathTemplate.of("/groups/{id}/integrations/{slug}");
    private static final JsonType<List<GitLabIntegrationBasic>> INTEGRATION_BASIC_LIST_TYPE =
            JsonTypes.listOf(GitLabIntegrationBasic.class);

    public GitLabGroupIntegrationsApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * List ({@code GET /groups/{id}/integrations}).
     *
     * @param id the id
     * @return the items
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public List<GitLabIntegrationBasic> list(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(get(LIST, id), INTEGRATION_BASIC_LIST_TYPE);
    }

    /**
     * Apple app store ({@code PUT /groups/{id}/integrations/apple-app-store}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration appleAppStore(final String id, final GitLabGroupIntegrationsAppleAppStorePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(APPLE_APP_STORE, id), payload), GitLabIntegration.class);
    }

    /**
     * Asana ({@code PUT /groups/{id}/integrations/asana}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration asana(final String id, final GitLabGroupIntegrationsAsanaPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(ASANA, id), payload), GitLabIntegration.class);
    }

    /**
     * Assembla ({@code PUT /groups/{id}/integrations/assembla}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration assembla(final String id, final GitLabGroupIntegrationsAssemblaPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(ASSEMBLA, id), payload), GitLabIntegration.class);
    }

    /**
     * Bamboo ({@code PUT /groups/{id}/integrations/bamboo}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration bamboo(final String id, final GitLabGroupIntegrationsBambooPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(BAMBOO, id), payload), GitLabIntegration.class);
    }

    /**
     * Bugzilla ({@code PUT /groups/{id}/integrations/bugzilla}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration bugzilla(final String id, final GitLabGroupIntegrationsBugzillaPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(BUGZILLA, id), payload), GitLabIntegration.class);
    }

    /**
     * Buildkite ({@code PUT /groups/{id}/integrations/buildkite}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration buildkite(final String id, final GitLabGroupIntegrationsBuildkitePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(BUILDKITE, id), payload), GitLabIntegration.class);
    }

    /**
     * Campfire ({@code PUT /groups/{id}/integrations/campfire}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration campfire(final String id, final GitLabGroupIntegrationsCampfirePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(CAMPFIRE, id), payload), GitLabIntegration.class);
    }

    /**
     * Confluence ({@code PUT /groups/{id}/integrations/confluence}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration confluence(final String id, final GitLabGroupIntegrationsConfluencePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(CONFLUENCE, id), payload), GitLabIntegration.class);
    }

    /**
     * Custom issue tracker ({@code PUT /groups/{id}/integrations/custom-issue-tracker}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration customIssueTracker(
            final String id, final GitLabGroupIntegrationsCustomIssueTrackerPayload payload) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(CUSTOM_ISSUE_TRACKER, id), payload), GitLabIntegration.class);
    }

    /**
     * Datadog ({@code PUT /groups/{id}/integrations/datadog}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration datadog(final String id, final GitLabGroupIntegrationsDatadogPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(DATADOG, id), payload), GitLabIntegration.class);
    }

    /**
     * Diffblue cover ({@code PUT /groups/{id}/integrations/diffblue-cover}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration diffblueCover(final String id, final GitLabGroupIntegrationsDiffblueCoverPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(DIFFBLUE_COVER, id), payload), GitLabIntegration.class);
    }

    /**
     * Discord ({@code PUT /groups/{id}/integrations/discord}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration discord(final String id, final GitLabGroupIntegrationsDiscordPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(DISCORD, id), payload), GitLabIntegration.class);
    }

    /**
     * Drone ci ({@code PUT /groups/{id}/integrations/drone-ci}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration droneCi(final String id, final GitLabGroupIntegrationsDroneCiPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(DRONE_CI, id), payload), GitLabIntegration.class);
    }

    /**
     * Emails on push ({@code PUT /groups/{id}/integrations/emails-on-push}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration emailsOnPush(final String id, final GitLabGroupIntegrationsEmailsOnPushPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(EMAILS_ON_PUSH, id), payload), GitLabIntegration.class);
    }

    /**
     * External wiki ({@code PUT /groups/{id}/integrations/external-wiki}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration externalWiki(final String id, final GitLabGroupIntegrationsExternalWikiPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(EXTERNAL_WIKI, id), payload), GitLabIntegration.class);
    }

    /**
     * Gitlab slack application ({@code PUT /groups/{id}/integrations/gitlab-slack-application}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration gitlabSlackApplication(
            final String id, final GitLabGroupIntegrationsGitlabSlackApplicationPayload payload) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(GITLAB_SLACK_APPLICATION, id), payload), GitLabIntegration.class);
    }

    /**
     * Gitlab slack application ({@code PUT /groups/{id}/integrations/gitlab-slack-application}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration gitlabSlackApplication(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(put(GITLAB_SLACK_APPLICATION, id), GitLabIntegration.class);
    }

    /**
     * Google play ({@code PUT /groups/{id}/integrations/google-play}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration googlePlay(final String id, final GitLabGroupIntegrationsGooglePlayPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(GOOGLE_PLAY, id), payload), GitLabIntegration.class);
    }

    /**
     * Hangouts chat ({@code PUT /groups/{id}/integrations/hangouts-chat}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration hangoutsChat(final String id, final GitLabGroupIntegrationsHangoutsChatPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(HANGOUTS_CHAT, id), payload), GitLabIntegration.class);
    }

    /**
     * Harbor ({@code PUT /groups/{id}/integrations/harbor}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration harbor(final String id, final GitLabGroupIntegrationsHarborPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(HARBOR, id), payload), GitLabIntegration.class);
    }

    /**
     * Irker ({@code PUT /groups/{id}/integrations/irker}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration irker(final String id, final GitLabGroupIntegrationsIrkerPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(IRKER, id), payload), GitLabIntegration.class);
    }

    /**
     * Jenkins ({@code PUT /groups/{id}/integrations/jenkins}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration jenkins(final String id, final GitLabGroupIntegrationsJenkinsPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(JENKINS, id), payload), GitLabIntegration.class);
    }

    /**
     * Jira ({@code PUT /groups/{id}/integrations/jira}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration jira(final String id, final GitLabGroupIntegrationsJiraPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(JIRA, id), payload), GitLabIntegration.class);
    }

    /**
     * Jira cloud app ({@code PUT /groups/{id}/integrations/jira-cloud-app}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration jiraCloudApp(final String id, final GitLabGroupIntegrationsJiraCloudAppPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(JIRA_CLOUD_APP, id), payload), GitLabIntegration.class);
    }

    /**
     * Jira cloud app ({@code PUT /groups/{id}/integrations/jira-cloud-app}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration jiraCloudApp(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(put(JIRA_CLOUD_APP, id), GitLabIntegration.class);
    }

    /**
     * Linear ({@code PUT /groups/{id}/integrations/linear}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration linear(final String id, final GitLabGroupIntegrationsLinearPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(LINEAR, id), payload), GitLabIntegration.class);
    }

    /**
     * Matrix ({@code PUT /groups/{id}/integrations/matrix}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration matrix(final String id, final GitLabGroupIntegrationsMatrixPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(MATRIX, id), payload), GitLabIntegration.class);
    }

    /**
     * Mattermost slash commands ({@code PUT /groups/{id}/integrations/mattermost-slash-commands}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration mattermostSlashCommands(
            final String id, final GitLabGroupIntegrationsMattermostSlashCommandsPayload payload) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(MATTERMOST_SLASH_COMMANDS, id), payload), GitLabIntegration.class);
    }

    /**
     * Packagist ({@code PUT /groups/{id}/integrations/packagist}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration packagist(final String id, final GitLabGroupIntegrationsPackagistPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(PACKAGIST, id), payload), GitLabIntegration.class);
    }

    /**
     * Phorge ({@code PUT /groups/{id}/integrations/phorge}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration phorge(final String id, final GitLabGroupIntegrationsPhorgePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(PHORGE, id), payload), GitLabIntegration.class);
    }

    /**
     * Pipelines email ({@code PUT /groups/{id}/integrations/pipelines-email}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration pipelinesEmail(final String id, final GitLabGroupIntegrationsPipelinesEmailPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(PIPELINES_EMAIL, id), payload), GitLabIntegration.class);
    }

    /**
     * Pivotaltracker ({@code PUT /groups/{id}/integrations/pivotaltracker}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration pivotaltracker(final String id, final GitLabGroupIntegrationsPivotaltrackerPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(PIVOTALTRACKER, id), payload), GitLabIntegration.class);
    }

    /**
     * Pumble ({@code PUT /groups/{id}/integrations/pumble}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration pumble(final String id, final GitLabGroupIntegrationsPumblePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(PUMBLE, id), payload), GitLabIntegration.class);
    }

    /**
     * Pushover ({@code PUT /groups/{id}/integrations/pushover}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration pushover(final String id, final GitLabGroupIntegrationsPushoverPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(PUSHOVER, id), payload), GitLabIntegration.class);
    }

    /**
     * Redmine ({@code PUT /groups/{id}/integrations/redmine}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration redmine(final String id, final GitLabGroupIntegrationsRedminePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(REDMINE, id), payload), GitLabIntegration.class);
    }

    /**
     * Ewm ({@code PUT /groups/{id}/integrations/ewm}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration ewm(final String id, final GitLabGroupIntegrationsEwmPayload payload) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(EWM, id), payload), GitLabIntegration.class);
    }

    /**
     * Youtrack ({@code PUT /groups/{id}/integrations/youtrack}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration youtrack(final String id, final GitLabGroupIntegrationsYoutrackPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(YOUTRACK, id), payload), GitLabIntegration.class);
    }

    /**
     * Clickup ({@code PUT /groups/{id}/integrations/clickup}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration clickup(final String id, final GitLabGroupIntegrationsClickupPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(CLICKUP, id), payload), GitLabIntegration.class);
    }

    /**
     * Slack ({@code PUT /groups/{id}/integrations/slack}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration slack(final String id, final GitLabGroupIntegrationsSlackPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(SLACK, id), payload), GitLabIntegration.class);
    }

    /**
     * Microsoft teams ({@code PUT /groups/{id}/integrations/microsoft-teams}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration microsoftTeams(final String id, final GitLabGroupIntegrationsMicrosoftTeamsPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(MICROSOFT_TEAMS, id), payload), GitLabIntegration.class);
    }

    /**
     * Mattermost ({@code PUT /groups/{id}/integrations/mattermost}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration mattermost(final String id, final GitLabGroupIntegrationsMattermostPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(MATTERMOST, id), payload), GitLabIntegration.class);
    }

    /**
     * Teamcity ({@code PUT /groups/{id}/integrations/teamcity}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration teamcity(final String id, final GitLabGroupIntegrationsTeamcityPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(TEAMCITY, id), payload), GitLabIntegration.class);
    }

    /**
     * Telegram ({@code PUT /groups/{id}/integrations/telegram}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration telegram(final String id, final GitLabGroupIntegrationsTelegramPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(TELEGRAM, id), payload), GitLabIntegration.class);
    }

    /**
     * Unify circuit ({@code PUT /groups/{id}/integrations/unify-circuit}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration unifyCircuit(final String id, final GitLabGroupIntegrationsUnifyCircuitPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(UNIFY_CIRCUIT, id), payload), GitLabIntegration.class);
    }

    /**
     * Webex teams ({@code PUT /groups/{id}/integrations/webex-teams}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration webexTeams(final String id, final GitLabGroupIntegrationsWebexTeamsPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(WEBEX_TEAMS, id), payload), GitLabIntegration.class);
    }

    /**
     * Zentao ({@code PUT /groups/{id}/integrations/zentao}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration zentao(final String id, final GitLabGroupIntegrationsZentaoPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(ZENTAO, id), payload), GitLabIntegration.class);
    }

    /**
     * Squash tm ({@code PUT /groups/{id}/integrations/squash-tm}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration squashTm(final String id, final GitLabGroupIntegrationsSquashTmPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(SQUASH_TM, id), payload), GitLabIntegration.class);
    }

    /**
     * Github ({@code PUT /groups/{id}/integrations/github}).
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
    public GitLabIntegration github(final String id, final GitLabGroupIntegrationsGithubPayload payload)
            throws IOException {
        requireTier(GitLabTier.PREMIUM, "putApiV4GroupsIdIntegrationsGithub");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(GITHUB, id), payload), GitLabIntegration.class);
    }

    /**
     * Git guardian ({@code PUT /groups/{id}/integrations/git-guardian}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration gitGuardian(final String id, final GitLabGroupIntegrationsGitGuardianPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(GIT_GUARDIAN, id), payload), GitLabIntegration.class);
    }

    /**
     * Google cloud platform artifact registry ({@code PUT
     * /groups/{id}/integrations/google-cloud-platform-artifact-registry}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration googleCloudPlatformArtifactRegistry(
            final String id, final GitLabGroupGoogleCloudArtifactRegistryPayload payload) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GOOGLE_CLOUD_PLATFORM_ARTIFACT_REGISTRY, id), payload), GitLabIntegration.class);
    }

    /**
     * Google cloud platform workload identity federation ({@code PUT
     * /groups/{id}/integrations/google-cloud-platform-workload-identity-federation}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration googleCloudPlatformWorkloadIdentityFederation(
            final String id, final GitLabGroupGoogleCloudWorkloadIdentityFederationPayload payload) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GOOGLE_CLOUD_PLATFORM_WORKLOAD_IDENTITY, id), payload), GitLabIntegration.class);
    }

    /**
     * Workday ({@code PUT /groups/{id}/integrations/workday}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public GitLabIntegration workday(final String id, final GitLabGroupIntegrationsWorkdayPayload payload)
            throws IOException {
        requireTier(GitLabTier.ULTIMATE, "putApiV4GroupsIdIntegrationsWorkday");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(WORKDAY, id), payload), GitLabIntegration.class);
    }

    /**
     * Mock ci ({@code PUT /groups/{id}/integrations/mock-ci}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration mockCi(final String id, final GitLabGroupIntegrationsMockCiPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(MOCK_CI, id), payload), GitLabIntegration.class);
    }

    /**
     * Mock monitoring ({@code PUT /groups/{id}/integrations/mock-monitoring}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration mockMonitoring(final String id, final GitLabGroupIntegrationsMockMonitoringPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(MOCK_MONITORING, id), payload), GitLabIntegration.class);
    }

    /**
     * Mock monitoring ({@code PUT /groups/{id}/integrations/mock-monitoring}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabIntegration mockMonitoring(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(put(MOCK_MONITORING, id), GitLabIntegration.class);
    }

    /**
     * Get ({@code GET /groups/{id}/integrations/{slug}}).
     *
     * @param id the id
     * @param slug the slug
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code slug} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabIntegration> get(final String id, final GitLabGroupIntegrationsGetSlug slug)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(slug, "slug");
        return caller.find(get(GET, id, slug.value()), GitLabIntegration.class);
    }

    /**
     * Delete ({@code DELETE /groups/{id}/integrations/{slug}}).
     *
     * @param id the id
     * @param slug the slug
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code slug} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void delete(final String id, final GitLabGroupIntegrationsDeleteSlug slug) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(slug, "slug");
        caller.send(delete(GET, id, slug.value()));
    }
}
