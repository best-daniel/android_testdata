package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ax2 extends u16 {
    public final String b;
    public final String c;
    public final String d;

    public ax2(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ax2.class != obj.getClass()) {
            return false;
        }
        ax2 ax2Var = (ax2) obj;
        return this.c.equals(ax2Var.c) && this.b.equals(ax2Var.b) && Objects.equals(this.d, ax2Var.d);
    }

    public final int hashCode() {
        int iH = ksb.h(ksb.h(527, 31, this.b), 31, this.c);
        String str = this.d;
        return iH + (str != null ? str.hashCode() : 0);
    }

    @Override // defpackage.u16
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
