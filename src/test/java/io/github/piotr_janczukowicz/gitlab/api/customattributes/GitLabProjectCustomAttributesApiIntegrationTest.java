package io.github.piotr_janczukowicz.gitlab.api.customattributes;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCustomAttribute;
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
class GitLabProjectCustomAttributesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectCustomAttributesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectCustomAttributesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectCustomAttributesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectCustomAttributesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/custom_attributes",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabCustomAttribute.class, "custom-attribute.json") + "]"));

        final List<GitLabCustomAttribute> result = call(api -> api.list("group/sub/project"));

        assertThat(result).containsExactly(CommonCatalogFixtures.customAttribute());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/custom_attributes");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/custom_attributes");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/custom_attributes/key",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCustomAttribute.class, "custom-attribute.json")));

        final Optional<GitLabCustomAttribute> result = call(api -> api.get("group/sub/project", "key"));

        assertThat(result).contains(CommonCatalogFixtures.customAttribute());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/custom_attributes/key");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/custom_attributes/key");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/custom_attributes/key", GitLabApiStubSupport.notFound());

        final Optional<GitLabCustomAttribute> result = call(api -> api.get("group/sub/project", "key"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/custom_attributes/key");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/custom_attributes/key",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCustomAttribute.class, "custom-attribute.json")));

        final GitLabCustomAttribute result = call(api -> api.update(
                "group/sub/project", "key", CustomAttributesCatalogFixtures.projectCustomAttributesUpdatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.customAttribute());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/custom_attributes/key");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/custom_attributes/key",
                GitLabApiStubSupport.json(CustomAttributesCatalogFixtures.projectCustomAttributesUpdatePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/custom_attributes/key",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/custom_attributes/key", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectCustomAttributesApi, Object> request = api -> api.update(
                "group/sub/project", "key", CustomAttributesCatalogFixtures.projectCustomAttributesUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/custom_attributes/key");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/custom_attributes/key",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", "key"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/custom_attributes/key");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/custom_attributes/key");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/custom_attributes/key",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectCustomAttributesApi> request = api -> api.delete("group/sub/project", "key");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/custom_attributes/key");
    }
}
