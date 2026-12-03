package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i30 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public i30(String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    public final String a() {
        h20.b.getClass();
        return b(h20.c);
    }

    public final String b(h20 h20Var) {
        h20Var.getClass();
        String str = h20Var.a;
        int iHashCode = str.hashCode();
        if (iHashCode != -372468770) {
            if (iHashCode != 3383) {
                if (iHashCode != 3428) {
                    if (iHashCode == 3710 && str.equals("tr")) {
                        return this.d;
                    }
                } else if (str.equals("ko")) {
                    return this.b;
                }
            } else if (str.equals("ja")) {
                return this.c;
            }
        } else if (str.equals("zh-Hant")) {
            return this.e;
        }
        return this.a;
    }
}
