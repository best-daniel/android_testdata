package defpackage;

import android.graphics.Rect;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b0d {
    public final n0d a;
    public r96[] b;
    public final Rect[][] c;
    public final Rect[][] d;

    public b0d(n0d n0dVar) {
        this.c = new Rect[10][];
        this.d = new Rect[10][];
        this.a = n0dVar;
        c(n0dVar);
    }

    public final void a() {
        r96[] r96VarArr = this.b;
        if (r96VarArr != null) {
            r96 r96VarI = r96VarArr[0];
            r96 r96VarI2 = r96VarArr[1];
            n0d n0dVar = this.a;
            if (r96VarI2 == null) {
                r96VarI2 = n0dVar.a.i(2);
            }
            if (r96VarI == null) {
                r96VarI = n0dVar.a.i(1);
            }
            h(r96.a(r96VarI, r96VarI2));
            r96 r96Var = this.b[qlf.j(16)];
            if (r96Var != null) {
                g(r96Var);
            }
            r96 r96Var2 = this.b[qlf.j(32)];
            if (r96Var2 != null) {
                e(r96Var2);
            }
            r96 r96Var3 = this.b[qlf.j(64)];
            if (r96Var3 != null) {
                i(r96Var3);
            }
        }
    }

    public abstract n0d b();

    public void c(n0d n0dVar) {
        for (int i = 1; i <= 512; i <<= 1) {
            List<Rect> listF = n0dVar.a.f(i);
            int iJ = qlf.j(i);
            this.c[iJ] = (Rect[]) listF.toArray(new Rect[listF.size()]);
            if (i != 8) {
                List<Rect> listG = n0dVar.a.g(i);
                this.d[iJ] = (Rect[]) listG.toArray(new Rect[listG.size()]);
            }
        }
    }

    public void d(int i, r96 r96Var) {
        if (this.b == null) {
            this.b = new r96[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[qlf.j(i2)] = r96Var;
            }
        }
    }

    public abstract void e(r96 r96Var);

    public abstract void f(r96 r96Var);

    public abstract void g(r96 r96Var);

    public abstract void h(r96 r96Var);

    public abstract void i(r96 r96Var);

    public b0d() {
        this(new n0d((n0d) null));
    }

    public void j(int i, boolean z) {
    }
}
