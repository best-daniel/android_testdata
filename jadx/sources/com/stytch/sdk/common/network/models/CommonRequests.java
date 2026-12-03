package com.stytch.sdk.common.network.models;

import defpackage.ch0;
import defpackage.in6;
import defpackage.ksb;
import defpackage.px3;
import defpackage.rg6;
import defpackage.zm6;
import java.util.Date;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class CommonRequests {
    public static final int $stable = 0;
    public static final CommonRequests INSTANCE = new CommonRequests();

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Sessions {
        public static final int $stable = 0;
        public static final Sessions INSTANCE = new Sessions();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateRequest {
            public static final int $stable = 0;
            private final Integer sessionDurationMinutes;

            public AuthenticateRequest(@zm6(name = "session_duration_minutes") Integer num) {
                this.sessionDurationMinutes = num;
            }

            public static /* synthetic */ AuthenticateRequest copy$default(AuthenticateRequest authenticateRequest, Integer num, int i, Object obj) {
                if ((i & 1) != 0) {
                    num = authenticateRequest.sessionDurationMinutes;
                }
                return authenticateRequest.copy(num);
            }

            public final Integer component1() {
                return this.sessionDurationMinutes;
            }

            public final AuthenticateRequest copy(@zm6(name = "session_duration_minutes") Integer num) {
                return new AuthenticateRequest(num);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof AuthenticateRequest) && rg6.d(this.sessionDurationMinutes, ((AuthenticateRequest) obj).sessionDurationMinutes);
            }

            public final Integer getSessionDurationMinutes() {
                return this.sessionDurationMinutes;
            }

            public int hashCode() {
                Integer num = this.sessionDurationMinutes;
                if (num == null) {
                    return 0;
                }
                return num.hashCode();
            }

            public String toString() {
                return "AuthenticateRequest(sessionDurationMinutes=" + this.sessionDurationMinutes + ")";
            }
        }

        private Sessions() {
        }
    }

    private CommonRequests() {
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Events {
        public static final int $stable = 0;
        public static final Events INSTANCE = new Events();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class Event {
            public static final int $stable = 8;
            private final EventEvent event;
            private final EventTelemetry telemetry;

            public Event(EventTelemetry eventTelemetry, EventEvent eventEvent) {
                eventTelemetry.getClass();
                eventEvent.getClass();
                this.telemetry = eventTelemetry;
                this.event = eventEvent;
            }

            public static /* synthetic */ Event copy$default(Event event, EventTelemetry eventTelemetry, EventEvent eventEvent, int i, Object obj) {
                if ((i & 1) != 0) {
                    eventTelemetry = event.telemetry;
                }
                if ((i & 2) != 0) {
                    eventEvent = event.event;
                }
                return event.copy(eventTelemetry, eventEvent);
            }

            public final EventTelemetry component1() {
                return this.telemetry;
            }

            public final EventEvent component2() {
                return this.event;
            }

            public final Event copy(EventTelemetry eventTelemetry, EventEvent eventEvent) {
                eventTelemetry.getClass();
                eventEvent.getClass();
                return new Event(eventTelemetry, eventEvent);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Event)) {
                    return false;
                }
                Event event = (Event) obj;
                return rg6.d(this.telemetry, event.telemetry) && rg6.d(this.event, event.event);
            }

            public final EventEvent getEvent() {
                return this.event;
            }

            public final EventTelemetry getTelemetry() {
                return this.telemetry;
            }

            public int hashCode() {
                return this.event.hashCode() + (this.telemetry.hashCode() * 31);
            }

            public String toString() {
                return "Event(telemetry=" + this.telemetry + ", event=" + this.event + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class EventTelemetry {
            public static final int $stable = 8;
            private final VersionIdentifier app;
            private final String appSessionId;
            private final Date clientSentAt;
            private final DeviceIdentifier device;
            private final String eventId;
            private final VersionIdentifier os;
            private final String persistentId;
            private final VersionIdentifier sdk;
            private final String timezone;

            public EventTelemetry(@zm6(name = "event_id") String str, @zm6(name = "app_session_id") String str2, @zm6(name = "persistent_id") String str3, @zm6(name = "client_sent_at") Date date, String str4, VersionIdentifier versionIdentifier, VersionIdentifier versionIdentifier2, VersionIdentifier versionIdentifier3, DeviceIdentifier deviceIdentifier) {
                str.getClass();
                str2.getClass();
                str3.getClass();
                date.getClass();
                str4.getClass();
                versionIdentifier.getClass();
                versionIdentifier2.getClass();
                versionIdentifier3.getClass();
                deviceIdentifier.getClass();
                this.eventId = str;
                this.appSessionId = str2;
                this.persistentId = str3;
                this.clientSentAt = date;
                this.timezone = str4;
                this.app = versionIdentifier;
                this.os = versionIdentifier2;
                this.sdk = versionIdentifier3;
                this.device = deviceIdentifier;
            }

            public static /* synthetic */ EventTelemetry copy$default(EventTelemetry eventTelemetry, String str, String str2, String str3, Date date, String str4, VersionIdentifier versionIdentifier, VersionIdentifier versionIdentifier2, VersionIdentifier versionIdentifier3, DeviceIdentifier deviceIdentifier, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = eventTelemetry.eventId;
                }
                if ((i & 2) != 0) {
                    str2 = eventTelemetry.appSessionId;
                }
                if ((i & 4) != 0) {
                    str3 = eventTelemetry.persistentId;
                }
                if ((i & 8) != 0) {
                    date = eventTelemetry.clientSentAt;
                }
                if ((i & 16) != 0) {
                    str4 = eventTelemetry.timezone;
                }
                if ((i & 32) != 0) {
                    versionIdentifier = eventTelemetry.app;
                }
                if ((i & 64) != 0) {
                    versionIdentifier2 = eventTelemetry.os;
                }
                if ((i & 128) != 0) {
                    versionIdentifier3 = eventTelemetry.sdk;
                }
                if ((i & 256) != 0) {
                    deviceIdentifier = eventTelemetry.device;
                }
                VersionIdentifier versionIdentifier4 = versionIdentifier3;
                DeviceIdentifier deviceIdentifier2 = deviceIdentifier;
                VersionIdentifier versionIdentifier5 = versionIdentifier;
                VersionIdentifier versionIdentifier6 = versionIdentifier2;
                String str5 = str4;
                String str6 = str3;
                return eventTelemetry.copy(str, str2, str6, date, str5, versionIdentifier5, versionIdentifier6, versionIdentifier4, deviceIdentifier2);
            }

            public final String component1() {
                return this.eventId;
            }

            public final String component2() {
                return this.appSessionId;
            }

            public final String component3() {
                return this.persistentId;
            }

            public final Date component4() {
                return this.clientSentAt;
            }

            public final String component5() {
                return this.timezone;
            }

            public final VersionIdentifier component6() {
                return this.app;
            }

            public final VersionIdentifier component7() {
                return this.os;
            }

            public final VersionIdentifier component8() {
                return this.sdk;
            }

            public final DeviceIdentifier component9() {
                return this.device;
            }

            public final EventTelemetry copy(@zm6(name = "event_id") String str, @zm6(name = "app_session_id") String str2, @zm6(name = "persistent_id") String str3, @zm6(name = "client_sent_at") Date date, String str4, VersionIdentifier versionIdentifier, VersionIdentifier versionIdentifier2, VersionIdentifier versionIdentifier3, DeviceIdentifier deviceIdentifier) {
                str.getClass();
                str2.getClass();
                str3.getClass();
                date.getClass();
                str4.getClass();
                versionIdentifier.getClass();
                versionIdentifier2.getClass();
                versionIdentifier3.getClass();
                deviceIdentifier.getClass();
                return new EventTelemetry(str, str2, str3, date, str4, versionIdentifier, versionIdentifier2, versionIdentifier3, deviceIdentifier);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof EventTelemetry)) {
                    return false;
                }
                EventTelemetry eventTelemetry = (EventTelemetry) obj;
                return rg6.d(this.eventId, eventTelemetry.eventId) && rg6.d(this.appSessionId, eventTelemetry.appSessionId) && rg6.d(this.persistentId, eventTelemetry.persistentId) && rg6.d(this.clientSentAt, eventTelemetry.clientSentAt) && rg6.d(this.timezone, eventTelemetry.timezone) && rg6.d(this.app, eventTelemetry.app) && rg6.d(this.os, eventTelemetry.os) && rg6.d(this.sdk, eventTelemetry.sdk) && rg6.d(this.device, eventTelemetry.device);
            }

            public final VersionIdentifier getApp() {
                return this.app;
            }

            public final String getAppSessionId() {
                return this.appSessionId;
            }

            public final Date getClientSentAt() {
                return this.clientSentAt;
            }

            public final DeviceIdentifier getDevice() {
                return this.device;
            }

            public final String getEventId() {
                return this.eventId;
            }

            public final VersionIdentifier getOs() {
                return this.os;
            }

            public final String getPersistentId() {
                return this.persistentId;
            }

            public final VersionIdentifier getSdk() {
                return this.sdk;
            }

            public final String getTimezone() {
                return this.timezone;
            }

            public int hashCode() {
                return this.device.hashCode() + ((this.sdk.hashCode() + ((this.os.hashCode() + ((this.app.hashCode() + ksb.h((this.clientSentAt.hashCode() + ksb.h(ksb.h(this.eventId.hashCode() * 31, 31, this.appSessionId), 31, this.persistentId)) * 31, 31, this.timezone)) * 31)) * 31)) * 31);
            }

            public String toString() {
                String str = this.eventId;
                String str2 = this.appSessionId;
                String str3 = this.persistentId;
                Date date = this.clientSentAt;
                String str4 = this.timezone;
                VersionIdentifier versionIdentifier = this.app;
                VersionIdentifier versionIdentifier2 = this.os;
                VersionIdentifier versionIdentifier3 = this.sdk;
                DeviceIdentifier deviceIdentifier = this.device;
                StringBuilder sbO = ch0.o("EventTelemetry(eventId=", str, ", appSessionId=", str2, ", persistentId=");
                sbO.append(str3);
                sbO.append(", clientSentAt=");
                sbO.append(date);
                sbO.append(", timezone=");
                sbO.append(str4);
                sbO.append(", app=");
                sbO.append(versionIdentifier);
                sbO.append(", os=");
                sbO.append(versionIdentifier2);
                sbO.append(", sdk=");
                sbO.append(versionIdentifier3);
                sbO.append(", device=");
                sbO.append(deviceIdentifier);
                sbO.append(")");
                return sbO.toString();
            }
        }

        private Events() {
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class VersionIdentifier {
            public static final int $stable = 0;
            private final String identifier;
            private final String version;

            public VersionIdentifier(String str, String str2) {
                str.getClass();
                this.identifier = str;
                this.version = str2;
            }

            public static /* synthetic */ VersionIdentifier copy$default(VersionIdentifier versionIdentifier, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = versionIdentifier.identifier;
                }
                if ((i & 2) != 0) {
                    str2 = versionIdentifier.version;
                }
                return versionIdentifier.copy(str, str2);
            }

            public final String component1() {
                return this.identifier;
            }

            public final String component2() {
                return this.version;
            }

            public final VersionIdentifier copy(String str, String str2) {
                str.getClass();
                return new VersionIdentifier(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof VersionIdentifier)) {
                    return false;
                }
                VersionIdentifier versionIdentifier = (VersionIdentifier) obj;
                return rg6.d(this.identifier, versionIdentifier.identifier) && rg6.d(this.version, versionIdentifier.version);
            }

            public final String getIdentifier() {
                return this.identifier;
            }

            public final String getVersion() {
                return this.version;
            }

            public int hashCode() {
                int iHashCode = this.identifier.hashCode() * 31;
                String str = this.version;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return px3.j("VersionIdentifier(identifier=", this.identifier, ", version=", this.version, ")");
            }

            public /* synthetic */ VersionIdentifier(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class DeviceIdentifier {
            public static final int $stable = 0;
            private final String model;
            private final String screenSize;

            public /* synthetic */ DeviceIdentifier(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
            }

            public static /* synthetic */ DeviceIdentifier copy$default(DeviceIdentifier deviceIdentifier, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = deviceIdentifier.model;
                }
                if ((i & 2) != 0) {
                    str2 = deviceIdentifier.screenSize;
                }
                return deviceIdentifier.copy(str, str2);
            }

            public final String component1() {
                return this.model;
            }

            public final String component2() {
                return this.screenSize;
            }

            public final DeviceIdentifier copy(String str, @zm6(name = "screen_size") String str2) {
                return new DeviceIdentifier(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof DeviceIdentifier)) {
                    return false;
                }
                DeviceIdentifier deviceIdentifier = (DeviceIdentifier) obj;
                return rg6.d(this.model, deviceIdentifier.model) && rg6.d(this.screenSize, deviceIdentifier.screenSize);
            }

            public final String getModel() {
                return this.model;
            }

            public final String getScreenSize() {
                return this.screenSize;
            }

            public int hashCode() {
                String str = this.model;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.screenSize;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                return px3.j("DeviceIdentifier(model=", this.model, ", screenSize=", this.screenSize, ")");
            }

            public DeviceIdentifier(String str, @zm6(name = "screen_size") String str2) {
                this.model = str;
                this.screenSize = str2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public DeviceIdentifier() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class EventEvent {
            public static final int $stable = 8;
            private final Map<String, Object> details;
            private final String errorDescription;
            private final String eventName;
            private final String publicToken;

            public EventEvent(@zm6(name = "public_token") String str, @zm6(name = "event_name") String str2, Map<String, ? extends Object> map, @zm6(name = "error_description") String str3) {
                str.getClass();
                str2.getClass();
                this.publicToken = str;
                this.eventName = str2;
                this.details = map;
                this.errorDescription = str3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ EventEvent copy$default(EventEvent eventEvent, String str, String str2, Map map, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = eventEvent.publicToken;
                }
                if ((i & 2) != 0) {
                    str2 = eventEvent.eventName;
                }
                if ((i & 4) != 0) {
                    map = eventEvent.details;
                }
                if ((i & 8) != 0) {
                    str3 = eventEvent.errorDescription;
                }
                return eventEvent.copy(str, str2, map, str3);
            }

            public final String component1() {
                return this.publicToken;
            }

            public final String component2() {
                return this.eventName;
            }

            public final Map<String, Object> component3() {
                return this.details;
            }

            public final String component4() {
                return this.errorDescription;
            }

            public final EventEvent copy(@zm6(name = "public_token") String str, @zm6(name = "event_name") String str2, Map<String, ? extends Object> map, @zm6(name = "error_description") String str3) {
                str.getClass();
                str2.getClass();
                return new EventEvent(str, str2, map, str3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof EventEvent)) {
                    return false;
                }
                EventEvent eventEvent = (EventEvent) obj;
                return rg6.d(this.publicToken, eventEvent.publicToken) && rg6.d(this.eventName, eventEvent.eventName) && rg6.d(this.details, eventEvent.details) && rg6.d(this.errorDescription, eventEvent.errorDescription);
            }

            public final Map<String, Object> getDetails() {
                return this.details;
            }

            public final String getErrorDescription() {
                return this.errorDescription;
            }

            public final String getEventName() {
                return this.eventName;
            }

            public final String getPublicToken() {
                return this.publicToken;
            }

            public int hashCode() {
                int iH = ksb.h(this.publicToken.hashCode() * 31, 31, this.eventName);
                Map<String, Object> map = this.details;
                int iHashCode = (iH + (map == null ? 0 : map.hashCode())) * 31;
                String str = this.errorDescription;
                return iHashCode + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                String str = this.publicToken;
                String str2 = this.eventName;
                Map<String, Object> map = this.details;
                String str3 = this.errorDescription;
                StringBuilder sbO = ch0.o("EventEvent(publicToken=", str, ", eventName=", str2, ", details=");
                sbO.append(map);
                sbO.append(", errorDescription=");
                sbO.append(str3);
                sbO.append(")");
                return sbO.toString();
            }

            public /* synthetic */ EventEvent(String str, String str2, Map map, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? null : map, (i & 8) != 0 ? null : str3);
            }
        }
    }
}
