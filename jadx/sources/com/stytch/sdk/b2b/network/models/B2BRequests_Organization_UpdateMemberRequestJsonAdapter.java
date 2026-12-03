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
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BRequests_Organization_UpdateMemberRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.Organization.UpdateMemberRequest> constructorRef;
    private final cn6 nullableBooleanAdapter;
    private final cn6 nullableListOfStringAdapter;
    private final cn6 nullableMapOfStringNullableAnyAdapter;
    private final cn6 nullableMfaMethodAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;

    public B2BRequests_Organization_UpdateMemberRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("email_address", "name", "is_breakglass", "mfa_enrolled", "mfa_phone_number", "untrusted_metadata", "roles", "preserve_existing_sessions", "default_mfa_method");
        fn4 fn4Var = fn4.a;
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "emailAddress");
        this.nullableBooleanAdapter = m18Var.a(Boolean.class, fn4Var, "isBreakGlass");
        this.nullableMapOfStringNullableAnyAdapter = m18Var.a(idf.i(Map.class, String.class, Object.class), fn4Var, "untrustedMetadata");
        this.nullableListOfStringAdapter = m18Var.a(idf.i(List.class, String.class), fn4Var, "roles");
        this.nullableMfaMethodAdapter = m18Var.a(MfaMethod.class, fn4Var, "defaultMfaMethod");
    }

    @Override // defpackage.cn6
    public B2BRequests.Organization.UpdateMemberRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        int i = -1;
        String str = null;
        String str2 = null;
        Boolean bool = null;
        Boolean bool2 = null;
        String str3 = null;
        Map map = null;
        List list = null;
        Boolean bool3 = null;
        MfaMethod mfaMethod = null;
        while (ro6Var.l()) {
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    break;
                case 0:
                    str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -2;
                    break;
                case 1:
                    str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -3;
                    break;
                case 2:
                    bool = (Boolean) this.nullableBooleanAdapter.fromJson(ro6Var);
                    i &= -5;
                    break;
                case 3:
                    bool2 = (Boolean) this.nullableBooleanAdapter.fromJson(ro6Var);
                    i &= -9;
                    break;
                case 4:
                    str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -17;
                    break;
                case 5:
                    map = (Map) this.nullableMapOfStringNullableAnyAdapter.fromJson(ro6Var);
                    i &= -33;
                    break;
                case 6:
                    list = (List) this.nullableListOfStringAdapter.fromJson(ro6Var);
                    i &= -65;
                    break;
                case 7:
                    bool3 = (Boolean) this.nullableBooleanAdapter.fromJson(ro6Var);
                    i &= -129;
                    break;
                case 8:
                    mfaMethod = (MfaMethod) this.nullableMfaMethodAdapter.fromJson(ro6Var);
                    i &= -257;
                    break;
            }
        }
        ro6Var.h();
        if (i == -512) {
            MfaMethod mfaMethod2 = mfaMethod;
            Boolean bool4 = bool3;
            List list2 = list;
            Map map2 = map;
            String str4 = str3;
            Boolean bool5 = bool2;
            return new B2BRequests.Organization.UpdateMemberRequest(str, str2, bool, bool5, str4, map2, list2, bool4, mfaMethod2);
        }
        MfaMethod mfaMethod3 = mfaMethod;
        Boolean bool6 = bool3;
        List list3 = list;
        Map map3 = map;
        String str5 = str3;
        Boolean bool7 = bool2;
        Boolean bool8 = bool;
        String str6 = str2;
        String str7 = str;
        Constructor<B2BRequests.Organization.UpdateMemberRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BRequests.Organization.UpdateMemberRequest.class.getDeclaredConstructor(String.class, String.class, Boolean.class, Boolean.class, String.class, Map.class, List.class, Boolean.class, MfaMethod.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        B2BRequests.Organization.UpdateMemberRequest updateMemberRequestNewInstance = declaredConstructor.newInstance(str7, str6, bool8, bool7, str5, map3, list3, bool6, mfaMethod3, Integer.valueOf(i), null);
        updateMemberRequestNewInstance.getClass();
        return updateMemberRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.Organization.UpdateMemberRequest updateMemberRequest) {
        pp6Var.getClass();
        if (updateMemberRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("email_address");
        this.nullableStringAdapter.toJson(pp6Var, updateMemberRequest.getEmailAddress());
        pp6Var.p("name");
        this.nullableStringAdapter.toJson(pp6Var, updateMemberRequest.getName());
        pp6Var.p("is_breakglass");
        this.nullableBooleanAdapter.toJson(pp6Var, updateMemberRequest.isBreakGlass());
        pp6Var.p("mfa_enrolled");
        this.nullableBooleanAdapter.toJson(pp6Var, updateMemberRequest.getMfaEnrolled());
        pp6Var.p("mfa_phone_number");
        this.nullableStringAdapter.toJson(pp6Var, updateMemberRequest.getMfaPhoneNumber());
        pp6Var.p("untrusted_metadata");
        this.nullableMapOfStringNullableAnyAdapter.toJson(pp6Var, updateMemberRequest.getUntrustedMetadata());
        pp6Var.p("roles");
        this.nullableListOfStringAdapter.toJson(pp6Var, updateMemberRequest.getRoles());
        pp6Var.p("preserve_existing_sessions");
        this.nullableBooleanAdapter.toJson(pp6Var, updateMemberRequest.getPreserveExistingSessions());
        pp6Var.p("default_mfa_method");
        this.nullableMfaMethodAdapter.toJson(pp6Var, updateMemberRequest.getDefaultMfaMethod());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(66, "GeneratedJsonAdapter(B2BRequests.Organization.UpdateMemberRequest)");
    }
}
