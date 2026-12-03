package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bke implements Runnable {
    public final hne a;
    public final tme b;

    public bke(hne hneVar, tme tmeVar) {
        this.a = hneVar;
        this.b = tmeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a != this) {
            return;
        }
        tme tmeVar = this.b;
        if (pke.g.l(this.a, this, hne.h(tmeVar))) {
            hne.j(this.a);
        }
    }
}
