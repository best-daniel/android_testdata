package com.stytch.sdk.common.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.idf;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class BootstrapDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 booleanAdapter;
    private final cn6 captchaSettingsAdapter;
    private volatile Constructor<BootstrapData> constructorRef;
    private final cn6 listOfStringAdapter;
    private final cn6 nullableDFPProtectedAuthModeAdapter;
    private final cn6 nullablePasswordConfigAdapter;
    private final cn6 nullableRBACPolicyAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 verticalAdapter;

    public BootstrapDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("disable_sdk_watermark", "cname_domain", "email_domains", "captcha_settings", "pkce_required_for_email_magic_links", "pkce_required_for_password_resets", "pkce_required_for_oauth", "pkce_required_for_sso", "slug_pattern", "create_organization_enabled", "dfp_protected_auth_enabled", "dfp_protected_auth_mode", "password_config", "rbac_policy", "vertical");
        Class cls = Boolean.TYPE;
        fn4 fn4Var = fn4.a;
        this.booleanAdapter = m18Var.a(cls, fn4Var, "disableSDKWatermark");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "cnameDomain");
        this.listOfStringAdapter = m18Var.a(idf.i(List.class, String.class), fn4Var, "emailDomains");
        this.captchaSettingsAdapter = m18Var.a(CaptchaSettings.class, fn4Var, "captchaSettings");
        this.nullableDFPProtectedAuthModeAdapter = m18Var.a(DFPProtectedAuthMode.class, fn4Var, "dfpProtectedAuthMode");
        this.nullablePasswordConfigAdapter = m18Var.a(PasswordConfig.class, fn4Var, "passwordConfig");
        this.nullableRBACPolicyAdapter = m18Var.a(RBACPolicy.class, fn4Var, "rbacPolicy");
        this.verticalAdapter = m18Var.a(Vertical.class, fn4Var, "vertical");
    }

    @Override // defpackage.cn6
    public BootstrapData fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        Boolean bool = Boolean.FALSE;
        ro6Var.c();
        int i = -1;
        Boolean bool2 = bool;
        Boolean bool3 = bool2;
        Boolean bool4 = bool3;
        Boolean bool5 = bool4;
        Boolean bool6 = bool5;
        Boolean bool7 = bool6;
        Boolean bool8 = bool7;
        DFPProtectedAuthMode dFPProtectedAuthMode = null;
        PasswordConfig passwordConfig = null;
        String str = null;
        List list = null;
        CaptchaSettings captchaSettings = null;
        String str2 = null;
        RBACPolicy rBACPolicy = null;
        Vertical vertical = null;
        while (ro6Var.l()) {
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    break;
                case 0:
                    bool2 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool2 == null) {
                        throw lmc.l("disableSDKWatermark", "disable_sdk_watermark", ro6Var);
                    }
                    i &= -2;
                    break;
                    break;
                case 1:
                    str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -3;
                    break;
                case 2:
                    list = (List) this.listOfStringAdapter.fromJson(ro6Var);
                    if (list == null) {
                        throw lmc.l("emailDomains", "email_domains", ro6Var);
                    }
                    i &= -5;
                    break;
                    break;
                case 3:
                    captchaSettings = (CaptchaSettings) this.captchaSettingsAdapter.fromJson(ro6Var);
                    if (captchaSettings == null) {
                        throw lmc.l("captchaSettings", "captcha_settings", ro6Var);
                    }
                    i &= -9;
                    break;
                    break;
                case 4:
                    bool3 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool3 == null) {
                        throw lmc.l("pkceRequiredForEmailMagicLinks", "pkce_required_for_email_magic_links", ro6Var);
                    }
                    i &= -17;
                    break;
                    break;
                case 5:
                    bool4 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool4 == null) {
                        throw lmc.l("pkceRequiredForPasswordResets", "pkce_required_for_password_resets", ro6Var);
                    }
                    i &= -33;
                    break;
                    break;
                case 6:
                    bool5 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool5 == null) {
                        throw lmc.l("pkceRequiredForOAuth", "pkce_required_for_oauth", ro6Var);
                    }
                    i &= -65;
                    break;
                    break;
                case 7:
                    bool6 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool6 == null) {
                        throw lmc.l("pkceRequiredForSso", "pkce_required_for_sso", ro6Var);
                    }
                    i &= -129;
                    break;
                    break;
                case 8:
                    str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -257;
                    break;
                case 9:
                    bool7 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool7 == null) {
                        throw lmc.l("createOrganizationEnabled", "create_organization_enabled", ro6Var);
                    }
                    i &= -513;
                    break;
                    break;
                case 10:
                    bool8 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool8 == null) {
                        throw lmc.l("dfpProtectedAuthEnabled", "dfp_protected_auth_enabled", ro6Var);
                    }
                    i &= -1025;
                    break;
                    break;
                case 11:
                    dFPProtectedAuthMode = (DFPProtectedAuthMode) this.nullableDFPProtectedAuthModeAdapter.fromJson(ro6Var);
                    i &= -2049;
                    break;
                case 12:
                    passwordConfig = (PasswordConfig) this.nullablePasswordConfigAdapter.fromJson(ro6Var);
                    i &= -4097;
                    break;
                case 13:
                    rBACPolicy = (RBACPolicy) this.nullableRBACPolicyAdapter.fromJson(ro6Var);
                    i &= -8193;
                    break;
                case 14:
                    vertical = (Vertical) this.verticalAdapter.fromJson(ro6Var);
                    if (vertical == null) {
                        throw lmc.l("vertical", "vertical", ro6Var);
                    }
                    i &= -16385;
                    break;
                    break;
            }
        }
        ro6Var.h();
        if (i == -32768) {
            PasswordConfig passwordConfig2 = passwordConfig;
            boolean zBooleanValue = bool2.booleanValue();
            list.getClass();
            captchaSettings.getClass();
            boolean zBooleanValue2 = bool3.booleanValue();
            boolean zBooleanValue3 = bool4.booleanValue();
            boolean zBooleanValue4 = bool5.booleanValue();
            boolean zBooleanValue5 = bool6.booleanValue();
            boolean zBooleanValue6 = bool7.booleanValue();
            boolean zBooleanValue7 = bool8.booleanValue();
            vertical.getClass();
            return new BootstrapData(zBooleanValue, str, list, captchaSettings, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, str2, zBooleanValue6, zBooleanValue7, dFPProtectedAuthMode, passwordConfig2, rBACPolicy, vertical);
        }
        DFPProtectedAuthMode dFPProtectedAuthMode2 = dFPProtectedAuthMode;
        PasswordConfig passwordConfig3 = passwordConfig;
        Constructor<BootstrapData> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class cls = Integer.TYPE;
            Class cls2 = lmc.c;
            Class cls3 = Boolean.TYPE;
            declaredConstructor = BootstrapData.class.getDeclaredConstructor(cls3, String.class, List.class, CaptchaSettings.class, cls3, cls3, cls3, cls3, String.class, cls3, cls3, DFPProtectedAuthMode.class, PasswordConfig.class, RBACPolicy.class, Vertical.class, cls, cls2);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        BootstrapData bootstrapDataNewInstance = declaredConstructor.newInstance(bool2, str, list, captchaSettings, bool3, bool4, bool5, bool6, str2, bool7, bool8, dFPProtectedAuthMode2, passwordConfig3, rBACPolicy, vertical, Integer.valueOf(i), null);
        bootstrapDataNewInstance.getClass();
        return bootstrapDataNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, BootstrapData bootstrapData) {
        pp6Var.getClass();
        if (bootstrapData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("disable_sdk_watermark");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(bootstrapData.getDisableSDKWatermark()));
        pp6Var.p("cname_domain");
        this.nullableStringAdapter.toJson(pp6Var, bootstrapData.getCnameDomain());
        pp6Var.p("email_domains");
        this.listOfStringAdapter.toJson(pp6Var, bootstrapData.getEmailDomains());
        pp6Var.p("captcha_settings");
        this.captchaSettingsAdapter.toJson(pp6Var, bootstrapData.getCaptchaSettings());
        pp6Var.p("pkce_required_for_email_magic_links");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(bootstrapData.getPkceRequiredForEmailMagicLinks()));
        pp6Var.p("pkce_required_for_password_resets");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(bootstrapData.getPkceRequiredForPasswordResets()));
        pp6Var.p("pkce_required_for_oauth");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(bootstrapData.getPkceRequiredForOAuth()));
        pp6Var.p("pkce_required_for_sso");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(bootstrapData.getPkceRequiredForSso()));
        pp6Var.p("slug_pattern");
        this.nullableStringAdapter.toJson(pp6Var, bootstrapData.getSlugPattern());
        pp6Var.p("create_organization_enabled");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(bootstrapData.getCreateOrganizationEnabled()));
        pp6Var.p("dfp_protected_auth_enabled");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(bootstrapData.getDfpProtectedAuthEnabled()));
        pp6Var.p("dfp_protected_auth_mode");
        this.nullableDFPProtectedAuthModeAdapter.toJson(pp6Var, bootstrapData.getDfpProtectedAuthMode());
        pp6Var.p("password_config");
        this.nullablePasswordConfigAdapter.toJson(pp6Var, bootstrapData.getPasswordConfig());
        pp6Var.p("rbac_policy");
        this.nullableRBACPolicyAdapter.toJson(pp6Var, bootstrapData.getRbacPolicy());
        pp6Var.p("vertical");
        this.verticalAdapter.toJson(pp6Var, bootstrapData.getVertical());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(35, "GeneratedJsonAdapter(BootstrapData)");
    }
}
