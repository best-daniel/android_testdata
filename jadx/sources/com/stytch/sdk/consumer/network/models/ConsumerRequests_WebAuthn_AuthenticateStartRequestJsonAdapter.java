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
public final class ConsumerRequests_WebAuthn_AuthenticateStartRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<ConsumerRequests.WebAuthn.AuthenticateStartRequest> constructorRef;
    private final cn6 nullableBooleanAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public ConsumerRequests_WebAuthn_AuthenticateStartRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("user_id", "domain", "return_passkey_credential_options");
        fn4 fn4Var = fn4.a;
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "userId");
        this.stringAdapter = m18Var.a(String.class, fn4Var, "domain");
        this.nullableBooleanAdapter = m18Var.a(Boolean.class, fn4Var, "isPasskey");
    }

    @Override // defpackage.cn6
    public ConsumerRequests.WebAuthn.AuthenticateStartRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        Boolean bool = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -2;
            } else if (iK == 1) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("domain", "domain", ro6Var);
                }
            } else if (iK == 2) {
                bool = (Boolean) this.nullableBooleanAdapter.fromJson(ro6Var);
                i &= -5;
            }
        }
        ro6Var.h();
        if (i == -6) {
            if (str2 != null) {
                return new ConsumerRequests.WebAuthn.AuthenticateStartRequest(str, str2, bool);
            }
            throw lmc.f("domain", "domain", ro6Var);
        }
        Constructor<ConsumerRequests.WebAuthn.AuthenticateStartRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = ConsumerRequests.WebAuthn.AuthenticateStartRequest.class.getDeclaredConstructor(String.class, String.class, Boolean.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str2 == null) {
            throw lmc.f("domain", "domain", ro6Var);
        }
        ConsumerRequests.WebAuthn.AuthenticateStartRequest authenticateStartRequestNewInstance = declaredConstructor.newInstance(str, str2, bool, Integer.valueOf(i), null);
        authenticateStartRequestNewInstance.getClass();
        return authenticateStartRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerRequests.WebAuthn.AuthenticateStartRequest authenticateStartRequest) {
        pp6Var.getClass();
        if (authenticateStartRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("user_id");
        this.nullableStringAdapter.toJson(pp6Var, authenticateStartRequest.getUserId());
        pp6Var.p("domain");
        this.stringAdapter.toJson(pp6Var, authenticateStartRequest.getDomain());
        pp6Var.p("return_passkey_credential_options");
        this.nullableBooleanAdapter.toJson(pp6Var, authenticateStartRequest.isPasskey());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(72, "GeneratedJsonAdapter(ConsumerRequests.WebAuthn.AuthenticateStartRequest)");
    }
}
