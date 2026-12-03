package com.stytch.sdk.common.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class CommonRequests_Events_EventTelemetryJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 dateAdapter;
    private final cn6 deviceIdentifierAdapter;
    private final po6 options;
    private final cn6 stringAdapter;
    private final cn6 versionIdentifierAdapter;

    public CommonRequests_Events_EventTelemetryJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("event_id", "app_session_id", "persistent_id", "client_sent_at", "timezone", "app", "os", "sdk", "device");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "eventId");
        this.dateAdapter = m18Var.a(Date.class, fn4Var, "clientSentAt");
        this.versionIdentifierAdapter = m18Var.a(CommonRequests.Events.VersionIdentifier.class, fn4Var, "app");
        this.deviceIdentifierAdapter = m18Var.a(CommonRequests.Events.DeviceIdentifier.class, fn4Var, "device");
    }

    @Override // defpackage.cn6
    public CommonRequests.Events.EventTelemetry fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        Date date = null;
        String str4 = null;
        CommonRequests.Events.VersionIdentifier versionIdentifier = null;
        CommonRequests.Events.VersionIdentifier versionIdentifier2 = null;
        CommonRequests.Events.VersionIdentifier versionIdentifier3 = null;
        CommonRequests.Events.DeviceIdentifier deviceIdentifier = null;
        while (true) {
            String str5 = str;
            String str6 = str2;
            String str7 = str3;
            Date date2 = date;
            String str8 = str4;
            CommonRequests.Events.VersionIdentifier versionIdentifier4 = versionIdentifier;
            CommonRequests.Events.VersionIdentifier versionIdentifier5 = versionIdentifier2;
            CommonRequests.Events.VersionIdentifier versionIdentifier6 = versionIdentifier3;
            if (!ro6Var.l()) {
                CommonRequests.Events.DeviceIdentifier deviceIdentifier2 = deviceIdentifier;
                ro6Var.h();
                if (str5 == null) {
                    throw lmc.f("eventId", "event_id", ro6Var);
                }
                if (str6 == null) {
                    throw lmc.f("appSessionId", "app_session_id", ro6Var);
                }
                if (str7 == null) {
                    throw lmc.f("persistentId", "persistent_id", ro6Var);
                }
                if (date2 == null) {
                    throw lmc.f("clientSentAt", "client_sent_at", ro6Var);
                }
                if (str8 == null) {
                    throw lmc.f("timezone", "timezone", ro6Var);
                }
                if (versionIdentifier4 == null) {
                    throw lmc.f("app", "app", ro6Var);
                }
                if (versionIdentifier5 == null) {
                    throw lmc.f("os", "os", ro6Var);
                }
                if (versionIdentifier6 == null) {
                    throw lmc.f("sdk", "sdk", ro6Var);
                }
                if (deviceIdentifier2 != null) {
                    return new CommonRequests.Events.EventTelemetry(str5, str6, str7, date2, str8, versionIdentifier4, versionIdentifier5, versionIdentifier6, deviceIdentifier2);
                }
                throw lmc.f("device", "device", ro6Var);
            }
            CommonRequests.Events.DeviceIdentifier deviceIdentifier3 = deviceIdentifier;
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    deviceIdentifier = deviceIdentifier3;
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    date = date2;
                    str4 = str8;
                    versionIdentifier = versionIdentifier4;
                    versionIdentifier2 = versionIdentifier5;
                    versionIdentifier3 = versionIdentifier6;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("eventId", "event_id", ro6Var);
                    }
                    deviceIdentifier = deviceIdentifier3;
                    str2 = str6;
                    str3 = str7;
                    date = date2;
                    str4 = str8;
                    versionIdentifier = versionIdentifier4;
                    versionIdentifier2 = versionIdentifier5;
                    versionIdentifier3 = versionIdentifier6;
                    break;
                    break;
                case 1:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("appSessionId", "app_session_id", ro6Var);
                    }
                    deviceIdentifier = deviceIdentifier3;
                    str = str5;
                    str3 = str7;
                    date = date2;
                    str4 = str8;
                    versionIdentifier = versionIdentifier4;
                    versionIdentifier2 = versionIdentifier5;
                    versionIdentifier3 = versionIdentifier6;
                    break;
                    break;
                case 2:
                    str3 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str3 == null) {
                        throw lmc.l("persistentId", "persistent_id", ro6Var);
                    }
                    deviceIdentifier = deviceIdentifier3;
                    str = str5;
                    str2 = str6;
                    date = date2;
                    str4 = str8;
                    versionIdentifier = versionIdentifier4;
                    versionIdentifier2 = versionIdentifier5;
                    versionIdentifier3 = versionIdentifier6;
                    break;
                    break;
                case 3:
                    date = (Date) this.dateAdapter.fromJson(ro6Var);
                    if (date == null) {
                        throw lmc.l("clientSentAt", "client_sent_at", ro6Var);
                    }
                    deviceIdentifier = deviceIdentifier3;
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    str4 = str8;
                    versionIdentifier = versionIdentifier4;
                    versionIdentifier2 = versionIdentifier5;
                    versionIdentifier3 = versionIdentifier6;
                    break;
                    break;
                case 4:
                    str4 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str4 == null) {
                        throw lmc.l("timezone", "timezone", ro6Var);
                    }
                    deviceIdentifier = deviceIdentifier3;
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    date = date2;
                    versionIdentifier = versionIdentifier4;
                    versionIdentifier2 = versionIdentifier5;
                    versionIdentifier3 = versionIdentifier6;
                    break;
                    break;
                case 5:
                    versionIdentifier = (CommonRequests.Events.VersionIdentifier) this.versionIdentifierAdapter.fromJson(ro6Var);
                    if (versionIdentifier == null) {
                        throw lmc.l("app", "app", ro6Var);
                    }
                    deviceIdentifier = deviceIdentifier3;
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    date = date2;
                    str4 = str8;
                    versionIdentifier2 = versionIdentifier5;
                    versionIdentifier3 = versionIdentifier6;
                    break;
                    break;
                case 6:
                    versionIdentifier2 = (CommonRequests.Events.VersionIdentifier) this.versionIdentifierAdapter.fromJson(ro6Var);
                    if (versionIdentifier2 == null) {
                        throw lmc.l("os", "os", ro6Var);
                    }
                    deviceIdentifier = deviceIdentifier3;
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    date = date2;
                    str4 = str8;
                    versionIdentifier = versionIdentifier4;
                    versionIdentifier3 = versionIdentifier6;
                    break;
                    break;
                case 7:
                    versionIdentifier3 = (CommonRequests.Events.VersionIdentifier) this.versionIdentifierAdapter.fromJson(ro6Var);
                    if (versionIdentifier3 == null) {
                        throw lmc.l("sdk", "sdk", ro6Var);
                    }
                    deviceIdentifier = deviceIdentifier3;
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    date = date2;
                    str4 = str8;
                    versionIdentifier = versionIdentifier4;
                    versionIdentifier2 = versionIdentifier5;
                    break;
                    break;
                case 8:
                    deviceIdentifier = (CommonRequests.Events.DeviceIdentifier) this.deviceIdentifierAdapter.fromJson(ro6Var);
                    if (deviceIdentifier == null) {
                        throw lmc.l("device", "device", ro6Var);
                    }
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    date = date2;
                    str4 = str8;
                    versionIdentifier = versionIdentifier4;
                    versionIdentifier2 = versionIdentifier5;
                    versionIdentifier3 = versionIdentifier6;
                    break;
                default:
                    deviceIdentifier = deviceIdentifier3;
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    date = date2;
                    str4 = str8;
                    versionIdentifier = versionIdentifier4;
                    versionIdentifier2 = versionIdentifier5;
                    versionIdentifier3 = versionIdentifier6;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, CommonRequests.Events.EventTelemetry eventTelemetry) {
        pp6Var.getClass();
        if (eventTelemetry == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("event_id");
        this.stringAdapter.toJson(pp6Var, eventTelemetry.getEventId());
        pp6Var.p("app_session_id");
        this.stringAdapter.toJson(pp6Var, eventTelemetry.getAppSessionId());
        pp6Var.p("persistent_id");
        this.stringAdapter.toJson(pp6Var, eventTelemetry.getPersistentId());
        pp6Var.p("client_sent_at");
        this.dateAdapter.toJson(pp6Var, eventTelemetry.getClientSentAt());
        pp6Var.p("timezone");
        this.stringAdapter.toJson(pp6Var, eventTelemetry.getTimezone());
        pp6Var.p("app");
        this.versionIdentifierAdapter.toJson(pp6Var, eventTelemetry.getApp());
        pp6Var.p("os");
        this.versionIdentifierAdapter.toJson(pp6Var, eventTelemetry.getOs());
        pp6Var.p("sdk");
        this.versionIdentifierAdapter.toJson(pp6Var, eventTelemetry.getSdk());
        pp6Var.p("device");
        this.deviceIdentifierAdapter.toJson(pp6Var, eventTelemetry.getDevice());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(58, "GeneratedJsonAdapter(CommonRequests.Events.EventTelemetry)");
    }
}
