package com.stytch.sdk.ui.b2b.data;

import com.stytch.sdk.b2b.network.models.MfaMethod;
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
public final class StytchB2BProductConfigJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 authFlowTypeAdapter;
    private final cn6 b2BEmailMagicLinkOptionsAdapter;
    private final cn6 b2BOAuthOptionsAdapter;
    private final cn6 b2BPasswordOptionsAdapter;
    private final cn6 booleanAdapter;
    private volatile Constructor<StytchB2BProductConfig> constructorRef;
    private final cn6 listOfMfaMethodAdapter;
    private final cn6 listOfStytchB2BProductAdapter;
    private final cn6 nullableDirectLoginForSingleMembershipOptionsAdapter;
    private final cn6 nullableLocaleAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 sessionOptionsAdapter;

    public StytchB2BProductConfigJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("products", "authFlowType", "organizationSlug", "sessionOptions", "emailMagicLinksOptions", "passwordOptions", "oauthOptions", "directLoginForSingleMembership", "allowCreateOrganization", "directCreateOrganizationForNoMembership", "mfaProductOrder", "mfaProductInclude", "locale");
        fmc fmcVarI = idf.i(List.class, StytchB2BProduct.class);
        fn4 fn4Var = fn4.a;
        this.listOfStytchB2BProductAdapter = m18Var.a(fmcVarI, fn4Var, "products");
        this.authFlowTypeAdapter = m18Var.a(AuthFlowType.class, fn4Var, "authFlowType");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "organizationSlug");
        this.sessionOptionsAdapter = m18Var.a(SessionOptions.class, fn4Var, "sessionOptions");
        this.b2BEmailMagicLinkOptionsAdapter = m18Var.a(B2BEmailMagicLinkOptions.class, fn4Var, "emailMagicLinksOptions");
        this.b2BPasswordOptionsAdapter = m18Var.a(B2BPasswordOptions.class, fn4Var, "passwordOptions");
        this.b2BOAuthOptionsAdapter = m18Var.a(B2BOAuthOptions.class, fn4Var, "oauthOptions");
        this.nullableDirectLoginForSingleMembershipOptionsAdapter = m18Var.a(DirectLoginForSingleMembershipOptions.class, fn4Var, "directLoginForSingleMembership");
        this.booleanAdapter = m18Var.a(Boolean.TYPE, fn4Var, "allowCreateOrganization");
        this.listOfMfaMethodAdapter = m18Var.a(idf.i(List.class, MfaMethod.class), fn4Var, "mfaProductOrder");
        this.nullableLocaleAdapter = m18Var.a(Locale.class, fn4Var, "locale");
    }

    @Override // defpackage.cn6
    public StytchB2BProductConfig fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        Boolean bool = Boolean.FALSE;
        ro6Var.c();
        int i = -1;
        Boolean bool2 = bool;
        Boolean bool3 = bool2;
        List list = null;
        List list2 = null;
        AuthFlowType authFlowType = null;
        String str = null;
        SessionOptions sessionOptions = null;
        B2BEmailMagicLinkOptions b2BEmailMagicLinkOptions = null;
        B2BPasswordOptions b2BPasswordOptions = null;
        B2BOAuthOptions b2BOAuthOptions = null;
        DirectLoginForSingleMembershipOptions directLoginForSingleMembershipOptions = null;
        List list3 = null;
        Locale locale = null;
        while (ro6Var.l()) {
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    break;
                case 0:
                    list2 = (List) this.listOfStytchB2BProductAdapter.fromJson(ro6Var);
                    if (list2 == null) {
                        throw lmc.l("products", "products", ro6Var);
                    }
                    i &= -2;
                    break;
                    break;
                case 1:
                    authFlowType = (AuthFlowType) this.authFlowTypeAdapter.fromJson(ro6Var);
                    if (authFlowType == null) {
                        throw lmc.l("authFlowType", "authFlowType", ro6Var);
                    }
                    i &= -3;
                    break;
                    break;
                case 2:
                    str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -5;
                    break;
                case 3:
                    sessionOptions = (SessionOptions) this.sessionOptionsAdapter.fromJson(ro6Var);
                    if (sessionOptions == null) {
                        throw lmc.l("sessionOptions", "sessionOptions", ro6Var);
                    }
                    i &= -9;
                    break;
                    break;
                case 4:
                    b2BEmailMagicLinkOptions = (B2BEmailMagicLinkOptions) this.b2BEmailMagicLinkOptionsAdapter.fromJson(ro6Var);
                    if (b2BEmailMagicLinkOptions == null) {
                        throw lmc.l("emailMagicLinksOptions", "emailMagicLinksOptions", ro6Var);
                    }
                    i &= -17;
                    break;
                    break;
                case 5:
                    b2BPasswordOptions = (B2BPasswordOptions) this.b2BPasswordOptionsAdapter.fromJson(ro6Var);
                    if (b2BPasswordOptions == null) {
                        throw lmc.l("passwordOptions", "passwordOptions", ro6Var);
                    }
                    i &= -33;
                    break;
                    break;
                case 6:
                    b2BOAuthOptions = (B2BOAuthOptions) this.b2BOAuthOptionsAdapter.fromJson(ro6Var);
                    if (b2BOAuthOptions == null) {
                        throw lmc.l("oauthOptions", "oauthOptions", ro6Var);
                    }
                    i &= -65;
                    break;
                    break;
                case 7:
                    directLoginForSingleMembershipOptions = (DirectLoginForSingleMembershipOptions) this.nullableDirectLoginForSingleMembershipOptionsAdapter.fromJson(ro6Var);
                    i &= -129;
                    break;
                case 8:
                    bool2 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool2 == null) {
                        throw lmc.l("allowCreateOrganization", "allowCreateOrganization", ro6Var);
                    }
                    i &= -257;
                    break;
                    break;
                case 9:
                    bool3 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool3 == null) {
                        throw lmc.l("directCreateOrganizationForNoMembership", "directCreateOrganizationForNoMembership", ro6Var);
                    }
                    i &= -513;
                    break;
                    break;
                case 10:
                    list = (List) this.listOfMfaMethodAdapter.fromJson(ro6Var);
                    if (list == null) {
                        throw lmc.l("mfaProductOrder", "mfaProductOrder", ro6Var);
                    }
                    i &= -1025;
                    break;
                    break;
                case 11:
                    list3 = (List) this.listOfMfaMethodAdapter.fromJson(ro6Var);
                    if (list3 == null) {
                        throw lmc.l("mfaProductInclude", "mfaProductInclude", ro6Var);
                    }
                    i &= -2049;
                    break;
                    break;
                case 12:
                    locale = (Locale) this.nullableLocaleAdapter.fromJson(ro6Var);
                    i &= -4097;
                    break;
            }
        }
        ro6Var.h();
        if (i == -8192) {
            List list4 = list;
            list2.getClass();
            authFlowType.getClass();
            sessionOptions.getClass();
            b2BEmailMagicLinkOptions.getClass();
            b2BPasswordOptions.getClass();
            b2BOAuthOptions.getClass();
            boolean zBooleanValue = bool2.booleanValue();
            boolean zBooleanValue2 = bool3.booleanValue();
            list4.getClass();
            list3.getClass();
            return new StytchB2BProductConfig(list2, authFlowType, str, sessionOptions, b2BEmailMagicLinkOptions, b2BPasswordOptions, b2BOAuthOptions, directLoginForSingleMembershipOptions, zBooleanValue, zBooleanValue2, list4, list3, locale);
        }
        List list5 = list;
        Constructor<StytchB2BProductConfig> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class cls = Integer.TYPE;
            Class cls2 = lmc.c;
            Class cls3 = Boolean.TYPE;
            declaredConstructor = StytchB2BProductConfig.class.getDeclaredConstructor(List.class, AuthFlowType.class, String.class, SessionOptions.class, B2BEmailMagicLinkOptions.class, B2BPasswordOptions.class, B2BOAuthOptions.class, DirectLoginForSingleMembershipOptions.class, cls3, cls3, List.class, List.class, Locale.class, cls, cls2);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        StytchB2BProductConfig stytchB2BProductConfigNewInstance = declaredConstructor.newInstance(list2, authFlowType, str, sessionOptions, b2BEmailMagicLinkOptions, b2BPasswordOptions, b2BOAuthOptions, directLoginForSingleMembershipOptions, bool2, bool3, list5, list3, locale, Integer.valueOf(i), null);
        stytchB2BProductConfigNewInstance.getClass();
        return stytchB2BProductConfigNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, StytchB2BProductConfig stytchB2BProductConfig) {
        pp6Var.getClass();
        if (stytchB2BProductConfig == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("products");
        this.listOfStytchB2BProductAdapter.toJson(pp6Var, stytchB2BProductConfig.getProducts());
        pp6Var.p("authFlowType");
        this.authFlowTypeAdapter.toJson(pp6Var, stytchB2BProductConfig.getAuthFlowType());
        pp6Var.p("organizationSlug");
        this.nullableStringAdapter.toJson(pp6Var, stytchB2BProductConfig.getOrganizationSlug());
        pp6Var.p("sessionOptions");
        this.sessionOptionsAdapter.toJson(pp6Var, stytchB2BProductConfig.getSessionOptions());
        pp6Var.p("emailMagicLinksOptions");
        this.b2BEmailMagicLinkOptionsAdapter.toJson(pp6Var, stytchB2BProductConfig.getEmailMagicLinksOptions());
        pp6Var.p("passwordOptions");
        this.b2BPasswordOptionsAdapter.toJson(pp6Var, stytchB2BProductConfig.getPasswordOptions());
        pp6Var.p("oauthOptions");
        this.b2BOAuthOptionsAdapter.toJson(pp6Var, stytchB2BProductConfig.getOauthOptions());
        pp6Var.p("directLoginForSingleMembership");
        this.nullableDirectLoginForSingleMembershipOptionsAdapter.toJson(pp6Var, stytchB2BProductConfig.getDirectLoginForSingleMembership());
        pp6Var.p("allowCreateOrganization");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(stytchB2BProductConfig.getAllowCreateOrganization()));
        pp6Var.p("directCreateOrganizationForNoMembership");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(stytchB2BProductConfig.getDirectCreateOrganizationForNoMembership()));
        pp6Var.p("mfaProductOrder");
        this.listOfMfaMethodAdapter.toJson(pp6Var, stytchB2BProductConfig.getMfaProductOrder());
        pp6Var.p("mfaProductInclude");
        this.listOfMfaMethodAdapter.toJson(pp6Var, stytchB2BProductConfig.getMfaProductInclude());
        pp6Var.p("locale");
        this.nullableLocaleAdapter.toJson(pp6Var, stytchB2BProductConfig.getLocale());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(44, "GeneratedJsonAdapter(StytchB2BProductConfig)");
    }
}
