package io.github.piotr_janczukowicz.gitlab.api.terraformmodules;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabTerraformModuleVersionBuilder {

    private String name;
    private String provider;
    private List<String> providers;
    private Map<String, Object> root;
    private String source;
    private List<String> submodules;
    private String version;
    private List<String> versions;

    private GitLabTerraformModuleVersionBuilder() {}

    public static GitLabTerraformModuleVersionBuilder builder() {
        return new GitLabTerraformModuleVersionBuilder();
    }

    public static GitLabTerraformModuleVersionBuilder builder(final GitLabTerraformModuleVersion from) {
        return new GitLabTerraformModuleVersionBuilder()
                .name(from.name())
                .provider(from.provider())
                .providers(from.providers())
                .root(from.root())
                .source(from.source())
                .submodules(from.submodules())
                .version(from.version())
                .versions(from.versions());
    }

    public GitLabTerraformModuleVersionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabTerraformModuleVersionBuilder provider(final String provider) {
        this.provider = provider;
        return this;
    }

    public GitLabTerraformModuleVersionBuilder providers(final List<String> providers) {
        this.providers = providers;
        return this;
    }

    public GitLabTerraformModuleVersionBuilder root(final Map<String, Object> root) {
        this.root = root;
        return this;
    }

    public GitLabTerraformModuleVersionBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitLabTerraformModuleVersionBuilder submodules(final List<String> submodules) {
        this.submodules = submodules;
        return this;
    }

    public GitLabTerraformModuleVersionBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabTerraformModuleVersionBuilder versions(final List<String> versions) {
        this.versions = versions;
        return this;
    }

    public GitLabTerraformModuleVersion build() {
        return new GitLabTerraformModuleVersion(name, provider, providers, root, source, submodules, version, versions);
    }
}
