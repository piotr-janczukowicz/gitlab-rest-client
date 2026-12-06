package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@ValueUnion(
        array = GitLabProjectRelationsExportGetStatusVariants.Items.class,
        object = GitLabBulkImportsExportStatus.class,
        unknown = GitLabProjectRelationsExportGetStatusVariantsUnknown.class)
public sealed interface GitLabProjectRelationsExportGetStatusVariants
        permits GitLabProjectRelationsExportGetStatusVariants.Items,
                GitLabBulkImportsExportStatus,
                GitLabProjectRelationsExportGetStatusVariantsUnknown {

    static GitLabProjectRelationsExportGetStatusVariants of(final List<GitLabBulkImportsExportStatus> items) {
        return new Items(items);
    }

    record Items(@JsonValue List<GitLabBulkImportsExportStatus> items)
            implements GitLabProjectRelationsExportGetStatusVariants {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Items {
            items = ListUtils.copyOf(items, "items");
        }
    }
}
