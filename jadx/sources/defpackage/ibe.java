package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ibe implements Runnable {
    public final /* synthetic */ lbe a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ sbe c;

    public ibe(sbe sbeVar, lbe lbeVar, boolean z) {
        this.a = lbeVar;
        this.b = z;
        this.c = sbeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.u.a(this.a, this.b);
    }
}
