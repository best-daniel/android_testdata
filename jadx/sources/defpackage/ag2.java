package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kva
public final class ag2 {
    public static final zf2 Companion = new zf2();
    public final String a;
    public final String b;
    public final Integer c;
    public final Double d;

    public /* synthetic */ ag2(int i, String str, String str2, Integer num, Double d) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = d;
        }
    }

    public final int a() {
        Integer num = this.c;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ag2)) {
            return false;
        }
        ag2 ag2Var = (ag2) obj;
        return rg6.d(this.a, ag2Var.a) && rg6.d(this.b, ag2Var.b) && rg6.d(this.c, ag2Var.c) && rg6.d(this.d, ag2Var.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Double d = this.d;
        return iHashCode3 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = ch0.o("ChatReaction(emoji=", this.a, ", actor=", this.b, ", part=");
        sbO.append(this.c);
        sbO.append(", at=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }

    public ag2(String str, String str2, Integer num, Double d) {
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = d;
    }
}
