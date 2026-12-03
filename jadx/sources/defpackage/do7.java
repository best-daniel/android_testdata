package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class do7 extends fo7 implements Iterator, yp6 {
    public final /* synthetic */ int e;

    public do7(go7 go7Var, int i) {
        this.e = i;
        this.d = go7Var;
        this.b = -1;
        this.c = go7Var.X;
        c();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.e) {
            case 0:
                b();
                int i = this.a;
                go7 go7Var = (go7) this.d;
                if (i >= go7Var.f) {
                    g8a.t();
                    return null;
                }
                this.a = i + 1;
                this.b = i;
                eo7 eo7Var = new eo7(go7Var, i);
                c();
                return eo7Var;
            case 1:
                b();
                int i2 = this.a;
                go7 go7Var2 = (go7) this.d;
                if (i2 >= go7Var2.f) {
                    g8a.t();
                    return null;
                }
                this.a = i2 + 1;
                this.b = i2;
                Object obj = go7Var2.a[i2];
                c();
                return obj;
            default:
                b();
                int i3 = this.a;
                go7 go7Var3 = (go7) this.d;
                if (i3 >= go7Var3.f) {
                    g8a.t();
                    return null;
                }
                this.a = i3 + 1;
                this.b = i3;
                Object[] objArr = go7Var3.b;
                objArr.getClass();
                Object obj2 = objArr[this.b];
                c();
                return obj2;
        }
    }
}
