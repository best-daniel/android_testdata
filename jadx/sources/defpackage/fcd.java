package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fcd {
    public static final fcd b = new fcd("about:invalid#zGuavaz");
    public final String a;

    public fcd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fcd) {
            return this.a.equals(((fcd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 18288376;
    }

    public final String toString() {
        String str = this.a;
        return hh3.j(new StringBuilder(str.length() + 9), "SafeUrl{", str, '}');
    }
}
