package defpackage;

import java.util.Collection;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h66 extends t56 {
    @Override // defpackage.t56
    public final /* bridge */ /* synthetic */ t56 a(Object obj) {
        g(obj);
        return this;
    }

    public final void g(Object obj) {
        obj.getClass();
        b(obj);
    }

    public final void h(Collection collection) {
        collection.getClass();
        d(collection);
    }

    public final i66 i() {
        int i = this.b;
        if (i == 0) {
            int i2 = i66.c;
            return bq9.Z;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            i66 i66VarO = i66.o(i, objArr);
            this.b = i66VarO.size();
            this.c = true;
            return i66VarO;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = i66.c;
        return new x7b(obj);
    }
}
