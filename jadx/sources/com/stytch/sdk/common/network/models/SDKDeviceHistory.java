package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class SDKDeviceHistory implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<SDKDeviceHistory> CREATOR = new Creator();
    private final String ipAddress;
    private final DeviceAttributeDetails ipAddressDetails;
    private final String ipGeoCity;
    private final String ipGeoCountry;
    private final DeviceAttributeDetails ipGeoCountryDetails;
    private final String ipGeoRegion;

    public SDKDeviceHistory(@zm6(name = "ip_address") String str, @zm6(name = "ip_address_details") DeviceAttributeDetails deviceAttributeDetails, @zm6(name = "ip_geo_city") String str2, @zm6(name = "ip_geo_region") String str3, @zm6(name = "ip_geo_country") String str4, @zm6(name = "ip_geo_country_details") DeviceAttributeDetails deviceAttributeDetails2) {
        this.ipAddress = str;
        this.ipAddressDetails = deviceAttributeDetails;
        this.ipGeoCity = str2;
        this.ipGeoRegion = str3;
        this.ipGeoCountry = str4;
        this.ipGeoCountryDetails = deviceAttributeDetails2;
    }

    public static /* synthetic */ SDKDeviceHistory copy$default(SDKDeviceHistory sDKDeviceHistory, String str, DeviceAttributeDetails deviceAttributeDetails, String str2, String str3, String str4, DeviceAttributeDetails deviceAttributeDetails2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sDKDeviceHistory.ipAddress;
        }
        if ((i & 2) != 0) {
            deviceAttributeDetails = sDKDeviceHistory.ipAddressDetails;
        }
        if ((i & 4) != 0) {
            str2 = sDKDeviceHistory.ipGeoCity;
        }
        if ((i & 8) != 0) {
            str3 = sDKDeviceHistory.ipGeoRegion;
        }
        if ((i & 16) != 0) {
            str4 = sDKDeviceHistory.ipGeoCountry;
        }
        if ((i & 32) != 0) {
            deviceAttributeDetails2 = sDKDeviceHistory.ipGeoCountryDetails;
        }
        String str5 = str4;
        DeviceAttributeDetails deviceAttributeDetails3 = deviceAttributeDetails2;
        return sDKDeviceHistory.copy(str, deviceAttributeDetails, str2, str3, str5, deviceAttributeDetails3);
    }

    public final String component1() {
        return this.ipAddress;
    }

    public final DeviceAttributeDetails component2() {
        return this.ipAddressDetails;
    }

    public final String component3() {
        return this.ipGeoCity;
    }

    public final String component4() {
        return this.ipGeoRegion;
    }

    public final String component5() {
        return this.ipGeoCountry;
    }

    public final DeviceAttributeDetails component6() {
        return this.ipGeoCountryDetails;
    }

    public final SDKDeviceHistory copy(@zm6(name = "ip_address") String str, @zm6(name = "ip_address_details") DeviceAttributeDetails deviceAttributeDetails, @zm6(name = "ip_geo_city") String str2, @zm6(name = "ip_geo_region") String str3, @zm6(name = "ip_geo_country") String str4, @zm6(name = "ip_geo_country_details") DeviceAttributeDetails deviceAttributeDetails2) {
        return new SDKDeviceHistory(str, deviceAttributeDetails, str2, str3, str4, deviceAttributeDetails2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SDKDeviceHistory)) {
            return false;
        }
        SDKDeviceHistory sDKDeviceHistory = (SDKDeviceHistory) obj;
        return rg6.d(this.ipAddress, sDKDeviceHistory.ipAddress) && rg6.d(this.ipAddressDetails, sDKDeviceHistory.ipAddressDetails) && rg6.d(this.ipGeoCity, sDKDeviceHistory.ipGeoCity) && rg6.d(this.ipGeoRegion, sDKDeviceHistory.ipGeoRegion) && rg6.d(this.ipGeoCountry, sDKDeviceHistory.ipGeoCountry) && rg6.d(this.ipGeoCountryDetails, sDKDeviceHistory.ipGeoCountryDetails);
    }

    public final String getIpAddress() {
        return this.ipAddress;
    }

    public final DeviceAttributeDetails getIpAddressDetails() {
        return this.ipAddressDetails;
    }

    public final String getIpGeoCity() {
        return this.ipGeoCity;
    }

    public final String getIpGeoCountry() {
        return this.ipGeoCountry;
    }

    public final DeviceAttributeDetails getIpGeoCountryDetails() {
        return this.ipGeoCountryDetails;
    }

    public final String getIpGeoRegion() {
        return this.ipGeoRegion;
    }

    public int hashCode() {
        String str = this.ipAddress;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        DeviceAttributeDetails deviceAttributeDetails = this.ipAddressDetails;
        int iHashCode2 = (iHashCode + (deviceAttributeDetails == null ? 0 : deviceAttributeDetails.hashCode())) * 31;
        String str2 = this.ipGeoCity;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ipGeoRegion;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ipGeoCountry;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        DeviceAttributeDetails deviceAttributeDetails2 = this.ipGeoCountryDetails;
        return iHashCode5 + (deviceAttributeDetails2 != null ? deviceAttributeDetails2.hashCode() : 0);
    }

    public String toString() {
        String str = this.ipAddress;
        DeviceAttributeDetails deviceAttributeDetails = this.ipAddressDetails;
        String str2 = this.ipGeoCity;
        String str3 = this.ipGeoRegion;
        String str4 = this.ipGeoCountry;
        DeviceAttributeDetails deviceAttributeDetails2 = this.ipGeoCountryDetails;
        StringBuilder sb = new StringBuilder("SDKDeviceHistory(ipAddress=");
        sb.append(str);
        sb.append(", ipAddressDetails=");
        sb.append(deviceAttributeDetails);
        sb.append(", ipGeoCity=");
        qq6.o(sb, str2, ", ipGeoRegion=", str3, ", ipGeoCountry=");
        sb.append(str4);
        sb.append(", ipGeoCountryDetails=");
        sb.append(deviceAttributeDetails2);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.ipAddress);
        DeviceAttributeDetails deviceAttributeDetails = this.ipAddressDetails;
        if (deviceAttributeDetails == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            deviceAttributeDetails.writeToParcel(parcel, i);
        }
        parcel.writeString(this.ipGeoCity);
        parcel.writeString(this.ipGeoRegion);
        parcel.writeString(this.ipGeoCountry);
        DeviceAttributeDetails deviceAttributeDetails2 = this.ipGeoCountryDetails;
        if (deviceAttributeDetails2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            deviceAttributeDetails2.writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<SDKDeviceHistory> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SDKDeviceHistory createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new SDKDeviceHistory(parcel.readString(), parcel.readInt() == 0 ? null : DeviceAttributeDetails.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? DeviceAttributeDetails.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SDKDeviceHistory[] newArray(int i) {
            return new SDKDeviceHistory[i];
        }
    }
}
