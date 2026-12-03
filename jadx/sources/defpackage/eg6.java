package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eg6 {
    public final int a;
    public final int b;
    public final xy6 c;

    public eg6(int i, int i2, xy6 xy6Var) {
        this.a = i;
        this.b = i2;
        this.c = xy6Var;
        if (i < 0) {
            r86.a("startIndex should be >= 0");
        }
        if (i2 > 0) {
            return;
        }
        r86.a("size should be > 0");
    }
}
