package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fq0 implements Cloneable {
    public Resources.Theme A1;
    public boolean B1;
    public boolean D1;
    public boolean X;
    public int a;
    public boolean z1;
    public b84 b = b84.d;
    public ca9 c = ca9.c;
    public boolean d = true;
    public int e = -1;
    public int f = -1;
    public rq6 g = gn4.b;
    public tm8 Y = new tm8();
    public h61 Z = new h61(0);
    public Class y1 = Object.class;
    public boolean C1 = true;

    public static boolean i(int i, int i2) {
        return (i & i2) != 0;
    }

    public fq0 b(fq0 fq0Var) {
        if (this.B1) {
            return clone().b(fq0Var);
        }
        int i = fq0Var.a;
        if (i(fq0Var.a, 1048576)) {
            this.D1 = fq0Var.D1;
        }
        if (i(fq0Var.a, 4)) {
            this.b = fq0Var.b;
        }
        if (i(fq0Var.a, 8)) {
            this.c = fq0Var.c;
        }
        if (i(fq0Var.a, 16)) {
            this.a &= -33;
        }
        if (i(fq0Var.a, 32)) {
            this.a &= -17;
        }
        if (i(fq0Var.a, 64)) {
            this.a &= -129;
        }
        if (i(fq0Var.a, 128)) {
            this.a &= -65;
        }
        if (i(fq0Var.a, 256)) {
            this.d = fq0Var.d;
        }
        if (i(fq0Var.a, 512)) {
            this.f = fq0Var.f;
            this.e = fq0Var.e;
        }
        if (i(fq0Var.a, 1024)) {
            this.g = fq0Var.g;
        }
        if (i(fq0Var.a, 4096)) {
            this.y1 = fq0Var.y1;
        }
        if (i(fq0Var.a, 8192)) {
            this.a &= -16385;
        }
        if (i(fq0Var.a, 16384)) {
            this.a &= -8193;
        }
        if (i(fq0Var.a, 32768)) {
            this.A1 = fq0Var.A1;
        }
        if (i(fq0Var.a, 131072)) {
            this.X = fq0Var.X;
        }
        if (i(fq0Var.a, 2048)) {
            this.Z.putAll(fq0Var.Z);
            this.C1 = fq0Var.C1;
        }
        this.a |= fq0Var.a;
        this.Y.b.g(fq0Var.Y.b);
        o();
        return this;
    }

    @Override // 
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public fq0 clone() {
        try {
            fq0 fq0Var = (fq0) super.clone();
            tm8 tm8Var = new tm8();
            fq0Var.Y = tm8Var;
            tm8Var.b.g(this.Y.b);
            h61 h61Var = new h61(0);
            fq0Var.Z = h61Var;
            h61Var.putAll(this.Z);
            fq0Var.z1 = false;
            fq0Var.B1 = false;
            return fq0Var;
        } catch (CloneNotSupportedException e) {
            ms4.l(e);
            return null;
        }
    }

    public final fq0 e(Class cls) {
        if (this.B1) {
            return clone().e(cls);
        }
        this.y1 = cls;
        this.a |= 4096;
        o();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof fq0) {
            return h((fq0) obj);
        }
        return false;
    }

    public final fq0 g(b84 b84Var) {
        if (this.B1) {
            return clone().g(b84Var);
        }
        this.b = b84Var;
        this.a |= 4;
        o();
        return this;
    }

    public final boolean h(fq0 fq0Var) {
        fq0Var.getClass();
        return Float.compare(1.0f, 1.0f) == 0 && this.d == fq0Var.d && this.e == fq0Var.e && this.f == fq0Var.f && this.X == fq0Var.X && this.b.equals(fq0Var.b) && this.c == fq0Var.c && this.Y.equals(fq0Var.Y) && this.Z.equals(fq0Var.Z) && this.y1.equals(fq0Var.y1) && this.g.equals(fq0Var.g) && imc.f(this.A1, fq0Var.A1);
    }

    public int hashCode() {
        return imc.o(imc.o(imc.o(imc.o(imc.o(imc.o(imc.o(imc.n(0, imc.n(0, imc.n(1, imc.n(this.X ? 1 : 0, imc.n(this.f, imc.n(this.e, imc.n(this.d ? 1 : 0, imc.o(imc.n(0, imc.o(imc.n(0, imc.o(imc.n(0, imc.n(Float.floatToIntBits(1.0f), 17)), null)), null)), null)))))))), this.b), this.c), this.Y), this.Z), this.y1), this.g), this.A1);
    }

    public final fq0 j(fa4 fa4Var, uu0 uu0Var) {
        if (this.B1) {
            return clone().j(fa4Var, uu0Var);
        }
        q(fa4.g, fa4Var);
        return v(uu0Var, false);
    }

    public final fq0 k(int i, int i2) {
        if (this.B1) {
            return clone().k(i, i2);
        }
        this.f = i;
        this.e = i2;
        this.a |= 512;
        o();
        return this;
    }

    public final fq0 m() {
        if (this.B1) {
            return clone().m();
        }
        this.c = ca9.d;
        this.a |= 8;
        o();
        return this;
    }

    public final fq0 n(pm8 pm8Var) {
        if (this.B1) {
            return clone().n(pm8Var);
        }
        this.Y.b.remove(pm8Var);
        o();
        return this;
    }

    public final void o() {
        if (this.z1) {
            oq3.j("You cannot modify locked T, consider clone()");
        }
    }

    public final fq0 q(pm8 pm8Var, Object obj) {
        if (this.B1) {
            return clone().q(pm8Var, obj);
        }
        arf.b(pm8Var);
        this.Y.b.put(pm8Var, obj);
        o();
        return this;
    }

    public final fq0 r(rq6 rq6Var) {
        if (this.B1) {
            return clone().r(rq6Var);
        }
        this.g = rq6Var;
        this.a |= 1024;
        o();
        return this;
    }

    public final fq0 s() {
        if (this.B1) {
            return clone().s();
        }
        this.d = false;
        this.a |= 256;
        o();
        return this;
    }

    public final fq0 t(Resources.Theme theme) {
        if (this.B1) {
            return clone().t(theme);
        }
        this.A1 = theme;
        int i = this.a;
        if (theme != null) {
            this.a = i | 32768;
            return q(ku9.b, theme);
        }
        this.a = (-32769) & i;
        return n(ku9.b);
    }

    public final fq0 u(bs2 bs2Var) {
        fa4 fa4Var = fa4.c;
        if (this.B1) {
            return clone().u(bs2Var);
        }
        q(fa4.g, fa4Var);
        return v(bs2Var, true);
    }

    public final fq0 v(lcc lccVar, boolean z) {
        if (this.B1) {
            return clone().v(lccVar, z);
        }
        zc4 zc4Var = new zc4(lccVar, z);
        w(Bitmap.class, lccVar, z);
        w(Drawable.class, zc4Var, z);
        w(BitmapDrawable.class, zc4Var, z);
        w(ie5.class, new ke5(lccVar), z);
        o();
        return this;
    }

    public final fq0 w(Class cls, lcc lccVar, boolean z) {
        if (this.B1) {
            return clone().w(cls, lccVar, z);
        }
        this.Z.put(cls, lccVar);
        int i = this.a;
        this.a = 67584 | i;
        this.C1 = false;
        if (z) {
            this.a = i | 198656;
            this.X = true;
        }
        o();
        return this;
    }

    public final fq0 x() {
        if (this.B1) {
            return clone().x();
        }
        this.D1 = true;
        this.a |= 1048576;
        o();
        return this;
    }
}
