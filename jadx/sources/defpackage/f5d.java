package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f5d extends t3a {
    public long c;
    public String d;
    public kfc e;

    @Override // defpackage.rd5
    public final String b() {
        String strP = ksb.p(Long.toString(this.c), " ");
        if (this.d != null) {
            strP = strP + this.d;
        }
        return strP.concat(this.e.b());
    }

    @Override // defpackage.rd5
    public final Object clone() {
        f5d f5dVar = (f5d) super.clone();
        kfc kfcVar = this.e;
        if (kfcVar != null) {
            f5dVar.e = (kfc) kfcVar.clone();
        }
        return f5dVar;
    }
}
