package io.github.piotr_janczukowicz.gitlab.api.vscode;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabApiVsCodeSettingsEntitiesVsCodeManifestBuilder {

    private Map<String, String> latest;
    private String session;

    private GitLabApiVsCodeSettingsEntitiesVsCodeManifestBuilder() {}

    public static GitLabApiVsCodeSettingsEntitiesVsCodeManifestBuilder builder() {
        return new GitLabApiVsCodeSettingsEntitiesVsCodeManifestBuilder();
    }

    public static GitLabApiVsCodeSettingsEntitiesVsCodeManifestBuilder builder(final GitLabApiVsCodeSettingsEntitiesVsCodeManifest from) {
        return new GitLabApiVsCodeSettingsEntitiesVsCodeManifestBuilder()
                .latest(from.latest())
                .session(from.session());
    }

    public GitLabApiVsCodeSettingsEntitiesVsCodeManifestBuilder latest(final Map<String, String> latest) {
        this.latest = latest;
        return this;
    }

    public GitLabApiVsCodeSettingsEntitiesVsCodeManifestBuilder session(final String session) {
        this.session = session;
        return this;
    }

    public GitLabApiVsCodeSettingsEntitiesVsCodeManifest build() {
        return new GitLabApiVsCodeSettingsEntitiesVsCodeManifest(latest, session);
    }
}
