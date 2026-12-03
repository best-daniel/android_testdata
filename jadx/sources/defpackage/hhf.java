package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hhf {
    public final String a;
    public final String b;
    public final List c;
    public final int d;

    public hhf(List list, int i, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.d = i;
        this.c = list;
    }

    public final tqf a() {
        tqf tqfVar = new tqf(9);
        tqfVar.c = this.a;
        tqfVar.d = this.b;
        tqfVar.b = this.d;
        tqfVar.e = this.c;
        return tqfVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hhf) {
            hhf hhfVar = (hhf) obj;
            if (this.a.equals(hhfVar.a)) {
                String str = hhfVar.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    int i = hhfVar.d;
                    int i2 = this.d;
                    if (i2 != 0 ? i2 == i : i == 0) {
                        List list = hhfVar.c;
                        List list2 = this.c;
                        if (list2 != null ? list2.equals(list) : list == null) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        String str = this.b;
        int iHashCode2 = ((iHashCode * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003;
        int i = this.d;
        if (i == 0) {
            i = 0;
        }
        int i2 = iHashCode2 ^ i;
        List list = this.c;
        return ((i2 * 583896283) ^ (list != null ? list.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        String str;
        int i = this.d;
        if (i != 1) {
            str = i != 2 ? "null" : "NEWEST";
        } else {
            str = "MOST_RELEVANT";
        }
        String str2 = this.a;
        int length = str2.length();
        String strValueOf = String.valueOf(this.c);
        String str3 = this.b;
        StringBuilder sb = new StringBuilder(strValueOf.length() + ch0.a(ch0.a(length + 45, 17, String.valueOf(str3)), 54, str) + 25);
        qq6.o(sb, "SearchMediaRequest{placeResourceName=", str2, ", query=", str3);
        qq6.o(sb, ", rankPreference=", str, ", mediaSourceFilter=null, regionCode=null, mediaTypes=", strValueOf);
        sb.append(", cancellationToken=null}");
        return sb.toString();
    }
}
