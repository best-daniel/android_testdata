package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.in6;
import defpackage.ksb;
import defpackage.kv2;
import defpackage.oe9;
import defpackage.rg6;
import defpackage.zm6;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class BootstrapData implements Parcelable {
    private final CaptchaSettings captchaSettings;
    private final String cnameDomain;
    private final boolean createOrganizationEnabled;
    private final boolean dfpProtectedAuthEnabled;
    private final DFPProtectedAuthMode dfpProtectedAuthMode;
    private final boolean disableSDKWatermark;
    private final List<String> emailDomains;
    private final PasswordConfig passwordConfig;
    private final boolean pkceRequiredForEmailMagicLinks;
    private final boolean pkceRequiredForOAuth;
    private final boolean pkceRequiredForPasswordResets;
    private final boolean pkceRequiredForSso;
    private final RBACPolicy rbacPolicy;
    private final String slugPattern;
    private final Vertical vertical;
    public static final Parcelable.Creator<BootstrapData> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ BootstrapData(boolean z, String str, List list, CaptchaSettings captchaSettings, boolean z2, boolean z3, boolean z4, boolean z5, String str2, boolean z6, boolean z7, DFPProtectedAuthMode dFPProtectedAuthMode, PasswordConfig passwordConfig, RBACPolicy rBACPolicy, Vertical vertical, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? kv2.m("stytch.com") : list, (i & 8) != 0 ? new CaptchaSettings(false, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0) : captchaSettings, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? false : z3, (i & 64) != 0 ? false : z4, (i & 128) != 0 ? false : z5, (i & 256) != 0 ? null : str2, (i & 512) != 0 ? false : z6, (i & 1024) == 0 ? z7 : false, (i & 2048) != 0 ? DFPProtectedAuthMode.OBSERVATION : dFPProtectedAuthMode, (i & 4096) != 0 ? null : passwordConfig, (i & 8192) == 0 ? rBACPolicy : null, (i & 16384) != 0 ? Vertical.CONSUMER : vertical);
    }

    public final boolean component1() {
        return this.disableSDKWatermark;
    }

    public final boolean component10() {
        return this.createOrganizationEnabled;
    }

    public final boolean component11() {
        return this.dfpProtectedAuthEnabled;
    }

    public final DFPProtectedAuthMode component12() {
        return this.dfpProtectedAuthMode;
    }

    public final PasswordConfig component13() {
        return this.passwordConfig;
    }

    public final RBACPolicy component14() {
        return this.rbacPolicy;
    }

    public final Vertical component15() {
        return this.vertical;
    }

    public final String component2() {
        return this.cnameDomain;
    }

    public final List<String> component3() {
        return this.emailDomains;
    }

    public final CaptchaSettings component4() {
        return this.captchaSettings;
    }

    public final boolean component5() {
        return this.pkceRequiredForEmailMagicLinks;
    }

    public final boolean component6() {
        return this.pkceRequiredForPasswordResets;
    }

    public final boolean component7() {
        return this.pkceRequiredForOAuth;
    }

    public final boolean component8() {
        return this.pkceRequiredForSso;
    }

    public final String component9() {
        return this.slugPattern;
    }

    public final BootstrapData copy(@zm6(name = "disable_sdk_watermark") boolean z, @zm6(name = "cname_domain") String str, @zm6(name = "email_domains") List<String> list, @zm6(name = "captcha_settings") CaptchaSettings captchaSettings, @zm6(name = "pkce_required_for_email_magic_links") boolean z2, @zm6(name = "pkce_required_for_password_resets") boolean z3, @zm6(name = "pkce_required_for_oauth") boolean z4, @zm6(name = "pkce_required_for_sso") boolean z5, @zm6(name = "slug_pattern") String str2, @zm6(name = "create_organization_enabled") boolean z6, @zm6(name = "dfp_protected_auth_enabled") boolean z7, @zm6(name = "dfp_protected_auth_mode") DFPProtectedAuthMode dFPProtectedAuthMode, @zm6(name = "password_config") PasswordConfig passwordConfig, @zm6(name = "rbac_policy") RBACPolicy rBACPolicy, Vertical vertical) {
        list.getClass();
        captchaSettings.getClass();
        vertical.getClass();
        return new BootstrapData(z, str, list, captchaSettings, z2, z3, z4, z5, str2, z6, z7, dFPProtectedAuthMode, passwordConfig, rBACPolicy, vertical);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BootstrapData)) {
            return false;
        }
        BootstrapData bootstrapData = (BootstrapData) obj;
        return this.disableSDKWatermark == bootstrapData.disableSDKWatermark && rg6.d(this.cnameDomain, bootstrapData.cnameDomain) && rg6.d(this.emailDomains, bootstrapData.emailDomains) && rg6.d(this.captchaSettings, bootstrapData.captchaSettings) && this.pkceRequiredForEmailMagicLinks == bootstrapData.pkceRequiredForEmailMagicLinks && this.pkceRequiredForPasswordResets == bootstrapData.pkceRequiredForPasswordResets && this.pkceRequiredForOAuth == bootstrapData.pkceRequiredForOAuth && this.pkceRequiredForSso == bootstrapData.pkceRequiredForSso && rg6.d(this.slugPattern, bootstrapData.slugPattern) && this.createOrganizationEnabled == bootstrapData.createOrganizationEnabled && this.dfpProtectedAuthEnabled == bootstrapData.dfpProtectedAuthEnabled && this.dfpProtectedAuthMode == bootstrapData.dfpProtectedAuthMode && rg6.d(this.passwordConfig, bootstrapData.passwordConfig) && rg6.d(this.rbacPolicy, bootstrapData.rbacPolicy) && this.vertical == bootstrapData.vertical;
    }

    public final CaptchaSettings getCaptchaSettings() {
        return this.captchaSettings;
    }

    public final String getCnameDomain() {
        return this.cnameDomain;
    }

    public final boolean getCreateOrganizationEnabled() {
        return this.createOrganizationEnabled;
    }

    public final boolean getDfpProtectedAuthEnabled() {
        return this.dfpProtectedAuthEnabled;
    }

    public final DFPProtectedAuthMode getDfpProtectedAuthMode() {
        return this.dfpProtectedAuthMode;
    }

    public final boolean getDisableSDKWatermark() {
        return this.disableSDKWatermark;
    }

    public final List<String> getEmailDomains() {
        return this.emailDomains;
    }

    public final PasswordConfig getPasswordConfig() {
        return this.passwordConfig;
    }

    public final boolean getPkceRequiredForEmailMagicLinks() {
        return this.pkceRequiredForEmailMagicLinks;
    }

    public final boolean getPkceRequiredForOAuth() {
        return this.pkceRequiredForOAuth;
    }

    public final boolean getPkceRequiredForPasswordResets() {
        return this.pkceRequiredForPasswordResets;
    }

    public final boolean getPkceRequiredForSso() {
        return this.pkceRequiredForSso;
    }

    public final RBACPolicy getRbacPolicy() {
        return this.rbacPolicy;
    }

    public final String getSlugPattern() {
        return this.slugPattern;
    }

    public final Vertical getVertical() {
        return this.vertical;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.disableSDKWatermark) * 31;
        String str = this.cnameDomain;
        int i = ksb.i(ksb.i(ksb.i(ksb.i((this.captchaSettings.hashCode() + ch0.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.emailDomains)) * 31, 31, this.pkceRequiredForEmailMagicLinks), 31, this.pkceRequiredForPasswordResets), 31, this.pkceRequiredForOAuth), 31, this.pkceRequiredForSso);
        String str2 = this.slugPattern;
        int i2 = ksb.i(ksb.i((i + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.createOrganizationEnabled), 31, this.dfpProtectedAuthEnabled);
        DFPProtectedAuthMode dFPProtectedAuthMode = this.dfpProtectedAuthMode;
        int iHashCode2 = (i2 + (dFPProtectedAuthMode == null ? 0 : dFPProtectedAuthMode.hashCode())) * 31;
        PasswordConfig passwordConfig = this.passwordConfig;
        int iHashCode3 = (iHashCode2 + (passwordConfig == null ? 0 : passwordConfig.hashCode())) * 31;
        RBACPolicy rBACPolicy = this.rbacPolicy;
        return this.vertical.hashCode() + ((iHashCode3 + (rBACPolicy != null ? rBACPolicy.hashCode() : 0)) * 31);
    }

    public String toString() {
        boolean z = this.disableSDKWatermark;
        String str = this.cnameDomain;
        List<String> list = this.emailDomains;
        CaptchaSettings captchaSettings = this.captchaSettings;
        boolean z2 = this.pkceRequiredForEmailMagicLinks;
        boolean z3 = this.pkceRequiredForPasswordResets;
        boolean z4 = this.pkceRequiredForOAuth;
        boolean z5 = this.pkceRequiredForSso;
        String str2 = this.slugPattern;
        boolean z6 = this.createOrganizationEnabled;
        boolean z7 = this.dfpProtectedAuthEnabled;
        DFPProtectedAuthMode dFPProtectedAuthMode = this.dfpProtectedAuthMode;
        PasswordConfig passwordConfig = this.passwordConfig;
        RBACPolicy rBACPolicy = this.rbacPolicy;
        Vertical vertical = this.vertical;
        StringBuilder sb = new StringBuilder("BootstrapData(disableSDKWatermark=");
        sb.append(z);
        sb.append(", cnameDomain=");
        sb.append(str);
        sb.append(", emailDomains=");
        sb.append(list);
        sb.append(", captchaSettings=");
        sb.append(captchaSettings);
        sb.append(", pkceRequiredForEmailMagicLinks=");
        oe9.s(sb, z2, ", pkceRequiredForPasswordResets=", z3, ", pkceRequiredForOAuth=");
        oe9.s(sb, z4, ", pkceRequiredForSso=", z5, ", slugPattern=");
        sb.append(str2);
        sb.append(", createOrganizationEnabled=");
        sb.append(z6);
        sb.append(", dfpProtectedAuthEnabled=");
        sb.append(z7);
        sb.append(", dfpProtectedAuthMode=");
        sb.append(dFPProtectedAuthMode);
        sb.append(", passwordConfig=");
        sb.append(passwordConfig);
        sb.append(", rbacPolicy=");
        sb.append(rBACPolicy);
        sb.append(", vertical=");
        sb.append(vertical);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.disableSDKWatermark ? 1 : 0);
        parcel.writeString(this.cnameDomain);
        parcel.writeStringList(this.emailDomains);
        this.captchaSettings.writeToParcel(parcel, i);
        parcel.writeInt(this.pkceRequiredForEmailMagicLinks ? 1 : 0);
        parcel.writeInt(this.pkceRequiredForPasswordResets ? 1 : 0);
        parcel.writeInt(this.pkceRequiredForOAuth ? 1 : 0);
        parcel.writeInt(this.pkceRequiredForSso ? 1 : 0);
        parcel.writeString(this.slugPattern);
        parcel.writeInt(this.createOrganizationEnabled ? 1 : 0);
        parcel.writeInt(this.dfpProtectedAuthEnabled ? 1 : 0);
        DFPProtectedAuthMode dFPProtectedAuthMode = this.dfpProtectedAuthMode;
        if (dFPProtectedAuthMode == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(dFPProtectedAuthMode.name());
        }
        PasswordConfig passwordConfig = this.passwordConfig;
        if (passwordConfig == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            passwordConfig.writeToParcel(parcel, i);
        }
        RBACPolicy rBACPolicy = this.rbacPolicy;
        if (rBACPolicy == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            rBACPolicy.writeToParcel(parcel, i);
        }
        parcel.writeString(this.vertical.name());
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<BootstrapData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BootstrapData createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            parcel.getClass();
            boolean z5 = parcel.readInt() != 0;
            String string = parcel.readString();
            boolean z6 = false;
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            CaptchaSettings captchaSettingsCreateFromParcel = CaptchaSettings.CREATOR.createFromParcel(parcel);
            boolean z7 = parcel.readInt() != 0;
            if (parcel.readInt() != 0) {
                z6 = true;
            }
            if (parcel.readInt() != 0) {
                z = true;
                z2 = true;
            } else {
                z = true;
                z2 = z6;
            }
            if (parcel.readInt() != 0) {
                z4 = false;
                z3 = z;
            } else {
                z3 = z6;
                z4 = z3;
            }
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                z = z4;
            }
            if (parcel.readInt() != 0) {
                z4 = z;
            }
            return new BootstrapData(z5, string, arrayListCreateStringArrayList, captchaSettingsCreateFromParcel, z7, z6, z2, z3, string2, z, z4, parcel.readInt() == 0 ? null : DFPProtectedAuthMode.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : PasswordConfig.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? RBACPolicy.CREATOR.createFromParcel(parcel) : null, Vertical.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BootstrapData[] newArray(int i) {
            return new BootstrapData[i];
        }
    }

    public BootstrapData(@zm6(name = "disable_sdk_watermark") boolean z, @zm6(name = "cname_domain") String str, @zm6(name = "email_domains") List<String> list, @zm6(name = "captcha_settings") CaptchaSettings captchaSettings, @zm6(name = "pkce_required_for_email_magic_links") boolean z2, @zm6(name = "pkce_required_for_password_resets") boolean z3, @zm6(name = "pkce_required_for_oauth") boolean z4, @zm6(name = "pkce_required_for_sso") boolean z5, @zm6(name = "slug_pattern") String str2, @zm6(name = "create_organization_enabled") boolean z6, @zm6(name = "dfp_protected_auth_enabled") boolean z7, @zm6(name = "dfp_protected_auth_mode") DFPProtectedAuthMode dFPProtectedAuthMode, @zm6(name = "password_config") PasswordConfig passwordConfig, @zm6(name = "rbac_policy") RBACPolicy rBACPolicy, Vertical vertical) {
        list.getClass();
        captchaSettings.getClass();
        vertical.getClass();
        this.disableSDKWatermark = z;
        this.cnameDomain = str;
        this.emailDomains = list;
        this.captchaSettings = captchaSettings;
        this.pkceRequiredForEmailMagicLinks = z2;
        this.pkceRequiredForPasswordResets = z3;
        this.pkceRequiredForOAuth = z4;
        this.pkceRequiredForSso = z5;
        this.slugPattern = str2;
        this.createOrganizationEnabled = z6;
        this.dfpProtectedAuthEnabled = z7;
        this.dfpProtectedAuthMode = dFPProtectedAuthMode;
        this.passwordConfig = passwordConfig;
        this.rbacPolicy = rBACPolicy;
        this.vertical = vertical;
    }

    public BootstrapData() {
        this(false, null, null, null, false, false, false, false, null, false, false, null, null, null, null, 32767, null);
    }
}
