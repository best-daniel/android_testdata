package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c26 {
    public static final u69 c = new u69("|S||P|");
    public static final u69 d = new u69("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final bl6 a;
    public final String b;

    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    public c26(n05 n05Var) {
        n05Var.a();
        this.a = new bl6(n05Var.a, "com.google.android.gms.appid");
        n05Var.a();
        w05 w05Var = n05Var.c;
        String str = w05Var.e;
        if (str == null) {
            n05Var.a();
            str = w05Var.b;
            if (str.startsWith("1:") || str.startsWith("2:")) {
                String[] strArrSplit = str.split(":");
                if (strArrSplit.length != 4) {
                    str = null;
                } else {
                    str = strArrSplit[1];
                    if (str.isEmpty()) {
                        str = null;
                    }
                }
            }
        }
        this.b = str;
    }
}
