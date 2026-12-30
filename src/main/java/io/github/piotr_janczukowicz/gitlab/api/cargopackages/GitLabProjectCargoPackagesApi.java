package io.github.piotr_janczukowicz.gitlab.api.cargopackages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;

public final class GitLabProjectCargoPackagesApi extends GitLabResourceApi {
    private static final String PARAM_ACCEPT = "Accept";
    private static final String PARAM_ID = "id";
    private static final String PARAM_PACKAGENAME = "packageName";
    private static final String ACCEPT_TEXT_PLAIN = "text/plain, */*;q=0.1";
    private static final PathTemplate CALL_CONFIG_JSON = PathTemplate.of("/projects/{id}/packages/cargo/config.json");
    private static final PathTemplate GET_V1 = PathTemplate.of("/projects/{id}/packages/cargo/1/{package_name}");
    private static final PathTemplate GET_V2 = PathTemplate.of("/projects/{id}/packages/cargo/2/{package_name}");
    private static final PathTemplate GET_V3 =
            PathTemplate.of("/projects/{id}/packages/cargo/3/{first_char}/{package_name}");
    private static final PathTemplate GET =
            PathTemplate.of("/projects/{id}/packages/cargo/{prefix_1}/{prefix_2}/{package_name}");
    private static final PathTemplate GET_DOWNLOAD =
            PathTemplate.of("/projects/{id}/packages/cargo/{package_name}/{package_version}/download");
    private static final PathTemplate NEW_API_V1_CRATE =
            PathTemplate.of("/projects/{id}/packages/cargo/api/v1/crates/new");

    public GitLabProjectCargoPackagesApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Call config json ({@code GET /projects/{id}/packages/cargo/config.json}).
     *
     * @param id the id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void callConfigJson(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(get(CALL_CONFIG_JSON, id));
    }

    /**
     * Get v1 ({@code GET /projects/{id}/packages/cargo/1/{package_name}}).
     *
     * @param id the id
     * @param packageName the package name
     * @return the text of the body
     * @throws IllegalArgumentException if {@code id} or {@code packageName} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public String getV1(final String id, final String packageName) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        return fetchText(get(GET_V1, id, packageName).withHeader(PARAM_ACCEPT, ACCEPT_TEXT_PLAIN));
    }

    /**
     * Get v2 ({@code GET /projects/{id}/packages/cargo/2/{package_name}}).
     *
     * @param id the id
     * @param packageName the package name
     * @return the text of the body
     * @throws IllegalArgumentException if {@code id} or {@code packageName} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public String getV2(final String id, final String packageName) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        return fetchText(get(GET_V2, id, packageName).withHeader(PARAM_ACCEPT, ACCEPT_TEXT_PLAIN));
    }

    /**
     * Get v3 ({@code GET /projects/{id}/packages/cargo/3/{first_char}/{package_name}}).
     *
     * @param id the id
     * @param firstChar the first char
     * @param packageName the package name
     * @return the text of the body
     * @throws IllegalArgumentException if {@code id}, {@code firstChar} or {@code packageName} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public String getV3(final String id, final String firstChar, final String packageName) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(firstChar, "firstChar");
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        return fetchText(get(GET_V3, id, firstChar, packageName).withHeader(PARAM_ACCEPT, ACCEPT_TEXT_PLAIN));
    }

    /**
     * Get ({@code GET /projects/{id}/packages/cargo/{prefix_1}/{prefix_2}/{package_name}}).
     *
     * @param id the id
     * @param prefix1 the prefix 1
     * @param prefix2 the prefix 2
     * @param packageName the package name
     * @return the text of the body
     * @throws IllegalArgumentException if {@code id}, {@code prefix1}, {@code prefix2} or {@code packageName} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public String get(final String id, final String prefix1, final String prefix2, final String packageName)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(prefix1, "prefix1");
        requireNotBlank(prefix2, "prefix2");
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        return fetchText(get(GET, id, prefix1, prefix2, packageName).withHeader(PARAM_ACCEPT, ACCEPT_TEXT_PLAIN));
    }

    /**
     * Get download ({@code GET /projects/{id}/packages/cargo/{package_name}/{package_version}/download}).
     *
     * @param id the id
     * @param packageName the package name
     * @param packageVersion the package version
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code id}, {@code packageName} or {@code packageVersion} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public long getDownload(
            final String id, final String packageName, final String packageVersion, final OutputStream out)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        requireNotBlank(packageVersion, "packageVersion");
        requireNonNull(out, "out");
        return caller.download(
                get(GET_DOWNLOAD, id, packageName, packageVersion)
                        .withHeader(PARAM_ACCEPT, "application/octet-stream, */*;q=0.1"),
                out);
    }

    /**
     * Get download ({@code GET /projects/{id}/packages/cargo/{package_name}/{package_version}/download}).
     *
     * @param id the id
     * @param packageName the package name
     * @param packageVersion the package version
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code id}, {@code packageName} or {@code packageVersion} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Path getDownload(final String id, final String packageName, final String packageVersion, final Path target)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        requireNotBlank(packageVersion, "packageVersion");
        requireNonNull(target, "target");
        return caller.download(
                get(GET_DOWNLOAD, id, packageName, packageVersion)
                        .withHeader(PARAM_ACCEPT, "application/octet-stream, */*;q=0.1"),
                target);
    }

    /**
     * New api v1 crate ({@code PUT /projects/{id}/packages/cargo/api/v1/crates/new}).
     *
     * @param id the id
     * @param form the form to send
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code form} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void newApiV1Crate(final String id, final MultipartFormData form) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(form, "form");
        caller.send(caller.multipart(put(NEW_API_V1_CRATE, id), form));
    }
}
