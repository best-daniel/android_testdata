package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gue extends oic {
    public final vsd b;
    public oic c;

    public gue(kve kveVar) {
        super(7);
        this.b = new vsd(kveVar);
        this.c = a();
    }

    public final wke a() {
        vsd vsdVar = this.b;
        if (vsdVar.hasNext()) {
            return new wke(vsdVar.a());
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c != null;
    }

    @Override // defpackage.oic
    public final byte zza() {
        oic oicVar = this.c;
        if (oicVar == null) {
            g8a.t();
            return (byte) 0;
        }
        byte bZza = oicVar.zza();
        if (!this.c.hasNext()) {
            this.c = a();
        }
        return bZza;
    }
}
