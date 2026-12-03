package com.stytch.sdk.common.sessions;

import com.stytch.sdk.common.StytchDispatchers;
import defpackage.bb5;
import defpackage.dm6;
import defpackage.f6f;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.ma5;
import defpackage.osa;
import defpackage.qkf;
import defpackage.utb;
import defpackage.wye;
import defpackage.xh3;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SessionAutoUpdater {
    private static long backoffStartMillis;
    private static int n;
    private static dm6 sessionUpdateJob;
    public static final SessionAutoUpdater INSTANCE = new SessionAutoUpdater();
    private static long sessionUpdateDelay = 180000;
    private static final xh3 scope = qkf.a(f6f.b());
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.stytch.sdk.common.sessions.SessionAutoUpdater$startSessionUpdateJob$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.common.sessions.SessionAutoUpdater$startSessionUpdateJob$3", f = "SessionAutoUpdater.kt", l = {47, 49}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ ma5 $clearSession;
        final /* synthetic */ ma5 $getCurrentSessionId;
        final /* synthetic */ Function1 $saveSession;
        final /* synthetic */ Function1 $updateSession;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ma5 ma5Var, Function1 function1, Function1 function2, ma5 ma5Var2, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$getCurrentSessionId = ma5Var;
            this.$updateSession = function1;
            this.$saveSession = function2;
            this.$clearSession = ma5Var2;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass3(this.$getCurrentSessionId, this.$updateSession, this.$saveSession, this.$clearSession, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass3) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0031  */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
        
            if (r11 == r4) goto L16;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0044 -> B:17:0x0047). Please report as a decompilation issue!!! */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 245
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.common.sessions.SessionAutoUpdater.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private SessionAutoUpdater() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetDelay() {
        n = 0;
        sessionUpdateDelay = 180000L;
        backoffStartMillis = 0L;
    }

    public static /* synthetic */ void startSessionUpdateJob$default(SessionAutoUpdater sessionAutoUpdater, StytchDispatchers stytchDispatchers, Function1 function1, Function1 function2, ma5 ma5Var, ma5 ma5Var2, int i, Object obj) {
        if ((i & 8) != 0) {
            ma5Var = new osa(6);
        }
        ma5 ma5Var3 = ma5Var;
        if ((i & 16) != 0) {
            ma5Var2 = new ma5() { // from class: com.stytch.sdk.common.sessions.SessionAutoUpdater.startSessionUpdateJob.2
                @Override // defpackage.ma5
                public final Void invoke() {
                    return null;
                }
            };
        }
        sessionAutoUpdater.startSessionUpdateJob(stytchDispatchers, function1, function2, ma5Var3, ma5Var2);
    }

    public final dm6 getSessionUpdateJob$sdk_release() {
        return sessionUpdateJob;
    }

    public final void setSessionUpdateJob$sdk_release(dm6 dm6Var) {
        sessionUpdateJob = dm6Var;
    }

    public final void startSessionUpdateJob(StytchDispatchers stytchDispatchers, Function1 function1, Function1 function2, ma5 ma5Var, ma5 ma5Var2) {
        stytchDispatchers.getClass();
        function1.getClass();
        function2.getClass();
        ma5Var.getClass();
        ma5Var2.getClass();
        stopSessionUpdateJob$sdk_release();
        sessionUpdateJob = wye.e(scope, stytchDispatchers.getIo(), null, new AnonymousClass3(ma5Var2, function1, function2, ma5Var, null), 2);
    }

    public final void stopSessionUpdateJob$sdk_release() {
        dm6 dm6Var = sessionUpdateJob;
        if (dm6Var != null) {
            dm6Var.cancel(null);
        }
        sessionUpdateJob = null;
    }

    public static /* synthetic */ void getSessionUpdateJob$sdk_release$annotations() {
    }
}
