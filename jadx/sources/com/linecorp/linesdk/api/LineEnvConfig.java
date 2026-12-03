package com.linecorp.linesdk.api;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class LineEnvConfig {
    private final String apiServerBaseUri = "https://api.line.me/";
    private final String openIdDiscoveryDocumentUrl = "https://access.line.me/.well-known/openid-configuration";
    private final String webLoginPageUrl = "https://access.line.me/oauth2/v2.1/login";

    public String getApiServerBaseUri() {
        return this.apiServerBaseUri;
    }

    public String getOpenIdDiscoveryDocumentUrl() {
        return this.openIdDiscoveryDocumentUrl;
    }

    public String getWebLoginPageUrl() {
        return this.webLoginPageUrl;
    }
}
