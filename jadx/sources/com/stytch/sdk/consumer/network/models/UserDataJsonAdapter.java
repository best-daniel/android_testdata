package com.stytch.sdk.consumer.network.models;

import com.stytch.sdk.common.network.models.BiometricRegistrations;
import com.stytch.sdk.common.network.models.CryptoWalletData;
import com.stytch.sdk.common.network.models.EmailData;
import com.stytch.sdk.common.network.models.NameData;
import com.stytch.sdk.common.network.models.Password;
import com.stytch.sdk.common.network.models.PhoneNumber;
import com.stytch.sdk.common.network.models.Provider;
import com.stytch.sdk.common.network.models.TOTP;
import com.stytch.sdk.common.network.models.WebAuthNRegistrations;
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
import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UserDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 dateAdapter;
    private final cn6 listOfBiometricRegistrationsAdapter;
    private final cn6 listOfCryptoWalletDataAdapter;
    private final cn6 listOfEmailDataAdapter;
    private final cn6 listOfPhoneNumberAdapter;
    private final cn6 listOfProviderAdapter;
    private final cn6 listOfTOTPAdapter;
    private final cn6 listOfWebAuthNRegistrationsAdapter;
    private final cn6 nameDataAdapter;
    private final cn6 nullableIntAdapter;
    private final cn6 nullableMapOfStringNullableAnyAdapter;
    private final cn6 nullablePasswordAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public UserDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("created_at", "crypto_wallets", "emails", "name", "password", "phone_numbers", "providers", "request_id", "status", "status_code", "totps", "user_id", "webauthn_registrations", "biometric_registrations", "trusted_metadata", "untrusted_metadata");
        fn4 fn4Var = fn4.a;
        this.dateAdapter = m18Var.a(Date.class, fn4Var, "createdAt");
        this.listOfCryptoWalletDataAdapter = m18Var.a(idf.i(List.class, CryptoWalletData.class), fn4Var, "cryptoWallets");
        this.listOfEmailDataAdapter = m18Var.a(idf.i(List.class, EmailData.class), fn4Var, "emails");
        this.nameDataAdapter = m18Var.a(NameData.class, fn4Var, "name");
        this.nullablePasswordAdapter = m18Var.a(Password.class, fn4Var, "password");
        this.listOfPhoneNumberAdapter = m18Var.a(idf.i(List.class, PhoneNumber.class), fn4Var, "phoneNumbers");
        this.listOfProviderAdapter = m18Var.a(idf.i(List.class, Provider.class), fn4Var, "providers");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "requestId");
        this.stringAdapter = m18Var.a(String.class, fn4Var, "status");
        this.nullableIntAdapter = m18Var.a(Integer.class, fn4Var, "statusCode");
        this.listOfTOTPAdapter = m18Var.a(idf.i(List.class, TOTP.class), fn4Var, "totps");
        this.listOfWebAuthNRegistrationsAdapter = m18Var.a(idf.i(List.class, WebAuthNRegistrations.class), fn4Var, "webauthnRegistrations");
        this.listOfBiometricRegistrationsAdapter = m18Var.a(idf.i(List.class, BiometricRegistrations.class), fn4Var, "biometricRegistrations");
        this.nullableMapOfStringNullableAnyAdapter = m18Var.a(idf.i(Map.class, String.class, Object.class), fn4Var, "trustedMetadata");
    }

    @Override // defpackage.cn6
    public UserData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Date date = null;
        List list = null;
        List list2 = null;
        NameData nameData = null;
        Password password = null;
        List list3 = null;
        List list4 = null;
        String str = null;
        String str2 = null;
        Integer num = null;
        List list5 = null;
        String str3 = null;
        List list6 = null;
        List list7 = null;
        Map map = null;
        Map map2 = null;
        while (true) {
            Date date2 = date;
            List list8 = list;
            List list9 = list2;
            NameData nameData2 = nameData;
            Password password2 = password;
            List list10 = list3;
            List list11 = list4;
            String str4 = str;
            String str5 = str2;
            Integer num2 = num;
            List list12 = list5;
            String str6 = str3;
            if (!ro6Var.l()) {
                ro6Var.h();
                if (date2 == null) {
                    throw lmc.f("createdAt", "created_at", ro6Var);
                }
                if (list8 == null) {
                    throw lmc.f("cryptoWallets", "crypto_wallets", ro6Var);
                }
                if (list9 == null) {
                    throw lmc.f("emails", "emails", ro6Var);
                }
                if (nameData2 == null) {
                    throw lmc.f("name", "name", ro6Var);
                }
                if (list10 == null) {
                    throw lmc.f("phoneNumbers", "phone_numbers", ro6Var);
                }
                if (list11 == null) {
                    throw lmc.f("providers", "providers", ro6Var);
                }
                if (str5 == null) {
                    throw lmc.f("status", "status", ro6Var);
                }
                if (list12 == null) {
                    throw lmc.f("totps", "totps", ro6Var);
                }
                if (str6 == null) {
                    throw lmc.f("userId", "user_id", ro6Var);
                }
                if (list6 == null) {
                    throw lmc.f("webauthnRegistrations", "webauthn_registrations", ro6Var);
                }
                if (list7 != null) {
                    return new UserData(date2, list8, list9, nameData2, password2, list10, list11, str4, str5, num2, list12, str6, list6, list7, map, map2);
                }
                throw lmc.f("biometricRegistrations", "biometric_registrations", ro6Var);
            }
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    date = date2;
                    list = list8;
                    list2 = list9;
                    nameData = nameData2;
                    password = password2;
                    list3 = list10;
                    list4 = list11;
                    str = str4;
                    str2 = str5;
                    num = num2;
                    list5 = list12;
                    str3 = str6;
                    break;
                case 0:
                    date = (Date) this.dateAdapter.fromJson(ro6Var);
                    if (date == null) {
                        throw lmc.l("createdAt", "created_at", ro6Var);
                    }
                    list = list8;
                    list2 = list9;
                    nameData = nameData2;
                    password = password2;
                    list3 = list10;
                    list4 = list11;
                    str = str4;
                    str2 = str5;
                    num = num2;
                    list5 = list12;
                    str3 = str6;
                    break;
                case 1:
                    list = (List) this.listOfCryptoWalletDataAdapter.fromJson(ro6Var);
                    if (list == null) {
                        throw lmc.l("cryptoWallets", "crypto_wallets", ro6Var);
                    }
                    date = date2;
                    list2 = list9;
                    nameData = nameData2;
                    password = password2;
                    list3 = list10;
                    list4 = list11;
                    str = str4;
                    str2 = str5;
                    num = num2;
                    list5 = list12;
                    str3 = str6;
                    break;
                    break;
                case 2:
                    list2 = (List) this.listOfEmailDataAdapter.fromJson(ro6Var);
                    if (list2 == null) {
                        throw lmc.l("emails", "emails", ro6Var);
                    }
                    date = date2;
                    list = list8;
                    nameData = nameData2;
                    password = password2;
                    list3 = list10;
                    list4 = list11;
                    str = str4;
                    str2 = str5;
                    num = num2;
                    list5 = list12;
                    str3 = str6;
                    break;
                    break;
                case 3:
                    nameData = (NameData) this.nameDataAdapter.fromJson(ro6Var);
                    if (nameData == null) {
                        throw lmc.l("name", "name", ro6Var);
                    }
                    date = date2;
                    list = list8;
                    list2 = list9;
                    password = password2;
                    list3 = list10;
                    list4 = list11;
                    str = str4;
                    str2 = str5;
                    num = num2;
                    list5 = list12;
                    str3 = str6;
                    break;
                    break;
                case 4:
                    password = (Password) this.nullablePasswordAdapter.fromJson(ro6Var);
                    date = date2;
                    list = list8;
                    list2 = list9;
                    nameData = nameData2;
                    list3 = list10;
                    list4 = list11;
                    str = str4;
                    str2 = str5;
                    num = num2;
                    list5 = list12;
                    str3 = str6;
                    break;
                case 5:
                    list3 = (List) this.listOfPhoneNumberAdapter.fromJson(ro6Var);
                    if (list3 == null) {
                        throw lmc.l("phoneNumbers", "phone_numbers", ro6Var);
                    }
                    date = date2;
                    list = list8;
                    list2 = list9;
                    nameData = nameData2;
                    password = password2;
                    list4 = list11;
                    str = str4;
                    str2 = str5;
                    num = num2;
                    list5 = list12;
                    str3 = str6;
                    break;
                    break;
                case 6:
                    list4 = (List) this.listOfProviderAdapter.fromJson(ro6Var);
                    if (list4 == null) {
                        throw lmc.l("providers", "providers", ro6Var);
                    }
                    date = date2;
                    list = list8;
                    list2 = list9;
                    nameData = nameData2;
                    password = password2;
                    list3 = list10;
                    str = str4;
                    str2 = str5;
                    num = num2;
                    list5 = list12;
                    str3 = str6;
                    break;
                    break;
                case 7:
                    str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    date = date2;
                    list = list8;
                    list2 = list9;
                    nameData = nameData2;
                    password = password2;
                    list3 = list10;
                    list4 = list11;
                    str2 = str5;
                    num = num2;
                    list5 = list12;
                    str3 = str6;
                    break;
                case 8:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("status", "status", ro6Var);
                    }
                    date = date2;
                    list = list8;
                    list2 = list9;
                    nameData = nameData2;
                    password = password2;
                    list3 = list10;
                    list4 = list11;
                    str = str4;
                    num = num2;
                    list5 = list12;
                    str3 = str6;
                    break;
                    break;
                case 9:
                    num = (Integer) this.nullableIntAdapter.fromJson(ro6Var);
                    date = date2;
                    list = list8;
                    list2 = list9;
                    nameData = nameData2;
                    password = password2;
                    list3 = list10;
                    list4 = list11;
                    str = str4;
                    str2 = str5;
                    list5 = list12;
                    str3 = str6;
                    break;
                case 10:
                    list5 = (List) this.listOfTOTPAdapter.fromJson(ro6Var);
                    if (list5 == null) {
                        throw lmc.l("totps", "totps", ro6Var);
                    }
                    date = date2;
                    list = list8;
                    list2 = list9;
                    nameData = nameData2;
                    password = password2;
                    list3 = list10;
                    list4 = list11;
                    str = str4;
                    str2 = str5;
                    num = num2;
                    str3 = str6;
                    break;
                    break;
                case 11:
                    str3 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str3 == null) {
                        throw lmc.l("userId", "user_id", ro6Var);
                    }
                    date = date2;
                    list = list8;
                    list2 = list9;
                    nameData = nameData2;
                    password = password2;
                    list3 = list10;
                    list4 = list11;
                    str = str4;
                    str2 = str5;
                    num = num2;
                    list5 = list12;
                    break;
                    break;
                case 12:
                    list6 = (List) this.listOfWebAuthNRegistrationsAdapter.fromJson(ro6Var);
                    if (list6 == null) {
                        throw lmc.l("webauthnRegistrations", "webauthn_registrations", ro6Var);
                    }
                    date = date2;
                    list = list8;
                    list2 = list9;
                    nameData = nameData2;
                    password = password2;
                    list3 = list10;
                    list4 = list11;
                    str = str4;
                    str2 = str5;
                    num = num2;
                    list5 = list12;
                    str3 = str6;
                    break;
                case 13:
                    list7 = (List) this.listOfBiometricRegistrationsAdapter.fromJson(ro6Var);
                    if (list7 == null) {
                        throw lmc.l("biometricRegistrations", "biometric_registrations", ro6Var);
                    }
                    date = date2;
                    list = list8;
                    list2 = list9;
                    nameData = nameData2;
                    password = password2;
                    list3 = list10;
                    list4 = list11;
                    str = str4;
                    str2 = str5;
                    num = num2;
                    list5 = list12;
                    str3 = str6;
                    break;
                case 14:
                    map = (Map) this.nullableMapOfStringNullableAnyAdapter.fromJson(ro6Var);
                    date = date2;
                    list = list8;
                    list2 = list9;
                    nameData = nameData2;
                    password = password2;
                    list3 = list10;
                    list4 = list11;
                    str = str4;
                    str2 = str5;
                    num = num2;
                    list5 = list12;
                    str3 = str6;
                    break;
                case 15:
                    map2 = (Map) this.nullableMapOfStringNullableAnyAdapter.fromJson(ro6Var);
                    date = date2;
                    list = list8;
                    list2 = list9;
                    nameData = nameData2;
                    password = password2;
                    list3 = list10;
                    list4 = list11;
                    str = str4;
                    str2 = str5;
                    num = num2;
                    list5 = list12;
                    str3 = str6;
                    break;
                default:
                    date = date2;
                    list = list8;
                    list2 = list9;
                    nameData = nameData2;
                    password = password2;
                    list3 = list10;
                    list4 = list11;
                    str = str4;
                    str2 = str5;
                    num = num2;
                    list5 = list12;
                    str3 = str6;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, UserData userData) {
        pp6Var.getClass();
        if (userData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("created_at");
        this.dateAdapter.toJson(pp6Var, userData.getCreatedAt());
        pp6Var.p("crypto_wallets");
        this.listOfCryptoWalletDataAdapter.toJson(pp6Var, userData.getCryptoWallets());
        pp6Var.p("emails");
        this.listOfEmailDataAdapter.toJson(pp6Var, userData.getEmails());
        pp6Var.p("name");
        this.nameDataAdapter.toJson(pp6Var, userData.getName());
        pp6Var.p("password");
        this.nullablePasswordAdapter.toJson(pp6Var, userData.getPassword());
        pp6Var.p("phone_numbers");
        this.listOfPhoneNumberAdapter.toJson(pp6Var, userData.getPhoneNumbers());
        pp6Var.p("providers");
        this.listOfProviderAdapter.toJson(pp6Var, userData.getProviders());
        pp6Var.p("request_id");
        this.nullableStringAdapter.toJson(pp6Var, userData.getRequestId());
        pp6Var.p("status");
        this.stringAdapter.toJson(pp6Var, userData.getStatus());
        pp6Var.p("status_code");
        this.nullableIntAdapter.toJson(pp6Var, userData.getStatusCode());
        pp6Var.p("totps");
        this.listOfTOTPAdapter.toJson(pp6Var, userData.getTotps());
        pp6Var.p("user_id");
        this.stringAdapter.toJson(pp6Var, userData.getUserId());
        pp6Var.p("webauthn_registrations");
        this.listOfWebAuthNRegistrationsAdapter.toJson(pp6Var, userData.getWebauthnRegistrations());
        pp6Var.p("biometric_registrations");
        this.listOfBiometricRegistrationsAdapter.toJson(pp6Var, userData.getBiometricRegistrations());
        pp6Var.p("trusted_metadata");
        this.nullableMapOfStringNullableAnyAdapter.toJson(pp6Var, userData.getTrustedMetadata());
        pp6Var.p("untrusted_metadata");
        this.nullableMapOfStringNullableAnyAdapter.toJson(pp6Var, userData.getUntrustedMetadata());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(30, "GeneratedJsonAdapter(UserData)");
    }
}
