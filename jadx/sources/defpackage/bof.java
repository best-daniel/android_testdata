package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bof {
    public final b66 a;
    public final List b;

    public bof(b66 b66Var, List list) {
        this.a = b66Var;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bof)) {
            return false;
        }
        bof bofVar = (bof) obj;
        if (!this.a.equals(bofVar.a)) {
            return false;
        }
        List list = bofVar.b;
        List list2 = this.b;
        if (list2 == null) {
            return list == null;
        }
        return list2.equals(list);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        List list = this.b;
        return (list == null ? 0 : list.hashCode()) ^ (iHashCode * 1000003);
    }

    public final String toString() {
        String string = this.a.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.b);
        StringBuilder sb = new StringBuilder(length + 47 + strValueOf.length() + 1);
        qq6.o(sb, "SearchNearbyResponse{places=", string, ", routingSummaries=", strValueOf);
        sb.append('}');
        return sb.toString();
    }
}
