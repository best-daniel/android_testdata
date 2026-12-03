package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kva
public final class egb {
    public static final dgb Companion = new dgb();
    public final vf2 a;
    public final String b;
    public final String c;
    public final hgb d;
    public final String e;

    public /* synthetic */ egb(int i, vf2 vf2Var, String str, String str2, hgb hgbVar, String str3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = vf2Var;
        }
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = hgbVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof egb)) {
            return false;
        }
        egb egbVar = (egb) obj;
        return rg6.d(this.a, egbVar.a) && rg6.d(this.b, egbVar.b) && rg6.d(this.c, egbVar.c) && rg6.d(this.d, egbVar.d) && rg6.d(this.e, egbVar.e);
    }

    public final int hashCode() {
        vf2 vf2Var = this.a;
        int iH = ksb.h((vf2Var == null ? 0 : vf2Var.hashCode()) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
        hgb hgbVar = this.d;
        int iHashCode2 = (iHashCode + (hgbVar == null ? 0 : hgbVar.hashCode())) * 31;
        String str2 = this.e;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SocialUserLookup(user=");
        sb.append(this.a);
        sb.append(", relationship=");
        sb.append(this.b);
        sb.append(", characterChat=");
        sb.append(this.c);
        sb.append(", chat=");
        sb.append(this.d);
        sb.append(", contactId=");
        return ch0.l(sb, this.e, ")");
    }
}
