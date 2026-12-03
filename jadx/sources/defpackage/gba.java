package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gba implements ni5 {
    public g68 a;
    public ni5 b;

    @Override // defpackage.ni5
    public final void a(pi5 pi5Var) {
        ni5 ni5Var = this.b;
        if (ni5Var != null) {
            ni5Var.a(pi5Var);
        }
    }

    @Override // defpackage.ni5
    public final pi5 b() {
        ni5 ni5Var = this.b;
        if (ni5Var == null) {
            o86.b("GraphicsContext not provided");
        }
        pi5 pi5VarB = ni5Var.b();
        g68 g68Var = this.a;
        if (g68Var != null) {
            g68Var.a(pi5VarB);
            return pi5VarB;
        }
        Object[] objArr = ah8.a;
        g68 g68Var2 = new g68(1);
        g68Var2.a(pi5VarB);
        this.a = g68Var2;
        return pi5VarB;
    }

    public final void c() {
        g68 g68Var = this.a;
        if (g68Var != null) {
            Object[] objArr = g68Var.a;
            int i = g68Var.b;
            for (int i2 = 0; i2 < i; i2++) {
                a((pi5) objArr[i2]);
            }
            g68Var.d();
        }
    }
}
