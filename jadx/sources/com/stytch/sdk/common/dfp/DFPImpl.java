package com.stytch.sdk.common.dfp;

import com.stytch.sdk.common.StytchDispatchers;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.wye;
import defpackage.xh3;
import defpackage.zh3;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class DFPImpl implements DFP {
    public static final int $stable = 8;
    private final DFPProvider dfpProvider;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;

    /* JADX INFO: renamed from: com.stytch.sdk.common.dfp.DFPImpl$getTelemetryId$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.common.dfp.DFPImpl$getTelemetryId$2", f = "DFPImpl.kt", l = {15}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        int label;

        public AnonymousClass2(jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return DFPImpl.this.new AnonymousClass2(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super String> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    mwc.g(obj);
                    return obj;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            DFPProvider dFPProvider = DFPImpl.this.dfpProvider;
            this.label = 1;
            Object telemetryId = dFPProvider.getTelemetryId(this);
            zh3 zh3Var = zh3.a;
            return telemetryId == zh3Var ? zh3Var : telemetryId;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.common.dfp.DFPImpl$getTelemetryId$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.common.dfp.DFPImpl$getTelemetryId$3", f = "DFPImpl.kt", l = {20}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        Object L$0;
        int label;
        final /* synthetic */ DFPImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Function1 function1, DFPImpl dFPImpl, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = dFPImpl;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass3(this.$callback, this.this$0, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass3) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                DFPImpl dFPImpl = this.this$0;
                this.L$0 = function2;
                this.label = 1;
                Object telemetryId = dFPImpl.getTelemetryId(this);
                zh3 zh3Var = zh3.a;
                if (telemetryId == zh3Var) {
                    return zh3Var;
                }
                obj = telemetryId;
                function1 = function2;
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                function1 = (Function1) this.L$0;
                mwc.g(obj);
            }
            function1.invoke(obj);
            return iic.a;
        }
    }

    public DFPImpl(DFPProvider dFPProvider, StytchDispatchers stytchDispatchers, xh3 xh3Var) {
        dFPProvider.getClass();
        stytchDispatchers.getClass();
        xh3Var.getClass();
        this.dfpProvider = dFPProvider;
        this.dispatchers = stytchDispatchers;
        this.externalScope = xh3Var;
    }

    @Override // com.stytch.sdk.common.dfp.DFP
    public void getTelemetryId(Function1 function1) {
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(function1, this, null), 2);
    }

    @Override // com.stytch.sdk.common.dfp.DFP
    public Object getTelemetryId(jf3<? super String> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new AnonymousClass2(null), jf3Var);
    }
}
