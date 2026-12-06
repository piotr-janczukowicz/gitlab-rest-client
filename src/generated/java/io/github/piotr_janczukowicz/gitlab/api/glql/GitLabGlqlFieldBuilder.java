package io.github.piotr_janczukowicz.gitlab.api.glql;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabGlqlFieldBuilder {

    private String key;
    private String label;
    private String name;
    private String field;
    private String type;
    private Map<String, Object> parameters;

    private GitLabGlqlFieldBuilder() {}

    public static GitLabGlqlFieldBuilder builder() {
        return new GitLabGlqlFieldBuilder();
    }

    public static GitLabGlqlFieldBuilder builder(final GitLabGlqlField from) {
        return new GitLabGlqlFieldBuilder()
                .key(from.key())
                .label(from.label())
                .name(from.name())
                .field(from.field())
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitLabGlqlFieldBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabGlqlFieldBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitLabGlqlFieldBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGlqlFieldBuilder field(final String field) {
        this.field = field;
        return this;
    }

    public GitLabGlqlFieldBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabGlqlFieldBuilder parameters(final Map<String, Object> parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitLabGlqlField build() {
        return new GitLabGlqlField(key, label, name, field, type, parameters);
    }
}
