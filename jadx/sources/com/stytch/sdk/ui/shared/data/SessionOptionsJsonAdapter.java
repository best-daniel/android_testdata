package com.stytch.sdk.ui.shared.data;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SessionOptionsJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<SessionOptions> constructorRef;
    private final cn6 intAdapter;
    private final po6 options;

    public SessionOptionsJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("sessionDurationMinutes");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4.a, "sessionDurationMinutes");
    }

    @Override // defpackage.cn6
    public SessionOptions fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        Integer num = 0;
        ro6Var.c();
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                num = (Integer) this.intAdapter.fromJson(ro6Var);
                if (num == null) {
                    throw lmc.l("sessionDurationMinutes", "sessionDurationMinutes", ro6Var);
                }
                i = -2;
            } else {
                continue;
            }
        }
        ro6Var.h();
        if (i == -2) {
            return new SessionOptions(num.intValue());
        }
        Constructor<SessionOptions> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class cls = Integer.TYPE;
            declaredConstructor = SessionOptions.class.getDeclaredConstructor(cls, cls, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        SessionOptions sessionOptionsNewInstance = declaredConstructor.newInstance(num, Integer.valueOf(i), null);
        sessionOptionsNewInstance.getClass();
        return sessionOptionsNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, SessionOptions sessionOptions) {
        pp6Var.getClass();
        if (sessionOptions == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("sessionDurationMinutes");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(sessionOptions.getSessionDurationMinutes()));
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(36, "GeneratedJsonAdapter(SessionOptions)");
    }
}
