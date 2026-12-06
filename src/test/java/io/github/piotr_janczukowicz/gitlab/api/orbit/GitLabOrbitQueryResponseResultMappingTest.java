package io.github.piotr_janczukowicz.gitlab.api.orbit;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitLabOrbitQueryResponseResultMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitLabOrbitQueryResponseResult decoded =
                decode("orbit-query-response-result-as-unknown.json", GitLabOrbitQueryResponseResult.class);

        assertThat(decoded).isInstanceOf(GitLabOrbitQueryResponseResultUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("orbit-query-response-result-as-unknown.json", GitLabOrbitQueryResponseResult.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("orbit-query-response-result-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitLabOrbitQueryResponseResultUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("orbit-query-response-result-as-unknown.json"));
    }

    private record ListOf(List<GitLabOrbitQueryResponseResult> items) {}
}
