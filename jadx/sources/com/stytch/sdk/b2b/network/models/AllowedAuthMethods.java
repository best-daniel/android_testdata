package com.stytch.sdk.b2b.network.models;

import com.stytch.sdk.BuildConfig;
import com.stytch.sdk.common.utils.IEnumValue;
import defpackage.in6;
import defpackage.iqf;
import defpackage.pq4;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = BuildConfig.DEBUG)
public enum AllowedAuthMethods implements IEnumValue {
    SSO("sso"),
    MAGIC_LINK("magic_link"),
    PASSWORD("password"),
    GOOGLE_OAUTH("google_oauth"),
    MICROSOFT_OAUTH("microsoft_oauth"),
    HUBSPOT_OAUTH("hubspot_oauth"),
    GITHUB_OAUTH("github_oauth"),
    SLACK_OAUTH("slack_oauth"),
    EMAIL_OTP("email_otp");

    private static final /* synthetic */ pq4 $ENTRIES = iqf.b(values());
    private final String jsonName;

    AllowedAuthMethods(String str) {
        this.jsonName = str;
    }

    public static pq4 getEntries() {
        return $ENTRIES;
    }

    @Override // com.stytch.sdk.common.utils.IEnumValue
    public String getJsonName() {
        return this.jsonName;
    }
}
