package com.stytch.sdk.b2b.network.models;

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
public final class B2BRequests_Passwords_ResetByExistingPasswordRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.Passwords.ResetByExistingPasswordRequest> constructorRef;
    private final cn6 intAdapter;
    private final cn6 nullableLocaleAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_Passwords_ResetByExistingPasswordRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("organization_id", "email_address", "existing_password", "new_password", "session_duration_minutes", "locale");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "organizationId");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "sessionDurationMinutes");
        this.nullableLocaleAdapter = m18Var.a(Locale.class, fn4Var, "locale");
    }

    @Override // defpackage.cn6
    public B2BRequests.Passwords.ResetByExistingPasswordRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        byte b = -1;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Integer num = null;
        Locale locale = null;
        while (true) {
            String str5 = str;
            String str6 = str2;
            String str7 = str3;
            if (!ro6Var.l()) {
                String str8 = str4;
                ro6Var.h();
                if (b == -33) {
                    if (str5 == null) {
                        throw lmc.f("organizationId", "organization_id", ro6Var);
                    }
                    if (str6 == null) {
                        throw lmc.f("emailAddress", "email_address", ro6Var);
                    }
                    if (str7 == null) {
                        throw lmc.f("existingPassword", "existing_password", ro6Var);
                    }
                    if (str8 == null) {
                        throw lmc.f("newPassword", "new_password", ro6Var);
                    }
                    if (num == null) {
                        throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
                    }
                    return new B2BRequests.Passwords.ResetByExistingPasswordRequest(str5, str6, str7, str8, num.intValue(), locale);
                }
                Constructor<B2BRequests.Passwords.ResetByExistingPasswordRequest> declaredConstructor = this.constructorRef;
                if (declaredConstructor == null) {
                    Class cls = lmc.c;
                    Class cls2 = Integer.TYPE;
                    declaredConstructor = B2BRequests.Passwords.ResetByExistingPasswordRequest.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, cls2, Locale.class, cls2, cls);
                    this.constructorRef = declaredConstructor;
                    declaredConstructor.getClass();
                }
                Constructor<B2BRequests.Passwords.ResetByExistingPasswordRequest> constructor = declaredConstructor;
                if (str5 == null) {
                    throw lmc.f("organizationId", "organization_id", ro6Var);
                }
                if (str6 == null) {
                    throw lmc.f("emailAddress", "email_address", ro6Var);
                }
                if (str7 == null) {
                    throw lmc.f("existingPassword", "existing_password", ro6Var);
                }
                if (str8 == null) {
                    throw lmc.f("newPassword", "new_password", ro6Var);
                }
                if (num == null) {
                    throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
                }
                B2BRequests.Passwords.ResetByExistingPasswordRequest resetByExistingPasswordRequestNewInstance = constructor.newInstance(str5, str6, str7, str8, num, locale, Integer.valueOf(b), null);
                resetByExistingPasswordRequestNewInstance.getClass();
                return resetByExistingPasswordRequestNewInstance;
            }
            String str9 = str4;
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    str4 = str9;
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("organizationId", "organization_id", ro6Var);
                    }
                    str4 = str9;
                    str2 = str6;
                    str3 = str7;
                    break;
                    break;
                case 1:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("emailAddress", "email_address", ro6Var);
                    }
                    str4 = str9;
                    str = str5;
                    str3 = str7;
                    break;
                    break;
                case 2:
                    str3 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str3 == null) {
                        throw lmc.l("existingPassword", "existing_password", ro6Var);
                    }
                    str4 = str9;
                    str = str5;
                    str2 = str6;
                    break;
                    break;
                case 3:
                    str4 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str4 == null) {
                        throw lmc.l("newPassword", "new_password", ro6Var);
                    }
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    break;
                case 4:
                    num = (Integer) this.intAdapter.fromJson(ro6Var);
                    if (num == null) {
                        throw lmc.l("sessionDurationMinutes", "session_duration_minutes", ro6Var);
                    }
                    str4 = str9;
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    break;
                case 5:
                    locale = (Locale) this.nullableLocaleAdapter.fromJson(ro6Var);
                    str4 = str9;
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    b = -33;
                    break;
                default:
                    str4 = str9;
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.Passwords.ResetByExistingPasswordRequest resetByExistingPasswordRequest) {
        pp6Var.getClass();
        if (resetByExistingPasswordRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, resetByExistingPasswordRequest.getOrganizationId());
        pp6Var.p("email_address");
        this.stringAdapter.toJson(pp6Var, resetByExistingPasswordRequest.getEmailAddress());
        pp6Var.p("existing_password");
        this.stringAdapter.toJson(pp6Var, resetByExistingPasswordRequest.getExistingPassword());
        pp6Var.p("new_password");
        this.stringAdapter.toJson(pp6Var, resetByExistingPasswordRequest.getNewPassword());
        pp6Var.p("session_duration_minutes");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(resetByExistingPasswordRequest.getSessionDurationMinutes()));
        pp6Var.p("locale");
        this.nullableLocaleAdapter.toJson(pp6Var, resetByExistingPasswordRequest.getLocale());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(74, "GeneratedJsonAdapter(B2BRequests.Passwords.ResetByExistingPasswordRequest)");
    }
}
