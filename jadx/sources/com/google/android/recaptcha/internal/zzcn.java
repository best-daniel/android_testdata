package com.google.android.recaptcha.internal;

import defpackage.b50;
import defpackage.bb5;
import defpackage.d94;
import defpackage.dm6;
import defpackage.h13;
import defpackage.i13;
import defpackage.jf3;
import defpackage.jh3;
import defpackage.jkf;
import defpackage.kh3;
import defpackage.lh3;
import defpackage.pt2;
import defpackage.qm6;
import defpackage.tua;
import defpackage.vra;
import defpackage.wra;
import defpackage.wx3;
import defpackage.x24;
import defpackage.xq2;
import defpackage.zq2;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.JobCancellationException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzcn implements wx3 {
    private final /* synthetic */ h13 zza;

    public zzcn(h13 h13Var) {
        this.zza = h13Var;
    }

    @Override // defpackage.dm6
    public final xq2 attachChild(zq2 zq2Var) {
        return ((qm6) this.zza).attachChild(zq2Var);
    }

    @Override // defpackage.wx3
    public final Object await(jf3 jf3Var) {
        return ((i13) this.zza).w(jf3Var);
    }

    @x24
    public final /* synthetic */ boolean cancel(Throwable th) {
        Throwable jobCancellationException;
        qm6 qm6Var = (qm6) this.zza;
        if (th != null) {
            qm6Var.getClass();
            jobCancellationException = qm6.d0(qm6Var, th);
        } else {
            jobCancellationException = new JobCancellationException(qm6Var.A(), null, qm6Var);
        }
        qm6Var.y(jobCancellationException);
        return true;
    }

    @Override // defpackage.lh3
    public final Object fold(Object obj, bb5 bb5Var) {
        qm6 qm6Var = (qm6) this.zza;
        qm6Var.getClass();
        bb5Var.getClass();
        return bb5Var.invoke(obj, qm6Var);
    }

    @Override // defpackage.lh3
    public final jh3 get(kh3 kh3Var) {
        qm6 qm6Var = (qm6) this.zza;
        qm6Var.getClass();
        return jkf.j(qm6Var, kh3Var);
    }

    @Override // defpackage.dm6
    public final CancellationException getCancellationException() {
        return ((qm6) this.zza).getCancellationException();
    }

    @Override // defpackage.dm6
    public final tua getChildren() {
        return ((qm6) this.zza).getChildren();
    }

    @Override // defpackage.wx3
    public final Object getCompleted() {
        return ((i13) this.zza).F();
    }

    @Override // defpackage.wx3
    public final Throwable getCompletionExceptionOrNull() {
        return ((qm6) this.zza).getCompletionExceptionOrNull();
    }

    @Override // defpackage.jh3
    public final kh3 getKey() {
        this.zza.getClass();
        return pt2.f;
    }

    @Override // defpackage.wx3
    public final wra getOnAwait() {
        return ((i13) this.zza).I();
    }

    @Override // defpackage.dm6
    public final vra getOnJoin() {
        return ((qm6) this.zza).getOnJoin();
    }

    public final dm6 getParent() {
        qm6 qm6Var = (qm6) this.zza;
        qm6Var.getClass();
        xq2 xq2Var = (xq2) b50.a.getObjectVolatile(qm6Var, qm6.a);
        if (xq2Var != null) {
            return xq2Var.getParent();
        }
        return null;
    }

    @Override // defpackage.dm6
    public final d94 invokeOnCompletion(Function1 function1) {
        return ((qm6) this.zza).invokeOnCompletion(function1);
    }

    @Override // defpackage.dm6
    public final boolean isActive() {
        return ((qm6) this.zza).isActive();
    }

    @Override // defpackage.dm6
    public final boolean isCancelled() {
        return ((qm6) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return ((qm6) this.zza).Q();
    }

    @Override // defpackage.dm6
    public final Object join(jf3 jf3Var) {
        return ((qm6) this.zza).join(jf3Var);
    }

    @Override // defpackage.lh3
    public final lh3 minusKey(kh3 kh3Var) {
        qm6 qm6Var = (qm6) this.zza;
        qm6Var.getClass();
        return jkf.q(qm6Var, kh3Var);
    }

    @Override // defpackage.lh3
    public final lh3 plus(lh3 lh3Var) {
        qm6 qm6Var = (qm6) this.zza;
        qm6Var.getClass();
        return jkf.u(qm6Var, lh3Var);
    }

    @Override // defpackage.dm6
    public final boolean start() {
        return ((qm6) this.zza).start();
    }

    @Override // defpackage.dm6
    public final d94 invokeOnCompletion(boolean z, boolean z2, Function1 function1) {
        return ((qm6) this.zza).invokeOnCompletion(z, z2, function1);
    }

    @x24
    public final dm6 plus(dm6 dm6Var) {
        this.zza.getClass();
        return dm6Var;
    }

    @Override // defpackage.dm6
    public final void cancel(CancellationException cancellationException) {
        ((qm6) this.zza).cancel(cancellationException);
    }

    @x24
    public final /* synthetic */ void cancel() {
        ((qm6) this.zza).cancel(null);
    }
}
