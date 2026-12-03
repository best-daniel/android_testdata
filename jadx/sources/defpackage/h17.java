package defpackage;

import androidx.compose.runtime.j;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h17 implements izc {
    public ma5 a;
    public y68 b;
    public final y68 c = j.f(Boolean.FALSE);

    public final long a() {
        a34 a34Var;
        y68 y68VarF = this.b;
        if (y68VarF == null) {
            ma5 ma5Var = this.a;
            if (ma5Var == null || (a34Var = (a34) ma5Var.invoke()) == null) {
                a34Var = a34.c;
            }
            y68VarF = j.f(a34Var);
            this.b = y68VarF;
            this.a = null;
        }
        return ((a34) ((tbb) y68VarF).getValue()).a;
    }

    public final boolean b() {
        return ((Boolean) ((tbb) this.c).getValue()).booleanValue();
    }
}
