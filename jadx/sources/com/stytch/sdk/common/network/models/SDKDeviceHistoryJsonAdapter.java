package com.stytch.sdk.common.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SDKDeviceHistoryJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 nullableDeviceAttributeDetailsAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;

    public SDKDeviceHistoryJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("ip_address", "ip_address_details", "ip_geo_city", "ip_geo_region", "ip_geo_country", "ip_geo_country_details");
        fn4 fn4Var = fn4.a;
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "ipAddress");
        this.nullableDeviceAttributeDetailsAdapter = m18Var.a(DeviceAttributeDetails.class, fn4Var, "ipAddressDetails");
    }

    @Override // defpackage.cn6
    public SDKDeviceHistory fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        DeviceAttributeDetails deviceAttributeDetails = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        DeviceAttributeDetails deviceAttributeDetails2 = null;
        while (ro6Var.l()) {
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    break;
                case 0:
                    str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    break;
                case 1:
                    deviceAttributeDetails = (DeviceAttributeDetails) this.nullableDeviceAttributeDetailsAdapter.fromJson(ro6Var);
                    break;
                case 2:
                    str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    break;
                case 3:
                    str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    break;
                case 4:
                    str4 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    break;
                case 5:
                    deviceAttributeDetails2 = (DeviceAttributeDetails) this.nullableDeviceAttributeDetailsAdapter.fromJson(ro6Var);
                    break;
            }
        }
        ro6Var.h();
        return new SDKDeviceHistory(str, deviceAttributeDetails, str2, str3, str4, deviceAttributeDetails2);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, SDKDeviceHistory sDKDeviceHistory) {
        pp6Var.getClass();
        if (sDKDeviceHistory == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("ip_address");
        this.nullableStringAdapter.toJson(pp6Var, sDKDeviceHistory.getIpAddress());
        pp6Var.p("ip_address_details");
        this.nullableDeviceAttributeDetailsAdapter.toJson(pp6Var, sDKDeviceHistory.getIpAddressDetails());
        pp6Var.p("ip_geo_city");
        this.nullableStringAdapter.toJson(pp6Var, sDKDeviceHistory.getIpGeoCity());
        pp6Var.p("ip_geo_region");
        this.nullableStringAdapter.toJson(pp6Var, sDKDeviceHistory.getIpGeoRegion());
        pp6Var.p("ip_geo_country");
        this.nullableStringAdapter.toJson(pp6Var, sDKDeviceHistory.getIpGeoCountry());
        pp6Var.p("ip_geo_country_details");
        this.nullableDeviceAttributeDetailsAdapter.toJson(pp6Var, sDKDeviceHistory.getIpGeoCountryDetails());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(38, "GeneratedJsonAdapter(SDKDeviceHistory)");
    }
}
