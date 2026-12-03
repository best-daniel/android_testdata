package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class afe extends e2e {
    public final kfe b;
    public long c;
    public final /* synthetic */ cce d;

    public afe(cce cceVar, kfe kfeVar) {
        this.d = cceVar;
        this.b = kfeVar;
    }

    @Override // defpackage.h7e
    public final void a(long j) {
        cce cceVar = this.d;
        if (cceVar.o.f != null) {
            return;
        }
        synchronized (cceVar.i) {
            try {
                if (cceVar.o.f == null) {
                    kfe kfeVar = this.b;
                    if (!kfeVar.b) {
                        long j2 = this.c + j;
                        this.c = j2;
                        long j3 = cceVar.t;
                        if (j2 <= j3) {
                            return;
                        }
                        if (j2 > cceVar.k) {
                            kfeVar.c = true;
                        } else {
                            long jAddAndGet = cceVar.j.a.addAndGet(j2 - j3);
                            cceVar.t = this.c;
                            if (jAddAndGet > cceVar.l) {
                                kfeVar.c = true;
                            }
                        }
                        oee oeeVarL = kfeVar.c ? cceVar.l(kfeVar) : null;
                        if (oeeVarL != null) {
                            oeeVarL.run();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
