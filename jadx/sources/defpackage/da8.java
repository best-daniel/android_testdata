package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class da8 implements Iterator, yp6 {
    public int a = -1;
    public boolean b;
    public final /* synthetic */ ea8 c;

    public da8(ea8 ea8Var) {
        this.c = ea8Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a + 1 < this.c.Z.g();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            g8a.t();
            return null;
        }
        this.b = true;
        qhb qhbVar = this.c.Z;
        int i = this.a + 1;
        this.a = i;
        return (ba8) qhbVar.h(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            oq3.j("You must call next() before you can remove an element");
            return;
        }
        qhb qhbVar = this.c.Z;
        ((ba8) qhbVar.h(this.a)).b = null;
        int i = this.a;
        Object[] objArr = qhbVar.c;
        Object obj = objArr[i];
        Object obj2 = ymf.a;
        if (obj != obj2) {
            objArr[i] = obj2;
            qhbVar.a = true;
        }
        this.a = i - 1;
        this.b = false;
    }
}
