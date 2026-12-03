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
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SAMLConnectionJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 listOfConnectionRoleAssignmentAdapter;
    private final cn6 listOfGroupRoleAssignmentAdapter;
    private final cn6 listOfX509CertificateAdapter;
    private final cn6 mapOfStringStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public SAMLConnectionJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("organization_id", "connection_id", "status", "attribute_mapping", "idp_entity_id", "display_name", "idp_sso_url", "acs_url", "audience_uri", "signing_certificates", "verification_certificates", "saml_connection_implicit_role_assignments", "saml_group_implicit_role_assignments");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "organizationId");
        this.mapOfStringStringAdapter = m18Var.a(idf.i(Map.class, String.class, String.class), fn4Var, "attributeMapping");
        this.listOfX509CertificateAdapter = m18Var.a(idf.i(List.class, X509Certificate.class), fn4Var, "signingCertificate");
        this.listOfConnectionRoleAssignmentAdapter = m18Var.a(idf.i(List.class, ConnectionRoleAssignment.class), fn4Var, "samlConnectionImplicitRoleAssignments");
        this.listOfGroupRoleAssignmentAdapter = m18Var.a(idf.i(List.class, GroupRoleAssignment.class), fn4Var, "samlGroupImplicitRoleAssignments");
    }

    @Override // defpackage.cn6
    public SAMLConnection fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        Map map = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        while (true) {
            String str9 = str;
            String str10 = str2;
            String str11 = str3;
            Map map2 = map;
            String str12 = str4;
            String str13 = str5;
            String str14 = str6;
            String str15 = str7;
            String str16 = str8;
            List list5 = list;
            List list6 = list2;
            List list7 = list3;
            if (!ro6Var.l()) {
                ro6Var.h();
                if (str9 == null) {
                    throw lmc.f("organizationId", "organization_id", ro6Var);
                }
                if (str10 == null) {
                    throw lmc.f("connectionId", "connection_id", ro6Var);
                }
                if (str11 == null) {
                    throw lmc.f("status", "status", ro6Var);
                }
                if (map2 == null) {
                    throw lmc.f("attributeMapping", "attribute_mapping", ro6Var);
                }
                if (str12 == null) {
                    throw lmc.f("idpEntityId", "idp_entity_id", ro6Var);
                }
                if (str13 == null) {
                    throw lmc.f("displayName", "display_name", ro6Var);
                }
                if (str14 == null) {
                    throw lmc.f("idpSSOUrl", "idp_sso_url", ro6Var);
                }
                if (str15 == null) {
                    throw lmc.f("acsUrl", "acs_url", ro6Var);
                }
                if (str16 == null) {
                    throw lmc.f("audienceUri", "audience_uri", ro6Var);
                }
                if (list5 == null) {
                    throw lmc.f("signingCertificate", "signing_certificates", ro6Var);
                }
                if (list6 == null) {
                    throw lmc.f("verificationCertificates", "verification_certificates", ro6Var);
                }
                if (list7 == null) {
                    throw lmc.f("samlConnectionImplicitRoleAssignments", "saml_connection_implicit_role_assignments", ro6Var);
                }
                if (list4 != null) {
                    return new SAMLConnection(str9, str10, str11, map2, str12, str13, str14, str15, str16, list5, list6, list7, list4);
                }
                throw lmc.f("samlGroupImplicitRoleAssignments", "saml_group_implicit_role_assignments", ro6Var);
            }
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    map = map2;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    list = list5;
                    list2 = list6;
                    list3 = list7;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("organizationId", "organization_id", ro6Var);
                    }
                    str2 = str10;
                    str3 = str11;
                    map = map2;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    list = list5;
                    list2 = list6;
                    list3 = list7;
                    break;
                case 1:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("connectionId", "connection_id", ro6Var);
                    }
                    str = str9;
                    str3 = str11;
                    map = map2;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    list = list5;
                    list2 = list6;
                    list3 = list7;
                    break;
                    break;
                case 2:
                    str3 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str3 == null) {
                        throw lmc.l("status", "status", ro6Var);
                    }
                    str = str9;
                    str2 = str10;
                    map = map2;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    list = list5;
                    list2 = list6;
                    list3 = list7;
                    break;
                    break;
                case 3:
                    map = (Map) this.mapOfStringStringAdapter.fromJson(ro6Var);
                    if (map == null) {
                        throw lmc.l("attributeMapping", "attribute_mapping", ro6Var);
                    }
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    list = list5;
                    list2 = list6;
                    list3 = list7;
                    break;
                    break;
                case 4:
                    str4 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str4 == null) {
                        throw lmc.l("idpEntityId", "idp_entity_id", ro6Var);
                    }
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    map = map2;
                    str5 = str13;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    list = list5;
                    list2 = list6;
                    list3 = list7;
                    break;
                    break;
                case 5:
                    str5 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str5 == null) {
                        throw lmc.l("displayName", "display_name", ro6Var);
                    }
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    map = map2;
                    str4 = str12;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    list = list5;
                    list2 = list6;
                    list3 = list7;
                    break;
                    break;
                case 6:
                    str6 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str6 == null) {
                        throw lmc.l("idpSSOUrl", "idp_sso_url", ro6Var);
                    }
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    map = map2;
                    str4 = str12;
                    str5 = str13;
                    str7 = str15;
                    str8 = str16;
                    list = list5;
                    list2 = list6;
                    list3 = list7;
                    break;
                    break;
                case 7:
                    str7 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str7 == null) {
                        throw lmc.l("acsUrl", "acs_url", ro6Var);
                    }
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    map = map2;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    str8 = str16;
                    list = list5;
                    list2 = list6;
                    list3 = list7;
                    break;
                    break;
                case 8:
                    str8 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str8 == null) {
                        throw lmc.l("audienceUri", "audience_uri", ro6Var);
                    }
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    map = map2;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    str7 = str15;
                    list = list5;
                    list2 = list6;
                    list3 = list7;
                    break;
                    break;
                case 9:
                    list = (List) this.listOfX509CertificateAdapter.fromJson(ro6Var);
                    if (list == null) {
                        throw lmc.l("signingCertificate", "signing_certificates", ro6Var);
                    }
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    map = map2;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    list2 = list6;
                    list3 = list7;
                    break;
                    break;
                case 10:
                    list2 = (List) this.listOfX509CertificateAdapter.fromJson(ro6Var);
                    if (list2 == null) {
                        throw lmc.l("verificationCertificates", "verification_certificates", ro6Var);
                    }
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    map = map2;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    list = list5;
                    list3 = list7;
                    break;
                    break;
                case 11:
                    list3 = (List) this.listOfConnectionRoleAssignmentAdapter.fromJson(ro6Var);
                    if (list3 == null) {
                        throw lmc.l("samlConnectionImplicitRoleAssignments", "saml_connection_implicit_role_assignments", ro6Var);
                    }
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    map = map2;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    list = list5;
                    list2 = list6;
                    break;
                    break;
                case 12:
                    list4 = (List) this.listOfGroupRoleAssignmentAdapter.fromJson(ro6Var);
                    if (list4 == null) {
                        throw lmc.l("samlGroupImplicitRoleAssignments", "saml_group_implicit_role_assignments", ro6Var);
                    }
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    map = map2;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    list = list5;
                    list2 = list6;
                    list3 = list7;
                    break;
                default:
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    map = map2;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    list = list5;
                    list2 = list6;
                    list3 = list7;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, SAMLConnection sAMLConnection) {
        pp6Var.getClass();
        if (sAMLConnection == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, sAMLConnection.getOrganizationId());
        pp6Var.p("connection_id");
        this.stringAdapter.toJson(pp6Var, sAMLConnection.getConnectionId());
        pp6Var.p("status");
        this.stringAdapter.toJson(pp6Var, sAMLConnection.getStatus());
        pp6Var.p("attribute_mapping");
        this.mapOfStringStringAdapter.toJson(pp6Var, sAMLConnection.getAttributeMapping());
        pp6Var.p("idp_entity_id");
        this.stringAdapter.toJson(pp6Var, sAMLConnection.getIdpEntityId());
        pp6Var.p("display_name");
        this.stringAdapter.toJson(pp6Var, sAMLConnection.getDisplayName());
        pp6Var.p("idp_sso_url");
        this.stringAdapter.toJson(pp6Var, sAMLConnection.getIdpSSOUrl());
        pp6Var.p("acs_url");
        this.stringAdapter.toJson(pp6Var, sAMLConnection.getAcsUrl());
        pp6Var.p("audience_uri");
        this.stringAdapter.toJson(pp6Var, sAMLConnection.getAudienceUri());
        pp6Var.p("signing_certificates");
        this.listOfX509CertificateAdapter.toJson(pp6Var, sAMLConnection.getSigningCertificate());
        pp6Var.p("verification_certificates");
        this.listOfX509CertificateAdapter.toJson(pp6Var, sAMLConnection.getVerificationCertificates());
        pp6Var.p("saml_connection_implicit_role_assignments");
        this.listOfConnectionRoleAssignmentAdapter.toJson(pp6Var, sAMLConnection.getSamlConnectionImplicitRoleAssignments());
        pp6Var.p("saml_group_implicit_role_assignments");
        this.listOfGroupRoleAssignmentAdapter.toJson(pp6Var, sAMLConnection.getSamlGroupImplicitRoleAssignments());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(36, "GeneratedJsonAdapter(SAMLConnection)");
    }
}
