package io.github.piotr_janczukowicz.gitlab.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitLabProjectJobsPlayVariantsMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitLabProjectJobsPlayVariants decoded =
                decode("project-jobs-play-variants-unknown.json", GitLabProjectJobsPlayVariants.class);

        assertThat(decoded).isInstanceOf(GitLabProjectJobsPlayVariantsUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("project-jobs-play-variants-unknown.json", GitLabProjectJobsPlayVariants.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("project-jobs-play-variants-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitLabProjectJobsPlayVariantsUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("project-jobs-play-variants-unknown.json"));
    }

    private record ListOf(List<GitLabProjectJobsPlayVariants> items) {}
}
