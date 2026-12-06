package io.github.piotr_janczukowicz.gitlab.api.softwarecompositionanalysis;

public final class SoftwareCompositionAnalysisCatalogFixtures {

    private SoftwareCompositionAnalysisCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabSecurityVulnerabilityScanningSbomScan securityVulnerabilityScanningSbomScan() {
        return GitLabSecurityVulnerabilityScanningSbomScanBuilder.builder()
                .id(3_000_000_000L)
                .downloadUrl("download_url")
                .throttled(true)
                .projectThrottlingResetsIn(1)
                .advisoryDbState("advisory_db_state")
                .build();
    }

    public static GitLabSoftwareCompositionAnalysisAuthorizePayload softwareCompositionAnalysisAuthorizePayload() {
        return GitLabSoftwareCompositionAnalysisAuthorizePayloadBuilder.builder()
                .filesize(1)
                .build();
    }

    public static GitLabSoftwareCompositionAnalysisCreateBySbomDigestPayload
            softwareCompositionAnalysisCreateBySbomDigestPayload() {
        return GitLabSoftwareCompositionAnalysisCreateBySbomDigestPayloadBuilder.builder()
                .build();
    }
}
