package com.stytch.sdk.common.network.models;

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
public final class StytchErrorResponseJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<StytchErrorResponse> constructorRef;
    private final cn6 intAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public StytchErrorResponseJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("status_code", "request_id", "error_type", "error_message", "error_url");
        Class cls = Integer.TYPE;
        fn4 fn4Var = fn4.a;
        this.intAdapter = m18Var.a(cls, fn4Var, "statusCode");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "requestId");
        this.stringAdapter = m18Var.a(String.class, fn4Var, "errorType");
    }

    @Override // defpackage.cn6
    public StytchErrorResponse fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        Integer num = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                num = (Integer) this.intAdapter.fromJson(ro6Var);
                if (num == null) {
                    throw lmc.l("statusCode", "status_code", ro6Var);
                }
            } else if (iK == 1) {
                str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -3;
            } else if (iK == 2) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("errorType", "error_type", ro6Var);
                }
            } else if (iK == 3) {
                str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
            } else if (iK == 4) {
                str4 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -17;
            }
        }
        ro6Var.h();
        if (i == -19) {
            String str5 = str3;
            String str6 = str;
            if (num == null) {
                throw lmc.f("statusCode", "status_code", ro6Var);
            }
            String str7 = str4;
            String str8 = str2;
            int iIntValue = num.intValue();
            if (str8 != null) {
                return new StytchErrorResponse(iIntValue, str6, str8, str5, str7);
            }
            throw lmc.f("errorType", "error_type", ro6Var);
        }
        String str9 = str3;
        String str10 = str;
        String str11 = str4;
        String str12 = str2;
        Constructor<StytchErrorResponse> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class cls = lmc.c;
            Class cls2 = Integer.TYPE;
            declaredConstructor = StytchErrorResponse.class.getDeclaredConstructor(cls2, String.class, String.class, String.class, String.class, cls2, cls);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        Constructor<StytchErrorResponse> constructor = declaredConstructor;
        if (num == null) {
            throw lmc.f("statusCode", "status_code", ro6Var);
        }
        if (str12 == null) {
            throw lmc.f("errorType", "error_type", ro6Var);
        }
        StytchErrorResponse stytchErrorResponseNewInstance = constructor.newInstance(num, str10, str12, str9, str11, Integer.valueOf(i), null);
        stytchErrorResponseNewInstance.getClass();
        return stytchErrorResponseNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, StytchErrorResponse stytchErrorResponse) {
        pp6Var.getClass();
        if (stytchErrorResponse == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("status_code");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(stytchErrorResponse.getStatusCode()));
        pp6Var.p("request_id");
        this.nullableStringAdapter.toJson(pp6Var, stytchErrorResponse.getRequestId());
        pp6Var.p("error_type");
        this.stringAdapter.toJson(pp6Var, stytchErrorResponse.getErrorType());
        pp6Var.p("error_message");
        this.nullableStringAdapter.toJson(pp6Var, stytchErrorResponse.getErrorMessage());
        pp6Var.p("error_url");
        this.nullableStringAdapter.toJson(pp6Var, stytchErrorResponse.getErrorUrl());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(41, "GeneratedJsonAdapter(StytchErrorResponse)");
    }
}
