package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fje {
    public final String a;
    public final int b;
    public final String c;

    public fje(eje ejeVar) {
        this.a = ejeVar.b;
        int i = ejeVar.c;
        if (i == -1) {
            String str = ejeVar.a;
            i = str.equals("http") ? 80 : str.equals("https") ? 443 : -1;
        }
        this.b = i;
        this.c = ejeVar.toString();
    }

    public static int a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c < 'A' || c > 'F') {
            return -1;
        }
        return c - '7';
    }

    public final boolean equals(Object obj) {
        return (obj instanceof fje) && ((fje) obj).c.equals(this.c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return this.c;
    }
}
