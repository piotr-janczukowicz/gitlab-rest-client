package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAdminModel(
        @Nullable GitLabAdminModelRecordIdentifier recordIdentifier,
        @Nullable String modelClass,
        @Nullable Instant createdAt,
        @Nullable Long fileSize,
        @Nullable List<GitLabAdminModelLink> links,
        @Nullable GitLabAdminModelChecksumInformation checksumInformation) {}
