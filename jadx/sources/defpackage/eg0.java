package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class eg0 extends bue implements lbc {
    public final String c;
    public final Integer d;
    public final boolean e;
    public final boolean f;
    public final qac g;
    public final String h;
    public final boolean i;

    public eg0(String str, Integer num, boolean z, boolean z2, qac qacVar, String str2, boolean z3) {
        this.c = str;
        this.d = num;
        this.e = z;
        this.f = z2;
        this.g = qacVar;
        this.h = str2;
        this.i = z3;
    }

    @Override // defpackage.lbc
    public final String a() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eg0)) {
            return false;
        }
        eg0 eg0Var = (eg0) obj;
        return rg6.d(this.c, eg0Var.c) && rg6.d(this.d, eg0Var.d) && this.e == eg0Var.e && this.f == eg0Var.f && this.g == eg0Var.g && rg6.d(this.h, eg0Var.h) && this.i == eg0Var.i;
    }

    @Override // defpackage.lbc
    public final String getName() {
        return this.c;
    }

    public final int hashCode() {
        String str = this.c;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.d;
        int i = ksb.i(ksb.i((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.e), 31, this.f);
        qac qacVar = this.g;
        int iHashCode2 = (i + (qacVar == null ? 0 : qacVar.hashCode())) * 31;
        String str2 = this.h;
        return Boolean.hashCode(this.i) + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioTrackPublishOptions(name=");
        sb.append(this.c);
        sb.append(", audioBitrate=");
        sb.append(this.d);
        sb.append(", dtx=");
        sb.append(this.e);
        sb.append(", red=");
        sb.append(this.f);
        sb.append(", source=");
        sb.append(this.g);
        sb.append(", stream=");
        sb.append(this.h);
        sb.append(", preconnect=");
        return oe9.o(sb, this.i, ')');
    }
}
