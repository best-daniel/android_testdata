package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g6c {
    public final String a;
    public String b;
    public boolean c = false;
    public sr8 d = null;

    public g6c(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g6c)) {
            return false;
        }
        g6c g6cVar = (g6c) obj;
        return rg6.d(this.a, g6cVar.a) && rg6.d(this.b, g6cVar.b) && this.c == g6cVar.c && rg6.d(this.d, g6cVar.d);
    }

    public final int hashCode() {
        int i = ksb.i(ksb.h(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        sr8 sr8Var = this.d;
        return i + (sr8Var == null ? 0 : sr8Var.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextSubstitution(layoutCache=");
        sb.append(this.d);
        sb.append(", isShowingSubstitution=");
        return oe9.o(sb, this.c, ')');
    }
}
