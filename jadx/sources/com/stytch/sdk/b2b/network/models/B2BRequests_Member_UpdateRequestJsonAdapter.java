package com.stytch.sdk.b2b.network.models;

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
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BRequests_Member_UpdateRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.Member.UpdateRequest> constructorRef;
    private final cn6 nullableBooleanAdapter;
    private final cn6 nullableMapOfStringNullableAnyAdapter;
    private final cn6 nullableMfaMethodAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;

    public B2BRequests_Member_UpdateRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("name", "untrusted_metadata", "mfa_enrolled", "mfa_phone_number", "default_mfa_method");
        fn4 fn4Var = fn4.a;
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "name");
        this.nullableMapOfStringNullableAnyAdapter = m18Var.a(idf.i(Map.class, String.class, Object.class), fn4Var, "untrustedMetadata");
        this.nullableBooleanAdapter = m18Var.a(Boolean.class, fn4Var, "mfaEnrolled");
        this.nullableMfaMethodAdapter = m18Var.a(MfaMethod.class, fn4Var, "defaultMfaMethod");
    }

    @Override // defpackage.cn6
    public B2BRequests.Member.UpdateRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        Map map = null;
        Boolean bool = null;
        String str2 = null;
        MfaMethod mfaMethod = null;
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
                map = (Map) this.nullableMapOfStringNullableAnyAdapter.fromJson(ro6Var);
                i &= -3;
            } else if (iK == 2) {
                bool = (Boolean) this.nullableBooleanAdapter.fromJson(ro6Var);
                i &= -5;
            } else if (iK == 3) {
                str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -9;
            } else if (iK == 4) {
                mfaMethod = (MfaMethod) this.nullableMfaMethodAdapter.fromJson(ro6Var);
                i &= -17;
            }
        }
        ro6Var.h();
        if (i == -32) {
            MfaMethod mfaMethod2 = mfaMethod;
            String str3 = str2;
            return new B2BRequests.Member.UpdateRequest(str, map, bool, str3, mfaMethod2);
        }
        MfaMethod mfaMethod3 = mfaMethod;
        String str4 = str2;
        Boolean bool2 = bool;
        Map map2 = map;
        String str5 = str;
        Constructor<B2BRequests.Member.UpdateRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BRequests.Member.UpdateRequest.class.getDeclaredConstructor(String.class, Map.class, Boolean.class, String.class, MfaMethod.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        B2BRequests.Member.UpdateRequest updateRequestNewInstance = declaredConstructor.newInstance(str5, map2, bool2, str4, mfaMethod3, Integer.valueOf(i), null);
        updateRequestNewInstance.getClass();
        return updateRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.Member.UpdateRequest updateRequest) {
        pp6Var.getClass();
        if (updateRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("name");
        this.nullableStringAdapter.toJson(pp6Var, updateRequest.getName());
        pp6Var.p("untrusted_metadata");
        this.nullableMapOfStringNullableAnyAdapter.toJson(pp6Var, updateRequest.getUntrustedMetadata());
        pp6Var.p("mfa_enrolled");
        this.nullableBooleanAdapter.toJson(pp6Var, updateRequest.getMfaEnrolled());
        pp6Var.p("mfa_phone_number");
        this.nullableStringAdapter.toJson(pp6Var, updateRequest.getMfaPhoneNumber());
        pp6Var.p("default_mfa_method");
        this.nullableMfaMethodAdapter.toJson(pp6Var, updateRequest.getDefaultMfaMethod());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(54, "GeneratedJsonAdapter(B2BRequests.Member.UpdateRequest)");
    }
}
