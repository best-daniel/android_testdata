package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fh6 extends gm6 {
    public final Function1 e;

    public fh6(Function1 function1) {
        this.e = function1;
    }

    @Override // defpackage.gm6
    public final boolean l() {
        return false;
    }

    @Override // defpackage.gm6
    public final void m(Throwable th) {
        this.e.invoke(th);
    }
}
