package defpackage;

import android.graphics.Canvas;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gub implements e26 {
    public final o7a a;
    public final n08 b;
    public final int c;
    public final int d;

    public gub(o7a o7aVar, n08 n08Var, int i, int i2) {
        this.a = o7aVar;
        this.b = n08Var;
        this.c = i;
        this.d = i2;
    }

    @Override // defpackage.e26
    public final long a() {
        return 2048L;
    }

    @Override // defpackage.e26
    public final boolean b() {
        return true;
    }

    @Override // defpackage.e26
    public final void c(Canvas canvas) {
        o7a o7aVar = this.a;
        o7aVar.getClass();
        n08 n08Var = this.b;
        if (n08Var == null) {
            n08Var = new n08(28);
        }
        if (((p68) n08Var.c) == null) {
            n08Var.c = new p68(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        }
        new x7a(canvas).V(o7aVar, n08Var);
    }

    @Override // defpackage.e26
    public final int getHeight() {
        return this.d;
    }

    @Override // defpackage.e26
    public final int getWidth() {
        return this.c;
    }
}
