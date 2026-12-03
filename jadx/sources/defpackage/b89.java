package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b89 implements p24 {
    public final /* synthetic */ p24 a;
    public boolean b;
    public boolean c;
    public final n78 d = new n78();

    public b89(p24 p24Var) {
        this.a = p24Var;
    }

    @Override // defpackage.p24
    public final float A(long j) {
        return this.a.A(j);
    }

    @Override // defpackage.p24
    public final long E0(long j) {
        return this.a.E0(j);
    }

    @Override // defpackage.p24
    public final float H0(long j) {
        return this.a.H0(j);
    }

    @Override // defpackage.p24
    public final long O(float f) {
        return this.a.O(f);
    }

    @Override // defpackage.p24
    public final float S(int i) {
        return this.a.S(i);
    }

    @Override // defpackage.p24
    public final float V(float f) {
        return this.a.V(f);
    }

    public final void a() {
        this.c = true;
        n78 n78Var = this.d;
        if (n78Var.e()) {
            n78Var.h(null);
        }
    }

    public final void b() {
        this.b = true;
        n78 n78Var = this.d;
        if (n78Var.e()) {
            n78Var.h(null);
        }
    }

    @Override // defpackage.p24
    public final float c() {
        return this.a.c();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(kf3 kf3Var) {
        z79 z79Var;
        if (kf3Var instanceof z79) {
            z79Var = (z79) kf3Var;
            int i = z79Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                z79Var.c = i - Integer.MIN_VALUE;
            } else {
                z79Var = new z79(this, kf3Var);
            }
        } else {
            z79Var = new z79(this, kf3Var);
        }
        Object obj = z79Var.a;
        int i2 = z79Var.c;
        if (i2 == 0) {
            mwc.g(obj);
            z79Var.c = 1;
            Object objF = this.d.f(z79Var);
            zh3 zh3Var = zh3.a;
            if (objF == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        this.b = false;
        this.c = false;
        return iic.a;
    }

    @Override // defpackage.p24
    public final float d0() {
        return this.a.d0();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(kf3 kf3Var) {
        a89 a89Var;
        if (kf3Var instanceof a89) {
            a89Var = (a89) kf3Var;
            int i = a89Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                a89Var.c = i - Integer.MIN_VALUE;
            } else {
                a89Var = new a89(this, kf3Var);
            }
        } else {
            a89Var = new a89(this, kf3Var);
        }
        Object obj = a89Var.a;
        int i2 = a89Var.c;
        n78 n78Var = this.d;
        if (i2 == 0) {
            mwc.g(obj);
            if (!this.b && !this.c) {
                a89Var.c = 1;
                Object objF = n78Var.f(a89Var);
                zh3 zh3Var = zh3.a;
                if (objF == zh3Var) {
                    return zh3Var;
                }
            }
            return Boolean.valueOf(this.b);
        }
        if (i2 != 1) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        n78Var.h(null);
        return Boolean.valueOf(this.b);
    }

    @Override // defpackage.p24
    public final float k0(float f) {
        return this.a.k0(f);
    }

    @Override // defpackage.p24
    public final long s(float f) {
        return this.a.s(f);
    }

    @Override // defpackage.p24
    public final long t(long j) {
        return this.a.t(j);
    }

    @Override // defpackage.p24
    public final int z0(float f) {
        return this.a.z0(f);
    }
}
