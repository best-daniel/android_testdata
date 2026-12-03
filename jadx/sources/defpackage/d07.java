package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d07 implements wy6 {
    public final p07 a;

    public d07(p07 p07Var) {
        this.a = p07Var;
    }

    @Override // defpackage.wy6
    public final int a() {
        return this.a.g().n;
    }

    @Override // defpackage.wy6
    public final int b() {
        return Math.min(a() - 1, ((l07) jv2.W(this.a.g().k)).a);
    }

    @Override // defpackage.wy6
    public final int c() {
        int i;
        p07 p07Var = this.a;
        int size = 0;
        if (p07Var.g().k.isEmpty()) {
            return 0;
        }
        k07 k07VarG = p07Var.g();
        int iE = (int) (k07VarG.p == an8.a ? k07VarG.e() & 4294967295L : k07VarG.e() >> 32);
        k07 k07VarG2 = p07Var.g();
        List list = k07VarG2.k;
        if (!list.isEmpty()) {
            int size2 = list.size();
            int i2 = 0;
            while (size < size2) {
                i2 += ((l07) list.get(size)).q;
                size++;
            }
            size = (i2 / list.size()) + k07VarG2.r;
        }
        if (size != 0 && (i = iE / size) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // defpackage.wy6
    public final boolean d() {
        return !this.a.g().k.isEmpty();
    }

    @Override // defpackage.wy6
    public final int e() {
        return Math.max(0, this.a.e.a());
    }
}
