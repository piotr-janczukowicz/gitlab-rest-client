package io.github.piotr_janczukowicz.gitlab.api.orbit;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabOrbitContextEntityBuilder {

    private String token;
    private String resolvedToken;
    private String type;
    private String id;
    private Boolean found;
    private Map<String, Object> summary;
    private Map<String, Object> error;
    private Map<String, Object> expansion;

    private GitLabOrbitContextEntityBuilder() {}

    public static GitLabOrbitContextEntityBuilder builder() {
        return new GitLabOrbitContextEntityBuilder();
    }

    public static GitLabOrbitContextEntityBuilder builder(final GitLabOrbitContextEntity from) {
        return new GitLabOrbitContextEntityBuilder()
                .token(from.token())
                .resolvedToken(from.resolvedToken())
                .type(from.type())
                .id(from.id())
                .found(from.found())
                .summary(from.summary())
                .error(from.error())
                .expansion(from.expansion());
    }

    public GitLabOrbitContextEntityBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabOrbitContextEntityBuilder resolvedToken(final String resolvedToken) {
        this.resolvedToken = resolvedToken;
        return this;
    }

    public GitLabOrbitContextEntityBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabOrbitContextEntityBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabOrbitContextEntityBuilder found(final Boolean found) {
        this.found = found;
        return this;
    }

    public GitLabOrbitContextEntityBuilder summary(final Map<String, Object> summary) {
        this.summary = summary;
        return this;
    }

    public GitLabOrbitContextEntityBuilder error(final Map<String, Object> error) {
        this.error = error;
        return this;
    }

    public GitLabOrbitContextEntityBuilder expansion(final Map<String, Object> expansion) {
        this.expansion = expansion;
        return this;
    }

    public GitLabOrbitContextEntity build() {
        return new GitLabOrbitContextEntity(token, resolvedToken, type, id, found, summary, error, expansion);
    }
}
