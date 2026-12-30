package io.github.piotr_janczukowicz.gitlab.api.userfollowandunfollow;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitLabUserFollowAndUnfollowApi extends GitLabResourceApi {
    private static final PathTemplate CREATE_FOLLOW = PathTemplate.of("/users/{id}/follow");
    private static final PathTemplate CREATE_UNFOLLOW = PathTemplate.of("/users/{id}/unfollow");

    public GitLabUserFollowAndUnfollowApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Create follow ({@code POST /users/{id}/follow}).
     *
     * @param id the id
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabUserBasic createFollow(final long id) throws IOException {
        return caller.fetch(post(CREATE_FOLLOW, id), GitLabUserBasic.class);
    }

    /**
     * Create unfollow ({@code POST /users/{id}/unfollow}).
     *
     * @param id the id
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabUserBasic createUnfollow(final long id) throws IOException {
        return caller.fetch(post(CREATE_UNFOLLOW, id), GitLabUserBasic.class);
    }
}
