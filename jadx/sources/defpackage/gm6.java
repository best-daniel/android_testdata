package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gm6 extends th7 implements d94, b76 {
    public qm6 d;

    @Override // defpackage.d94
    public final void a() {
        gm6 gm6Var;
        Unsafe unsafe;
        long j;
        qm6 qm6VarK = k();
        while (true) {
            Object objL = qm6VarK.L();
            if (objL instanceof gm6) {
                if (objL != this) {
                    return;
                }
                do {
                    unsafe = b50.a;
                    j = qm6.b;
                    if (unsafe.compareAndSwapObject(qm6VarK, j, objL, c6f.g)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(qm6VarK, j) == objL);
            } else {
                if (!(objL instanceof b76) || ((b76) objL).c() == null) {
                    return;
                }
                while (true) {
                    Object objG = this.g();
                    if (objG instanceof nr9) {
                        return;
                    }
                    if (objG == this) {
                        return;
                    }
                    objG.getClass();
                    th7 th7Var = (th7) objG;
                    Unsafe unsafe2 = b50.a;
                    long j2 = th7.c;
                    nr9 nr9Var = (nr9) unsafe2.getObjectVolatile(th7Var, j2);
                    if (nr9Var == null) {
                        nr9Var = new nr9(th7Var);
                        unsafe2.putObjectVolatile(th7Var, j2, nr9Var);
                    }
                    nr9 nr9Var2 = nr9Var;
                    while (true) {
                        Unsafe unsafe3 = b50.a;
                        long j3 = th7.a;
                        gm6Var = this;
                        if (unsafe3.compareAndSwapObject(gm6Var, j3, objG, nr9Var2)) {
                            th7Var.e();
                            return;
                        } else if (unsafe3.getObjectVolatile(gm6Var, j3) != objG) {
                            break;
                        } else {
                            this = gm6Var;
                        }
                    }
                    this = gm6Var;
                }
            }
        }
    }

    @Override // defpackage.b76
    public final ye8 c() {
        return null;
    }

    public dm6 getParent() {
        return k();
    }

    @Override // defpackage.b76
    public final boolean isActive() {
        return true;
    }

    public final qm6 k() {
        qm6 qm6Var = this.d;
        if (qm6Var != null) {
            return qm6Var;
        }
        rg6.l("job");
        throw null;
    }

    public abstract boolean l();

    public abstract void m(Throwable th);

    @Override // defpackage.th7
    public final String toString() {
        return getClass().getSimpleName() + '@' + lq3.j(this) + "[job@" + lq3.j(k()) + ']';
    }
}
