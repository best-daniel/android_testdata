package com.stytch.sdk.b2b.network.models;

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
public final class B2BSSOOIDCUpdateConnectionResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BSSOOIDCUpdateConnectionResponseData> constructorRef;
    private final cn6 nullableStringAdapter;
    private final cn6 oIDCConnectionAdapter;
    private final po6 options;

    public B2BSSOOIDCUpdateConnectionResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("connection", "warning");
        fn4 fn4Var = fn4.a;
        this.oIDCConnectionAdapter = m18Var.a(OIDCConnection.class, fn4Var, "connection");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "warning");
    }

    @Override // defpackage.cn6
    public B2BSSOOIDCUpdateConnectionResponseData fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        OIDCConnection oIDCConnection = null;
        String str = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                oIDCConnection = (OIDCConnection) this.oIDCConnectionAdapter.fromJson(ro6Var);
                if (oIDCConnection == null) {
                    throw lmc.l("connection", "connection", ro6Var);
                }
            } else if (iK == 1) {
                str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i = -3;
            }
        }
        ro6Var.h();
        if (i == -3) {
            if (oIDCConnection != null) {
                return new B2BSSOOIDCUpdateConnectionResponseData(oIDCConnection, str);
            }
            throw lmc.f("connection", "connection", ro6Var);
        }
        Constructor<B2BSSOOIDCUpdateConnectionResponseData> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BSSOOIDCUpdateConnectionResponseData.class.getDeclaredConstructor(OIDCConnection.class, String.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (oIDCConnection == null) {
            throw lmc.f("connection", "connection", ro6Var);
        }
        B2BSSOOIDCUpdateConnectionResponseData b2BSSOOIDCUpdateConnectionResponseDataNewInstance = declaredConstructor.newInstance(oIDCConnection, str, Integer.valueOf(i), null);
        b2BSSOOIDCUpdateConnectionResponseDataNewInstance.getClass();
        return b2BSSOOIDCUpdateConnectionResponseDataNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BSSOOIDCUpdateConnectionResponseData b2BSSOOIDCUpdateConnectionResponseData) {
        pp6Var.getClass();
        if (b2BSSOOIDCUpdateConnectionResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("connection");
        this.oIDCConnectionAdapter.toJson(pp6Var, b2BSSOOIDCUpdateConnectionResponseData.getConnection());
        pp6Var.p("warning");
        this.nullableStringAdapter.toJson(pp6Var, b2BSSOOIDCUpdateConnectionResponseData.getWarning());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(60, "GeneratedJsonAdapter(B2BSSOOIDCUpdateConnectionResponseData)");
    }
}
