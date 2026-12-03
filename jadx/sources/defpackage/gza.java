package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gza implements yza {
    public final fr4 a;
    public final double b;

    public gza(fr4 fr4Var, double d) {
        this.a = fr4Var;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gza)) {
            return false;
        }
        gza gzaVar = (gza) obj;
        return this.a.equals(gzaVar.a) && Double.compare(this.b, gzaVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "EstablishmentStatus(reading=" + this.a + ", pollAfter=" + this.b + ")";
    }
}
