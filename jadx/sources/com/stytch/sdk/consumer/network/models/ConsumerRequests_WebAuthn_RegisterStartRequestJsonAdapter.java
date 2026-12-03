package com.stytch.sdk.consumer.network.models;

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
public final class ConsumerRequests_WebAuthn_RegisterStartRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<ConsumerRequests.WebAuthn.RegisterStartRequest> constructorRef;
    private final cn6 nullableBooleanAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public ConsumerRequests_WebAuthn_RegisterStartRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("domain", "user_agent", "authenticator_type", "return_passkey_credential_options");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "domain");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "userAgent");
        this.nullableBooleanAdapter = m18Var.a(Boolean.class, fn4Var, "isPasskey");
    }

    @Override // defpackage.cn6
    public ConsumerRequests.WebAuthn.RegisterStartRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        Boolean bool = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("domain", "domain", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -3;
            } else if (iK == 2) {
                str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -5;
            } else if (iK == 3) {
                bool = (Boolean) this.nullableBooleanAdapter.fromJson(ro6Var);
                i &= -9;
            }
        }
        ro6Var.h();
        if (i == -15) {
            if (str != null) {
                return new ConsumerRequests.WebAuthn.RegisterStartRequest(str, str2, str3, bool);
            }
            throw lmc.f("domain", "domain", ro6Var);
        }
        Constructor<ConsumerRequests.WebAuthn.RegisterStartRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = ConsumerRequests.WebAuthn.RegisterStartRequest.class.getDeclaredConstructor(String.class, String.class, String.class, Boolean.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str == null) {
            throw lmc.f("domain", "domain", ro6Var);
        }
        ConsumerRequests.WebAuthn.RegisterStartRequest registerStartRequestNewInstance = declaredConstructor.newInstance(str, str2, str3, bool, Integer.valueOf(i), null);
        registerStartRequestNewInstance.getClass();
        return registerStartRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerRequests.WebAuthn.RegisterStartRequest registerStartRequest) {
        pp6Var.getClass();
        if (registerStartRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("domain");
        this.stringAdapter.toJson(pp6Var, registerStartRequest.getDomain());
        pp6Var.p("user_agent");
        this.nullableStringAdapter.toJson(pp6Var, registerStartRequest.getUserAgent());
        pp6Var.p("authenticator_type");
        this.nullableStringAdapter.toJson(pp6Var, registerStartRequest.getAuthenticatorType());
        pp6Var.p("return_passkey_credential_options");
        this.nullableBooleanAdapter.toJson(pp6Var, registerStartRequest.isPasskey());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(68, "GeneratedJsonAdapter(ConsumerRequests.WebAuthn.RegisterStartRequest)");
    }
}
