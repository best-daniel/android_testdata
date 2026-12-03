package com.stytch.sdk.ui.b2c.data;

import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.ui.shared.data.SessionOptions;
import defpackage.ch0;
import defpackage.cn6;
import defpackage.fmc;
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
public final class StytchProductConfigJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 biometricsOptionsAdapter;
    private volatile Constructor<StytchProductConfig> constructorRef;
    private final cn6 emailMagicLinksOptionsAdapter;
    private final cn6 googleOAuthOptionsAdapter;
    private final cn6 listOfStytchProductAdapter;
    private final cn6 localeAdapter;
    private final cn6 oAuthOptionsAdapter;
    private final cn6 oTPOptionsAdapter;
    private final po6 options;
    private final cn6 passwordOptionsAdapter;
    private final cn6 sessionOptionsAdapter;

    public StytchProductConfigJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("products", "emailMagicLinksOptions", "oAuthOptions", "otpOptions", "sessionOptions", "passwordOptions", "googleOauthOptions", "biometricsOptions", "locale");
        fmc fmcVarI = idf.i(List.class, StytchProduct.class);
        fn4 fn4Var = fn4.a;
        this.listOfStytchProductAdapter = m18Var.a(fmcVarI, fn4Var, "products");
        this.emailMagicLinksOptionsAdapter = m18Var.a(EmailMagicLinksOptions.class, fn4Var, "emailMagicLinksOptions");
        this.oAuthOptionsAdapter = m18Var.a(OAuthOptions.class, fn4Var, "oAuthOptions");
        this.oTPOptionsAdapter = m18Var.a(OTPOptions.class, fn4Var, "otpOptions");
        this.sessionOptionsAdapter = m18Var.a(SessionOptions.class, fn4Var, "sessionOptions");
        this.passwordOptionsAdapter = m18Var.a(PasswordOptions.class, fn4Var, "passwordOptions");
        this.googleOAuthOptionsAdapter = m18Var.a(GoogleOAuthOptions.class, fn4Var, "googleOauthOptions");
        this.biometricsOptionsAdapter = m18Var.a(BiometricsOptions.class, fn4Var, "biometricsOptions");
        this.localeAdapter = m18Var.a(Locale.class, fn4Var, "locale");
    }

    @Override // defpackage.cn6
    public StytchProductConfig fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        int i = -1;
        List list = null;
        EmailMagicLinksOptions emailMagicLinksOptions = null;
        OAuthOptions oAuthOptions = null;
        OTPOptions oTPOptions = null;
        SessionOptions sessionOptions = null;
        PasswordOptions passwordOptions = null;
        GoogleOAuthOptions googleOAuthOptions = null;
        BiometricsOptions biometricsOptions = null;
        Locale locale = null;
        while (ro6Var.l()) {
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    break;
                case 0:
                    list = (List) this.listOfStytchProductAdapter.fromJson(ro6Var);
                    if (list == null) {
                        throw lmc.l("products", "products", ro6Var);
                    }
                    i &= -2;
                    break;
                    break;
                case 1:
                    emailMagicLinksOptions = (EmailMagicLinksOptions) this.emailMagicLinksOptionsAdapter.fromJson(ro6Var);
                    if (emailMagicLinksOptions == null) {
                        throw lmc.l("emailMagicLinksOptions", "emailMagicLinksOptions", ro6Var);
                    }
                    i &= -3;
                    break;
                    break;
                case 2:
                    oAuthOptions = (OAuthOptions) this.oAuthOptionsAdapter.fromJson(ro6Var);
                    if (oAuthOptions == null) {
                        throw lmc.l("oAuthOptions", "oAuthOptions", ro6Var);
                    }
                    i &= -5;
                    break;
                    break;
                case 3:
                    oTPOptions = (OTPOptions) this.oTPOptionsAdapter.fromJson(ro6Var);
                    if (oTPOptions == null) {
                        throw lmc.l("otpOptions", "otpOptions", ro6Var);
                    }
                    i &= -9;
                    break;
                    break;
                case 4:
                    sessionOptions = (SessionOptions) this.sessionOptionsAdapter.fromJson(ro6Var);
                    if (sessionOptions == null) {
                        throw lmc.l("sessionOptions", "sessionOptions", ro6Var);
                    }
                    i &= -17;
                    break;
                    break;
                case 5:
                    passwordOptions = (PasswordOptions) this.passwordOptionsAdapter.fromJson(ro6Var);
                    if (passwordOptions == null) {
                        throw lmc.l("passwordOptions", "passwordOptions", ro6Var);
                    }
                    i &= -33;
                    break;
                    break;
                case 6:
                    googleOAuthOptions = (GoogleOAuthOptions) this.googleOAuthOptionsAdapter.fromJson(ro6Var);
                    if (googleOAuthOptions == null) {
                        throw lmc.l("googleOauthOptions", "googleOauthOptions", ro6Var);
                    }
                    i &= -65;
                    break;
                    break;
                case 7:
                    biometricsOptions = (BiometricsOptions) this.biometricsOptionsAdapter.fromJson(ro6Var);
                    if (biometricsOptions == null) {
                        throw lmc.l("biometricsOptions", "biometricsOptions", ro6Var);
                    }
                    i &= -129;
                    break;
                    break;
                case 8:
                    locale = (Locale) this.localeAdapter.fromJson(ro6Var);
                    if (locale == null) {
                        throw lmc.l("locale", "locale", ro6Var);
                    }
                    i &= -257;
                    break;
                    break;
            }
        }
        ro6Var.h();
        if (i != -512) {
            Locale locale2 = locale;
            BiometricsOptions biometricsOptions2 = biometricsOptions;
            GoogleOAuthOptions googleOAuthOptions2 = googleOAuthOptions;
            PasswordOptions passwordOptions2 = passwordOptions;
            SessionOptions sessionOptions2 = sessionOptions;
            OTPOptions oTPOptions2 = oTPOptions;
            OAuthOptions oAuthOptions2 = oAuthOptions;
            EmailMagicLinksOptions emailMagicLinksOptions2 = emailMagicLinksOptions;
            List list2 = list;
            Constructor<StytchProductConfig> declaredConstructor = this.constructorRef;
            if (declaredConstructor == null) {
                declaredConstructor = StytchProductConfig.class.getDeclaredConstructor(List.class, EmailMagicLinksOptions.class, OAuthOptions.class, OTPOptions.class, SessionOptions.class, PasswordOptions.class, GoogleOAuthOptions.class, BiometricsOptions.class, Locale.class, Integer.TYPE, lmc.c);
                this.constructorRef = declaredConstructor;
                declaredConstructor.getClass();
            }
            StytchProductConfig stytchProductConfigNewInstance = declaredConstructor.newInstance(list2, emailMagicLinksOptions2, oAuthOptions2, oTPOptions2, sessionOptions2, passwordOptions2, googleOAuthOptions2, biometricsOptions2, locale2, Integer.valueOf(i), null);
            stytchProductConfigNewInstance.getClass();
            return stytchProductConfigNewInstance;
        }
        Locale locale3 = locale;
        BiometricsOptions biometricsOptions3 = biometricsOptions;
        GoogleOAuthOptions googleOAuthOptions3 = googleOAuthOptions;
        PasswordOptions passwordOptions3 = passwordOptions;
        SessionOptions sessionOptions3 = sessionOptions;
        OTPOptions oTPOptions3 = oTPOptions;
        OAuthOptions oAuthOptions3 = oAuthOptions;
        EmailMagicLinksOptions emailMagicLinksOptions3 = emailMagicLinksOptions;
        List list3 = list;
        list3.getClass();
        emailMagicLinksOptions3.getClass();
        oAuthOptions3.getClass();
        oTPOptions3.getClass();
        sessionOptions3.getClass();
        passwordOptions3.getClass();
        googleOAuthOptions3.getClass();
        biometricsOptions3.getClass();
        locale3.getClass();
        return new StytchProductConfig(list3, emailMagicLinksOptions3, oAuthOptions3, oTPOptions3, sessionOptions3, passwordOptions3, googleOAuthOptions3, biometricsOptions3, locale3);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, StytchProductConfig stytchProductConfig) {
        pp6Var.getClass();
        if (stytchProductConfig == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("products");
        this.listOfStytchProductAdapter.toJson(pp6Var, stytchProductConfig.getProducts());
        pp6Var.p("emailMagicLinksOptions");
        this.emailMagicLinksOptionsAdapter.toJson(pp6Var, stytchProductConfig.getEmailMagicLinksOptions());
        pp6Var.p("oAuthOptions");
        this.oAuthOptionsAdapter.toJson(pp6Var, stytchProductConfig.getOAuthOptions());
        pp6Var.p("otpOptions");
        this.oTPOptionsAdapter.toJson(pp6Var, stytchProductConfig.getOtpOptions());
        pp6Var.p("sessionOptions");
        this.sessionOptionsAdapter.toJson(pp6Var, stytchProductConfig.getSessionOptions());
        pp6Var.p("passwordOptions");
        this.passwordOptionsAdapter.toJson(pp6Var, stytchProductConfig.getPasswordOptions());
        pp6Var.p("googleOauthOptions");
        this.googleOAuthOptionsAdapter.toJson(pp6Var, stytchProductConfig.getGoogleOauthOptions());
        pp6Var.p("biometricsOptions");
        this.biometricsOptionsAdapter.toJson(pp6Var, stytchProductConfig.getBiometricsOptions());
        pp6Var.p("locale");
        this.localeAdapter.toJson(pp6Var, stytchProductConfig.getLocale());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(41, "GeneratedJsonAdapter(StytchProductConfig)");
    }
}
