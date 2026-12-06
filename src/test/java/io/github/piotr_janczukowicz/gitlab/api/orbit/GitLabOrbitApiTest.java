package io.github.piotr_janczukowicz.gitlab.api.orbit;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabTierException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabOrbitApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabOrbitApi api() {
        return new GitLabOrbitApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabOrbitApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void query_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabOrbitApi lowTier = new GitLabOrbitApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.query(OrbitCatalogFixtures.orbitQueryPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void query_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabOrbitApi lowTier = new GitLabOrbitApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.query(OrbitCatalogFixtures.orbitQueryPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void query_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabOrbitQueryResponse.class, "orbit-query-response.json")));

        final GitLabOrbitQueryResponse result = api().query(OrbitCatalogFixtures.orbitQueryPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrbitCatalogFixtures.orbitQueryResponse());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/orbit/query");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"query\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void query_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().query(OrbitCatalogFixtures.orbitQueryPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void query_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabOrbitApi api = api();

        final Throwable thrown = catchThrowable(() -> api.query(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createQuery_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabOrbitApi lowTier = new GitLabOrbitApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.createQuery("name", OrbitCatalogFixtures.orbitCreateQueryPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createQuery_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabOrbitApi lowTier = new GitLabOrbitApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.createQuery("name", OrbitCatalogFixtures.orbitCreateQueryPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createQuery_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabOrbitQueryResponse.class, "orbit-query-response.json")));

        final GitLabOrbitQueryResponse result =
                api().createQuery("name", OrbitCatalogFixtures.orbitCreateQueryPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrbitCatalogFixtures.orbitQueryResponse());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/orbit/query/name");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"parameters\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createQuery_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createQuery("name", OrbitCatalogFixtures.orbitCreateQueryPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createQuery_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabOrbitApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createQuery("name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createQuery_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabOrbitApi api = api();
        final GitLabOrbitCreateQueryPayload payload = OrbitCatalogFixtures.orbitCreateQueryPayload();

        final Throwable thrown = catchThrowable(() -> api.createQuery(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("name");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createQueryWithoutBody_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabOrbitApi lowTier = new GitLabOrbitApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createQuery("name"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createQueryWithoutBody_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabOrbitApi lowTier = new GitLabOrbitApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createQuery("name"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createQueryWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabOrbitQueryResponse.class, "orbit-query-response.json")));

        final GitLabOrbitQueryResponse result = api().createQuery("name");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrbitCatalogFixtures.orbitQueryResponse());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/orbit/query/name");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createQueryWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createQuery("name"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createQueryWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabOrbitApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createQuery(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("name");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void context_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabOrbitApi lowTier = new GitLabOrbitApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.context(OrbitCatalogFixtures.orbitContextPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void context_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabOrbitApi lowTier = new GitLabOrbitApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.context(OrbitCatalogFixtures.orbitContextPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void context_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabOrbitContext.class, "orbit-context.json")));

        final GitLabOrbitContext result = api().context(OrbitCatalogFixtures.orbitContextPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrbitCatalogFixtures.orbitContext());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/orbit/context");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"tokens\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void context_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().context(OrbitCatalogFixtures.orbitContextPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void context_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabOrbitApi api = api();

        final Throwable thrown = catchThrowable(() -> api.context(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSkills_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabOrbitSkillCollection.class, "orbit-skill-collection.json")));

        final GitLabOrbitSkillCollection result = api().getSkills();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrbitCatalogFixtures.orbitSkillCollection());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/orbit/skills");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSkills_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getSkills());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getSkill_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabOrbitSkill.class, "orbit-skill.json")));

        final Optional<GitLabOrbitSkill> result = api().getSkill("name");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(OrbitCatalogFixtures.orbitSkill());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/orbit/skills/name");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSkill_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabOrbitSkill> result = api().getSkill("name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSkill_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabOrbitApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSkill(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("name");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSkillByPathMarkdown_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final String text = api().getSkillByPathMarkdown("name", "path");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).isEqualTo("echo hi");
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/orbit/skills/name/path");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSkillByPathMarkdown_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabOrbitApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSkillByPathMarkdown(value, "path"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("name");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSkillByPathPlainText_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final String text = api().getSkillByPathPlainText("name", "path");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).isEqualTo("echo hi");
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/orbit/skills/name/path");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSkillByPathPlainText_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabOrbitApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSkillByPathPlainText(value, "path"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("name");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
