package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.dwd;
import defpackage.ih1;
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
public final class B2BSessionData implements Parcelable {
    private final List<B2BAuthenticationFactor> authenticationFactors;
    private final Map<String, Object> customClaims;
    private final Date expiresAt;
    private final Date lastAccessedAt;
    private final String memberId;
    private final String memberSessionId;
    private final String organizationId;
    private final List<String> roles;
    private final Date startedAt;
    public static final Parcelable.Creator<B2BSessionData> CREATOR = new Creator();
    public static final int $stable = 8;

    public B2BSessionData(@zm6(name = "member_session_id") String str, @zm6(name = "member_id") String str2, @zm6(name = "organization_id") String str3, @zm6(name = "started_at") Date date, @zm6(name = "last_accessed_at") Date date2, @zm6(name = "expires_at") Date date3, @zm6(name = "authentication_factors") List<B2BAuthenticationFactor> list, @zm6(name = "custom_claims") Map<String, ? extends Object> map, List<String> list2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        date.getClass();
        date2.getClass();
        date3.getClass();
        list.getClass();
        list2.getClass();
        this.memberSessionId = str;
        this.memberId = str2;
        this.organizationId = str3;
        this.startedAt = date;
        this.lastAccessedAt = date2;
        this.expiresAt = date3;
        this.authenticationFactors = list;
        this.customClaims = map;
        this.roles = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ B2BSessionData copy$default(B2BSessionData b2BSessionData, String str, String str2, String str3, Date date, Date date2, Date date3, List list, Map map, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = b2BSessionData.memberSessionId;
        }
        if ((i & 2) != 0) {
            str2 = b2BSessionData.memberId;
        }
        if ((i & 4) != 0) {
            str3 = b2BSessionData.organizationId;
        }
        if ((i & 8) != 0) {
            date = b2BSessionData.startedAt;
        }
        if ((i & 16) != 0) {
            date2 = b2BSessionData.lastAccessedAt;
        }
        if ((i & 32) != 0) {
            date3 = b2BSessionData.expiresAt;
        }
        if ((i & 64) != 0) {
            list = b2BSessionData.authenticationFactors;
        }
        if ((i & 128) != 0) {
            map = b2BSessionData.customClaims;
        }
        if ((i & 256) != 0) {
            list2 = b2BSessionData.roles;
        }
        Map map2 = map;
        List list3 = list2;
        Date date4 = date3;
        List list4 = list;
        Date date5 = date2;
        String str4 = str3;
        return b2BSessionData.copy(str, str2, str4, date, date5, date4, list4, map2, list3);
    }

    public final String component1() {
        return this.memberSessionId;
    }

    public final String component2() {
        return this.memberId;
    }

    public final String component3() {
        return this.organizationId;
    }

    public final Date component4() {
        return this.startedAt;
    }

    public final Date component5() {
        return this.lastAccessedAt;
    }

    public final Date component6() {
        return this.expiresAt;
    }

    public final List<B2BAuthenticationFactor> component7() {
        return this.authenticationFactors;
    }

    public final Map<String, Object> component8() {
        return this.customClaims;
    }

    public final List<String> component9() {
        return this.roles;
    }

    public final B2BSessionData copy(@zm6(name = "member_session_id") String str, @zm6(name = "member_id") String str2, @zm6(name = "organization_id") String str3, @zm6(name = "started_at") Date date, @zm6(name = "last_accessed_at") Date date2, @zm6(name = "expires_at") Date date3, @zm6(name = "authentication_factors") List<B2BAuthenticationFactor> list, @zm6(name = "custom_claims") Map<String, ? extends Object> map, List<String> list2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        date.getClass();
        date2.getClass();
        date3.getClass();
        list.getClass();
        list2.getClass();
        return new B2BSessionData(str, str2, str3, date, date2, date3, list, map, list2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B2BSessionData)) {
            return false;
        }
        B2BSessionData b2BSessionData = (B2BSessionData) obj;
        return rg6.d(this.memberSessionId, b2BSessionData.memberSessionId) && rg6.d(this.memberId, b2BSessionData.memberId) && rg6.d(this.organizationId, b2BSessionData.organizationId) && rg6.d(this.startedAt, b2BSessionData.startedAt) && rg6.d(this.lastAccessedAt, b2BSessionData.lastAccessedAt) && rg6.d(this.expiresAt, b2BSessionData.expiresAt) && rg6.d(this.authenticationFactors, b2BSessionData.authenticationFactors) && rg6.d(this.customClaims, b2BSessionData.customClaims) && rg6.d(this.roles, b2BSessionData.roles);
    }

    public final List<B2BAuthenticationFactor> getAuthenticationFactors() {
        return this.authenticationFactors;
    }

    public final Map<String, Object> getCustomClaims() {
        return this.customClaims;
    }

    public final Date getExpiresAt() {
        return this.expiresAt;
    }

    public final Date getLastAccessedAt() {
        return this.lastAccessedAt;
    }

    public final String getMemberId() {
        return this.memberId;
    }

    public final String getMemberSessionId() {
        return this.memberSessionId;
    }

    public final String getOrganizationId() {
        return this.organizationId;
    }

    public final List<String> getRoles() {
        return this.roles;
    }

    public final Date getStartedAt() {
        return this.startedAt;
    }

    public int hashCode() {
        int iB = ch0.b((this.expiresAt.hashCode() + ((this.lastAccessedAt.hashCode() + ((this.startedAt.hashCode() + ksb.h(ksb.h(this.memberSessionId.hashCode() * 31, 31, this.memberId), 31, this.organizationId)) * 31)) * 31)) * 31, 31, this.authenticationFactors);
        Map<String, Object> map = this.customClaims;
        return this.roles.hashCode() + ((iB + (map == null ? 0 : map.hashCode())) * 31);
    }

    public String toString() {
        String str = this.memberSessionId;
        String str2 = this.memberId;
        String str3 = this.organizationId;
        Date date = this.startedAt;
        Date date2 = this.lastAccessedAt;
        Date date3 = this.expiresAt;
        List<B2BAuthenticationFactor> list = this.authenticationFactors;
        Map<String, Object> map = this.customClaims;
        List<String> list2 = this.roles;
        StringBuilder sbO = ch0.o("B2BSessionData(memberSessionId=", str, ", memberId=", str2, ", organizationId=");
        sbO.append(str3);
        sbO.append(", startedAt=");
        sbO.append(date);
        sbO.append(", lastAccessedAt=");
        sbO.append(date2);
        sbO.append(", expiresAt=");
        sbO.append(date3);
        sbO.append(", authenticationFactors=");
        sbO.append(list);
        sbO.append(", customClaims=");
        sbO.append(map);
        sbO.append(", roles=");
        return ih1.k(sbO, list2, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.memberSessionId);
        parcel.writeString(this.memberId);
        parcel.writeString(this.organizationId);
        parcel.writeSerializable(this.startedAt);
        parcel.writeSerializable(this.lastAccessedAt);
        parcel.writeSerializable(this.expiresAt);
        Iterator itQ = ch0.q(this.authenticationFactors, parcel);
        while (itQ.hasNext()) {
            ((B2BAuthenticationFactor) itQ.next()).writeToParcel(parcel, i);
        }
        Map<String, Object> map = this.customClaims;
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
        parcel.writeStringList(this.roles);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BSessionData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSessionData createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            Date date = (Date) parcel.readSerializable();
            Date date2 = (Date) parcel.readSerializable();
            Date date3 = (Date) parcel.readSerializable();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            int iG = 0;
            while (iG != i) {
                iG = dwd.g(B2BAuthenticationFactor.CREATOR, parcel, arrayList, iG, 1);
            }
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i2 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    linkedHashMap.put(parcel.readString(), parcel.readValue(B2BSessionData.class.getClassLoader()));
                }
            }
            return new B2BSessionData(string, string2, string3, date, date2, date3, arrayList, linkedHashMap, parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSessionData[] newArray(int i) {
            return new B2BSessionData[i];
        }
    }
}
