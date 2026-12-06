package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDataManagementChecksumPayloadBuilder {

    private List<String> identifiers;
    private GitLabDataManagementChecksumState checksumState;

    private GitLabDataManagementChecksumPayloadBuilder() {}

    public static GitLabDataManagementChecksumPayloadBuilder builder() {
        return new GitLabDataManagementChecksumPayloadBuilder();
    }

    public static GitLabDataManagementChecksumPayloadBuilder builder(final GitLabDataManagementChecksumPayload from) {
        return new GitLabDataManagementChecksumPayloadBuilder()
                .identifiers(from.identifiers())
                .checksumState(from.checksumState());
    }

    public GitLabDataManagementChecksumPayloadBuilder identifiers(final List<String> identifiers) {
        this.identifiers = identifiers;
        return this;
    }

    public GitLabDataManagementChecksumPayloadBuilder checksumState(final GitLabDataManagementChecksumState checksumState) {
        this.checksumState = checksumState;
        return this;
    }

    public GitLabDataManagementChecksumPayload build() {
        return new GitLabDataManagementChecksumPayload(identifiers, checksumState);
    }
}
