package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bp2 {
    public final String a;
    public final ArrayList b;
    public final String c;

    public bp2(String str, String str2, ArrayList arrayList) {
        this.a = str;
        this.b = arrayList;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bp2)) {
            return false;
        }
        bp2 bp2Var = (bp2) obj;
        return rg6.d(this.a, bp2Var.a) && this.b.equals(bp2Var.b) && this.c.equals(bp2Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        return this.c.hashCode() + px3.e(this.b, (str == null ? 0 : str.hashCode()) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatStackSnapshot(openRoomId=");
        sb.append(this.a);
        sb.append(", roomIds=");
        sb.append(this.b);
        sb.append(", frontmostRouteName=");
        return ch0.l(sb, this.c, ")");
    }
}
