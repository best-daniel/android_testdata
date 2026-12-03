package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fp2 {
    public final boolean a;
    public final String b;
    public final Double c;
    public final String d;
    public final String e;
    public final Double f;
    public final String g;
    public final el5 h;

    public fp2(boolean z, String str, Double d, String str2, String str3, Double d2, String str4, el5 el5Var) {
        str.getClass();
        this.a = z;
        this.b = str;
        this.c = d;
        this.d = str2;
        this.e = str3;
        this.f = d2;
        this.g = str4;
        this.h = el5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fp2)) {
            return false;
        }
        fp2 fp2Var = (fp2) obj;
        return this.a == fp2Var.a && rg6.d(this.b, fp2Var.b) && rg6.d(this.c, fp2Var.c) && rg6.d(this.d, fp2Var.d) && rg6.d(this.e, fp2Var.e) && rg6.d(this.f, fp2Var.f) && rg6.d(this.g, fp2Var.g) && this.h == fp2Var.h;
    }

    public final int hashCode() {
        int iH = ksb.h(Boolean.hashCode(this.a) * 31, 31, this.b);
        Double d = this.c;
        int iHashCode = (iH + (d == null ? 0 : d.hashCode())) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d2 = this.f;
        int iHashCode4 = (iHashCode3 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str3 = this.g;
        return this.h.hashCode() + ((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ChatSubagentStatus(running=" + this.a + ", stateLabel=" + this.b + ", requestedAtEpochMs=" + this.c + ", latestLogText=" + this.d + ", latestLogKind=" + this.e + ", finishedAtEpochMs=" + this.f + ", phoneCallId=" + this.g + ", state=" + this.h + ")";
    }
}
