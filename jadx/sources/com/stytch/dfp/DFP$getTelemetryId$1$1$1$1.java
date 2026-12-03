package com.stytch.dfp;

import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.xh3;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.dfp.DFP$getTelemetryId$1$1$1$1", f = "DFP.kt", l = {}, m = "invokeSuspend")
public final class DFP$getTelemetryId$1$1$1$1 extends utb implements bb5 {
    final /* synthetic */ String $callbackId;
    final /* synthetic */ String $telemetryId;
    int label;
    final /* synthetic */ DFP this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DFP$getTelemetryId$1$1$1$1(DFP dfp, String str, String str2, jf3<? super DFP$getTelemetryId$1$1$1$1> jf3Var) {
        super(2, jf3Var);
        this.this$0 = dfp;
        this.$callbackId = str;
        this.$telemetryId = str2;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new DFP$getTelemetryId$1$1$1$1(this.this$0, this.$callbackId, this.$telemetryId, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((DFP$getTelemetryId$1$1$1$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        Function1 function1 = (Function1) this.this$0.callbacks.get(this.$callbackId);
        if (function1 != null) {
            function1.invoke(this.$telemetryId);
        }
        this.this$0.callbacks.remove(this.$callbackId);
        return iic.a;
    }
}
