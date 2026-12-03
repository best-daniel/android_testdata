package defpackage;

import io.jsonwebtoken.JwtParser;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cpc implements Comparable {
    public static final cpc f;
    public final int a;
    public final int b;
    public final int c;
    public final String d;
    public final xub e = new xub(new eda(this, 28));

    static {
        new cpc(0, 0, 0, "");
        f = new cpc(0, 1, 0, "");
        new cpc(1, 0, 0, "");
    }

    public cpc(int i, int i2, int i3, String str) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        cpc cpcVar = (cpc) obj;
        cpcVar.getClass();
        Object value = this.e.getValue();
        value.getClass();
        Object value2 = cpcVar.e.getValue();
        value2.getClass();
        return ((BigInteger) value).compareTo((BigInteger) value2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cpc)) {
            return false;
        }
        cpc cpcVar = (cpc) obj;
        return this.a == cpcVar.a && this.b == cpcVar.b && this.c == cpcVar.c;
    }

    public final int hashCode() {
        return ((((527 + this.a) * 31) + this.b) * 31) + this.c;
    }

    public final String toString() {
        String str = this.d;
        String strConcat = !sob.K(str) ? "-".concat(str) : "";
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append(JwtParser.SEPARATOR_CHAR);
        sb.append(this.b);
        sb.append(JwtParser.SEPARATOR_CHAR);
        return ch0.h(this.c, strConcat, sb);
    }
}
