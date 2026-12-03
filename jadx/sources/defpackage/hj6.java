package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hj6 {
    public final String a;
    public final String b;
    public final LinkedHashMap c;
    public final LinkedHashMap d;

    public hj6(String str, String str2, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = linkedHashMap;
        this.d = linkedHashMap2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hj6)) {
            return false;
        }
        hj6 hj6Var = (hj6) obj;
        return rg6.d(this.a, hj6Var.a) && rg6.d(this.b, hj6Var.b) && this.c.equals(hj6Var.c) && this.d.equals(hj6Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ksb.h(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = ch0.o("PlainInputs(matcapSHA256=", this.a, ", outlinesSHA256=", this.b, ", surface=");
        sbO.append(this.c);
        sbO.append(", sheetColors=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }
}
