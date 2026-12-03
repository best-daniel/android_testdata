package androidx.compose.runtime;

import defpackage.dm6;
import defpackage.em6;
import defpackage.jq9;
import defpackage.lh3;
import defpackage.lq9;
import defpackage.pi1;
import defpackage.pt2;
import defpackage.xh3;
import defpackage.xze;
import defpackage.ym4;
import defpackage.z53;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements xh3, jq9 {
    public static final pi1 d = new pi1(0);
    public final lh3 a;
    public final i b = this;
    public volatile lh3 c;

    public i(lh3 lh3Var) {
        this.a = lh3Var;
    }

    @Override // defpackage.jq9
    public final void a() {
        e();
    }

    @Override // defpackage.jq9
    public final void b() {
        e();
    }

    public final void e() {
        synchronized (this.b) {
            try {
                lh3 lh3Var = this.c;
                if (lh3Var == null) {
                    this.c = d;
                } else {
                    xze.k(lh3Var, new ForgottenCoroutineScopeException());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xh3
    public final lh3 t() {
        lh3 lh3VarPlus;
        lh3 lh3Var = this.c;
        if (lh3Var == null || lh3Var == d) {
            z53 z53Var = (z53) this.a.get(z53.b);
            lh3 lq9Var = z53Var != null ? new lq9(z53Var, this) : ym4.a;
            synchronized (this.b) {
                try {
                    lh3 lh3Var2 = this.c;
                    if (lh3Var2 == null) {
                        lh3 lh3Var3 = this.a;
                        lh3VarPlus = lh3Var3.plus(new em6((dm6) lh3Var3.get(pt2.f))).plus(ym4.a).plus(lq9Var);
                    } else if (lh3Var2 == d) {
                        lh3 lh3Var4 = this.a;
                        em6 em6Var = new em6((dm6) lh3Var4.get(pt2.f));
                        em6Var.x(new ForgottenCoroutineScopeException());
                        lh3VarPlus = lh3Var4.plus(em6Var).plus(ym4.a).plus(lq9Var);
                    } else {
                        lh3VarPlus = lh3Var2;
                    }
                    this.c = lh3VarPlus;
                } catch (Throwable th) {
                    throw th;
                }
            }
            lh3Var = lh3VarPlus;
        }
        lh3Var.getClass();
        return lh3Var;
    }

    @Override // defpackage.jq9
    public final void d() {
    }
}
