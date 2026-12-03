package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cca {
    public final String a;
    public final jp6 b;

    public cca(jp6 jp6Var, String str) {
        this.a = str;
        this.b = jp6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cca)) {
            return false;
        }
        cca ccaVar = (cca) obj;
        return this.a.equals(ccaVar.a) && this.b.equals(ccaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ScreenDataEnvelope(kind=" + this.a + ", value=" + this.b + ")";
    }
}
