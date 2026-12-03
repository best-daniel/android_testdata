package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ei4 {
    public final long[] a;
    public final long[] b;
    public final long[] c;

    public ei4() {
        ei4 ei4Var = qze.a;
        this.a = Arrays.copyOf(ei4Var.a, 10);
        this.b = Arrays.copyOf(ei4Var.b, 10);
        this.c = Arrays.copyOf(ei4Var.c, 10);
    }

    public final void a(ei4 ei4Var, int i) {
        olf.b(i, this.a, ei4Var.a);
        olf.b(i, this.b, ei4Var.b);
        olf.b(i, this.c, ei4Var.c);
    }

    public ei4(long[] jArr, long[] jArr2, long[] jArr3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = jArr3;
    }
}
