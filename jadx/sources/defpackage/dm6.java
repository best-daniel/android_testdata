package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface dm6 extends jh3 {
    xq2 attachChild(zq2 zq2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    tua getChildren();

    vra getOnJoin();

    d94 invokeOnCompletion(Function1 function1);

    d94 invokeOnCompletion(boolean z, boolean z2, Function1 function1);

    boolean isActive();

    boolean isCancelled();

    Object join(jf3 jf3Var);

    boolean start();
}
