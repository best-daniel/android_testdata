package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g7c {
    public final int a;
    public final t08 b;
    public final Function1 c;
    public g7c d;
    public long e;
    public long f;
    public long g = Long.MIN_VALUE;
    public final /* synthetic */ vd7 h;

    public g7c(vd7 vd7Var, int i, t08 t08Var, Function1 function1) {
        this.h = vd7Var;
        this.a = i;
        this.b = t08Var;
        this.c = function1;
    }

    public final void a(long j, long j2, long j3, long j4, float[] fArr) {
        hq9 hq9Var;
        hq9 hq9Var2;
        long j5 = this.h.d;
        t08 t08Var = this.b;
        we8 we8VarH = anf.h(t08Var, 2);
        lw6 lw6VarJ = anf.j(t08Var);
        boolean zJ = lw6VarJ.J();
        i9 i9Var = lw6VarJ.T1;
        if (zJ) {
            if (((we8) i9Var.e) != we8VarH) {
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j >> 32)) << 32);
                long j6 = we8VarH.c;
                we8 we8Var = (we8) i9Var.e;
                we8Var.getClass();
                long jF = gwe.f(we8Var.M(we8VarH, jFloatToRawIntBits));
                hq9Var = new hq9(jF, (4294967295L & ((long) (((int) (jF & 4294967295L)) + ((int) (j6 & 4294967295L))))) | (((long) (((int) (jF >> 32)) + ((int) (j6 >> 32)))) << 32), j3, j4, j5, fArr, t08Var);
            } else {
                hq9Var = new hq9(j, j2, j3, j4, j5, fArr, t08Var);
            }
            hq9Var2 = hq9Var;
        } else {
            hq9Var2 = null;
        }
        if (hq9Var2 == null) {
            return;
        }
        this.c.invoke(hq9Var2);
    }

    public final void b() {
        vd7 vd7Var = this.h;
        o58 o58Var = (o58) vd7Var.e;
        int i = this.a;
        g7c g7cVar = (g7c) o58Var.g(i);
        if (g7cVar != null) {
            if (g7cVar == this) {
                g7c g7cVar2 = this.d;
                this.d = null;
                if (g7cVar2 == null) {
                    lw6 lw6VarJ = anf.j(this.b.a);
                    if (lw6VarJ.g) {
                        ((zk) ow6.a(lw6VarJ)).getRectManager().b.I(lw6VarJ.b, false);
                        return;
                    }
                    return;
                }
                int iD = o58Var.d(i);
                Object[] objArr = o58Var.c;
                Object obj = objArr[iD];
                o58Var.b[iD] = i;
                objArr[iD] = g7cVar2;
                return;
            }
            int iD2 = o58Var.d(i);
            Object[] objArr2 = o58Var.c;
            Object obj2 = objArr2[iD2];
            o58Var.b[iD2] = i;
            objArr2[iD2] = g7cVar;
            while (true) {
                g7c g7cVar3 = g7cVar.d;
                if (g7cVar3 == null) {
                    break;
                }
                if (g7cVar3 == this) {
                    g7cVar.d = this.d;
                    this.d = null;
                    return;
                }
                g7cVar = g7cVar3;
            }
        }
        g7c g7cVar4 = (g7c) vd7Var.f;
        if (g7cVar4 == this) {
            vd7Var.f = g7cVar4.d;
            this.d = null;
            return;
        }
        g7c g7cVar5 = g7cVar4 != null ? g7cVar4.d : null;
        while (true) {
            g7c g7cVar6 = g7cVar4;
            g7cVar4 = g7cVar5;
            if (g7cVar4 == null) {
                return;
            }
            if (g7cVar4 == this) {
                if (g7cVar6 != null) {
                    g7cVar6.d = g7cVar4.d;
                }
                this.d = null;
                return;
            }
            g7cVar5 = g7cVar4.d;
        }
    }
}
