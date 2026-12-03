package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class i00 {
    public final String a;
    public final String b;
    public final s7b c;

    public i00(String str, String str2, s7b s7bVar) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = s7bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i00)) {
            return false;
        }
        i00 i00Var = (i00) obj;
        return rg6.d(this.a, i00Var.a) && rg6.d(this.b, i00Var.b) && rg6.d(this.c, i00Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        s7b s7bVar = this.c;
        return iHashCode2 + (s7bVar != null ? s7bVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = ch0.o("AppAlert(title=", this.a, ", message=", this.b, ", confirm=");
        sbO.append(this.c);
        sbO.append(")");
        return sbO.toString();
    }
}
