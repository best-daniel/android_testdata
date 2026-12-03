package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gbe extends dbe {
    public final /* synthetic */ int b;
    public final /* synthetic */ m3e c;

    public /* synthetic */ gbe(m3e m3eVar, int i) {
        this.b = i;
        this.c = m3eVar;
    }

    @Override // defpackage.dbe
    public final void b() {
        int i = this.b;
        m3e m3eVar = this.c;
        switch (i) {
            case 0:
                sbe sbeVar = (sbe) m3eVar;
                sbeVar.d.b.j.X.a(sbeVar, true);
                break;
            case 1:
                ((sce) m3eVar).h();
                break;
            default:
                ((khe) m3eVar).h.o(true);
                break;
        }
    }

    @Override // defpackage.dbe
    public final void c() {
        int i = this.b;
        m3e m3eVar = this.c;
        switch (i) {
            case 0:
                sbe sbeVar = (sbe) m3eVar;
                sbeVar.d.b.j.X.a(sbeVar, false);
                break;
            case 1:
                sce sceVar = (sce) m3eVar;
                if (!sceVar.F.get()) {
                    sceVar.g();
                    break;
                }
                break;
            default:
                ((khe) m3eVar).h.o(false);
                break;
        }
    }
}
