package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.ih1;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class SSORegistration implements Parcelable {
    private final String connectionId;
    private final String externalId;
    private final String registrationId;
    private final Map<String, Object> ssoAttributes;
    public static final Parcelable.Creator<SSORegistration> CREATOR = new Creator();
    public static final int $stable = 8;

    public SSORegistration(@zm6(name = "connection_id") String str, @zm6(name = "external_id") String str2, @zm6(name = "registration_id") String str3, @zm6(name = "sso_attributes") Map<String, ? extends Object> map) {
        ih1.x(str, str2, str3);
        this.connectionId = str;
        this.externalId = str2;
        this.registrationId = str3;
        this.ssoAttributes = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SSORegistration copy$default(SSORegistration sSORegistration, String str, String str2, String str3, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sSORegistration.connectionId;
        }
        if ((i & 2) != 0) {
            str2 = sSORegistration.externalId;
        }
        if ((i & 4) != 0) {
            str3 = sSORegistration.registrationId;
        }
        if ((i & 8) != 0) {
            map = sSORegistration.ssoAttributes;
        }
        return sSORegistration.copy(str, str2, str3, map);
    }

    public final String component1() {
        return this.connectionId;
    }

    public final String component2() {
        return this.externalId;
    }

    public final String component3() {
        return this.registrationId;
    }

    public final Map<String, Object> component4() {
        return this.ssoAttributes;
    }

    public final SSORegistration copy(@zm6(name = "connection_id") String str, @zm6(name = "external_id") String str2, @zm6(name = "registration_id") String str3, @zm6(name = "sso_attributes") Map<String, ? extends Object> map) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new SSORegistration(str, str2, str3, map);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SSORegistration)) {
            return false;
        }
        SSORegistration sSORegistration = (SSORegistration) obj;
        return rg6.d(this.connectionId, sSORegistration.connectionId) && rg6.d(this.externalId, sSORegistration.externalId) && rg6.d(this.registrationId, sSORegistration.registrationId) && rg6.d(this.ssoAttributes, sSORegistration.ssoAttributes);
    }

    public final String getConnectionId() {
        return this.connectionId;
    }

    public final String getExternalId() {
        return this.externalId;
    }

    public final String getRegistrationId() {
        return this.registrationId;
    }

    public final Map<String, Object> getSsoAttributes() {
        return this.ssoAttributes;
    }

    public int hashCode() {
        int iH = ksb.h(ksb.h(this.connectionId.hashCode() * 31, 31, this.externalId), 31, this.registrationId);
        Map<String, Object> map = this.ssoAttributes;
        return iH + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        String str = this.connectionId;
        String str2 = this.externalId;
        String str3 = this.registrationId;
        Map<String, Object> map = this.ssoAttributes;
        StringBuilder sbO = ch0.o("SSORegistration(connectionId=", str, ", externalId=", str2, ", registrationId=");
        sbO.append(str3);
        sbO.append(", ssoAttributes=");
        sbO.append(map);
        sbO.append(")");
        return sbO.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.connectionId);
        parcel.writeString(this.externalId);
        parcel.writeString(this.registrationId);
        Map<String, Object> map = this.ssoAttributes;
        if (map == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(map.size());
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeValue(entry.getValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<SSORegistration> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SSORegistration createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i = parcel.readInt();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashMap2.put(parcel.readString(), parcel.readValue(SSORegistration.class.getClassLoader()));
                }
                linkedHashMap = linkedHashMap2;
            }
            return new SSORegistration(string, string2, string3, linkedHashMap);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SSORegistration[] newArray(int i) {
            return new SSORegistration[i];
        }
    }
}
