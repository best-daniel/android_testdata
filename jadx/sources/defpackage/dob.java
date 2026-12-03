package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dob extends qrf implements yn6 {
    public final lx0 d;
    public final ym6 e;
    public final p2d f;
    public final yn6[] g;
    public final z71 h;
    public final kn6 i;
    public boolean j;
    public String k;
    public String l;

    public dob(lx0 lx0Var, ym6 ym6Var, p2d p2dVar, yn6[] yn6VarArr) {
        lx0Var.getClass();
        this.d = lx0Var;
        this.e = ym6Var;
        this.f = p2dVar;
        this.g = yn6VarArr;
        this.h = ym6Var.b;
        this.i = ym6Var.a;
        int iOrdinal = p2dVar.ordinal();
        if (yn6VarArr != null) {
            yn6 yn6Var = yn6VarArr[iOrdinal];
            if (yn6Var == null && yn6Var == this) {
                return;
            }
            yn6VarArr[iOrdinal] = this;
        }
    }

    @Override // defpackage.qrf, kotlinx.serialization.encoding.Encoder
    public final void B(long j) {
        if (this.j) {
            F(String.valueOf(j));
        } else {
            this.d.l(j);
        }
    }

    @Override // defpackage.l53
    public final boolean E(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this.i.a;
    }

    @Override // defpackage.qrf, kotlinx.serialization.encoding.Encoder
    public final void F(String str) {
        str.getClass();
        this.d.q(str);
    }

    @Override // defpackage.qrf
    public final void G(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        int iOrdinal = this.f.ordinal();
        lx0 lx0Var = this.d;
        boolean z = true;
        if (iOrdinal == 1) {
            if (!lx0Var.a) {
                lx0Var.h(',');
            }
            lx0Var.f();
            return;
        }
        if (iOrdinal == 2) {
            if (lx0Var.a) {
                this.j = true;
                lx0Var.f();
                return;
            }
            if (i % 2 == 0) {
                lx0Var.h(',');
                lx0Var.f();
            } else {
                lx0Var.h(':');
                lx0Var.t();
                z = false;
            }
            this.j = z;
            return;
        }
        if (iOrdinal != 3) {
            if (!lx0Var.a) {
                lx0Var.h(',');
            }
            lx0Var.f();
            i6f.g(this.e, serialDescriptor);
            F(serialDescriptor.g(i));
            lx0Var.h(':');
            lx0Var.t();
            return;
        }
        if (i == 0) {
            this.j = true;
        }
        if (i == 1) {
            lx0Var.h(',');
            lx0Var.t();
            this.j = false;
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final z71 a() {
        return this.h;
    }

    @Override // defpackage.qrf, defpackage.l53
    public final void b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        lx0 lx0Var = this.d;
        lx0Var.getClass();
        lx0Var.a = false;
        lx0Var.h(this.f.b);
    }

    @Override // defpackage.qrf, kotlinx.serialization.encoding.Encoder
    public final l53 c(SerialDescriptor serialDescriptor) {
        yn6 yn6Var;
        serialDescriptor.getClass();
        ym6 ym6Var = this.e;
        p2d p2dVarG = gmf.g(ym6Var, serialDescriptor);
        char c = p2dVarG.a;
        lx0 lx0Var = this.d;
        lx0Var.h(c);
        lx0Var.a = true;
        String str = this.k;
        if (str != null) {
            String strB = this.l;
            if (strB == null) {
                strB = serialDescriptor.b();
            }
            lx0Var.f();
            lx0Var.q(str);
            lx0Var.h(':');
            F(strB);
            this.k = null;
            this.l = null;
        }
        if (this.f == p2dVarG) {
            return this;
        }
        yn6[] yn6VarArr = this.g;
        return (yn6VarArr == null || (yn6Var = yn6VarArr[p2dVarG.ordinal()]) == null) ? new dob(lx0Var, ym6Var, p2dVarG, yn6VarArr) : yn6Var;
    }

    @Override // defpackage.yn6
    public final ym6 d() {
        return this.e;
    }

    @Override // defpackage.qrf, kotlinx.serialization.encoding.Encoder
    public final void e() {
        this.d.n("null");
    }

    @Override // defpackage.qrf, kotlinx.serialization.encoding.Encoder
    public final void f(double d) {
        if (this.j) {
            F(String.valueOf(d));
        } else {
            ((the) this.d.b).r(String.valueOf(d));
        }
        if (Math.abs(d) > Double.MAX_VALUE) {
            throw e0f.a(Double.valueOf(d), null);
        }
    }

    @Override // defpackage.qrf, kotlinx.serialization.encoding.Encoder
    public final void g(short s) {
        if (this.j) {
            F(String.valueOf((int) s));
        } else {
            this.d.p(s);
        }
    }

    @Override // defpackage.qrf, kotlinx.serialization.encoding.Encoder
    public final void i(byte b) {
        if (this.j) {
            F(String.valueOf((int) b));
        } else {
            this.d.g(b);
        }
    }

    @Override // defpackage.qrf, kotlinx.serialization.encoding.Encoder
    public final void j(boolean z) {
        if (this.j) {
            F(String.valueOf(z));
        } else {
            ((the) this.d.b).r(String.valueOf(z));
        }
    }

    @Override // defpackage.qrf, kotlinx.serialization.encoding.Encoder
    public final void l(float f) {
        if (this.j) {
            F(String.valueOf(f));
        } else {
            ((the) this.d.b).r(String.valueOf(f));
        }
        if (Math.abs(f) > Float.MAX_VALUE) {
            throw e0f.a(Float.valueOf(f), null);
        }
    }

    @Override // defpackage.qrf, kotlinx.serialization.encoding.Encoder
    public final void n(char c) {
        F(String.valueOf(c));
    }

    @Override // defpackage.qrf, defpackage.l53
    public final void r(SerialDescriptor serialDescriptor, int i, KSerializer kSerializer, Object obj) {
        serialDescriptor.getClass();
        kSerializer.getClass();
        if (obj != null || this.i.e) {
            super.r(serialDescriptor, i, kSerializer, obj);
        }
    }

    @Override // defpackage.qrf, kotlinx.serialization.encoding.Encoder
    public final void t(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        F(serialDescriptor.g(i));
    }

    @Override // defpackage.yn6
    public final void u(b bVar) {
        bVar.getClass();
        if (this.k == null || (bVar instanceof c)) {
            y(wn6.a, bVar);
        } else {
            jqf.e(this.l, bVar);
            throw null;
        }
    }

    @Override // defpackage.qrf, kotlinx.serialization.encoding.Encoder
    public final void w(int i) {
        if (this.j) {
            F(String.valueOf(i));
        } else {
            this.d.j(i);
        }
    }

    @Override // defpackage.qrf, kotlinx.serialization.encoding.Encoder
    public final Encoder x(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        boolean zA = eob.a(serialDescriptor);
        p2d p2dVar = this.f;
        ym6 ym6Var = this.e;
        lx0 v43Var = this.d;
        if (zA) {
            if (!(v43Var instanceof w43)) {
                v43Var = new w43((the) v43Var.b, this.j);
            }
            return new dob(v43Var, ym6Var, p2dVar, null);
        }
        if (serialDescriptor.isInline() && serialDescriptor.equals(tn6.a)) {
            if (!(v43Var instanceof v43)) {
                v43Var = new v43((the) v43Var.b, this.j);
            }
            return new dob(v43Var, ym6Var, p2dVar, null);
        }
        if (this.k != null) {
            this.l = serialDescriptor.b();
        }
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    @Override // kotlinx.serialization.encoding.Encoder
    public final void y(KSerializer kSerializer, Object obj) {
        String strC;
        KSerializer kSerializerB;
        kSerializer.getClass();
        ym6 ym6Var = this.e;
        boolean z = kSerializer instanceof x3;
        es2 es2Var = ym6Var.a.j;
        if (!z) {
            int iOrdinal = es2Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    twe tweVarA = kSerializer.getDescriptor().a();
                    strC = (rg6.d(tweVarA, cpb.d) || rg6.d(tweVarA, cpb.g)) ? jqf.c(ym6Var, kSerializer.getDescriptor()) : null;
                } else if (iOrdinal != 2) {
                    x21.d();
                    return;
                }
            }
        } else if (es2Var != es2.a) {
        }
        if (z) {
            x3 x3Var = (x3) kSerializer;
            if (obj == null) {
                g8a.k("Value for serializer ", x3Var.getDescriptor(), " should always be non-null. Please report issue to the kotlinx.serialization tracker.");
                return;
            }
            kSerializerB = kqf.b(x3Var, this, obj);
        } else {
            kSerializerB = kSerializer;
        }
        if (strC != null) {
            jqf.a(ym6Var, kSerializer, kSerializerB, strC);
            jqf.b(kSerializerB.getDescriptor().a());
            String strB = kSerializerB.getDescriptor().b();
            this.k = strC;
            this.l = strB;
        }
        kSerializerB.serialize(this, obj);
    }
}
