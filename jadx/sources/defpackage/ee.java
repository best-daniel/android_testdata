package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ee implements ok3 {
    public static final ee c;
    public static final ee d;
    public static final ee e;
    public static final ee f;
    public static final ee g;
    public static final ee h;
    public static final ee i;
    public static final ee j;
    public static final ee k;
    public final /* synthetic */ int a;
    public String b;

    static {
        int i2 = 0;
        c = new ee("TINK", i2);
        d = new ee("CRUNCHY", i2);
        e = new ee("LEGACY", i2);
        f = new ee("NO_PREFIX", i2);
        int i3 = 1;
        g = new ee("VERTICAL", i3);
        h = new ee("HORIZONTAL", i3);
        int i4 = 2;
        i = new ee("ENABLED", i4);
        j = new ee("DISABLED", i4);
        k = new ee("DESTROYED", i4);
    }

    public /* synthetic */ ee(String str, int i2) {
        this.a = i2;
        this.b = str;
    }

    @Override // defpackage.ok3
    public String a() {
        return this.b;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return this.b;
            case 2:
                return this.b;
            case 3:
            case 4:
            case 5:
            default:
                return super.toString();
            case 6:
                return px3.l(new StringBuilder("<"), this.b, '>');
        }
    }
}
