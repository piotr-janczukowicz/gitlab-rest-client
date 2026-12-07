package io.github.piotr_janczukowicz.gitlab.api.cicatalog;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabKeysetRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPage;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageNumberRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageRequest;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiCatalogApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabCiCatalogApi api() {
        return new GitLabCiCatalogApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabCiCatalogApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listBundledComponents_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabCiCatalogBundledComponent.class, "ci-catalog-bundled-component.json")
                                + "]"));

        final GitLabPage<GitLabCiCatalogBundledComponent> page = api().listBundledComponents();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CiCatalogCatalogFixtures.ciCatalogBundledComponent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/ci/catalog/bundled_components");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listBundledComponents_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabCiCatalogBundledComponent.class, "ci-catalog-bundled-component.json")
                                + "]"));

        final GitLabPage<GitLabCiCatalogBundledComponent> page =
                api().listBundledComponents(CiCatalogCatalogFixtures.ciCatalogListBundledComponentsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CiCatalogCatalogFixtures.ciCatalogBundledComponent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/ci/catalog/bundled_components");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listBundledComponents_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabCiCatalogBundledComponent.class, "ci-catalog-bundled-component.json")
                                + "]"));

        final GitLabPage<GitLabCiCatalogBundledComponent> page =
                api().listBundledComponents(GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CiCatalogCatalogFixtures.ciCatalogBundledComponent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/ci/catalog/bundled_components");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listBundledComponents_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabCiCatalogBundledComponent.class, "ci-catalog-bundled-component.json")
                                + "]"));

        final GitLabPage<GitLabCiCatalogBundledComponent> page = api().listBundledComponents(
                        CiCatalogCatalogFixtures.ciCatalogListBundledComponentsFilter(), GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CiCatalogCatalogFixtures.ciCatalogBundledComponent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/ci/catalog/bundled_components");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listBundledComponents_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabCiCatalogApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listBundledComponents((GitLabCiCatalogListBundledComponentsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listBundledComponents_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabCiCatalogApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listBundledComponents((GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listBundledComponents_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabCiCatalogApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listBundledComponents(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getBundledComponentsVersion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabCiCatalogBundledVersion.class, "ci-catalog-bundled-version.json")));

        final GitLabCiCatalogBundledVersion result = api().getBundledComponentsVersion(
                        GitLabCiCatalogGetBundledComponentsVersionFilter.of("server_fqdn", "full_path", "semver"));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CiCatalogCatalogFixtures.ciCatalogBundledVersion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/ci/catalog/bundled_components/version");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("server_fqdn", "server_fqdn");
        });
    }

    @Test
    void getBundledComponentsVersion_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getBundledComponentsVersion(
                        GitLabCiCatalogGetBundledComponentsVersionFilter.of("server_fqdn", "full_path", "semver")));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getBundledComponentsVersion_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabCiCatalogBundledVersion.class, "ci-catalog-bundled-version.json")));

        api().getBundledComponentsVersion(CiCatalogCatalogFixtures.ciCatalogGetBundledComponentsVersionFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("server_fqdn", "server_fqdn");
    }

    @Test
    void getBundledComponentsVersion_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabCiCatalogApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getBundledComponentsVersion(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getBundledComponentsComponent_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabCiCatalogBundledComponentContent.class,
                                "ci-catalog-bundled-component-content.json")));

        final GitLabCiCatalogBundledComponentContent result = api().getBundledComponentsComponent(
                        GitLabCiCatalogGetBundledComponentsComponentFilter.of(
                                "server_fqdn", "full_path", "semver", "name"));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CiCatalogCatalogFixtures.ciCatalogBundledComponentContent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/ci/catalog/bundled_components/component");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("server_fqdn", "server_fqdn");
        });
    }

    @Test
    void getBundledComponentsComponent_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().getBundledComponentsComponent(GitLabCiCatalogGetBundledComponentsComponentFilter.of(
                        "server_fqdn", "full_path", "semver", "name")));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getBundledComponentsComponent_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabCiCatalogBundledComponentContent.class,
                                "ci-catalog-bundled-component-content.json")));

        api().getBundledComponentsComponent(CiCatalogCatalogFixtures.ciCatalogGetBundledComponentsComponentFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("server_fqdn", "server_fqdn");
    }

    @Test
    void getBundledComponentsComponent_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabCiCatalogApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getBundledComponentsComponent(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
