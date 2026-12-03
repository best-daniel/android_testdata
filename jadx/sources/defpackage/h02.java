package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class h02 {
    public final String a;
    public final int b;
    public final String c;

    public h02(String str, int i, String str2) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h02)) {
            return false;
        }
        h02 h02Var = (h02) obj;
        return rg6.d(this.a, h02Var.a) && this.b == h02Var.b && rg6.d(this.c, h02Var.c);
    }

    public final int hashCode() {
        int iC = px3.c(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return ch0.l(ch0.m(this.b, "ChatEmojiPickerContext(entryId=", this.a, ", partIndex=", ", current="), this.c, ")");
    }
}
