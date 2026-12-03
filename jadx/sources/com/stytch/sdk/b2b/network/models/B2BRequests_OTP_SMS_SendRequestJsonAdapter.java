package com.stytch.sdk.b2b.network.models;

import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.network.models.Locale;
import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BRequests_OTP_SMS_SendRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 booleanAdapter;
    private volatile Constructor<B2BRequests.OTP.SMS.SendRequest> constructorRef;
    private final cn6 nullableLocaleAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_OTP_SMS_SendRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("organization_id", "member_id", "mfa_phone_number", "locale", ConstantsKt.PREFERENCES_NAME_IST, "enable_autofill");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "organizationId");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "mfaPhoneNumber");
        this.nullableLocaleAdapter = m18Var.a(Locale.class, fn4Var, "locale");
        this.booleanAdapter = m18Var.a(Boolean.TYPE, fn4Var, "enableAutofill");
    }

    @Override // defpackage.cn6
    public B2BRequests.OTP.SMS.SendRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        Boolean bool = Boolean.FALSE;
        ro6Var.c();
        String str = null;
        Boolean bool2 = bool;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        int i = -1;
        Locale locale = null;
        while (ro6Var.l()) {
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    break;
                case 0:
                    str3 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str3 == null) {
                        throw lmc.l("organizationId", "organization_id", ro6Var);
                    }
                    break;
                    break;
                case 1:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("memberId", "member_id", ro6Var);
                    }
                    break;
                    break;
                case 2:
                    str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -5;
                    break;
                case 3:
                    locale = (Locale) this.nullableLocaleAdapter.fromJson(ro6Var);
                    i &= -9;
                    break;
                case 4:
                    str4 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -17;
                    break;
                case 5:
                    bool2 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool2 == null) {
                        throw lmc.l("enableAutofill", "enable_autofill", ro6Var);
                    }
                    i &= -33;
                    break;
                    break;
            }
        }
        ro6Var.h();
        if (i == -61) {
            if (str3 == null) {
                throw lmc.f("organizationId", "organization_id", ro6Var);
            }
            if (str2 == null) {
                throw lmc.f("memberId", "member_id", ro6Var);
            }
            return new B2BRequests.OTP.SMS.SendRequest(str3, str2, str, locale, str4, bool2.booleanValue());
        }
        Constructor<B2BRequests.OTP.SMS.SendRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BRequests.OTP.SMS.SendRequest.class.getDeclaredConstructor(String.class, String.class, String.class, Locale.class, String.class, Boolean.TYPE, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        Constructor<B2BRequests.OTP.SMS.SendRequest> constructor = declaredConstructor;
        if (str3 == null) {
            throw lmc.f("organizationId", "organization_id", ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("memberId", "member_id", ro6Var);
        }
        B2BRequests.OTP.SMS.SendRequest sendRequestNewInstance = constructor.newInstance(str3, str2, str, locale, str4, bool2, Integer.valueOf(i), null);
        sendRequestNewInstance.getClass();
        return sendRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.OTP.SMS.SendRequest sendRequest) {
        pp6Var.getClass();
        if (sendRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, sendRequest.getOrganizationId());
        pp6Var.p("member_id");
        this.stringAdapter.toJson(pp6Var, sendRequest.getMemberId());
        pp6Var.p("mfa_phone_number");
        this.nullableStringAdapter.toJson(pp6Var, sendRequest.getMfaPhoneNumber());
        pp6Var.p("locale");
        this.nullableLocaleAdapter.toJson(pp6Var, sendRequest.getLocale());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_IST);
        this.nullableStringAdapter.toJson(pp6Var, sendRequest.getIntermediateSessionToken());
        pp6Var.p("enable_autofill");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(sendRequest.getEnableAutofill()));
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(53, "GeneratedJsonAdapter(B2BRequests.OTP.SMS.SendRequest)");
    }
}
