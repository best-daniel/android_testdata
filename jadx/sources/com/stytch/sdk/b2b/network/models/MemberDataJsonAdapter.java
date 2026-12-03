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
public final class MemberDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 booleanAdapter;
    private final cn6 listOfSSORegistrationAdapter;
    private final cn6 nullableListOfRetiredEmailAddressAdapter;
    private final cn6 nullableMapOfStringNullableAnyAdapter;
    private final cn6 nullableMfaMethodAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public MemberDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("organization_id", "member_id", "email_address", "status", "name", "trusted_metadata", "untrusted_metadata", "sso_registrations", "member_password_id", "email_address_verified", "retired_email_addresses", "is_breakglass", "mfa_enrolled", "mfa_phone_number", "mfa_phone_number_verified", "default_mfa_method", "totp_registration_id");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "organizationId");
        this.nullableMapOfStringNullableAnyAdapter = m18Var.a(idf.i(Map.class, String.class, Object.class), fn4Var, "trustedMetadata");
        this.listOfSSORegistrationAdapter = m18Var.a(idf.i(List.class, SSORegistration.class), fn4Var, "ssoRegistrations");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "memberPasswordId");
        this.booleanAdapter = m18Var.a(Boolean.TYPE, fn4Var, "emailAddressVerified");
        this.nullableListOfRetiredEmailAddressAdapter = m18Var.a(idf.i(List.class, RetiredEmailAddress.class), fn4Var, "retiredEmailAddresses");
        this.nullableMfaMethodAdapter = m18Var.a(MfaMethod.class, fn4Var, "defaultMfaMethod");
    }

    @Override // defpackage.cn6
    public MemberData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Boolean bool = null;
        Boolean bool2 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        Map map = null;
        Map map2 = null;
        List list = null;
        String str6 = null;
        Boolean bool3 = null;
        List list2 = null;
        Boolean bool4 = null;
        String str7 = null;
        MfaMethod mfaMethod = null;
        String str8 = null;
        while (true) {
            Boolean bool5 = bool;
            Boolean bool6 = bool2;
            String str9 = str;
            String str10 = str2;
            String str11 = str3;
            String str12 = str4;
            String str13 = str5;
            Map map3 = map;
            Map map4 = map2;
            List list3 = list;
            String str14 = str6;
            Boolean bool7 = bool3;
            List list4 = list2;
            Boolean bool8 = bool4;
            if (!ro6Var.l()) {
                ro6Var.h();
                if (str9 == null) {
                    throw lmc.f("organizationId", "organization_id", ro6Var);
                }
                if (str10 == null) {
                    throw lmc.f("memberId", "member_id", ro6Var);
                }
                if (str11 == null) {
                    throw lmc.f("email", "email_address", ro6Var);
                }
                if (str12 == null) {
                    throw lmc.f("status", "status", ro6Var);
                }
                if (str13 == null) {
                    throw lmc.f("name", "name", ro6Var);
                }
                if (list3 == null) {
                    throw lmc.f("ssoRegistrations", "sso_registrations", ro6Var);
                }
                if (bool5 == null) {
                    throw lmc.f("emailAddressVerified", "email_address_verified", ro6Var);
                }
                boolean zBooleanValue = bool5.booleanValue();
                if (bool6 == null) {
                    throw lmc.f("isBreakglass", "is_breakglass", ro6Var);
                }
                boolean zBooleanValue2 = bool6.booleanValue();
                if (bool7 == null) {
                    throw lmc.f("mfaEnrolled", "mfa_enrolled", ro6Var);
                }
                boolean zBooleanValue3 = bool7.booleanValue();
                if (bool8 != null) {
                    return new MemberData(str9, str10, str11, str12, str13, map3, map4, list3, str14, zBooleanValue, list4, zBooleanValue2, zBooleanValue3, str7, bool8.booleanValue(), mfaMethod, str8);
                }
                throw lmc.f("mfaPhoneNumberVerified", "mfa_phone_number_verified", ro6Var);
            }
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    bool = bool5;
                    bool2 = bool6;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    map = map3;
                    map2 = map4;
                    list = list3;
                    str6 = str14;
                    bool3 = bool7;
                    list2 = list4;
                    bool4 = bool8;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("organizationId", "organization_id", ro6Var);
                    }
                    bool = bool5;
                    bool2 = bool6;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    map = map3;
                    map2 = map4;
                    list = list3;
                    str6 = str14;
                    bool3 = bool7;
                    list2 = list4;
                    bool4 = bool8;
                    break;
                    break;
                case 1:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("memberId", "member_id", ro6Var);
                    }
                    bool = bool5;
                    bool2 = bool6;
                    str = str9;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    map = map3;
                    map2 = map4;
                    list = list3;
                    str6 = str14;
                    bool3 = bool7;
                    list2 = list4;
                    bool4 = bool8;
                    break;
                    break;
                case 2:
                    str3 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str3 == null) {
                        throw lmc.l("email", "email_address", ro6Var);
                    }
                    bool = bool5;
                    bool2 = bool6;
                    str = str9;
                    str2 = str10;
                    str4 = str12;
                    str5 = str13;
                    map = map3;
                    map2 = map4;
                    list = list3;
                    str6 = str14;
                    bool3 = bool7;
                    list2 = list4;
                    bool4 = bool8;
                    break;
                    break;
                case 3:
                    str4 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str4 == null) {
                        throw lmc.l("status", "status", ro6Var);
                    }
                    bool = bool5;
                    bool2 = bool6;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str5 = str13;
                    map = map3;
                    map2 = map4;
                    list = list3;
                    str6 = str14;
                    bool3 = bool7;
                    list2 = list4;
                    bool4 = bool8;
                    break;
                    break;
                case 4:
                    str5 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str5 == null) {
                        throw lmc.l("name", "name", ro6Var);
                    }
                    bool = bool5;
                    bool2 = bool6;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    map = map3;
                    map2 = map4;
                    list = list3;
                    str6 = str14;
                    bool3 = bool7;
                    list2 = list4;
                    bool4 = bool8;
                    break;
                    break;
                case 5:
                    map = (Map) this.nullableMapOfStringNullableAnyAdapter.fromJson(ro6Var);
                    bool = bool5;
                    bool2 = bool6;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    map2 = map4;
                    list = list3;
                    str6 = str14;
                    bool3 = bool7;
                    list2 = list4;
                    bool4 = bool8;
                    break;
                case 6:
                    map2 = (Map) this.nullableMapOfStringNullableAnyAdapter.fromJson(ro6Var);
                    bool = bool5;
                    bool2 = bool6;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    map = map3;
                    list = list3;
                    str6 = str14;
                    bool3 = bool7;
                    list2 = list4;
                    bool4 = bool8;
                    break;
                case 7:
                    list = (List) this.listOfSSORegistrationAdapter.fromJson(ro6Var);
                    if (list == null) {
                        throw lmc.l("ssoRegistrations", "sso_registrations", ro6Var);
                    }
                    bool = bool5;
                    bool2 = bool6;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    map = map3;
                    map2 = map4;
                    str6 = str14;
                    bool3 = bool7;
                    list2 = list4;
                    bool4 = bool8;
                    break;
                    break;
                case 8:
                    str6 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    bool = bool5;
                    bool2 = bool6;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    map = map3;
                    map2 = map4;
                    list = list3;
                    bool3 = bool7;
                    list2 = list4;
                    bool4 = bool8;
                    break;
                case 9:
                    bool = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool == null) {
                        throw lmc.l("emailAddressVerified", "email_address_verified", ro6Var);
                    }
                    bool2 = bool6;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    map = map3;
                    map2 = map4;
                    list = list3;
                    str6 = str14;
                    bool3 = bool7;
                    list2 = list4;
                    bool4 = bool8;
                    break;
                case 10:
                    list2 = (List) this.nullableListOfRetiredEmailAddressAdapter.fromJson(ro6Var);
                    bool = bool5;
                    bool2 = bool6;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    map = map3;
                    map2 = map4;
                    list = list3;
                    str6 = str14;
                    bool3 = bool7;
                    bool4 = bool8;
                    break;
                case 11:
                    bool2 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool2 == null) {
                        throw lmc.l("isBreakglass", "is_breakglass", ro6Var);
                    }
                    bool = bool5;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    map = map3;
                    map2 = map4;
                    list = list3;
                    str6 = str14;
                    bool3 = bool7;
                    list2 = list4;
                    bool4 = bool8;
                    break;
                    break;
                case 12:
                    bool3 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool3 == null) {
                        throw lmc.l("mfaEnrolled", "mfa_enrolled", ro6Var);
                    }
                    bool = bool5;
                    bool2 = bool6;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    map = map3;
                    map2 = map4;
                    list = list3;
                    str6 = str14;
                    list2 = list4;
                    bool4 = bool8;
                    break;
                    break;
                case 13:
                    str7 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    bool = bool5;
                    bool2 = bool6;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    map = map3;
                    map2 = map4;
                    list = list3;
                    str6 = str14;
                    bool3 = bool7;
                    list2 = list4;
                    bool4 = bool8;
                    break;
                case 14:
                    bool4 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool4 == null) {
                        throw lmc.l("mfaPhoneNumberVerified", "mfa_phone_number_verified", ro6Var);
                    }
                    bool = bool5;
                    bool2 = bool6;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    map = map3;
                    map2 = map4;
                    list = list3;
                    str6 = str14;
                    bool3 = bool7;
                    list2 = list4;
                    break;
                    break;
                case 15:
                    mfaMethod = (MfaMethod) this.nullableMfaMethodAdapter.fromJson(ro6Var);
                    bool = bool5;
                    bool2 = bool6;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    map = map3;
                    map2 = map4;
                    list = list3;
                    str6 = str14;
                    bool3 = bool7;
                    list2 = list4;
                    bool4 = bool8;
                    break;
                case 16:
                    str8 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    bool = bool5;
                    bool2 = bool6;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    map = map3;
                    map2 = map4;
                    list = list3;
                    str6 = str14;
                    bool3 = bool7;
                    list2 = list4;
                    bool4 = bool8;
                    break;
                default:
                    bool = bool5;
                    bool2 = bool6;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    map = map3;
                    map2 = map4;
                    list = list3;
                    str6 = str14;
                    bool3 = bool7;
                    list2 = list4;
                    bool4 = bool8;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, MemberData memberData) {
        pp6Var.getClass();
        if (memberData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, memberData.getOrganizationId());
        pp6Var.p("member_id");
        this.stringAdapter.toJson(pp6Var, memberData.getMemberId());
        pp6Var.p("email_address");
        this.stringAdapter.toJson(pp6Var, memberData.getEmail());
        pp6Var.p("status");
        this.stringAdapter.toJson(pp6Var, memberData.getStatus());
        pp6Var.p("name");
        this.stringAdapter.toJson(pp6Var, memberData.getName());
        pp6Var.p("trusted_metadata");
        this.nullableMapOfStringNullableAnyAdapter.toJson(pp6Var, memberData.getTrustedMetadata());
        pp6Var.p("untrusted_metadata");
        this.nullableMapOfStringNullableAnyAdapter.toJson(pp6Var, memberData.getUntrustedMetadata());
        pp6Var.p("sso_registrations");
        this.listOfSSORegistrationAdapter.toJson(pp6Var, memberData.getSsoRegistrations());
        pp6Var.p("member_password_id");
        this.nullableStringAdapter.toJson(pp6Var, memberData.getMemberPasswordId());
        pp6Var.p("email_address_verified");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(memberData.getEmailAddressVerified()));
        pp6Var.p("retired_email_addresses");
        this.nullableListOfRetiredEmailAddressAdapter.toJson(pp6Var, memberData.getRetiredEmailAddresses());
        pp6Var.p("is_breakglass");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(memberData.isBreakglass()));
        pp6Var.p("mfa_enrolled");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(memberData.getMfaEnrolled()));
        pp6Var.p("mfa_phone_number");
        this.nullableStringAdapter.toJson(pp6Var, memberData.getMfaPhoneNumber());
        pp6Var.p("mfa_phone_number_verified");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(memberData.getMfaPhoneNumberVerified()));
        pp6Var.p("default_mfa_method");
        this.nullableMfaMethodAdapter.toJson(pp6Var, memberData.getDefaultMfaMethod());
        pp6Var.p("totp_registration_id");
        this.nullableStringAdapter.toJson(pp6Var, memberData.getTotpRegistrationId());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(32, "GeneratedJsonAdapter(MemberData)");
    }
}
