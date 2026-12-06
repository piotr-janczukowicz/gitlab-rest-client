package io.github.piotr_janczukowicz.gitlab.api.grouppushrules;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabGroupPushRulesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGroupPushRulesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGroupPushRulesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabGroupPushRulesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabGroupPushRulesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/push_rule",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupPushRule.class, "group-push-rule.json")));

        final GitLabGroupPushRule result = call(api -> api.get("group/sub/project"));

        assertThat(result).isEqualTo(GroupPushRulesCatalogFixtures.groupPushRule());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/push_rule");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/push_rule");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/groups/group%2Fsub%2Fproject/push_rule", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupPushRulesApi, Object> request = api -> api.get("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/push_rule");
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/push_rule",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupPushRule.class, "group-push-rule.json")));

        final GitLabGroupPushRule result = call(
                api -> api.create("group/sub/project", GroupPushRulesCatalogFixtures.groupPushRulesCreatePayload()));

        assertThat(result).isEqualTo(GroupPushRulesCatalogFixtures.groupPushRule());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/push_rule");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/push_rule",
                GitLabApiStubSupport.json(GroupPushRulesCatalogFixtures.groupPushRulesCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/groups/group%2Fsub%2Fproject/push_rule", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/push_rule", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupPushRulesApi, Object> request =
                api -> api.create("group/sub/project", GroupPushRulesCatalogFixtures.groupPushRulesCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/push_rule");
    }

    @Test
    void createWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/push_rule",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupPushRule.class, "group-push-rule.json")));

        final GitLabGroupPushRule result = call(api -> api.create("group/sub/project"));

        assertThat(result).isEqualTo(GroupPushRulesCatalogFixtures.groupPushRule());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/push_rule");
        HTTP.verifyAbsentBody(POST, "/api/v4/groups/group%2Fsub%2Fproject/push_rule");
    }

    @Test
    void createWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/push_rule", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupPushRulesApi, Object> request = api -> api.create("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/push_rule");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/push_rule",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupPushRule.class, "group-push-rule.json")));

        final GitLabGroupPushRule result = call(
                api -> api.update("group/sub/project", GroupPushRulesCatalogFixtures.groupPushRulesUpdatePayload()));

        assertThat(result).isEqualTo(GroupPushRulesCatalogFixtures.groupPushRule());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/push_rule");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/push_rule",
                GitLabApiStubSupport.json(GroupPushRulesCatalogFixtures.groupPushRulesUpdatePayload()));
        HTTP.verifyHeader(PUT, "/api/v4/groups/group%2Fsub%2Fproject/push_rule", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/push_rule", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupPushRulesApi, Object> request =
                api -> api.update("group/sub/project", GroupPushRulesCatalogFixtures.groupPushRulesUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/push_rule");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/push_rule",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupPushRule.class, "group-push-rule.json")));

        final GitLabGroupPushRule result = call(api -> api.update("group/sub/project"));

        assertThat(result).isEqualTo(GroupPushRulesCatalogFixtures.groupPushRule());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/push_rule");
        HTTP.verifyAbsentBody(PUT, "/api/v4/groups/group%2Fsub%2Fproject/push_rule");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/push_rule", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupPushRulesApi, Object> request = api -> api.update("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/push_rule");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/push_rule", GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project"));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/push_rule");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/push_rule");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/push_rule", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupPushRulesApi> request = api -> api.delete("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/push_rule");
    }
}
