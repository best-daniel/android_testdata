package defpackage;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bbf implements o1e {
    public final /* synthetic */ int a = 1;
    public final m1e b;
    public final o1e c;
    public final o1e d;
    public final o1e e;
    public final o1e f;

    public bbf(m1e m1eVar, m1e m1eVar2, m1e m1eVar3, m1e m1eVar4, q1e q1eVar) {
        this.b = m1eVar;
        this.c = m1eVar2;
        this.d = m1eVar3;
        this.e = m1eVar4;
        this.f = q1eVar;
    }

    public aj0 a() {
        Context contextZzb = ((oef) this.c).zzb();
        q5e q5eVar = (q5e) this.d.zzb();
        mff mffVar = (mff) this.b.zzb();
        nh5 nh5VarA = ((n1e) this.f).a();
        gaf gafVar = (gaf) this.e.zzb();
        aj0 aj0Var = new aj0();
        aj0Var.c = contextZzb;
        aj0Var.e = new h0e(q5eVar, u1e.h.a(qje.b, pje.a));
        aj0Var.f = nh5VarA;
        aj0Var.i = mffVar;
        aj0Var.d = gafVar;
        return aj0Var;
    }

    @Override // defpackage.jke
    public final /* bridge */ /* synthetic */ Object zzb() {
        switch (this.a) {
            case 0:
                return a();
            default:
                return new lwe((q5e) this.b.zzb(), (iue) ((m1e) this.c).zzb(), (b18) ((m1e) this.d).zzb(), (ScheduledExecutorService) ((m1e) this.e).zzb(), (nse) ((q1e) this.f).zzb());
        }
    }

    public bbf(oef oefVar, m1e m1eVar, m1e m1eVar2, n1e n1eVar, m1e m1eVar3) {
        this.c = oefVar;
        this.d = m1eVar;
        this.b = m1eVar2;
        this.f = n1eVar;
        this.e = m1eVar3;
    }
}
