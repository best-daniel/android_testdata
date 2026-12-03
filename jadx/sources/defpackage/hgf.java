package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hgf {
    public String a;
    public int b;
    public int c;
    public byte d;

    public final jgf a() {
        String str;
        int i;
        if (this.d == 1 && (str = this.a) != null && (i = this.c) != 0) {
            jgf jgfVar = new jgf(str, this.b, i);
            crf.c("Package name must not be empty.", !str.isEmpty());
            return jgfVar;
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" packageName");
        }
        if (this.d == 0) {
            sb.append(" versionCode");
        }
        if (this.c == 0) {
            sb.append(" requestSource");
        }
        oq3.j("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
