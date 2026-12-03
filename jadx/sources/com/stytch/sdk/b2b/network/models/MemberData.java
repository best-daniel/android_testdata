package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.dwd;
import defpackage.ih1;
import defpackage.in6;
import defpackage.ksb;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zm6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class MemberData implements Parcelable {
    private final MfaMethod defaultMfaMethod;
    private final String email;
    private final boolean emailAddressVerified;
    private final boolean isBreakglass;
    private final String memberId;
    private final String memberPasswordId;
    private final boolean mfaEnrolled;
    private final String mfaPhoneNumber;
    private final boolean mfaPhoneNumberVerified;
    private final String name;
    private final String organizationId;
    private final List<RetiredEmailAddress> retiredEmailAddresses;
    private final List<SSORegistration> ssoRegistrations;
    private final String status;
    private final String totpRegistrationId;
    private final Map<String, Object> trustedMetadata;
    private final Map<String, Object> untrustedMetadata;
    public static final Parcelable.Creator<MemberData> CREATOR = new Creator();
    public static final int $stable = 8;

    public MemberData(@zm6(name = "organization_id") String str, @zm6(name = "member_id") String str2, @zm6(name = "email_address") String str3, String str4, String str5, @zm6(name = "trusted_metadata") Map<String, ? extends Object> map, @zm6(name = "untrusted_metadata") Map<String, ? extends Object> map2, @zm6(name = "sso_registrations") List<SSORegistration> list, @zm6(name = "member_password_id") String str6, @zm6(name = "email_address_verified") boolean z, @zm6(name = "retired_email_addresses") List<RetiredEmailAddress> list2, @zm6(name = "is_breakglass") boolean z2, @zm6(name = "mfa_enrolled") boolean z3, @zm6(name = "mfa_phone_number") String str7, @zm6(name = "mfa_phone_number_verified") boolean z4, @zm6(name = "default_mfa_method") MfaMethod mfaMethod, @zm6(name = "totp_registration_id") String str8) {
        ih1.t(str, str2, str3, str4, str5);
        list.getClass();
        this.organizationId = str;
        this.memberId = str2;
        this.email = str3;
        this.status = str4;
        this.name = str5;
        this.trustedMetadata = map;
        this.untrustedMetadata = map2;
        this.ssoRegistrations = list;
        this.memberPasswordId = str6;
        this.emailAddressVerified = z;
        this.retiredEmailAddresses = list2;
        this.isBreakglass = z2;
        this.mfaEnrolled = z3;
        this.mfaPhoneNumber = str7;
        this.mfaPhoneNumberVerified = z4;
        this.defaultMfaMethod = mfaMethod;
        this.totpRegistrationId = str8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MemberData copy$default(MemberData memberData, String str, String str2, String str3, String str4, String str5, Map map, Map map2, List list, String str6, boolean z, List list2, boolean z2, boolean z3, String str7, boolean z4, MfaMethod mfaMethod, String str8, int i, Object obj) {
        String str9;
        MfaMethod mfaMethod2;
        String str10 = (i & 1) != 0 ? memberData.organizationId : str;
        String str11 = (i & 2) != 0 ? memberData.memberId : str2;
        String str12 = (i & 4) != 0 ? memberData.email : str3;
        String str13 = (i & 8) != 0 ? memberData.status : str4;
        String str14 = (i & 16) != 0 ? memberData.name : str5;
        Map map3 = (i & 32) != 0 ? memberData.trustedMetadata : map;
        Map map4 = (i & 64) != 0 ? memberData.untrustedMetadata : map2;
        List list3 = (i & 128) != 0 ? memberData.ssoRegistrations : list;
        String str15 = (i & 256) != 0 ? memberData.memberPasswordId : str6;
        boolean z5 = (i & 512) != 0 ? memberData.emailAddressVerified : z;
        List list4 = (i & 1024) != 0 ? memberData.retiredEmailAddresses : list2;
        boolean z6 = (i & 2048) != 0 ? memberData.isBreakglass : z2;
        boolean z7 = (i & 4096) != 0 ? memberData.mfaEnrolled : z3;
        String str16 = (i & 8192) != 0 ? memberData.mfaPhoneNumber : str7;
        String str17 = str10;
        boolean z8 = (i & 16384) != 0 ? memberData.mfaPhoneNumberVerified : z4;
        MfaMethod mfaMethod3 = (i & 32768) != 0 ? memberData.defaultMfaMethod : mfaMethod;
        if ((i & 65536) != 0) {
            mfaMethod2 = mfaMethod3;
            str9 = memberData.totpRegistrationId;
        } else {
            str9 = str8;
            mfaMethod2 = mfaMethod3;
        }
        return memberData.copy(str17, str11, str12, str13, str14, map3, map4, list3, str15, z5, list4, z6, z7, str16, z8, mfaMethod2, str9);
    }

    public final String component1() {
        return this.organizationId;
    }

    public final boolean component10() {
        return this.emailAddressVerified;
    }

    public final List<RetiredEmailAddress> component11() {
        return this.retiredEmailAddresses;
    }

    public final boolean component12() {
        return this.isBreakglass;
    }

    public final boolean component13() {
        return this.mfaEnrolled;
    }

    public final String component14() {
        return this.mfaPhoneNumber;
    }

    public final boolean component15() {
        return this.mfaPhoneNumberVerified;
    }

    public final MfaMethod component16() {
        return this.defaultMfaMethod;
    }

    public final String component17() {
        return this.totpRegistrationId;
    }

    public final String component2() {
        return this.memberId;
    }

    public final String component3() {
        return this.email;
    }

    public final String component4() {
        return this.status;
    }

    public final String component5() {
        return this.name;
    }

    public final Map<String, Object> component6() {
        return this.trustedMetadata;
    }

    public final Map<String, Object> component7() {
        return this.untrustedMetadata;
    }

    public final List<SSORegistration> component8() {
        return this.ssoRegistrations;
    }

    public final String component9() {
        return this.memberPasswordId;
    }

    public final MemberData copy(@zm6(name = "organization_id") String str, @zm6(name = "member_id") String str2, @zm6(name = "email_address") String str3, String str4, String str5, @zm6(name = "trusted_metadata") Map<String, ? extends Object> map, @zm6(name = "untrusted_metadata") Map<String, ? extends Object> map2, @zm6(name = "sso_registrations") List<SSORegistration> list, @zm6(name = "member_password_id") String str6, @zm6(name = "email_address_verified") boolean z, @zm6(name = "retired_email_addresses") List<RetiredEmailAddress> list2, @zm6(name = "is_breakglass") boolean z2, @zm6(name = "mfa_enrolled") boolean z3, @zm6(name = "mfa_phone_number") String str7, @zm6(name = "mfa_phone_number_verified") boolean z4, @zm6(name = "default_mfa_method") MfaMethod mfaMethod, @zm6(name = "totp_registration_id") String str8) {
        ih1.t(str, str2, str3, str4, str5);
        list.getClass();
        return new MemberData(str, str2, str3, str4, str5, map, map2, list, str6, z, list2, z2, z3, str7, z4, mfaMethod, str8);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberData)) {
            return false;
        }
        MemberData memberData = (MemberData) obj;
        return rg6.d(this.organizationId, memberData.organizationId) && rg6.d(this.memberId, memberData.memberId) && rg6.d(this.email, memberData.email) && rg6.d(this.status, memberData.status) && rg6.d(this.name, memberData.name) && rg6.d(this.trustedMetadata, memberData.trustedMetadata) && rg6.d(this.untrustedMetadata, memberData.untrustedMetadata) && rg6.d(this.ssoRegistrations, memberData.ssoRegistrations) && rg6.d(this.memberPasswordId, memberData.memberPasswordId) && this.emailAddressVerified == memberData.emailAddressVerified && rg6.d(this.retiredEmailAddresses, memberData.retiredEmailAddresses) && this.isBreakglass == memberData.isBreakglass && this.mfaEnrolled == memberData.mfaEnrolled && rg6.d(this.mfaPhoneNumber, memberData.mfaPhoneNumber) && this.mfaPhoneNumberVerified == memberData.mfaPhoneNumberVerified && this.defaultMfaMethod == memberData.defaultMfaMethod && rg6.d(this.totpRegistrationId, memberData.totpRegistrationId);
    }

    public final MfaMethod getDefaultMfaMethod() {
        return this.defaultMfaMethod;
    }

    public final String getEmail() {
        return this.email;
    }

    public final boolean getEmailAddressVerified() {
        return this.emailAddressVerified;
    }

    public final String getMemberId() {
        return this.memberId;
    }

    public final String getMemberPasswordId() {
        return this.memberPasswordId;
    }

    public final boolean getMfaEnrolled() {
        return this.mfaEnrolled;
    }

    public final String getMfaPhoneNumber() {
        return this.mfaPhoneNumber;
    }

    public final boolean getMfaPhoneNumberVerified() {
        return this.mfaPhoneNumberVerified;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOrganizationId() {
        return this.organizationId;
    }

    public final List<RetiredEmailAddress> getRetiredEmailAddresses() {
        return this.retiredEmailAddresses;
    }

    public final List<SSORegistration> getSsoRegistrations() {
        return this.ssoRegistrations;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTotpRegistrationId() {
        return this.totpRegistrationId;
    }

    public final Map<String, Object> getTrustedMetadata() {
        return this.trustedMetadata;
    }

    public final Map<String, Object> getUntrustedMetadata() {
        return this.untrustedMetadata;
    }

    public int hashCode() {
        int iH = ksb.h(ksb.h(ksb.h(ksb.h(this.organizationId.hashCode() * 31, 31, this.memberId), 31, this.email), 31, this.status), 31, this.name);
        Map<String, Object> map = this.trustedMetadata;
        int iHashCode = (iH + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.untrustedMetadata;
        int iB = ch0.b((iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31, 31, this.ssoRegistrations);
        String str = this.memberPasswordId;
        int i = ksb.i((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.emailAddressVerified);
        List<RetiredEmailAddress> list = this.retiredEmailAddresses;
        int i2 = ksb.i(ksb.i((i + (list == null ? 0 : list.hashCode())) * 31, 31, this.isBreakglass), 31, this.mfaEnrolled);
        String str2 = this.mfaPhoneNumber;
        int i3 = ksb.i((i2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.mfaPhoneNumberVerified);
        MfaMethod mfaMethod = this.defaultMfaMethod;
        int iHashCode2 = (i3 + (mfaMethod == null ? 0 : mfaMethod.hashCode())) * 31;
        String str3 = this.totpRegistrationId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final boolean isBreakglass() {
        return this.isBreakglass;
    }

    public String toString() {
        String str = this.organizationId;
        String str2 = this.memberId;
        String str3 = this.email;
        String str4 = this.status;
        String str5 = this.name;
        Map<String, Object> map = this.trustedMetadata;
        Map<String, Object> map2 = this.untrustedMetadata;
        List<SSORegistration> list = this.ssoRegistrations;
        String str6 = this.memberPasswordId;
        boolean z = this.emailAddressVerified;
        List<RetiredEmailAddress> list2 = this.retiredEmailAddresses;
        boolean z2 = this.isBreakglass;
        boolean z3 = this.mfaEnrolled;
        String str7 = this.mfaPhoneNumber;
        boolean z4 = this.mfaPhoneNumberVerified;
        MfaMethod mfaMethod = this.defaultMfaMethod;
        String str8 = this.totpRegistrationId;
        StringBuilder sbO = ch0.o("MemberData(organizationId=", str, ", memberId=", str2, ", email=");
        qq6.o(sbO, str3, ", status=", str4, ", name=");
        sbO.append(str5);
        sbO.append(", trustedMetadata=");
        sbO.append(map);
        sbO.append(", untrustedMetadata=");
        sbO.append(map2);
        sbO.append(", ssoRegistrations=");
        sbO.append(list);
        sbO.append(", memberPasswordId=");
        sbO.append(str6);
        sbO.append(", emailAddressVerified=");
        sbO.append(z);
        sbO.append(", retiredEmailAddresses=");
        sbO.append(list2);
        sbO.append(", isBreakglass=");
        sbO.append(z2);
        sbO.append(", mfaEnrolled=");
        sbO.append(z3);
        sbO.append(", mfaPhoneNumber=");
        sbO.append(str7);
        sbO.append(", mfaPhoneNumberVerified=");
        sbO.append(z4);
        sbO.append(", defaultMfaMethod=");
        sbO.append(mfaMethod);
        sbO.append(", totpRegistrationId=");
        return ch0.l(sbO, str8, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.organizationId);
        parcel.writeString(this.memberId);
        parcel.writeString(this.email);
        parcel.writeString(this.status);
        parcel.writeString(this.name);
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
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map2.size());
            for (Map.Entry<String, Object> entry2 : map2.entrySet()) {
                parcel.writeString(entry2.getKey());
                parcel.writeValue(entry2.getValue());
            }
        }
        Iterator itQ = ch0.q(this.ssoRegistrations, parcel);
        while (itQ.hasNext()) {
            ((SSORegistration) itQ.next()).writeToParcel(parcel, i);
        }
        parcel.writeString(this.memberPasswordId);
        parcel.writeInt(this.emailAddressVerified ? 1 : 0);
        List<RetiredEmailAddress> list = this.retiredEmailAddresses;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<RetiredEmailAddress> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(parcel, i);
            }
        }
        parcel.writeInt(this.isBreakglass ? 1 : 0);
        parcel.writeInt(this.mfaEnrolled ? 1 : 0);
        parcel.writeString(this.mfaPhoneNumber);
        parcel.writeInt(this.mfaPhoneNumberVerified ? 1 : 0);
        MfaMethod mfaMethod = this.defaultMfaMethod;
        if (mfaMethod == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(mfaMethod.name());
        }
        parcel.writeString(this.totpRegistrationId);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<MemberData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MemberData createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            LinkedHashMap linkedHashMap2;
            boolean z;
            int i;
            boolean z2;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i2 = parcel.readInt();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    linkedHashMap3.put(parcel.readString(), parcel.readValue(MemberData.class.getClassLoader()));
                }
                linkedHashMap = linkedHashMap3;
            }
            if (parcel.readInt() == 0) {
                linkedHashMap2 = null;
            } else {
                int i4 = parcel.readInt();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(i4);
                for (int i5 = 0; i5 != i4; i5++) {
                    linkedHashMap4.put(parcel.readString(), parcel.readValue(MemberData.class.getClassLoader()));
                }
                linkedHashMap2 = linkedHashMap4;
            }
            int i6 = parcel.readInt();
            ArrayList arrayList = null;
            ArrayList arrayList2 = new ArrayList(i6);
            int iG = 0;
            while (true) {
                z = true;
                if (iG == i6) {
                    break;
                }
                iG = dwd.g(SSORegistration.CREATOR, parcel, arrayList2, iG, 1);
            }
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                i = 0;
                z2 = true;
            } else {
                i = 0;
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                int i7 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i7);
                int iG2 = i;
                while (iG2 != i7) {
                    iG2 = dwd.g(RetiredEmailAddress.CREATOR, parcel, arrayList3, iG2, 1);
                }
                arrayList = arrayList3;
            }
            boolean z3 = parcel.readInt() != 0;
            if (parcel.readInt() == 0) {
                z = false;
            }
            return new MemberData(string, string2, string3, string4, string5, linkedHashMap, linkedHashMap2, arrayList2, string6, z2, arrayList, z3, z, parcel.readString(), parcel.readInt() != 0, parcel.readInt() == 0 ? null : MfaMethod.valueOf(parcel.readString()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MemberData[] newArray(int i) {
            return new MemberData[i];
        }
    }
}
