package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabPackageConanRecipeSnapshotBuilder {

    private Map<String, Object> recipeSnapshot;

    private GitLabPackageConanRecipeSnapshotBuilder() {}

    public static GitLabPackageConanRecipeSnapshotBuilder builder() {
        return new GitLabPackageConanRecipeSnapshotBuilder();
    }

    public static GitLabPackageConanRecipeSnapshotBuilder builder(final GitLabPackageConanRecipeSnapshot from) {
        return new GitLabPackageConanRecipeSnapshotBuilder()
                .recipeSnapshot(from.recipeSnapshot());
    }

    public GitLabPackageConanRecipeSnapshotBuilder recipeSnapshot(final Map<String, Object> recipeSnapshot) {
        this.recipeSnapshot = recipeSnapshot;
        return this;
    }

    public GitLabPackageConanRecipeSnapshot build() {
        return new GitLabPackageConanRecipeSnapshot(recipeSnapshot);
    }
}
