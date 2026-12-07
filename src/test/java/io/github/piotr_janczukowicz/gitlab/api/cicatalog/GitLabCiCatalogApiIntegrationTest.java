package io.github.piotr_janczukowicz.gitlab.api.cicatalog;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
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
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabCiCatalogApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabCiCatalogApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabCiCatalogApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listBundledComponents_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/ci/catalog/bundled_components",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabCiCatalogBundledComponent.class, "ci-catalog-bundled-component.json")
                                + "]")
                        .header("Link", "<" + base + "/api/v4/ci/catalog/bundled_components?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabCiCatalogBundledComponent.class, "ci-catalog-bundled-component.json")
                        + "]"));

        final List<GitLabCiCatalogBundledComponent> items =
                call(api -> api.listBundledComponents().all());

        assertThat(items)
                .containsExactly(
                        CiCatalogCatalogFixtures.ciCatalogBundledComponent(),
                        CiCatalogCatalogFixtures.ciCatalogBundledComponent());
        HTTP.verifyRequested(GET, "/api/v4/ci/catalog/bundled_components", 2);
    }

    @Test
    void getBundledComponentsVersion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/ci/catalog/bundled_components/version",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiCatalogBundledVersion.class, "ci-catalog-bundled-version.json")));

        final GitLabCiCatalogBundledVersion result = call(api -> api.getBundledComponentsVersion(
                GitLabCiCatalogGetBundledComponentsVersionFilter.of("server_fqdn", "full_path", "semver")));

        assertThat(result).isEqualTo(CiCatalogCatalogFixtures.ciCatalogBundledVersion());
        HTTP.verifyRequested(GET, "/api/v4/ci/catalog/bundled_components/version");
        HTTP.verifyQueryParam(GET, "/api/v4/ci/catalog/bundled_components/version", "server_fqdn", "server_fqdn");
        HTTP.verifyQueryParam(GET, "/api/v4/ci/catalog/bundled_components/version", "full_path", "full_path");
        HTTP.verifyQueryParam(GET, "/api/v4/ci/catalog/bundled_components/version", "semver", "semver");
        HTTP.verifyAbsentBody(GET, "/api/v4/ci/catalog/bundled_components/version");
    }

    @Test
    void getBundledComponentsVersion_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/ci/catalog/bundled_components/version", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabCiCatalogApi, Object> request = api -> api.getBundledComponentsVersion(
                GitLabCiCatalogGetBundledComponentsVersionFilter.of("server_fqdn", "full_path", "semver"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/ci/catalog/bundled_components/version");
    }

    @Test
    void getBundledComponentsComponent_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/ci/catalog/bundled_components/component",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabCiCatalogBundledComponentContent.class, "ci-catalog-bundled-component-content.json")));

        final GitLabCiCatalogBundledComponentContent result = call(api -> api.getBundledComponentsComponent(
                GitLabCiCatalogGetBundledComponentsComponentFilter.of("server_fqdn", "full_path", "semver", "name")));

        assertThat(result).isEqualTo(CiCatalogCatalogFixtures.ciCatalogBundledComponentContent());
        HTTP.verifyRequested(GET, "/api/v4/ci/catalog/bundled_components/component");
        HTTP.verifyQueryParam(GET, "/api/v4/ci/catalog/bundled_components/component", "server_fqdn", "server_fqdn");
        HTTP.verifyQueryParam(GET, "/api/v4/ci/catalog/bundled_components/component", "full_path", "full_path");
        HTTP.verifyQueryParam(GET, "/api/v4/ci/catalog/bundled_components/component", "semver", "semver");
        HTTP.verifyQueryParam(GET, "/api/v4/ci/catalog/bundled_components/component", "name", "name");
        HTTP.verifyAbsentBody(GET, "/api/v4/ci/catalog/bundled_components/component");
    }

    @Test
    void getBundledComponentsComponent_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/ci/catalog/bundled_components/component", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabCiCatalogApi, Object> request = api -> api.getBundledComponentsComponent(
                GitLabCiCatalogGetBundledComponentsComponentFilter.of("server_fqdn", "full_path", "semver", "name"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/ci/catalog/bundled_components/component");
    }
}
