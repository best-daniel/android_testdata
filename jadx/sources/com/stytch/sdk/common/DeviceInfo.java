package com.stytch.sdk.common;

import defpackage.ch0;
import defpackage.qq6;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceInfo {
    public static final int $stable = 8;
    private String applicationPackageName;
    private String applicationVersion;
    private String deviceName;
    private String osName;
    private String osVersion;
    private String screenSize;

    public /* synthetic */ DeviceInfo(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
    }

    public static /* synthetic */ DeviceInfo copy$default(DeviceInfo deviceInfo, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deviceInfo.applicationPackageName;
        }
        if ((i & 2) != 0) {
            str2 = deviceInfo.applicationVersion;
        }
        if ((i & 4) != 0) {
            str3 = deviceInfo.osName;
        }
        if ((i & 8) != 0) {
            str4 = deviceInfo.osVersion;
        }
        if ((i & 16) != 0) {
            str5 = deviceInfo.deviceName;
        }
        if ((i & 32) != 0) {
            str6 = deviceInfo.screenSize;
        }
        String str7 = str5;
        String str8 = str6;
        return deviceInfo.copy(str, str2, str3, str4, str7, str8);
    }

    public final String component1() {
        return this.applicationPackageName;
    }

    public final String component2() {
        return this.applicationVersion;
    }

    public final String component3() {
        return this.osName;
    }

    public final String component4() {
        return this.osVersion;
    }

    public final String component5() {
        return this.deviceName;
    }

    public final String component6() {
        return this.screenSize;
    }

    public final DeviceInfo copy(String str, String str2, String str3, String str4, String str5, String str6) {
        return new DeviceInfo(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo deviceInfo = (DeviceInfo) obj;
        return rg6.d(this.applicationPackageName, deviceInfo.applicationPackageName) && rg6.d(this.applicationVersion, deviceInfo.applicationVersion) && rg6.d(this.osName, deviceInfo.osName) && rg6.d(this.osVersion, deviceInfo.osVersion) && rg6.d(this.deviceName, deviceInfo.deviceName) && rg6.d(this.screenSize, deviceInfo.screenSize);
    }

    public final String getApplicationPackageName() {
        return this.applicationPackageName;
    }

    public final String getApplicationVersion() {
        return this.applicationVersion;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final String getOsName() {
        return this.osName;
    }

    public final String getOsVersion() {
        return this.osVersion;
    }

    public final String getScreenSize() {
        return this.screenSize;
    }

    public int hashCode() {
        String str = this.applicationPackageName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.applicationVersion;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.osName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.osVersion;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.deviceName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.screenSize;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final void setApplicationPackageName(String str) {
        this.applicationPackageName = str;
    }

    public final void setApplicationVersion(String str) {
        this.applicationVersion = str;
    }

    public final void setDeviceName(String str) {
        this.deviceName = str;
    }

    public final void setOsName(String str) {
        this.osName = str;
    }

    public final void setOsVersion(String str) {
        this.osVersion = str;
    }

    public final void setScreenSize(String str) {
        this.screenSize = str;
    }

    public String toString() {
        String str = this.applicationPackageName;
        String str2 = this.applicationVersion;
        String str3 = this.osName;
        String str4 = this.osVersion;
        String str5 = this.deviceName;
        String str6 = this.screenSize;
        StringBuilder sbO = ch0.o("DeviceInfo(applicationPackageName=", str, ", applicationVersion=", str2, ", osName=");
        qq6.o(sbO, str3, ", osVersion=", str4, ", deviceName=");
        return qq6.j(sbO, str5, ", screenSize=", str6, ")");
    }

    public DeviceInfo(String str, String str2, String str3, String str4, String str5, String str6) {
        this.applicationPackageName = str;
        this.applicationVersion = str2;
        this.osName = str3;
        this.osVersion = str4;
        this.deviceName = str5;
        this.screenSize = str6;
    }

    public DeviceInfo() {
        this(null, null, null, null, null, null, 63, null);
    }
}
