package io.github.piotr_janczukowicz.gitlab.api.agents;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabClusterAgent;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectAgentsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectAgentsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectAgentsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectAgentsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectAgentsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listUrlConfigurations_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/url_configurations",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabClusterAgentUrlConfiguration.class, "cluster-agent-url-configuration.json")
                        + "]"));

        final List<GitLabClusterAgentUrlConfiguration> result =
                call(api -> api.listUrlConfigurations("group/sub/project", 3_000_000_000L));

        assertThat(result).containsExactly(AgentsCatalogFixtures.clusterAgentUrlConfiguration());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/url_configurations");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/url_configurations");
    }

    @Test
    void createUrlConfiguration_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/url_configurations",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabClusterAgentUrlConfiguration.class, "cluster-agent-url-configuration.json")));

        final GitLabClusterAgentUrlConfiguration result = call(api -> api.createUrlConfiguration(
                "group/sub/project",
                3_000_000_000L,
                AgentsCatalogFixtures.projectAgentsCreateUrlConfigurationPayload()));

        assertThat(result).isEqualTo(AgentsCatalogFixtures.clusterAgentUrlConfiguration());
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/url_configurations");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/url_configurations",
                GitLabApiStubSupport.json(AgentsCatalogFixtures.projectAgentsCreateUrlConfigurationPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/url_configurations",
                "Content-Type",
                "application/json");
    }

    @Test
    void createUrlConfiguration_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/url_configurations",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectAgentsApi, Object> request = api -> api.createUrlConfiguration(
                "group/sub/project",
                3_000_000_000L,
                AgentsCatalogFixtures.projectAgentsCreateUrlConfigurationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/url_configurations");
    }

    @Test
    void getUrlConfiguration_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/url_configurations/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabClusterAgentUrlConfiguration.class, "cluster-agent-url-configuration.json")));

        final Optional<GitLabClusterAgentUrlConfiguration> result =
                call(api -> api.getUrlConfiguration("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(AgentsCatalogFixtures.clusterAgentUrlConfiguration());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/url_configurations/3000000000");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/url_configurations/3000000000");
    }

    @Test
    void getUrlConfiguration_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/url_configurations/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabClusterAgentUrlConfiguration> result =
                call(api -> api.getUrlConfiguration("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/url_configurations/3000000000");
    }

    @Test
    void deleteUrlConfiguration_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/url_configurations/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteUrlConfiguration("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/url_configurations/3000000000");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/url_configurations/3000000000");
    }

    @Test
    void deleteUrlConfiguration_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/url_configurations/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectAgentsApi> request =
                api -> api.deleteUrlConfiguration("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/url_configurations/3000000000");
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabClusterAgent.class, "cluster-agent.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabClusterAgent.class, "cluster-agent.json") + "]"));

        final List<GitLabClusterAgent> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.clusterAgent(), CommonCatalogFixtures.clusterAgent());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabClusterAgent.class, "cluster-agent.json")));

        final GitLabClusterAgent result =
                call(api -> api.create("group/sub/project", AgentsCatalogFixtures.projectAgentsCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.clusterAgent());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents",
                GitLabApiStubSupport.json(AgentsCatalogFixtures.projectAgentsCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectAgentsApi, Object> request =
                api -> api.create("group/sub/project", AgentsCatalogFixtures.projectAgentsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabClusterAgent.class, "cluster-agent.json")));

        final Optional<GitLabClusterAgent> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.clusterAgent());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabClusterAgent> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectAgentsApi> request = api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000");
    }

    @Test
    void listTokens_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/tokens",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabClusterAgentTokenBasic.class, "cluster-agent-token-basic.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/tokens?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabClusterAgentTokenBasic.class, "cluster-agent-token-basic.json")
                                + "]"));

        final List<GitLabClusterAgentTokenBasic> items =
                call(api -> api.listTokens("group/sub/project", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        AgentsCatalogFixtures.clusterAgentTokenBasic(), AgentsCatalogFixtures.clusterAgentTokenBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/tokens", 2);
    }

    @Test
    void createToken_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/tokens",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabClusterAgentTokenWithToken.class, "cluster-agent-token-with-token.json")));

        final GitLabClusterAgentTokenWithToken result = call(api -> api.createToken(
                "group/sub/project", 3_000_000_000L, AgentsCatalogFixtures.projectAgentsCreateTokenPayload()));

        assertThat(result).isEqualTo(AgentsCatalogFixtures.clusterAgentTokenWithToken());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/tokens");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/tokens",
                GitLabApiStubSupport.json(AgentsCatalogFixtures.projectAgentsCreateTokenPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/tokens",
                "Content-Type",
                "application/json");
    }

    @Test
    void createToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/tokens",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectAgentsApi, Object> request = api -> api.createToken(
                "group/sub/project", 3_000_000_000L, AgentsCatalogFixtures.projectAgentsCreateTokenPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/tokens");
    }

    @Test
    void getToken_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/tokens/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabClusterAgentToken.class, "cluster-agent-token.json")));

        final Optional<GitLabClusterAgentToken> result =
                call(api -> api.getToken("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(AgentsCatalogFixtures.clusterAgentToken());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/tokens/3000000000");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/tokens/3000000000");
    }

    @Test
    void getToken_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/tokens/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabClusterAgentToken> result =
                call(api -> api.getToken("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/tokens/3000000000");
    }

    @Test
    void deleteToken_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/tokens/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteToken("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/tokens/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/tokens/3000000000");
    }

    @Test
    void deleteToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/tokens/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectAgentsApi> request =
                api -> api.deleteToken("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/cluster_agents/3000000000/tokens/3000000000");
    }
}
