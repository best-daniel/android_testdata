package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ef8 extends g2 implements dm6 {
    public static final ef8 b = new ef8(pt2.f);

    @Override // defpackage.dm6
    public final xq2 attachChild(zq2 zq2Var) {
        return hf8.a;
    }

    @Override // defpackage.dm6
    public final CancellationException getCancellationException() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // defpackage.dm6
    public final tua getChildren() {
        return en4.a;
    }

    @Override // defpackage.dm6
    public final vra getOnJoin() {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // defpackage.dm6
    public final d94 invokeOnCompletion(Function1 function1) {
        return hf8.a;
    }

    @Override // defpackage.dm6
    public final boolean isActive() {
        return true;
    }

    @Override // defpackage.dm6
    public final boolean isCancelled() {
        return false;
    }

    @Override // defpackage.dm6
    public final Object join(jf3 jf3Var) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // defpackage.dm6
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // defpackage.dm6
    public final d94 invokeOnCompletion(boolean z, boolean z2, Function1 function1) {
        return hf8.a;
    }

    @Override // defpackage.dm6
    public final void cancel(CancellationException cancellationException) {
    }
}
