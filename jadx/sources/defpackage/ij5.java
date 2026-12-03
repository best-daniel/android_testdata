package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ij5 extends inc {
    public float[] b;
    public final ArrayList c = new ArrayList();
    public boolean d = true;
    public long e = qv2.j;
    public List f;
    public boolean g;
    public ko h;
    public Function1 i;
    public final fi j;
    public String k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public boolean s;

    public ij5() {
        int i = koc.a;
        this.f = bn4.a;
        this.g = true;
        this.j = new fi(this, 18);
        this.k = "";
        this.o = 1.0f;
        this.p = 1.0f;
        this.s = true;
    }

    @Override // defpackage.inc
    public final void a(pc4 pc4Var) {
        if (this.s) {
            float[] fArrA = this.b;
            if (fArrA == null) {
                fArrA = rr7.a();
                this.b = fArrA;
            } else {
                rr7.d(fArrA);
            }
            rr7.f(this.q + this.m, this.r + this.n, fArrA);
            float f = this.l;
            if (fArrA.length >= 16) {
                double d = ((double) f) * 0.017453292519943295d;
                float fSin = (float) Math.sin(d);
                float fCos = (float) Math.cos(d);
                float f2 = fArrA[0];
                float f3 = fArrA[4];
                float f4 = (fSin * f3) + (fCos * f2);
                float f5 = -fSin;
                float f6 = (f3 * fCos) + (f2 * f5);
                float f7 = fArrA[1];
                float f8 = fArrA[5];
                float f9 = (fSin * f8) + (fCos * f7);
                float f10 = (f8 * fCos) + (f7 * f5);
                float f11 = fArrA[2];
                float f12 = fArrA[6];
                float f13 = (fSin * f12) + (fCos * f11);
                float f14 = (f12 * fCos) + (f11 * f5);
                float f15 = fArrA[3];
                float f16 = fArrA[7];
                float f17 = (fSin * f16) + (fCos * f15);
                fArrA[0] = f4;
                fArrA[1] = f9;
                fArrA[2] = f13;
                fArrA[3] = f17;
                fArrA[4] = f6;
                fArrA[5] = f10;
                fArrA[6] = f14;
                fArrA[7] = (fCos * f16) + (f5 * f15);
            }
            float f18 = this.o;
            float f19 = this.p;
            if (fArrA.length >= 16) {
                fArrA[0] = fArrA[0] * f18;
                fArrA[1] = fArrA[1] * f18;
                fArrA[2] = fArrA[2] * f18;
                fArrA[3] = fArrA[3] * f18;
                fArrA[4] = fArrA[4] * f19;
                fArrA[5] = fArrA[5] * f19;
                fArrA[6] = fArrA[6] * f19;
                fArrA[7] = fArrA[7] * f19;
                fArrA[8] = fArrA[8] * 1.0f;
                fArrA[9] = fArrA[9] * 1.0f;
                fArrA[10] = fArrA[10] * 1.0f;
                fArrA[11] = fArrA[11] * 1.0f;
            }
            rr7.f(-this.m, -this.n, fArrA);
            this.s = false;
        }
        if (this.g) {
            if (!this.f.isEmpty()) {
                ko koVarA = this.h;
                if (koVarA == null) {
                    koVarA = oo.a();
                    this.h = koVarA;
                }
                xof.d(this.f, koVarA);
            }
            this.g = false;
        }
        b20 b20VarP0 = pc4Var.p0();
        long jL = b20VarP0.L();
        b20VarP0.B().i();
        try {
            h9d h9dVar = (h9d) b20VarP0.a;
            float[] fArr = this.b;
            if (fArr != null) {
                ((b20) h9dVar.b).B().k(fArr);
            }
            ko koVar = this.h;
            if (!this.f.isEmpty() && koVar != null) {
                h9dVar.m(koVar, 1);
            }
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((inc) arrayList.get(i)).a(pc4Var);
            }
        } finally {
            ch0.u(b20VarP0, jL);
        }
    }

    @Override // defpackage.inc
    public final Function1 b() {
        return this.i;
    }

    @Override // defpackage.inc
    public final void d(fi fiVar) {
        this.i = fiVar;
    }

    public final void e(int i, inc incVar) {
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            arrayList.set(i, incVar);
        } else {
            arrayList.add(incVar);
        }
        g(incVar);
        incVar.d(this.j);
        c();
    }

    public final void f(long j) {
        if (this.d && j != 16) {
            long j2 = this.e;
            if (j2 == 16) {
                this.e = j;
                return;
            }
            int i = koc.a;
            if (qv2.h(j2) == qv2.h(j) && qv2.g(j2) == qv2.g(j) && qv2.e(j2) == qv2.e(j)) {
                return;
            }
            this.d = false;
            this.e = qv2.j;
        }
    }

    public final void g(inc incVar) {
        if (!(incVar instanceof fu8)) {
            if (incVar instanceof ij5) {
                ij5 ij5Var = (ij5) incVar;
                if (ij5Var.d && this.d) {
                    f(ij5Var.e);
                    return;
                } else {
                    this.d = false;
                    this.e = qv2.j;
                    return;
                }
            }
            return;
        }
        fu8 fu8Var = (fu8) incVar;
        f11 f11Var = fu8Var.b;
        if (this.d && f11Var != null) {
            if (f11Var instanceof rgb) {
                f(((rgb) f11Var).a);
            } else {
                this.d = false;
                this.e = qv2.j;
            }
        }
        f11 f11Var2 = fu8Var.g;
        if (this.d && f11Var2 != null) {
            if (f11Var2 instanceof rgb) {
                f(((rgb) f11Var2).a);
            } else {
                this.d = false;
                this.e = qv2.j;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.k);
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            inc incVar = (inc) arrayList.get(i);
            sb.append("\t");
            sb.append(incVar.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
