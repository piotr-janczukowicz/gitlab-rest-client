package io.github.piotr_janczukowicz.gitlab.api.dependencymanagement;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDependencyListExport;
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
import java.io.OutputStream;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public final class GitLabDependencyManagementApi extends GitLabResourceApi {
    private static final String PARAM_EXPORTID = "exportId";
    private static final PathTemplate GET = PathTemplate.of("/dependency_list_exports/{export_id}");
    private static final PathTemplate GET_DOWNLOAD = PathTemplate.of("/dependency_list_exports/{export_id}/download");
    private static final PathTemplate LIST = PathTemplate.of("/occurrences/vulnerabilities");
    private static final JsonType<List<GitLabDependencyVulnerabilities>> DEPENDENCY_VULNERABILITIES_LIST_TYPE =
            JsonTypes.listOf(GitLabDependencyVulnerabilities.class);

    public GitLabDependencyManagementApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Get ({@code GET /dependency_list_exports/{export_id}}).
     *
     * @param exportId the export id
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code exportId} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public Optional<GitLabDependencyListExport> get(final String exportId) throws IOException {
        requireTier(GitLabTier.ULTIMATE, "getApiV4DependencyListExportsExportId");
        requireNotBlank(exportId, PARAM_EXPORTID);
        return caller.find(get(GET, exportId), GitLabDependencyListExport.class);
    }

    /**
     * Get download ({@code GET /dependency_list_exports/{export_id}/download}).
     *
     * @param exportId the export id
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code exportId} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public long getDownload(final String exportId, final OutputStream out) throws IOException {
        requireTier(GitLabTier.ULTIMATE, "getApiV4DependencyListExportsExportIdDownload");
        requireNotBlank(exportId, PARAM_EXPORTID);
        requireNonNull(out, "out");
        return caller.download(
                get(GET_DOWNLOAD, exportId).withHeader("Accept", "application/octet-stream, */*;q=0.1"), out);
    }

    /**
     * Get download ({@code GET /dependency_list_exports/{export_id}/download}).
     *
     * @param exportId the export id
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code exportId} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public Path getDownload(final String exportId, final Path target) throws IOException {
        requireTier(GitLabTier.ULTIMATE, "getApiV4DependencyListExportsExportIdDownload");
        requireNotBlank(exportId, PARAM_EXPORTID);
        requireNonNull(target, "target");
        return caller.download(
                get(GET_DOWNLOAD, exportId).withHeader("Accept", "application/octet-stream, */*;q=0.1"), target);
    }

    /**
     * List ({@code GET /occurrences/vulnerabilities}).
     *
     * @param filter the query parameters
     * @return the items
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public List<GitLabDependencyVulnerabilities> list(final GitLabDependencyManagementListFilter filter)
            throws IOException {
        requireTier(GitLabTier.ULTIMATE, "getApiV4OccurrencesVulnerabilities");
        requireNonNull(filter, "filter");
        return caller.fetch(get(LIST).withQuery(filter.toQueryParameters()), DEPENDENCY_VULNERABILITIES_LIST_TYPE);
    }
}
