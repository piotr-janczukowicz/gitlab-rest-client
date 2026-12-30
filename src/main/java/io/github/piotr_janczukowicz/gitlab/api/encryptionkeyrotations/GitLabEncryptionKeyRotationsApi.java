package io.github.piotr_janczukowicz.gitlab.api.encryptionkeyrotations;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;

public final class GitLabEncryptionKeyRotationsApi extends GitLabResourceApi {
    private static final PathTemplate LIST = PathTemplate.of("/admin/encryption_key_rotations");
    private static final JsonType<List<GitLabCellEncryptionKeyRotation>> CELL_ENCRYPTION_KEY_ROTATION_LIST_TYPE =
            JsonTypes.listOf(GitLabCellEncryptionKeyRotation.class);

    public GitLabEncryptionKeyRotationsApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * List ({@code GET /admin/encryption_key_rotations}).
     *
     * @return the items
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public List<GitLabCellEncryptionKeyRotation> list() throws IOException {
        return caller.fetch(get(LIST), CELL_ENCRYPTION_KEY_ROTATION_LIST_TYPE);
    }
}
