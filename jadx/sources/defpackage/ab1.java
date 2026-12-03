package defpackage;

import android.hardware.camera2.CameraManager;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ab1 implements AutoCloseable {
    public final c4b X;
    public final yl9 Y;
    public final n91 Z;
    public final f7c a;
    public final String b;
    public final CameraManager c;
    public final cf3 d;
    public final c90 e;
    public final clb f;
    public final am9 g;
    public final ekb y1;

    public ab1(ze9 ze9Var, f7c f7cVar, String str, dm6 dm6Var) {
        ze9Var.getClass();
        str.getClass();
        this.a = f7cVar;
        this.b = str;
        this.c = (CameraManager) ze9Var.get();
        cf3 cf3VarA = qkf.a(jkf.u(new xrb(dm6Var), jkf.u(f7cVar.f, new th3("CXCP-CameraStatusMonitor"))));
        this.d = cf3VarA;
        this.e = xud.b(false);
        clb clbVarA = anf.a(gh1.a);
        this.f = clbVarA;
        this.g = qj1.c(clbVarA);
        jf3 jf3Var = null;
        c4b c4bVarB = hmf.b(0, 0, null, 7);
        this.X = c4bVarB;
        this.Y = qj1.b(c4bVarB);
        this.Z = he0.a(new p1(this, jf3Var, 27));
        this.y1 = wye.e(cf3VarA, null, null, new db(this, jf3Var, 9), 3);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.e.a()) {
            this.y1.cancel(null);
            qkf.c(this.d, null);
        }
    }
}
