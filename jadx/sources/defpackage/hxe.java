package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hxe implements o1e {
    public final /* synthetic */ int a = 1;
    public final m1e b;
    public final o1e c;
    public final o1e d;

    public hxe(m1e m1eVar, e8f e8fVar, m1e m1eVar2) {
        this.b = m1eVar;
        this.d = e8fVar;
        this.c = m1eVar2;
    }

    @Override // defpackage.jke
    public final Object zzb() {
        int i = this.a;
        o1e o1eVar = this.d;
        m1e m1eVar = this.b;
        o1e o1eVar2 = this.c;
        switch (i) {
            case 0:
                return new exe(((ugf) o1eVar2).zzb(), (jgf) ((n1e) o1eVar).b, (mff) m1eVar.zzb());
            case 1:
                return new f0f((kff) m1eVar.zzb(), ((e8f) o1eVar).zzb(), (lwe) o1eVar2.zzb());
            default:
                return new iue(((oef) ((n1e) o1eVar2).b).zzb(), (b18) m1eVar.zzb(), (nse) ((q1e) o1eVar).zzb());
        }
    }

    public hxe(n1e n1eVar, m1e m1eVar, q1e q1eVar) {
        this.c = n1eVar;
        this.b = m1eVar;
        this.d = q1eVar;
    }

    public hxe(ugf ugfVar, n1e n1eVar, m1e m1eVar) {
        this.c = ugfVar;
        this.d = n1eVar;
        this.b = m1eVar;
    }
}
