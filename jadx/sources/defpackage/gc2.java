package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kva
public final class gc2 {
    public static final fc2 Companion = new fc2();
    public final String a;
    public final String b;

    public /* synthetic */ gc2(int i, String str, String str2) {
        if (3 != (i & 3)) {
            zpf.b(i, 3, ec2.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        String str = this.b;
        if (str.length() > 0) {
            return str;
        }
        String str2 = this.a;
        String strC0 = sob.c0('/', str2, str2);
        return zob.k(strC0, ".md", false) ? sob.C(3, strC0) : strC0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gc2)) {
            return false;
        }
        gc2 gc2Var = (gc2) obj;
        return rg6.d(this.a, gc2Var.a) && rg6.d(this.b, gc2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return px3.j("ChatPageRef(path=", this.a, ", title=", this.b, ")");
    }

    public gc2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
