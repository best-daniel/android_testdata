package defpackage;

import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class de4 {
    public final int a;
    public final mu7 b;
    public final CopyOnWriteArrayList c;

    public /* synthetic */ de4(CopyOnWriteArrayList copyOnWriteArrayList, int i, mu7 mu7Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = mu7Var;
    }

    public void a(md3 md3Var) {
        for (ru7 ru7Var : this.c) {
            mmc.M(ru7Var.a, new dn7(6, md3Var, ru7Var.b));
        }
    }
}
