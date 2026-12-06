package io.github.piotr_janczukowicz.gitlab.api.pagesdomains;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPagesDomainCertificate(
        @Nullable String subject,
        @Nullable Boolean expired,
        @Nullable String certificate,
        @Nullable String certificateText) {}
