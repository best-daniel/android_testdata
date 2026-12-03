package defpackage;

import android.graphics.Path;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fu8 extends inc {
    public f11 b;
    public float c = 1.0f;
    public List d;
    public float e;
    public float f;
    public f11 g;
    public int h;
    public int i;
    public float j;
    public float k;
    public float l;
    public float m;
    public boolean n;
    public boolean o;
    public boolean p;
    public apb q;
    public final ko r;
    public ko s;
    public ko t;
    public final ex6 u;

    public fu8() {
        int i = koc.a;
        this.d = bn4.a;
        this.e = 1.0f;
        this.h = 0;
        this.i = 0;
        this.j = 4.0f;
        this.l = 1.0f;
        this.n = true;
        this.o = true;
        ko koVarA = oo.a();
        this.r = koVarA;
        this.s = koVarA;
        this.u = tob.c(d17.b, wb8.e);
    }

    @Override // defpackage.inc
    public final void a(pc4 pc4Var) {
        apb apbVar;
        if (this.n) {
            xof.d(this.d, this.r);
            e();
        } else if (this.p) {
            e();
        }
        this.n = false;
        this.p = false;
        f11 f11Var = this.b;
        if (f11Var != null) {
            pc4.g0(pc4Var, this.s, f11Var, this.c, null, 56);
        }
        f11 f11Var2 = this.g;
        if (f11Var2 != null) {
            apb apbVar2 = this.q;
            if (this.o || apbVar2 == null) {
                apb apbVar3 = new apb(this.f, this.j, this.h, this.i, null, 16);
                this.q = apbVar3;
                this.o = false;
                apbVar = apbVar3;
            } else {
                apbVar = apbVar2;
            }
            pc4.g0(pc4Var, this.s, f11Var2, this.e, apbVar, 48);
        }
    }

    public final void e() {
        float f = this.k;
        ko koVar = this.r;
        if (f == 0.0f && this.l == 1.0f) {
            this.s = koVar;
            return;
        }
        ko koVar2 = this.s;
        if (koVar2 != koVar) {
            int i = koVar2.a.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
            this.s.a.rewind();
            this.s.m(i);
        } else {
            this.s = oo.a();
        }
        ex6 ex6Var = this.u;
        ((no) ex6Var.getValue()).a.setPath(koVar.a, false);
        float length = ((no) ex6Var.getValue()).a.getLength();
        float f2 = this.k;
        float f3 = this.m;
        float f4 = ((f2 + f3) % 1.0f) * length;
        float f5 = ((this.l + f3) % 1.0f) * length;
        if (f4 <= f5) {
            ((no) ex6Var.getValue()).a(f4, f5, this.s);
            return;
        }
        ko koVarA = this.t;
        if (koVarA == null) {
            koVarA = oo.a();
            this.t = koVarA;
        }
        koVarA.l();
        ((no) ex6Var.getValue()).a(f4, length, koVarA);
        ko.b(this.s, koVarA);
        koVarA.l();
        ((no) ex6Var.getValue()).a(0.0f, f5, koVarA);
        ko.b(this.s, koVarA);
    }

    public final String toString() {
        return this.r.toString();
    }
}
