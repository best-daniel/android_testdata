package defpackage;

import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f8c extends fba implements Runnable {
    public final long f;

    public f8c(long j, kf3 kf3Var) {
        super(kf3Var, kf3Var.getContext());
        this.f = j;
    }

    @Override // defpackage.qm6
    public final String U() {
        return super.U() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        lh3 lh3Var = this.d;
        zmf.f(lh3Var);
        th3 th3Var = (th3) lh3Var.get(th3.c);
        String str = th3Var != null ? th3Var.b : null;
        String strG = qq6.g(this.f, "Timed out waiting for ", " ms");
        if (str != null) {
            StringBuilder sbR = hh3.r("Coroutine \"", str, "\" ");
            if (strG.length() > 0) {
                strG = Character.toLowerCase(strG.charAt(0)) + strG.substring(1);
            }
            sbR.append(strG);
            strG = sbR.toString();
        }
        x(new TimeoutCancellationException(strG, this));
    }
}
