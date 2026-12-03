package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a66 extends a3 {
    public final v3 a;
    public final int b;
    public final int c;

    public a66(v3 v3Var, int i, int i2) {
        this.a = v3Var;
        this.b = i;
        x7f.d(i, i2, v3Var.a());
        this.c = i2 - i;
    }

    @Override // defpackage.z1
    public final int a() {
        return this.c;
    }

    @Override // java.util.List
    public final Object get(int i) {
        x7f.b(i, this.c);
        return this.a.get(this.b + i);
    }

    @Override // defpackage.a3, java.util.List
    public final List subList(int i, int i2) {
        x7f.d(i, i2, this.c);
        int i3 = this.b;
        return new a66(this.a, i + i3, i3 + i2);
    }
}
