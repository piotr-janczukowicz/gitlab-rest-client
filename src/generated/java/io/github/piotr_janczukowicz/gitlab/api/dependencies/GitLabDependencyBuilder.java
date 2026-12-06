package io.github.piotr_janczukowicz.gitlab.api.dependencies;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDependencyBuilder {

    private String name;
    private String version;
    private String packageManager;
    private String dependencyFilePath;
    private List<GitLabDependencyEntityVulnerabilityEntity> vulnerabilities;
    private List<GitLabDependencyEntityLicenseEntity> licenses;
    private Boolean malware;

    private GitLabDependencyBuilder() {}

    public static GitLabDependencyBuilder builder() {
        return new GitLabDependencyBuilder();
    }

    public static GitLabDependencyBuilder builder(final GitLabDependency from) {
        return new GitLabDependencyBuilder()
                .name(from.name())
                .version(from.version())
                .packageManager(from.packageManager())
                .dependencyFilePath(from.dependencyFilePath())
                .vulnerabilities(from.vulnerabilities())
                .licenses(from.licenses())
                .malware(from.malware());
    }

    public GitLabDependencyBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabDependencyBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabDependencyBuilder packageManager(final String packageManager) {
        this.packageManager = packageManager;
        return this;
    }

    public GitLabDependencyBuilder dependencyFilePath(final String dependencyFilePath) {
        this.dependencyFilePath = dependencyFilePath;
        return this;
    }

    public GitLabDependencyBuilder vulnerabilities(final List<GitLabDependencyEntityVulnerabilityEntity> vulnerabilities) {
        this.vulnerabilities = vulnerabilities;
        return this;
    }

    public GitLabDependencyBuilder licenses(final List<GitLabDependencyEntityLicenseEntity> licenses) {
        this.licenses = licenses;
        return this;
    }

    public GitLabDependencyBuilder malware(final Boolean malware) {
        this.malware = malware;
        return this;
    }

    public GitLabDependency build() {
        return new GitLabDependency(name, version, packageManager, dependencyFilePath, vulnerabilities, licenses, malware);
    }
}
