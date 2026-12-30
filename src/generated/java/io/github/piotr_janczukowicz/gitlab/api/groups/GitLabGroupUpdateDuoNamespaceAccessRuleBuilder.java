package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupUpdateDuoNamespaceAccessRuleBuilder {

    private GitLabGroupUpdateDuoNamespaceAccessRuleThroughNamespace throughNamespace;
    private List<String> features;

    private GitLabGroupUpdateDuoNamespaceAccessRuleBuilder() {}

    public static GitLabGroupUpdateDuoNamespaceAccessRuleBuilder builder() {
        return new GitLabGroupUpdateDuoNamespaceAccessRuleBuilder();
    }

    public static GitLabGroupUpdateDuoNamespaceAccessRuleBuilder builder(final GitLabGroupUpdateDuoNamespaceAccessRule from) {
        return new GitLabGroupUpdateDuoNamespaceAccessRuleBuilder()
                .throughNamespace(from.throughNamespace())
                .features(from.features());
    }

    public GitLabGroupUpdateDuoNamespaceAccessRuleBuilder throughNamespace(final GitLabGroupUpdateDuoNamespaceAccessRuleThroughNamespace throughNamespace) {
        this.throughNamespace = throughNamespace;
        return this;
    }

    public GitLabGroupUpdateDuoNamespaceAccessRuleBuilder features(final List<String> features) {
        this.features = features;
        return this;
    }

    public GitLabGroupUpdateDuoNamespaceAccessRule build() {
        return new GitLabGroupUpdateDuoNamespaceAccessRule(throughNamespace, features);
    }
}
