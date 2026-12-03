package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gl0 implements iw4 {
    public final /* synthetic */ int a;
    public final os8 b;
    public final m7b c;

    public gl0(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new os8(4);
                this.c = new m7b(-1, -1, "image/webp");
                break;
            default:
                this.b = new os8(4);
                this.c = new m7b(-1, -1, "image/avif");
                break;
        }
    }

    @Override // defpackage.iw4
    public final int a(jw4 jw4Var, q15 q15Var) {
        int i = this.a;
        m7b m7bVar = this.c;
        switch (i) {
            case 0:
                break;
        }
        return m7bVar.a(jw4Var, q15Var);
    }

    @Override // defpackage.iw4
    public final boolean b(jw4 jw4Var) {
        int i = this.a;
        os8 os8Var = this.b;
        switch (i) {
            case 0:
                et3 et3Var = (et3) jw4Var;
                et3Var.x(4, false);
                os8Var.J(4);
                et3Var.i(os8Var.a, 0, 4, false);
                if (os8Var.B() == 1718909296) {
                    os8Var.J(4);
                    et3Var.i(os8Var.a, 0, 4, false);
                    if (os8Var.B() == 1635150182) {
                        return true;
                    }
                }
                return false;
            default:
                os8Var.J(4);
                et3 et3Var2 = (et3) jw4Var;
                et3Var2.i(os8Var.a, 0, 4, false);
                if (os8Var.B() == 1380533830) {
                    et3Var2.x(4, false);
                    os8Var.J(4);
                    et3Var2.i(os8Var.a, 0, 4, false);
                    if (os8Var.B() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // defpackage.iw4
    public final void c(long j, long j2) {
        int i = this.a;
        m7b m7bVar = this.c;
        switch (i) {
            case 0:
                m7bVar.c(j, j2);
                break;
            default:
                m7bVar.c(j, j2);
                break;
        }
    }

    @Override // defpackage.iw4
    public final void e(kw4 kw4Var) {
        int i = this.a;
        m7b m7bVar = this.c;
        switch (i) {
            case 0:
                m7bVar.e(kw4Var);
                break;
            default:
                m7bVar.e(kw4Var);
                break;
        }
    }

    @Override // defpackage.iw4
    public final void release() {
        int i = this.a;
    }

    private final void f() {
    }

    private final void g() {
    }
}
