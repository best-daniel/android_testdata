package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dx0 {
    public fn a = null;
    public ck b = null;
    public si1 c = null;
    public ko d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dx0)) {
            return false;
        }
        dx0 dx0Var = (dx0) obj;
        return rg6.d(this.a, dx0Var.a) && rg6.d(this.b, dx0Var.b) && rg6.d(this.c, dx0Var.c) && rg6.d(this.d, dx0Var.d);
    }

    public final int hashCode() {
        fn fnVar = this.a;
        int iHashCode = (fnVar == null ? 0 : fnVar.hashCode()) * 31;
        ck ckVar = this.b;
        int iHashCode2 = (iHashCode + (ckVar == null ? 0 : ckVar.hashCode())) * 31;
        si1 si1Var = this.c;
        int iHashCode3 = (iHashCode2 + (si1Var == null ? 0 : si1Var.hashCode())) * 31;
        ko koVar = this.d;
        return iHashCode3 + (koVar != null ? koVar.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.a + ", canvas=" + this.b + ", canvasDrawScope=" + this.c + ", borderPath=" + this.d + ')';
    }
}
