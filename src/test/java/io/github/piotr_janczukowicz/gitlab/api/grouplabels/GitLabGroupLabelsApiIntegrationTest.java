package io.github.piotr_janczukowicz.gitlab.api.grouplabels;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGroupLabel;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabGroupLabelsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGroupLabelsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGroupLabelsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void subscribe_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/labels/subscribable_id/subscribe",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupLabel.class, "group-label.json")));

        final GitLabGroupLabel result = call(api -> api.subscribe("group/sub/project", "subscribable_id"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.groupLabel());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/labels/subscribable_id/subscribe");
        HTTP.verifyAbsentBody(POST, "/api/v4/groups/group%2Fsub%2Fproject/labels/subscribable_id/subscribe");
    }

    @Test
    void subscribe_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/labels/subscribable_id/subscribe",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupLabelsApi, Object> request =
                api -> api.subscribe("group/sub/project", "subscribable_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/labels/subscribable_id/subscribe");
    }

    @Test
    void unsubscribe_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/labels/subscribable_id/unsubscribe",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupLabel.class, "group-label.json")));

        final GitLabGroupLabel result = call(api -> api.unsubscribe("group/sub/project", "subscribable_id"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.groupLabel());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/labels/subscribable_id/unsubscribe");
        HTTP.verifyAbsentBody(POST, "/api/v4/groups/group%2Fsub%2Fproject/labels/subscribable_id/unsubscribe");
    }

    @Test
    void unsubscribe_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/labels/subscribable_id/unsubscribe",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupLabelsApi, Object> request =
                api -> api.unsubscribe("group/sub/project", "subscribable_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/labels/subscribable_id/unsubscribe");
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/labels",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabGroupLabel.class, "group-label.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/groups/group%2Fsub%2Fproject/labels?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabGroupLabel.class, "group-label.json") + "]"));

        final List<GitLabGroupLabel> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.groupLabel(), CommonCatalogFixtures.groupLabel());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/labels", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/labels",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupLabel.class, "group-label.json")));

        final GitLabGroupLabel result =
                call(api -> api.create("group/sub/project", GroupLabelsCatalogFixtures.groupLabelsCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.groupLabel());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/labels");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/labels",
                GitLabApiStubSupport.json(GroupLabelsCatalogFixtures.groupLabelsCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/groups/group%2Fsub%2Fproject/labels", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/labels", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupLabelsApi, Object> request =
                api -> api.create("group/sub/project", GroupLabelsCatalogFixtures.groupLabelsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/labels");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/labels",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupLabel.class, "group-label.json")));

        final GitLabGroupLabel result =
                call(api -> api.update("group/sub/project", GroupLabelsCatalogFixtures.groupLabelsUpdatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.groupLabel());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/labels");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/labels",
                GitLabApiStubSupport.json(GroupLabelsCatalogFixtures.groupLabelsUpdatePayload()));
        HTTP.verifyHeader(PUT, "/api/v4/groups/group%2Fsub%2Fproject/labels", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/labels", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupLabelsApi, Object> request =
                api -> api.update("group/sub/project", GroupLabelsCatalogFixtures.groupLabelsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/labels");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/labels",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupLabel.class, "group-label.json")));

        final GitLabGroupLabel result = call(api -> api.update("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.groupLabel());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/labels");
        HTTP.verifyAbsentBody(PUT, "/api/v4/groups/group%2Fsub%2Fproject/labels");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/labels", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupLabelsApi, Object> request = api -> api.update("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/labels");
    }

    @Test
    void delete_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/labels",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupLabel.class, "group-label.json")));

        final Optional<GitLabGroupLabel> result =
                call(api -> api.delete("group/sub/project", GitLabGroupLabelsDeleteFilter.of("name")));

        assertThat(result).contains(CommonCatalogFixtures.groupLabel());
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/labels");
        HTTP.verifyQueryParam(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/labels", "name", "name");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/labels");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/labels", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupLabelsApi, Object> request =
                api -> api.delete("group/sub/project", GitLabGroupLabelsDeleteFilter.of("name"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/labels");
    }

    @Test
    void delete_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/labels", GitLabApiStubSupport.noContent());

        final Optional<GitLabGroupLabel> result =
                call(api -> api.delete("group/sub/project", GitLabGroupLabelsDeleteFilter.of("name")));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/labels");
        HTTP.verifyQueryParam(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/labels", "name", "name");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/labels");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/labels/name",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupLabel.class, "group-label.json")));

        final Optional<GitLabGroupLabel> result = call(api -> api.get("group/sub/project", "name"));

        assertThat(result).contains(CommonCatalogFixtures.groupLabel());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/labels/name");
        HTTP.verifyNoQueryParam(GET, "/api/v4/groups/group%2Fsub%2Fproject/labels/name", "include_ancestor_groups");
        HTTP.verifyNoQueryParam(GET, "/api/v4/groups/group%2Fsub%2Fproject/labels/name", "include_descendant_groups");
        HTTP.verifyNoQueryParam(GET, "/api/v4/groups/group%2Fsub%2Fproject/labels/name", "only_group_labels");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/labels/name");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/groups/group%2Fsub%2Fproject/labels/name", GitLabApiStubSupport.notFound());

        final Optional<GitLabGroupLabel> result = call(api -> api.get("group/sub/project", "name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/labels/name");
    }

    @Test
    void updateByName_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/labels/name",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupLabel.class, "group-label.json")));

        final GitLabGroupLabel result = call(api -> api.updateByName(
                "group/sub/project", "name", GroupLabelsCatalogFixtures.groupLabelsUpdateByNamePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.groupLabel());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/labels/name");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/labels/name",
                GitLabApiStubSupport.json(GroupLabelsCatalogFixtures.groupLabelsUpdateByNamePayload()));
        HTTP.verifyHeader(PUT, "/api/v4/groups/group%2Fsub%2Fproject/labels/name", "Content-Type", "application/json");
    }

    @Test
    void updateByName_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/labels/name", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupLabelsApi, Object> request = api -> api.updateByName(
                "group/sub/project", "name", GroupLabelsCatalogFixtures.groupLabelsUpdateByNamePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/labels/name");
    }

    @Test
    void updateByNameWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/labels/name",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupLabel.class, "group-label.json")));

        final GitLabGroupLabel result = call(api -> api.updateByName("group/sub/project", "name"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.groupLabel());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/labels/name");
        HTTP.verifyAbsentBody(PUT, "/api/v4/groups/group%2Fsub%2Fproject/labels/name");
    }

    @Test
    void updateByNameWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/labels/name", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupLabelsApi, Object> request = api -> api.updateByName("group/sub/project", "name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/labels/name");
    }

    @Test
    void deleteByName_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/labels/name",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupLabel.class, "group-label.json")));

        final Optional<GitLabGroupLabel> result = call(api -> api.deleteByName("group/sub/project", "name"));

        assertThat(result).contains(CommonCatalogFixtures.groupLabel());
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/labels/name");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/labels/name");
    }

    @Test
    void deleteByName_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/labels/name", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupLabelsApi, Object> request = api -> api.deleteByName("group/sub/project", "name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/labels/name");
    }

    @Test
    void deleteByName_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/labels/name", GitLabApiStubSupport.noContent());

        final Optional<GitLabGroupLabel> result = call(api -> api.deleteByName("group/sub/project", "name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/labels/name");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/labels/name");
    }
}
