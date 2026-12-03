package defpackage;

import androidx.compose.runtime.j;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class b86 implements ykb {
    public final /* synthetic */ d86 X;
    public Float a;
    public Float b;
    public final y68 c;
    public lzb d;
    public boolean e;
    public boolean f;
    public long g;

    public b86(d86 d86Var, Float f, Float f2, a86 a86Var) {
        this.X = d86Var;
        this.a = f;
        this.b = f2;
        this.c = j.f(f);
        this.d = new lzb(a86Var, mof.a, this.a, this.b, null);
    }

    @Override // defpackage.ykb
    public final Object getValue() {
        return ((tbb) this.c).getValue();
    }
}
