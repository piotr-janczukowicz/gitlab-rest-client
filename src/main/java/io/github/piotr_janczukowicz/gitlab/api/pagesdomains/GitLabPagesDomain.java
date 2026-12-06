package io.github.piotr_janczukowicz.gitlab.api.pagesdomains;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPagesDomain(
        @Nullable String domain,
        @Nullable String url,
        @Nullable Boolean verified,
        @Nullable String verificationCode,
        @Nullable Instant enabledUntil,
        @Nullable Boolean autoSslEnabled,
        @Nullable GitLabPagesDomainCertificate certificate) {}
