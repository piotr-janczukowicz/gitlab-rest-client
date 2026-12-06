package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabBasicSuccessBuilder {

    private Map<String, Object> success;

    private GitLabBasicSuccessBuilder() {}

    public static GitLabBasicSuccessBuilder builder() {
        return new GitLabBasicSuccessBuilder();
    }

    public static GitLabBasicSuccessBuilder builder(final GitLabBasicSuccess from) {
        return new GitLabBasicSuccessBuilder()
                .success(from.success());
    }

    public GitLabBasicSuccessBuilder success(final Map<String, Object> success) {
        this.success = success;
        return this;
    }

    public GitLabBasicSuccess build() {
        return new GitLabBasicSuccess(success);
    }
}
