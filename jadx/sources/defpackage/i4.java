package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i4 {
    public j4[] a;
    public int b;
    public int c;
    public krb d;

    public final zkb f() {
        krb krbVar;
        synchronized (this) {
            krbVar = this.d;
            if (krbVar == null) {
                int i = this.b;
                krbVar = new krb(1, Integer.MAX_VALUE, d21.b);
                krbVar.d(Integer.valueOf(i));
                this.d = krbVar;
            }
        }
        return krbVar;
    }

    public final j4 g() {
        j4 j4VarH;
        krb krbVar;
        synchronized (this) {
            try {
                j4[] j4VarArrI = this.a;
                if (j4VarArrI == null) {
                    j4VarArrI = i();
                    this.a = j4VarArrI;
                } else if (this.b >= j4VarArrI.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(j4VarArrI, j4VarArrI.length * 2);
                    this.a = (j4[]) objArrCopyOf;
                    j4VarArrI = (j4[]) objArrCopyOf;
                }
                int i = this.c;
                do {
                    j4VarH = j4VarArrI[i];
                    if (j4VarH == null) {
                        j4VarH = h();
                        j4VarArrI[i] = j4VarH;
                    }
                    i++;
                    if (i >= j4VarArrI.length) {
                        i = 0;
                    }
                } while (!j4VarH.a(this));
                this.c = i;
                this.b++;
                krbVar = this.d;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (krbVar != null) {
            krbVar.x(1);
        }
        return j4VarH;
    }

    public abstract j4 h();

    public abstract j4[] i();

    public final void j(j4 j4Var) {
        krb krbVar;
        int i;
        jf3[] jf3VarArrB;
        synchronized (this) {
            try {
                int i2 = this.b - 1;
                this.b = i2;
                krbVar = this.d;
                if (i2 == 0) {
                    this.c = 0;
                }
                j4Var.getClass();
                jf3VarArrB = j4Var.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (jf3 jf3Var : jf3VarArrB) {
            if (jf3Var != null) {
                jf3Var.resumeWith(iic.a);
            }
        }
        if (krbVar != null) {
            krbVar.x(-1);
        }
    }
}
