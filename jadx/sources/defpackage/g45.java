package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g45 extends h45 {
    public final /* synthetic */ Iterable[] a;

    public g45(Iterable[] iterableArr) {
        this.a = iterableArr;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        f45 f45Var = new f45(this, this.a.length);
        wh6 wh6Var = new wh6();
        wh6Var.b = vh6.e;
        wh6Var.c = f45Var;
        return wh6Var;
    }
}
