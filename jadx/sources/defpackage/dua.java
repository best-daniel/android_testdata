package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dua {
    public final String a;
    public final bb5 b;
    public final boolean c;

    public dua(String str, bb5 bb5Var) {
        this.a = str;
        this.b = bb5Var;
    }

    public final String toString() {
        return "AccessibilityKey: " + this.a;
    }

    public /* synthetic */ dua(String str) {
        this(str, zta.C1);
    }

    public dua(String str, int i) {
        this(str);
        this.c = true;
    }

    public dua(String str, boolean z, bb5 bb5Var) {
        this(str, bb5Var);
        this.c = z;
    }
}
