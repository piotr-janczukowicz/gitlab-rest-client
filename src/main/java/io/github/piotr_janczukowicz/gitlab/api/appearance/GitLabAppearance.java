package io.github.piotr_janczukowicz.gitlab.api.appearance;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAppearance(
        @Nullable String title,
        @Nullable String description,
        @Nullable String pwaName,
        @Nullable String pwaShortName,
        @Nullable String pwaDescription,
        @Nullable String logo,
        @Nullable String pwaIcon,
        @Nullable String headerLogo,
        @Nullable String favicon,
        @Nullable String newProjectGuidelines,
        @Nullable String memberGuidelines,
        @Nullable String profileImageGuidelines,
        @Nullable String headerMessage,
        @Nullable String footerMessage,
        @Nullable String messageBackgroundColor,
        @Nullable String messageFontColor,
        @Nullable Boolean emailHeaderAndFooterEnabled,
        @Nullable String siteName) {}
