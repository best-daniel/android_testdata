package com.stytch.sdk.common.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.idf;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class CommonRequests_Events_EventEventJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<CommonRequests.Events.EventEvent> constructorRef;
    private final cn6 nullableMapOfStringAnyAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public CommonRequests_Events_EventEventJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("public_token", "event_name", "details", "error_description");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "publicToken");
        this.nullableMapOfStringAnyAdapter = m18Var.a(idf.i(Map.class, String.class, Object.class), fn4Var, "details");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "errorDescription");
    }

    @Override // defpackage.cn6
    public CommonRequests.Events.EventEvent fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        Map map = null;
        String str3 = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("publicToken", "public_token", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("eventName", "event_name", ro6Var);
                }
            } else if (iK == 2) {
                map = (Map) this.nullableMapOfStringAnyAdapter.fromJson(ro6Var);
                i &= -5;
            } else if (iK == 3) {
                str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -9;
            }
        }
        ro6Var.h();
        if (i == -13) {
            if (str == null) {
                throw lmc.f("publicToken", "public_token", ro6Var);
            }
            if (str2 != null) {
                return new CommonRequests.Events.EventEvent(str, str2, map, str3);
            }
            throw lmc.f("eventName", "event_name", ro6Var);
        }
        Constructor<CommonRequests.Events.EventEvent> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = CommonRequests.Events.EventEvent.class.getDeclaredConstructor(String.class, String.class, Map.class, String.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str == null) {
            throw lmc.f("publicToken", "public_token", ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("eventName", "event_name", ro6Var);
        }
        CommonRequests.Events.EventEvent eventEventNewInstance = declaredConstructor.newInstance(str, str2, map, str3, Integer.valueOf(i), null);
        eventEventNewInstance.getClass();
        return eventEventNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, CommonRequests.Events.EventEvent eventEvent) {
        pp6Var.getClass();
        if (eventEvent == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("public_token");
        this.stringAdapter.toJson(pp6Var, eventEvent.getPublicToken());
        pp6Var.p("event_name");
        this.stringAdapter.toJson(pp6Var, eventEvent.getEventName());
        pp6Var.p("details");
        this.nullableMapOfStringAnyAdapter.toJson(pp6Var, eventEvent.getDetails());
        pp6Var.p("error_description");
        this.nullableStringAdapter.toJson(pp6Var, eventEvent.getErrorDescription());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(54, "GeneratedJsonAdapter(CommonRequests.Events.EventEvent)");
    }
}
