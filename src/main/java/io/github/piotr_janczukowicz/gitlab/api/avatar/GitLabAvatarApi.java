package io.github.piotr_janczukowicz.gitlab.api.avatar;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitLabAvatarApi extends GitLabResourceApi {
    private static final PathTemplate AVATAR_USER = PathTemplate.of("/user/avatar");
    private static final PathTemplate GET = PathTemplate.of("/avatar");

    public GitLabAvatarApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Avatar user ({@code PUT /user/avatar}).
     *
     * @param form the form to send
     * @return the resource
     * @throws NullPointerException if {@code form} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabAvatar avatarUser(final MultipartFormData form) throws IOException {
        requireNonNull(form, "form");
        return caller.fetch(caller.multipart(put(AVATAR_USER), form), GitLabAvatar.class);
    }

    /**
     * Get ({@code GET /avatar}).
     *
     * @param filter the query parameters
     * @return the resource
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabAvatar get(final GitLabAvatarGetFilter filter) throws IOException {
        requireNonNull(filter, "filter");
        return caller.fetch(get(GET).withQuery(filter.toQueryParameters()), GitLabAvatar.class);
    }
}
