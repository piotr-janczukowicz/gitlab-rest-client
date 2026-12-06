package io.github.piotr_janczukowicz.gitlab.api.orbit;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabOrbitApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabOrbitApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabOrbitApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void query_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/orbit/query",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabOrbitQueryResponse.class, "orbit-query-response.json")));

        final GitLabOrbitQueryResponse result = call(api -> api.query(OrbitCatalogFixtures.orbitQueryPayload()));

        assertThat(result).isEqualTo(OrbitCatalogFixtures.orbitQueryResponse());
        HTTP.verifyRequested(POST, "/api/v4/orbit/query");
        HTTP.verifyBody(
                POST, "/api/v4/orbit/query", GitLabApiStubSupport.json(OrbitCatalogFixtures.orbitQueryPayload()));
        HTTP.verifyHeader(POST, "/api/v4/orbit/query", "Content-Type", "application/json");
    }

    @Test
    void query_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/orbit/query", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabOrbitApi, Object> request = api -> api.query(OrbitCatalogFixtures.orbitQueryPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/orbit/query");
    }

    @Test
    void createQuery_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/orbit/query/name",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabOrbitQueryResponse.class, "orbit-query-response.json")));

        final GitLabOrbitQueryResponse result =
                call(api -> api.createQuery("name", OrbitCatalogFixtures.orbitCreateQueryPayload()));

        assertThat(result).isEqualTo(OrbitCatalogFixtures.orbitQueryResponse());
        HTTP.verifyRequested(POST, "/api/v4/orbit/query/name");
        HTTP.verifyBody(
                POST,
                "/api/v4/orbit/query/name",
                GitLabApiStubSupport.json(OrbitCatalogFixtures.orbitCreateQueryPayload()));
        HTTP.verifyHeader(POST, "/api/v4/orbit/query/name", "Content-Type", "application/json");
    }

    @Test
    void createQuery_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/orbit/query/name", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabOrbitApi, Object> request =
                api -> api.createQuery("name", OrbitCatalogFixtures.orbitCreateQueryPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/orbit/query/name");
    }

    @Test
    void createQueryWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/orbit/query/name",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabOrbitQueryResponse.class, "orbit-query-response.json")));

        final GitLabOrbitQueryResponse result = call(api -> api.createQuery("name"));

        assertThat(result).isEqualTo(OrbitCatalogFixtures.orbitQueryResponse());
        HTTP.verifyRequested(POST, "/api/v4/orbit/query/name");
        HTTP.verifyAbsentBody(POST, "/api/v4/orbit/query/name");
    }

    @Test
    void createQueryWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/orbit/query/name", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabOrbitApi, Object> request = api -> api.createQuery("name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/orbit/query/name");
    }

    @Test
    void context_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/orbit/context",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabOrbitContext.class, "orbit-context.json")));

        final GitLabOrbitContext result = call(api -> api.context(OrbitCatalogFixtures.orbitContextPayload()));

        assertThat(result).isEqualTo(OrbitCatalogFixtures.orbitContext());
        HTTP.verifyRequested(POST, "/api/v4/orbit/context");
        HTTP.verifyBody(
                POST, "/api/v4/orbit/context", GitLabApiStubSupport.json(OrbitCatalogFixtures.orbitContextPayload()));
        HTTP.verifyHeader(POST, "/api/v4/orbit/context", "Content-Type", "application/json");
    }

    @Test
    void context_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/orbit/context", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabOrbitApi, Object> request =
                api -> api.context(OrbitCatalogFixtures.orbitContextPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/orbit/context");
    }

    @Test
    void getSkills_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/orbit/skills",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabOrbitSkillCollection.class, "orbit-skill-collection.json")));

        final GitLabOrbitSkillCollection result = call(GitLabOrbitApi::getSkills);

        assertThat(result).isEqualTo(OrbitCatalogFixtures.orbitSkillCollection());
        HTTP.verifyRequested(GET, "/api/v4/orbit/skills");
        HTTP.verifyAbsentBody(GET, "/api/v4/orbit/skills");
    }

    @Test
    void getSkills_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/orbit/skills", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabOrbitApi, Object> request = GitLabOrbitApi::getSkills;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/orbit/skills");
    }

    @Test
    void getSkill_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/orbit/skills/name",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabOrbitSkill.class, "orbit-skill.json")));

        final Optional<GitLabOrbitSkill> result = call(api -> api.getSkill("name"));

        assertThat(result).contains(OrbitCatalogFixtures.orbitSkill());
        HTTP.verifyRequested(GET, "/api/v4/orbit/skills/name");
        HTTP.verifyAbsentBody(GET, "/api/v4/orbit/skills/name");
    }

    @Test
    void getSkill_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/orbit/skills/name", GitLabApiStubSupport.notFound());

        final Optional<GitLabOrbitSkill> result = call(api -> api.getSkill("name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/orbit/skills/name");
    }

    @Test
    void getSkillByPathMarkdown_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/api/v4/orbit/skills/name/path", GitLabApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.getSkillByPathMarkdown("name", "path"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/api/v4/orbit/skills/name/path");
        HTTP.verifyAbsentBody(GET, "/api/v4/orbit/skills/name/path");
    }

    @Test
    void getSkillByPathPlainText_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/api/v4/orbit/skills/name/path", GitLabApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.getSkillByPathPlainText("name", "path"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/api/v4/orbit/skills/name/path");
        HTTP.verifyAbsentBody(GET, "/api/v4/orbit/skills/name/path");
    }
}
