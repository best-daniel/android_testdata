package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f64 {
    public final double a;
    public int e;
    public int f;
    public int g;
    public boolean j;
    public boolean k;
    public e64 l;
    public d64 b = d64.a;
    public String c = "";
    public String d = "";
    public c64 h = new c64();
    public c64 i = new c64();

    public f64(int i) {
        this.a = (((double) i) * 2.0d) / 1000.0d;
    }

    public final int a(int i, int i2) {
        return Math.min(this.e + ((int) Math.floor(((double) i) * this.a)), i2);
    }

    public final String b() {
        return sob.k0(onf.a(this.d, this.c, this.b == d64.b || this.j)).toString();
    }

    public final c64 c() {
        c64 c64Var = this.h;
        int i = c64Var.b;
        c64 c64Var2 = this.i;
        return ((double) (i - c64Var2.b)) / this.a <= 3000.0d ? c64Var2 : c64Var;
    }

    public final void d() {
        e64 e64Var = this.l;
        if (e64Var != null && this.k && Math.max(this.f, this.g) >= e64Var.b) {
            this.l = null;
        }
    }
}
