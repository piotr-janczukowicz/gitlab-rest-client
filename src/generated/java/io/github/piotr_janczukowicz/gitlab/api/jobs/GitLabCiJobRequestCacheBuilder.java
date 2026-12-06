package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCiJobRequestCacheBuilder {

    private String key;
    private Boolean untracked;
    private List<String> paths;
    private String policy;
    private String when;
    private List<String> fallbackKeys;

    private GitLabCiJobRequestCacheBuilder() {}

    public static GitLabCiJobRequestCacheBuilder builder() {
        return new GitLabCiJobRequestCacheBuilder();
    }

    public static GitLabCiJobRequestCacheBuilder builder(final GitLabCiJobRequestCache from) {
        return new GitLabCiJobRequestCacheBuilder()
                .key(from.key())
                .untracked(from.untracked())
                .paths(from.paths())
                .policy(from.policy())
                .when(from.when())
                .fallbackKeys(from.fallbackKeys());
    }

    public GitLabCiJobRequestCacheBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabCiJobRequestCacheBuilder untracked(final Boolean untracked) {
        this.untracked = untracked;
        return this;
    }

    public GitLabCiJobRequestCacheBuilder paths(final List<String> paths) {
        this.paths = paths;
        return this;
    }

    public GitLabCiJobRequestCacheBuilder policy(final String policy) {
        this.policy = policy;
        return this;
    }

    public GitLabCiJobRequestCacheBuilder when(final String when) {
        this.when = when;
        return this;
    }

    public GitLabCiJobRequestCacheBuilder fallbackKeys(final List<String> fallbackKeys) {
        this.fallbackKeys = fallbackKeys;
        return this;
    }

    public GitLabCiJobRequestCache build() {
        return new GitLabCiJobRequestCache(key, untracked, paths, policy, when, fallbackKeys);
    }
}
