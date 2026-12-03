package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c5 extends a5 {
    public static c5 e;
    public static final eu9 f = eu9.b;
    public static final eu9 g = eu9.a;
    public f5c c;
    public vta d;

    @Override // defpackage.a5
    public final int[] C(int i) {
        int iE;
        if (s().length() > 0 && i > 0) {
            try {
                vta vtaVar = this.d;
                if (vtaVar == null) {
                    rg6.l("node");
                    throw null;
                }
                fn9 fn9VarG = vtaVar.g();
                int iRound = Math.round(fn9VarG.d - fn9VarG.b);
                int length = s().length();
                if (length <= i) {
                    i = length;
                }
                f5c f5cVar = this.c;
                if (f5cVar == null) {
                    rg6.l("layoutResult");
                    throw null;
                }
                int iD = f5cVar.b.d(i);
                f5c f5cVar2 = this.c;
                if (f5cVar2 == null) {
                    rg6.l("layoutResult");
                    throw null;
                }
                float f2 = f5cVar2.b.f(iD) - iRound;
                if (f2 > 0.0f) {
                    f5c f5cVar3 = this.c;
                    if (f5cVar3 == null) {
                        rg6.l("layoutResult");
                        throw null;
                    }
                    iE = f5cVar3.b.e(f2);
                } else {
                    iE = 0;
                }
                if (i == s().length() && iE < iD) {
                    iE++;
                }
                return n(F(iE, f), i);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    public final int F(int i, eu9 eu9Var) {
        f5c f5cVar = this.c;
        if (f5cVar == null) {
            rg6.l("layoutResult");
            throw null;
        }
        int iH = f5cVar.h(i);
        f5c f5cVar2 = this.c;
        if (f5cVar2 == null) {
            rg6.l("layoutResult");
            throw null;
        }
        eu9 eu9VarI = f5cVar2.i(iH);
        f5c f5cVar3 = this.c;
        if (eu9Var != eu9VarI) {
            if (f5cVar3 != null) {
                return f5cVar3.h(i);
            }
            rg6.l("layoutResult");
            throw null;
        }
        if (f5cVar3 != null) {
            return f5cVar3.b.c(i, false) - 1;
        }
        rg6.l("layoutResult");
        throw null;
    }

    @Override // defpackage.a5
    public final int[] k(int i) {
        int iE;
        if (s().length() > 0 && i < s().length()) {
            try {
                vta vtaVar = this.d;
                if (vtaVar == null) {
                    rg6.l("node");
                    throw null;
                }
                fn9 fn9VarG = vtaVar.g();
                int iRound = Math.round(fn9VarG.d - fn9VarG.b);
                if (i <= 0) {
                    i = 0;
                }
                f5c f5cVar = this.c;
                if (f5cVar == null) {
                    rg6.l("layoutResult");
                    throw null;
                }
                int iD = f5cVar.b.d(i);
                f5c f5cVar2 = this.c;
                if (f5cVar2 == null) {
                    rg6.l("layoutResult");
                    throw null;
                }
                float f2 = f5cVar2.b.f(iD) + iRound;
                f5c f5cVar3 = this.c;
                if (f5cVar3 == null) {
                    rg6.l("layoutResult");
                    throw null;
                }
                m48 m48Var = f5cVar3.b;
                float f3 = m48Var.f(m48Var.f - 1);
                f5c f5cVar4 = this.c;
                if (f2 < f3) {
                    if (f5cVar4 == null) {
                        rg6.l("layoutResult");
                        throw null;
                    }
                    iE = f5cVar4.b.e(f2);
                } else {
                    if (f5cVar4 == null) {
                        rg6.l("layoutResult");
                        throw null;
                    }
                    iE = f5cVar4.b.f;
                }
                return n(i, F(iE - 1, g) + 1);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }
}
