package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i98 {
    public final wa8 a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public i98(wa8 wa8Var, boolean z, boolean z2) {
        if (!wa8Var.a && z) {
            oq3.m(wa8Var.b().concat(" does not allow nullable values"));
            throw null;
        }
        this.a = wa8Var;
        this.b = z;
        this.c = z2;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !i98.class.equals(obj.getClass())) {
            return false;
        }
        i98 i98Var = (i98) obj;
        return this.b == i98Var.b && this.c == i98Var.c && this.a.equals(i98Var.a);
    }

    public final int hashCode() {
        return ((((this.a.hashCode() * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(i98.class.getSimpleName());
        sb.append(" Type: " + this.a);
        sb.append(" Nullable: " + this.b);
        if (this.c) {
            sb.append(" DefaultValue: null");
        }
        return sb.toString();
    }
}
