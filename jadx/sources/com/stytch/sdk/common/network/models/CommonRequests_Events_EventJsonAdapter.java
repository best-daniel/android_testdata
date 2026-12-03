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

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class CommonRequests_Events_EventJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 eventEventAdapter;
    private final cn6 eventTelemetryAdapter;
    private final po6 options;

    public CommonRequests_Events_EventJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("telemetry", "event");
        fn4 fn4Var = fn4.a;
        this.eventTelemetryAdapter = m18Var.a(CommonRequests.Events.EventTelemetry.class, fn4Var, "telemetry");
        this.eventEventAdapter = m18Var.a(CommonRequests.Events.EventEvent.class, fn4Var, "event");
    }

    @Override // defpackage.cn6
    public CommonRequests.Events.Event fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        CommonRequests.Events.EventTelemetry eventTelemetry = null;
        CommonRequests.Events.EventEvent eventEvent = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                eventTelemetry = (CommonRequests.Events.EventTelemetry) this.eventTelemetryAdapter.fromJson(ro6Var);
                if (eventTelemetry == null) {
                    throw lmc.l("telemetry", "telemetry", ro6Var);
                }
            } else if (iK == 1 && (eventEvent = (CommonRequests.Events.EventEvent) this.eventEventAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("event", "event", ro6Var);
            }
        }
        ro6Var.h();
        if (eventTelemetry == null) {
            throw lmc.f("telemetry", "telemetry", ro6Var);
        }
        if (eventEvent != null) {
            return new CommonRequests.Events.Event(eventTelemetry, eventEvent);
        }
        throw lmc.f("event", "event", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, CommonRequests.Events.Event event) {
        pp6Var.getClass();
        if (event == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("telemetry");
        this.eventTelemetryAdapter.toJson(pp6Var, event.getTelemetry());
        pp6Var.p("event");
        this.eventEventAdapter.toJson(pp6Var, event.getEvent());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(49, "GeneratedJsonAdapter(CommonRequests.Events.Event)");
    }
}
