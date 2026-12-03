package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kva
public final class fh {
    public static final eh Companion = new eh();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public /* synthetic */ fh(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        if (3 != (i & 3)) {
            zpf.b(i, 3, dh.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str5;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str6;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str7;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str8;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fh)) {
            return false;
        }
        fh fhVar = (fh) obj;
        return rg6.d(this.a, fhVar.a) && rg6.d(this.b, fhVar.b) && rg6.d(this.c, fhVar.c) && rg6.d(this.d, fhVar.d) && rg6.d(this.e, fhVar.e) && rg6.d(this.f, fhVar.f) && rg6.d(this.g, fhVar.g) && rg6.d(this.h, fhVar.h);
    }

    public final int hashCode() {
        int iH = ksb.h(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.h;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = ch0.o("AgentRequestOption(id=", this.a, ", label=", this.b, ", iconImage=");
        qq6.o(sbO, this.c, ", iconAsset=", this.d, ", icon=");
        qq6.o(sbO, this.e, ", action=", this.f, ", emoji=");
        return qq6.j(sbO, this.g, ", labelText=", this.h, ")");
    }
}
