package defpackage;

import androidx.compose.runtime.j;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gja implements tja {
    public static final z9a j = new z9a(new baa(15, 0), new aaa(28));
    public final q58 a;
    public float f;
    public final q58 b = j.c(0);
    public final q58 c = j.c(0);
    public final s58 d = new s58();
    public final q58 e = j.c(Integer.MAX_VALUE);
    public final jv3 g = new jv3(new b9a(this, 6));
    public final c34 h = vbb.b(new xha(this, 7));
    public final c34 i = vbb.b(new xha(this, 8));

    public gja(int i) {
        this.a = j.c(i);
    }

    @Override // defpackage.tja
    public final boolean a() {
        return this.g.a();
    }

    @Override // defpackage.tja
    public final boolean b() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    @Override // defpackage.tja
    public final Object c(f78 f78Var, bb5 bb5Var, kf3 kf3Var) {
        Object objC = this.g.c(f78Var, bb5Var, kf3Var);
        return objC == zh3.a ? objC : iic.a;
    }

    @Override // defpackage.tja
    public final boolean d() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    @Override // defpackage.tja
    public final float e(float f) {
        return this.g.e(f);
    }

    public final int f() {
        return ((obb) this.e).k();
    }

    public final int g() {
        return ((obb) this.a).k();
    }
}
