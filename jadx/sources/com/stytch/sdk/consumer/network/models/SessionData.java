package com.stytch.sdk.consumer.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.network.models.AuthenticationFactor;
import defpackage.ch0;
import defpackage.dwd;
import defpackage.in6;
import defpackage.ksb;
import defpackage.px3;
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
public final class SessionData implements Parcelable {
    private final AttributesData attributes;
    private final List<AuthenticationFactor> authenticationFactors;
    private final Map<String, Object> customClaims;
    private final Date expiresAt;
    private final Date lastAccessedAt;
    private final String sessionId;
    private final Date startedAt;
    private final String userId;
    public static final Parcelable.Creator<SessionData> CREATOR = new Creator();
    public static final int $stable = 8;

    public SessionData(AttributesData attributesData, @zm6(name = "custom_claims") Map<String, ? extends Object> map, @zm6(name = "expires_at") Date date, @zm6(name = "last_accessed_at") Date date2, @zm6(name = "session_id") String str, @zm6(name = "started_at") Date date3, @zm6(name = "user_id") String str2, @zm6(name = "authentication_factors") List<AuthenticationFactor> list) {
        attributesData.getClass();
        date.getClass();
        date2.getClass();
        str.getClass();
        date3.getClass();
        str2.getClass();
        list.getClass();
        this.attributes = attributesData;
        this.customClaims = map;
        this.expiresAt = date;
        this.lastAccessedAt = date2;
        this.sessionId = str;
        this.startedAt = date3;
        this.userId = str2;
        this.authenticationFactors = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SessionData copy$default(SessionData sessionData, AttributesData attributesData, Map map, Date date, Date date2, String str, Date date3, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            attributesData = sessionData.attributes;
        }
        if ((i & 2) != 0) {
            map = sessionData.customClaims;
        }
        if ((i & 4) != 0) {
            date = sessionData.expiresAt;
        }
        if ((i & 8) != 0) {
            date2 = sessionData.lastAccessedAt;
        }
        if ((i & 16) != 0) {
            str = sessionData.sessionId;
        }
        if ((i & 32) != 0) {
            date3 = sessionData.startedAt;
        }
        if ((i & 64) != 0) {
            str2 = sessionData.userId;
        }
        if ((i & 128) != 0) {
            list = sessionData.authenticationFactors;
        }
        String str3 = str2;
        List list2 = list;
        String str4 = str;
        Date date4 = date3;
        return sessionData.copy(attributesData, map, date, date2, str4, date4, str3, list2);
    }

    public final AttributesData component1() {
        return this.attributes;
    }

    public final Map<String, Object> component2() {
        return this.customClaims;
    }

    public final Date component3() {
        return this.expiresAt;
    }

    public final Date component4() {
        return this.lastAccessedAt;
    }

    public final String component5() {
        return this.sessionId;
    }

    public final Date component6() {
        return this.startedAt;
    }

    public final String component7() {
        return this.userId;
    }

    public final List<AuthenticationFactor> component8() {
        return this.authenticationFactors;
    }

    public final SessionData copy(AttributesData attributesData, @zm6(name = "custom_claims") Map<String, ? extends Object> map, @zm6(name = "expires_at") Date date, @zm6(name = "last_accessed_at") Date date2, @zm6(name = "session_id") String str, @zm6(name = "started_at") Date date3, @zm6(name = "user_id") String str2, @zm6(name = "authentication_factors") List<AuthenticationFactor> list) {
        attributesData.getClass();
        date.getClass();
        date2.getClass();
        str.getClass();
        date3.getClass();
        str2.getClass();
        list.getClass();
        return new SessionData(attributesData, map, date, date2, str, date3, str2, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionData)) {
            return false;
        }
        SessionData sessionData = (SessionData) obj;
        return rg6.d(this.attributes, sessionData.attributes) && rg6.d(this.customClaims, sessionData.customClaims) && rg6.d(this.expiresAt, sessionData.expiresAt) && rg6.d(this.lastAccessedAt, sessionData.lastAccessedAt) && rg6.d(this.sessionId, sessionData.sessionId) && rg6.d(this.startedAt, sessionData.startedAt) && rg6.d(this.userId, sessionData.userId) && rg6.d(this.authenticationFactors, sessionData.authenticationFactors);
    }

    public final AttributesData getAttributes() {
        return this.attributes;
    }

    public final List<AuthenticationFactor> getAuthenticationFactors() {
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

    public final String getSessionId() {
        return this.sessionId;
    }

    public final Date getStartedAt() {
        return this.startedAt;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int iHashCode = this.attributes.hashCode() * 31;
        Map<String, Object> map = this.customClaims;
        return this.authenticationFactors.hashCode() + ksb.h((this.startedAt.hashCode() + ksb.h((this.lastAccessedAt.hashCode() + ((this.expiresAt.hashCode() + ((iHashCode + (map == null ? 0 : map.hashCode())) * 31)) * 31)) * 31, 31, this.sessionId)) * 31, 31, this.userId);
    }

    public String toString() {
        return "SessionData(attributes=" + this.attributes + ", customClaims=" + this.customClaims + ", expiresAt=" + this.expiresAt + ", lastAccessedAt=" + this.lastAccessedAt + ", sessionId=" + this.sessionId + ", startedAt=" + this.startedAt + ", userId=" + this.userId + ", authenticationFactors=" + this.authenticationFactors + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.attributes.writeToParcel(parcel, i);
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
        parcel.writeSerializable(this.expiresAt);
        parcel.writeSerializable(this.lastAccessedAt);
        parcel.writeString(this.sessionId);
        parcel.writeSerializable(this.startedAt);
        parcel.writeString(this.userId);
        Iterator itQ = ch0.q(this.authenticationFactors, parcel);
        while (itQ.hasNext()) {
            ((AuthenticationFactor) itQ.next()).writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @in6(generateAdapter = true)
    public static final class AttributesData implements Parcelable {
        private final String ipAddress;
        private final String userAgent;
        public static final Parcelable.Creator<AttributesData> CREATOR = new Creator();
        public static final int $stable = 8;

        public AttributesData(@zm6(name = "ip_address") String str, @zm6(name = "user_agent") String str2) {
            str.getClass();
            str2.getClass();
            this.ipAddress = str;
            this.userAgent = str2;
        }

        public static /* synthetic */ AttributesData copy$default(AttributesData attributesData, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = attributesData.ipAddress;
            }
            if ((i & 2) != 0) {
                str2 = attributesData.userAgent;
            }
            return attributesData.copy(str, str2);
        }

        public final String component1() {
            return this.ipAddress;
        }

        public final String component2() {
            return this.userAgent;
        }

        public final AttributesData copy(@zm6(name = "ip_address") String str, @zm6(name = "user_agent") String str2) {
            str.getClass();
            str2.getClass();
            return new AttributesData(str, str2);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AttributesData)) {
                return false;
            }
            AttributesData attributesData = (AttributesData) obj;
            return rg6.d(this.ipAddress, attributesData.ipAddress) && rg6.d(this.userAgent, attributesData.userAgent);
        }

        public final String getIpAddress() {
            return this.ipAddress;
        }

        public final String getUserAgent() {
            return this.userAgent;
        }

        public int hashCode() {
            return this.userAgent.hashCode() + (this.ipAddress.hashCode() * 31);
        }

        public String toString() {
            return px3.j("AttributesData(ipAddress=", this.ipAddress, ", userAgent=", this.userAgent, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.ipAddress);
            parcel.writeString(this.userAgent);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<AttributesData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AttributesData createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new AttributesData(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AttributesData[] newArray(int i) {
                return new AttributesData[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<SessionData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SessionData createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            parcel.getClass();
            AttributesData attributesDataCreateFromParcel = AttributesData.CREATOR.createFromParcel(parcel);
            int iG = 0;
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashMap.put(parcel.readString(), parcel.readValue(SessionData.class.getClassLoader()));
                }
            }
            Date date = (Date) parcel.readSerializable();
            Date date2 = (Date) parcel.readSerializable();
            String string = parcel.readString();
            Date date3 = (Date) parcel.readSerializable();
            String string2 = parcel.readString();
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            while (iG != i3) {
                iG = dwd.g(AuthenticationFactor.CREATOR, parcel, arrayList, iG, 1);
            }
            return new SessionData(attributesDataCreateFromParcel, linkedHashMap, date, date2, string, date3, string2, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SessionData[] newArray(int i) {
            return new SessionData[i];
        }
    }
}
