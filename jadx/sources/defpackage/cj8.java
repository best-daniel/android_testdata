package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cj8 extends t08 implements rs7 {
    public Function1 C1;
    public long D1;

    @Override // defpackage.t08
    public final boolean P0() {
        return true;
    }

    @Override // defpackage.rs7
    public final void a(long j) {
        if (xa6.a(this.D1, j)) {
            return;
        }
        this.C1.invoke(new xa6(j));
        this.D1 = j;
    }
}
