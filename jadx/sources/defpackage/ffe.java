package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ffe implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ m7e b;

    public /* synthetic */ ffe(m7e m7eVar, int i) {
        this.a = i;
        this.b = m7eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        m7e m7eVar = this.b;
        switch (i) {
            case 0:
                cce cceVar = (cce) m7eVar.c;
                cceVar.z = true;
                s4e s4eVar = cceVar.s;
                cceVar.u.d((f7e) s4eVar.b, (p8e) s4eVar.c, (y5e) s4eVar.d);
                break;
            default:
                cce cceVar2 = (cce) m7eVar.c;
                if (!cceVar2.z) {
                    cceVar2.u.zzd();
                }
                break;
        }
    }
}
