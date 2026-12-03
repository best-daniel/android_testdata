package com.stytch.sdk.common.events;

import com.stytch.sdk.common.DeviceInfo;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.network.InfoHeaderModel;
import defpackage.bb5;
import defpackage.hc7;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.wye;
import defpackage.xh3;
import defpackage.zh3;
import java.util.Date;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class EventsImpl implements Events {
    public static final int $stable = 8;
    private final EventsAPI api;
    private final String appSessionId;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;
    private final InfoHeaderModel infoHeaderModel;

    /* JADX INFO: renamed from: com.stytch.sdk.common.events.EventsImpl$logEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.common.events.EventsImpl$logEvent$1", f = "EventsImpl.kt", l = {hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ Map<String, Object> $details;
        final /* synthetic */ Exception $error;
        final /* synthetic */ String $eventName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Map<String, ? extends Object> map, Exception exc, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$eventName = str;
            this.$details = map;
            this.$error = exc;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return EventsImpl.this.new AnonymousClass1(this.$eventName, this.$details, this.$error, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                EventsAPI eventsAPI = EventsImpl.this.api;
                String str = "event-id-" + UUID.randomUUID();
                String str2 = EventsImpl.this.appSessionId;
                String str3 = "persistent-id-" + UUID.randomUUID();
                Date date = new Date();
                String id = TimeZone.getDefault().getID();
                id.getClass();
                String str4 = this.$eventName;
                InfoHeaderModel infoHeaderModel = EventsImpl.this.infoHeaderModel;
                Map<String, ? extends Object> map = this.$details;
                Exception exc = this.$error;
                this.label = 1;
                Object objLogEvent = eventsAPI.logEvent(str, str2, str3, date, id, str4, infoHeaderModel, map, exc, this);
                zh3 zh3Var = zh3.a;
                if (objLogEvent == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            return iic.a;
        }
    }

    public EventsImpl(DeviceInfo deviceInfo, String str, xh3 xh3Var, StytchDispatchers stytchDispatchers, EventsAPI eventsAPI) {
        deviceInfo.getClass();
        str.getClass();
        xh3Var.getClass();
        stytchDispatchers.getClass();
        eventsAPI.getClass();
        this.appSessionId = str;
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.api = eventsAPI;
        this.infoHeaderModel = InfoHeaderModel.Companion.fromDeviceInfo(deviceInfo);
    }

    @Override // com.stytch.sdk.common.events.Events
    public void logEvent(String str, Map<String, ? extends Object> map, Exception exc) {
        str.getClass();
        wye.e(this.externalScope, this.dispatchers.getIo(), null, new AnonymousClass1(str, map, exc, null), 2);
    }
}
