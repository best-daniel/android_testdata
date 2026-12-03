package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dcd {
    public final String a;

    public dcd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dcd) {
            return this.a.equals(((dcd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 867184553;
    }

    public final String toString() {
        String str = this.a;
        return hh3.j(new StringBuilder(str.length() + 10), "SafeHtml{", str, '}');
    }
}
