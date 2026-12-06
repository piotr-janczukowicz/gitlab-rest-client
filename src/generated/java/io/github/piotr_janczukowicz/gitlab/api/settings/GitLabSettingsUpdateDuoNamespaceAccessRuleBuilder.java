package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSettingsUpdateDuoNamespaceAccessRuleBuilder {

    private GitLabSettingsUpdateDuoNamespaceAccessRuleThroughNamespace throughNamespace;
    private List<String> features;

    private GitLabSettingsUpdateDuoNamespaceAccessRuleBuilder() {}

    public static GitLabSettingsUpdateDuoNamespaceAccessRuleBuilder builder() {
        return new GitLabSettingsUpdateDuoNamespaceAccessRuleBuilder();
    }

    public static GitLabSettingsUpdateDuoNamespaceAccessRuleBuilder builder(final GitLabSettingsUpdateDuoNamespaceAccessRule from) {
        return new GitLabSettingsUpdateDuoNamespaceAccessRuleBuilder()
                .throughNamespace(from.throughNamespace())
                .features(from.features());
    }

    public GitLabSettingsUpdateDuoNamespaceAccessRuleBuilder throughNamespace(final GitLabSettingsUpdateDuoNamespaceAccessRuleThroughNamespace throughNamespace) {
        this.throughNamespace = throughNamespace;
        return this;
    }

    public GitLabSettingsUpdateDuoNamespaceAccessRuleBuilder features(final List<String> features) {
        this.features = features;
        return this;
    }

    public GitLabSettingsUpdateDuoNamespaceAccessRule build() {
        return new GitLabSettingsUpdateDuoNamespaceAccessRule(throughNamespace, features);
    }
}
