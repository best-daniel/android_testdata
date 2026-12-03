package defpackage;

import androidx.compose.runtime.j;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f3c {
    public static final z9a g = z7f.e(new dmb(8), new bxb(15));
    public final mbb a;
    public final mbb b = j.b(0.0f);
    public final q58 c = j.c(0);
    public fn9 d = fn9.e;
    public long e = p5c.b;
    public final y68 f;

    public f3c(an8 an8Var, float f) {
        this.a = j.b(f);
        this.f = j.e(an8Var, gj4.F1);
    }

    public final void a(an8 an8Var, fn9 fn9Var, int i, int i2) {
        float f;
        float f2 = i2 - i;
        this.b.m(f2);
        float f3 = fn9Var.a;
        float f4 = fn9Var.b;
        fn9 fn9Var2 = this.d;
        float f5 = fn9Var2.a;
        mbb mbbVar = this.a;
        if (f3 != f5 || f4 != fn9Var2.b) {
            boolean z = an8Var == an8.a;
            if (z) {
                f3 = f4;
            }
            float f6 = z ? fn9Var.d : fn9Var.c;
            float fK = mbbVar.k();
            float f7 = i;
            float f8 = fK + f7;
            if (f6 <= f8 && (f3 >= fK || f6 - f3 <= f7)) {
                f = (f3 >= fK || f6 - f3 > f7) ? 0.0f : f3 - fK;
            } else {
                f = f6 - f8;
            }
            mbbVar.m(mbbVar.k() + f);
            this.d = fn9Var;
        }
        mbbVar.m(pj1.c(mbbVar.k(), 0.0f, f2));
        ((obb) this.c).m(i);
    }
}
