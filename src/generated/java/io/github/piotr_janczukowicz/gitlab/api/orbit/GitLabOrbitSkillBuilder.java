package io.github.piotr_janczukowicz.gitlab.api.orbit;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabOrbitSkillBuilder {

    private String name;
    private String version;
    private String compatibility;
    private String serverVersion;
    private List<GitLabOrbitSkillFile> files;

    private GitLabOrbitSkillBuilder() {}

    public static GitLabOrbitSkillBuilder builder() {
        return new GitLabOrbitSkillBuilder();
    }

    public static GitLabOrbitSkillBuilder builder(final GitLabOrbitSkill from) {
        return new GitLabOrbitSkillBuilder()
                .name(from.name())
                .version(from.version())
                .compatibility(from.compatibility())
                .serverVersion(from.serverVersion())
                .files(from.files());
    }

    public GitLabOrbitSkillBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabOrbitSkillBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabOrbitSkillBuilder compatibility(final String compatibility) {
        this.compatibility = compatibility;
        return this;
    }

    public GitLabOrbitSkillBuilder serverVersion(final String serverVersion) {
        this.serverVersion = serverVersion;
        return this;
    }

    public GitLabOrbitSkillBuilder files(final List<GitLabOrbitSkillFile> files) {
        this.files = files;
        return this;
    }

    public GitLabOrbitSkill build() {
        return new GitLabOrbitSkill(name, version, compatibility, serverVersion, files);
    }
}
