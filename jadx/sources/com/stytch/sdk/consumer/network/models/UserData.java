package com.stytch.sdk.consumer.network.models;

import android.os.Parcel;
import android.os.Parcelable;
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
import defpackage.dwd;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class UserData implements Parcelable {
    private final List<BiometricRegistrations> biometricRegistrations;
    private final Date createdAt;
    private final List<CryptoWalletData> cryptoWallets;
    private final List<EmailData> emails;
    private final NameData name;
    private final Password password;
    private final List<PhoneNumber> phoneNumbers;
    private final List<Provider> providers;
    private final String requestId;
    private final String status;
    private final Integer statusCode;
    private final List<TOTP> totps;
    private final Map<String, Object> trustedMetadata;
    private final Map<String, Object> untrustedMetadata;
    private final String userId;
    private final List<WebAuthNRegistrations> webauthnRegistrations;
    public static final Parcelable.Creator<UserData> CREATOR = new Creator();
    public static final int $stable = 8;

    public UserData(@zm6(name = "created_at") Date date, @zm6(name = "crypto_wallets") List<CryptoWalletData> list, List<EmailData> list2, NameData nameData, Password password, @zm6(name = "phone_numbers") List<PhoneNumber> list3, List<Provider> list4, @zm6(name = "request_id") String str, String str2, @zm6(name = "status_code") Integer num, List<TOTP> list5, @zm6(name = "user_id") String str3, @zm6(name = "webauthn_registrations") List<WebAuthNRegistrations> list6, @zm6(name = "biometric_registrations") List<BiometricRegistrations> list7, @zm6(name = "trusted_metadata") Map<String, ? extends Object> map, @zm6(name = "untrusted_metadata") Map<String, ? extends Object> map2) {
        date.getClass();
        list.getClass();
        list2.getClass();
        nameData.getClass();
        list3.getClass();
        list4.getClass();
        str2.getClass();
        list5.getClass();
        str3.getClass();
        list6.getClass();
        list7.getClass();
        this.createdAt = date;
        this.cryptoWallets = list;
        this.emails = list2;
        this.name = nameData;
        this.password = password;
        this.phoneNumbers = list3;
        this.providers = list4;
        this.requestId = str;
        this.status = str2;
        this.statusCode = num;
        this.totps = list5;
        this.userId = str3;
        this.webauthnRegistrations = list6;
        this.biometricRegistrations = list7;
        this.trustedMetadata = map;
        this.untrustedMetadata = map2;
    }

    public final Date component1() {
        return this.createdAt;
    }

    public final Integer component10() {
        return this.statusCode;
    }

    public final List<TOTP> component11() {
        return this.totps;
    }

    public final String component12() {
        return this.userId;
    }

    public final List<WebAuthNRegistrations> component13() {
        return this.webauthnRegistrations;
    }

    public final List<BiometricRegistrations> component14() {
        return this.biometricRegistrations;
    }

    public final Map<String, Object> component15() {
        return this.trustedMetadata;
    }

    public final Map<String, Object> component16() {
        return this.untrustedMetadata;
    }

    public final List<CryptoWalletData> component2() {
        return this.cryptoWallets;
    }

    public final List<EmailData> component3() {
        return this.emails;
    }

    public final NameData component4() {
        return this.name;
    }

    public final Password component5() {
        return this.password;
    }

    public final List<PhoneNumber> component6() {
        return this.phoneNumbers;
    }

    public final List<Provider> component7() {
        return this.providers;
    }

    public final String component8() {
        return this.requestId;
    }

    public final String component9() {
        return this.status;
    }

    public final UserData copy(@zm6(name = "created_at") Date date, @zm6(name = "crypto_wallets") List<CryptoWalletData> list, List<EmailData> list2, NameData nameData, Password password, @zm6(name = "phone_numbers") List<PhoneNumber> list3, List<Provider> list4, @zm6(name = "request_id") String str, String str2, @zm6(name = "status_code") Integer num, List<TOTP> list5, @zm6(name = "user_id") String str3, @zm6(name = "webauthn_registrations") List<WebAuthNRegistrations> list6, @zm6(name = "biometric_registrations") List<BiometricRegistrations> list7, @zm6(name = "trusted_metadata") Map<String, ? extends Object> map, @zm6(name = "untrusted_metadata") Map<String, ? extends Object> map2) {
        date.getClass();
        list.getClass();
        list2.getClass();
        nameData.getClass();
        list3.getClass();
        list4.getClass();
        str2.getClass();
        list5.getClass();
        str3.getClass();
        list6.getClass();
        list7.getClass();
        return new UserData(date, list, list2, nameData, password, list3, list4, str, str2, num, list5, str3, list6, list7, map, map2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserData)) {
            return false;
        }
        UserData userData = (UserData) obj;
        return rg6.d(this.createdAt, userData.createdAt) && rg6.d(this.cryptoWallets, userData.cryptoWallets) && rg6.d(this.emails, userData.emails) && rg6.d(this.name, userData.name) && rg6.d(this.password, userData.password) && rg6.d(this.phoneNumbers, userData.phoneNumbers) && rg6.d(this.providers, userData.providers) && rg6.d(this.requestId, userData.requestId) && rg6.d(this.status, userData.status) && rg6.d(this.statusCode, userData.statusCode) && rg6.d(this.totps, userData.totps) && rg6.d(this.userId, userData.userId) && rg6.d(this.webauthnRegistrations, userData.webauthnRegistrations) && rg6.d(this.biometricRegistrations, userData.biometricRegistrations) && rg6.d(this.trustedMetadata, userData.trustedMetadata) && rg6.d(this.untrustedMetadata, userData.untrustedMetadata);
    }

    public final List<BiometricRegistrations> getBiometricRegistrations() {
        return this.biometricRegistrations;
    }

    public final Date getCreatedAt() {
        return this.createdAt;
    }

    public final List<CryptoWalletData> getCryptoWallets() {
        return this.cryptoWallets;
    }

    public final List<EmailData> getEmails() {
        return this.emails;
    }

    public final NameData getName() {
        return this.name;
    }

    public final Password getPassword() {
        return this.password;
    }

    public final List<PhoneNumber> getPhoneNumbers() {
        return this.phoneNumbers;
    }

    public final List<Provider> getProviders() {
        return this.providers;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final List<TOTP> getTotps() {
        return this.totps;
    }

    public final Map<String, Object> getTrustedMetadata() {
        return this.trustedMetadata;
    }

    public final Map<String, Object> getUntrustedMetadata() {
        return this.untrustedMetadata;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final List<WebAuthNRegistrations> getWebauthnRegistrations() {
        return this.webauthnRegistrations;
    }

    public int hashCode() {
        int iHashCode = (this.name.hashCode() + ch0.b(ch0.b(this.createdAt.hashCode() * 31, 31, this.cryptoWallets), 31, this.emails)) * 31;
        Password password = this.password;
        int iB = ch0.b(ch0.b((iHashCode + (password == null ? 0 : password.hashCode())) * 31, 31, this.phoneNumbers), 31, this.providers);
        String str = this.requestId;
        int iH = ksb.h((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.status);
        Integer num = this.statusCode;
        int iB2 = ch0.b(ch0.b(ksb.h(ch0.b((iH + (num == null ? 0 : num.hashCode())) * 31, 31, this.totps), 31, this.userId), 31, this.webauthnRegistrations), 31, this.biometricRegistrations);
        Map<String, Object> map = this.trustedMetadata;
        int iHashCode2 = (iB2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.untrustedMetadata;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        return "UserData(createdAt=" + this.createdAt + ", cryptoWallets=" + this.cryptoWallets + ", emails=" + this.emails + ", name=" + this.name + ", password=" + this.password + ", phoneNumbers=" + this.phoneNumbers + ", providers=" + this.providers + ", requestId=" + this.requestId + ", status=" + this.status + ", statusCode=" + this.statusCode + ", totps=" + this.totps + ", userId=" + this.userId + ", webauthnRegistrations=" + this.webauthnRegistrations + ", biometricRegistrations=" + this.biometricRegistrations + ", trustedMetadata=" + this.trustedMetadata + ", untrustedMetadata=" + this.untrustedMetadata + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeSerializable(this.createdAt);
        Iterator itQ = ch0.q(this.cryptoWallets, parcel);
        while (itQ.hasNext()) {
            ((CryptoWalletData) itQ.next()).writeToParcel(parcel, i);
        }
        Iterator itQ2 = ch0.q(this.emails, parcel);
        while (itQ2.hasNext()) {
            ((EmailData) itQ2.next()).writeToParcel(parcel, i);
        }
        this.name.writeToParcel(parcel, i);
        Password password = this.password;
        if (password == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            password.writeToParcel(parcel, i);
        }
        Iterator itQ3 = ch0.q(this.phoneNumbers, parcel);
        while (itQ3.hasNext()) {
            ((PhoneNumber) itQ3.next()).writeToParcel(parcel, i);
        }
        Iterator itQ4 = ch0.q(this.providers, parcel);
        while (itQ4.hasNext()) {
            ((Provider) itQ4.next()).writeToParcel(parcel, i);
        }
        parcel.writeString(this.requestId);
        parcel.writeString(this.status);
        Integer num = this.statusCode;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Iterator itQ5 = ch0.q(this.totps, parcel);
        while (itQ5.hasNext()) {
            ((TOTP) itQ5.next()).writeToParcel(parcel, i);
        }
        parcel.writeString(this.userId);
        Iterator itQ6 = ch0.q(this.webauthnRegistrations, parcel);
        while (itQ6.hasNext()) {
            ((WebAuthNRegistrations) itQ6.next()).writeToParcel(parcel, i);
        }
        Iterator itQ7 = ch0.q(this.biometricRegistrations, parcel);
        while (itQ7.hasNext()) {
            ((BiometricRegistrations) itQ7.next()).writeToParcel(parcel, i);
        }
        Map<String, Object> map = this.trustedMetadata;
        if (map == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map.size());
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                parcel.writeString(entry.getKey());
                parcel.writeValue(entry.getValue());
            }
        }
        Map<String, Object> map2 = this.untrustedMetadata;
        if (map2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(map2.size());
        for (Map.Entry<String, Object> entry2 : map2.entrySet()) {
            parcel.writeString(entry2.getKey());
            parcel.writeValue(entry2.getValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<UserData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserData createFromParcel(Parcel parcel) {
            NameData nameData;
            LinkedHashMap linkedHashMap;
            Class cls;
            LinkedHashMap linkedHashMap2;
            parcel.getClass();
            Date date = (Date) parcel.readSerializable();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            int iG = 0;
            while (iG != i) {
                iG = dwd.g(CryptoWalletData.CREATOR, parcel, arrayList, iG, 1);
            }
            int i2 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i2);
            int iG2 = 0;
            while (iG2 != i2) {
                iG2 = dwd.g(EmailData.CREATOR, parcel, arrayList2, iG2, 1);
            }
            NameData nameDataCreateFromParcel = NameData.CREATOR.createFromParcel(parcel);
            Password passwordCreateFromParcel = parcel.readInt() == 0 ? null : Password.CREATOR.createFromParcel(parcel);
            int i3 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i3);
            int iG3 = 0;
            while (iG3 != i3) {
                iG3 = dwd.g(PhoneNumber.CREATOR, parcel, arrayList3, iG3, 1);
            }
            int i4 = parcel.readInt();
            ArrayList arrayList4 = new ArrayList(i4);
            int iG4 = 0;
            while (iG4 != i4) {
                iG4 = dwd.g(Provider.CREATOR, parcel, arrayList4, iG4, 1);
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            int i5 = parcel.readInt();
            Integer num = numValueOf;
            ArrayList arrayList5 = new ArrayList(i5);
            int iG5 = 0;
            while (iG5 != i5) {
                iG5 = dwd.g(TOTP.CREATOR, parcel, arrayList5, iG5, 1);
            }
            String string3 = parcel.readString();
            int i6 = parcel.readInt();
            ArrayList arrayList6 = new ArrayList(i6);
            int iG6 = 0;
            while (true) {
                nameData = nameDataCreateFromParcel;
                if (iG6 == i6) {
                    break;
                }
                iG6 = dwd.g(WebAuthNRegistrations.CREATOR, parcel, arrayList6, iG6, 1);
                nameDataCreateFromParcel = nameData;
                i6 = i6;
            }
            int i7 = parcel.readInt();
            ArrayList arrayList7 = new ArrayList(i7);
            int iG7 = 0;
            while (iG7 != i7) {
                iG7 = dwd.g(BiometricRegistrations.CREATOR, parcel, arrayList7, iG7, 1);
                i7 = i7;
                date = date;
            }
            Date date2 = date;
            if (parcel.readInt() == 0) {
                cls = UserData.class;
                linkedHashMap = null;
            } else {
                int i8 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i8);
                cls = UserData.class;
                int i9 = 0;
                while (i9 != i8) {
                    linkedHashMap.put(parcel.readString(), parcel.readValue(cls.getClassLoader()));
                    i9++;
                    i8 = i8;
                }
            }
            if (parcel.readInt() == 0) {
                linkedHashMap2 = null;
            } else {
                int i10 = parcel.readInt();
                linkedHashMap2 = new LinkedHashMap(i10);
                int i11 = 0;
                while (i11 != i10) {
                    linkedHashMap2.put(parcel.readString(), parcel.readValue(cls.getClassLoader()));
                    i11++;
                    i10 = i10;
                }
            }
            return new UserData(date2, arrayList, arrayList2, nameData, passwordCreateFromParcel, arrayList3, arrayList4, string, string2, num, arrayList5, string3, arrayList6, arrayList7, linkedHashMap, linkedHashMap2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserData[] newArray(int i) {
            return new UserData[i];
        }
    }
}
