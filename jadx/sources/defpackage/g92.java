package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g92 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;

    public g92(String str, String str2, String str3, List list) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g92)) {
            return false;
        }
        g92 g92Var = (g92) obj;
        return this.a.equals(g92Var.a) && this.b.equals(g92Var.b) && rg6.d(this.c, g92Var.c) && rg6.d(this.d, g92Var.d);
    }

    public final int hashCode() {
        int iH = ksb.h(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
        List list = this.d;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = ch0.o("ChatMirrorCardAnswerOverlay(id=", this.a, ", state=", this.b, ", optionId=");
        sbO.append(this.c);
        sbO.append(", optionIds=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }
}
