package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabFeatureDefinition;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabInstanceFeatureFlagsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabInstanceFeatureFlagsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabInstanceFeatureFlagsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabInstanceFeatureFlagsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabInstanceFeatureFlagsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/features",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabFeature.class, "feature.json") + "]"));

        final List<GitLabFeature> result = call(GitLabInstanceFeatureFlagsApi::list);

        assertThat(result).containsExactly(FeatureFlagsCatalogFixtures.feature());
        HTTP.verifyRequested(GET, "/api/v4/features");
        HTTP.verifyAbsentBody(GET, "/api/v4/features");
    }

    @Test
    void listDefinitions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/features/definitions",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabFeatureDefinition.class, "feature-definition.json") + "]"));

        final List<GitLabFeatureDefinition> result = call(GitLabInstanceFeatureFlagsApi::listDefinitions);

        assertThat(result).containsExactly(CommonCatalogFixtures.featureDefinition());
        HTTP.verifyRequested(GET, "/api/v4/features/definitions");
        HTTP.verifyAbsentBody(GET, "/api/v4/features/definitions");
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/features/name",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabFeature.class, "feature.json")));

        final GitLabFeature result =
                call(api -> api.create("name", FeatureFlagsCatalogFixtures.instanceFeatureFlagsCreatePayload()));

        assertThat(result).isEqualTo(FeatureFlagsCatalogFixtures.feature());
        HTTP.verifyRequested(POST, "/api/v4/features/name");
        HTTP.verifyBody(
                POST,
                "/api/v4/features/name",
                GitLabApiStubSupport.json(FeatureFlagsCatalogFixtures.instanceFeatureFlagsCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/features/name", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/features/name", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceFeatureFlagsApi, Object> request =
                api -> api.create("name", FeatureFlagsCatalogFixtures.instanceFeatureFlagsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/features/name");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/features/name", GitLabApiStubSupport.noContent());

        run(api -> api.delete("name"));

        HTTP.verifyRequested(DELETE, "/api/v4/features/name");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/features/name");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/features/name", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabInstanceFeatureFlagsApi> request = api -> api.delete("name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/features/name");
    }
}
