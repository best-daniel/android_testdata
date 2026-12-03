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
public final class B2BRequests_SSO_SAMLUpdateRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.SSO.SAMLUpdateRequest> constructorRef;
    private final cn6 nullableListOfConnectionRoleAssignmentAdapter;
    private final cn6 nullableListOfGroupRoleAssignmentAdapter;
    private final cn6 nullableMapOfStringStringAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_SSO_SAMLUpdateRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("connection_id", "idp_entity_id", "display_name", "attribute_mapping", "idp_sso_url", "x509_certificate", "saml_connection_implicit_role_assignments", "saml_group_implicit_role_assignments");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "connectionId");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "idpEntityId");
        this.nullableMapOfStringStringAdapter = m18Var.a(idf.i(Map.class, String.class, String.class), fn4Var, "attributeMapping");
        this.nullableListOfConnectionRoleAssignmentAdapter = m18Var.a(idf.i(List.class, ConnectionRoleAssignment.class), fn4Var, "samlConnectionImplicitRoleAssignment");
        this.nullableListOfGroupRoleAssignmentAdapter = m18Var.a(idf.i(List.class, GroupRoleAssignment.class), fn4Var, "samlGroupImplicitRoleAssignment");
    }

    @Override // defpackage.cn6
    public B2BRequests.SSO.SAMLUpdateRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        int i = -1;
        String str = null;
        String str2 = null;
        String str3 = null;
        Map map = null;
        String str4 = null;
        String str5 = null;
        List list = null;
        List list2 = null;
        while (ro6Var.l()) {
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("connectionId", "connection_id", ro6Var);
                    }
                    break;
                    break;
                case 1:
                    str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -3;
                    break;
                case 2:
                    str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -5;
                    break;
                case 3:
                    map = (Map) this.nullableMapOfStringStringAdapter.fromJson(ro6Var);
                    i &= -9;
                    break;
                case 4:
                    str4 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -17;
                    break;
                case 5:
                    str5 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -33;
                    break;
                case 6:
                    list = (List) this.nullableListOfConnectionRoleAssignmentAdapter.fromJson(ro6Var);
                    i &= -65;
                    break;
                case 7:
                    list2 = (List) this.nullableListOfGroupRoleAssignmentAdapter.fromJson(ro6Var);
                    i &= -129;
                    break;
            }
        }
        ro6Var.h();
        if (i == -255) {
            List list3 = list2;
            List list4 = list;
            String str6 = str5;
            String str7 = str4;
            Map map2 = map;
            String str8 = str3;
            String str9 = str2;
            String str10 = str;
            if (str10 != null) {
                return new B2BRequests.SSO.SAMLUpdateRequest(str10, str9, str8, map2, str7, str6, list4, list3);
            }
            throw lmc.f("connectionId", "connection_id", ro6Var);
        }
        List list5 = list2;
        List list6 = list;
        String str11 = str5;
        String str12 = str4;
        Map map3 = map;
        String str13 = str3;
        String str14 = str2;
        String str15 = str;
        Constructor<B2BRequests.SSO.SAMLUpdateRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BRequests.SSO.SAMLUpdateRequest.class.getDeclaredConstructor(String.class, String.class, String.class, Map.class, String.class, String.class, List.class, List.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str15 == null) {
            throw lmc.f("connectionId", "connection_id", ro6Var);
        }
        B2BRequests.SSO.SAMLUpdateRequest sAMLUpdateRequestNewInstance = declaredConstructor.newInstance(str15, str14, str13, map3, str12, str11, list6, list5, Integer.valueOf(i), null);
        sAMLUpdateRequestNewInstance.getClass();
        return sAMLUpdateRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.SSO.SAMLUpdateRequest sAMLUpdateRequest) {
        pp6Var.getClass();
        if (sAMLUpdateRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("connection_id");
        this.stringAdapter.toJson(pp6Var, sAMLUpdateRequest.getConnectionId());
        pp6Var.p("idp_entity_id");
        this.nullableStringAdapter.toJson(pp6Var, sAMLUpdateRequest.getIdpEntityId());
        pp6Var.p("display_name");
        this.nullableStringAdapter.toJson(pp6Var, sAMLUpdateRequest.getDisplayName());
        pp6Var.p("attribute_mapping");
        this.nullableMapOfStringStringAdapter.toJson(pp6Var, sAMLUpdateRequest.getAttributeMapping());
        pp6Var.p("idp_sso_url");
        this.nullableStringAdapter.toJson(pp6Var, sAMLUpdateRequest.getIdpSsoUrl());
        pp6Var.p("x509_certificate");
        this.nullableStringAdapter.toJson(pp6Var, sAMLUpdateRequest.getX509Certificate());
        pp6Var.p("saml_connection_implicit_role_assignments");
        this.nullableListOfConnectionRoleAssignmentAdapter.toJson(pp6Var, sAMLUpdateRequest.getSamlConnectionImplicitRoleAssignment());
        pp6Var.p("saml_group_implicit_role_assignments");
        this.nullableListOfGroupRoleAssignmentAdapter.toJson(pp6Var, sAMLUpdateRequest.getSamlGroupImplicitRoleAssignment());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(55, "GeneratedJsonAdapter(B2BRequests.SSO.SAMLUpdateRequest)");
    }
}
