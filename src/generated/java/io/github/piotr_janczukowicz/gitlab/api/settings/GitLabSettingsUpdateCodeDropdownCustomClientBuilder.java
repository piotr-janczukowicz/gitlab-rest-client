package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateCodeDropdownCustomClientBuilder {

    private String name;
    private String sshUrlTemplate;
    private String httpUrlTemplate;

    private GitLabSettingsUpdateCodeDropdownCustomClientBuilder() {}

    public static GitLabSettingsUpdateCodeDropdownCustomClientBuilder builder() {
        return new GitLabSettingsUpdateCodeDropdownCustomClientBuilder();
    }

    public static GitLabSettingsUpdateCodeDropdownCustomClientBuilder builder(final GitLabSettingsUpdateCodeDropdownCustomClient from) {
        return new GitLabSettingsUpdateCodeDropdownCustomClientBuilder()
                .name(from.name())
                .sshUrlTemplate(from.sshUrlTemplate())
                .httpUrlTemplate(from.httpUrlTemplate());
    }

    public GitLabSettingsUpdateCodeDropdownCustomClientBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabSettingsUpdateCodeDropdownCustomClientBuilder sshUrlTemplate(final String sshUrlTemplate) {
        this.sshUrlTemplate = sshUrlTemplate;
        return this;
    }

    public GitLabSettingsUpdateCodeDropdownCustomClientBuilder httpUrlTemplate(final String httpUrlTemplate) {
        this.httpUrlTemplate = httpUrlTemplate;
        return this;
    }

    public GitLabSettingsUpdateCodeDropdownCustomClient build() {
        return new GitLabSettingsUpdateCodeDropdownCustomClient(name, sshUrlTemplate, httpUrlTemplate);
    }
}
