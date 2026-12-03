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
public final class B2BRequests_Organization_CreateMemberRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.Organization.CreateMemberRequest> constructorRef;
    private final cn6 nullableBooleanAdapter;
    private final cn6 nullableListOfStringAdapter;
    private final cn6 nullableMapOfStringNullableAnyAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_Organization_CreateMemberRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("email_address", "name", "is_breakglass", "mfa_enrolled", "mfa_phone_number", "untrusted_metadata", "create_member_as_pending", "roles");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "emailAddress");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "name");
        this.nullableBooleanAdapter = m18Var.a(Boolean.class, fn4Var, "isBreakGlass");
        this.nullableMapOfStringNullableAnyAdapter = m18Var.a(idf.i(Map.class, String.class, Object.class), fn4Var, "untrustedMetadata");
        this.nullableListOfStringAdapter = m18Var.a(idf.i(List.class, String.class), fn4Var, "roles");
    }

    @Override // defpackage.cn6
    public B2BRequests.Organization.CreateMemberRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        int i = -1;
        String str = null;
        String str2 = null;
        Boolean bool = null;
        Boolean bool2 = null;
        String str3 = null;
        Map map = null;
        Boolean bool3 = null;
        List list = null;
        while (ro6Var.l()) {
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("emailAddress", "email_address", ro6Var);
                    }
                    break;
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
                    bool3 = (Boolean) this.nullableBooleanAdapter.fromJson(ro6Var);
                    i &= -65;
                    break;
                case 7:
                    list = (List) this.nullableListOfStringAdapter.fromJson(ro6Var);
                    i &= -129;
                    break;
            }
        }
        ro6Var.h();
        if (i == -255) {
            List list2 = list;
            Boolean bool4 = bool3;
            Map map2 = map;
            String str4 = str3;
            Boolean bool5 = bool2;
            Boolean bool6 = bool;
            String str5 = str2;
            String str6 = str;
            if (str6 != null) {
                return new B2BRequests.Organization.CreateMemberRequest(str6, str5, bool6, bool5, str4, map2, bool4, list2);
            }
            throw lmc.f("emailAddress", "email_address", ro6Var);
        }
        List list3 = list;
        Boolean bool7 = bool3;
        Map map3 = map;
        String str7 = str3;
        Boolean bool8 = bool2;
        Boolean bool9 = bool;
        String str8 = str2;
        String str9 = str;
        Constructor<B2BRequests.Organization.CreateMemberRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BRequests.Organization.CreateMemberRequest.class.getDeclaredConstructor(String.class, String.class, Boolean.class, Boolean.class, String.class, Map.class, Boolean.class, List.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str9 == null) {
            throw lmc.f("emailAddress", "email_address", ro6Var);
        }
        B2BRequests.Organization.CreateMemberRequest createMemberRequestNewInstance = declaredConstructor.newInstance(str9, str8, bool9, bool8, str7, map3, bool7, list3, Integer.valueOf(i), null);
        createMemberRequestNewInstance.getClass();
        return createMemberRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.Organization.CreateMemberRequest createMemberRequest) {
        pp6Var.getClass();
        if (createMemberRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("email_address");
        this.stringAdapter.toJson(pp6Var, createMemberRequest.getEmailAddress());
        pp6Var.p("name");
        this.nullableStringAdapter.toJson(pp6Var, createMemberRequest.getName());
        pp6Var.p("is_breakglass");
        this.nullableBooleanAdapter.toJson(pp6Var, createMemberRequest.isBreakGlass());
        pp6Var.p("mfa_enrolled");
        this.nullableBooleanAdapter.toJson(pp6Var, createMemberRequest.getMfaEnrolled());
        pp6Var.p("mfa_phone_number");
        this.nullableStringAdapter.toJson(pp6Var, createMemberRequest.getMfaPhoneNumber());
        pp6Var.p("untrusted_metadata");
        this.nullableMapOfStringNullableAnyAdapter.toJson(pp6Var, createMemberRequest.getUntrustedMetadata());
        pp6Var.p("create_member_as_pending");
        this.nullableBooleanAdapter.toJson(pp6Var, createMemberRequest.getCreateMemberAsPending());
        pp6Var.p("roles");
        this.nullableListOfStringAdapter.toJson(pp6Var, createMemberRequest.getRoles());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(66, "GeneratedJsonAdapter(B2BRequests.Organization.CreateMemberRequest)");
    }
}
