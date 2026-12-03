package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g00 {
    public static final g00 a;
    public static final g00 b;
    public static final g00 c;
    public static final g00 d;
    public static final /* synthetic */ g00[] e;

    static {
        g00 g00Var = new g00("IDLE", 0);
        a = g00Var;
        g00 g00Var2 = new g00("DELETING", 1);
        b = g00Var2;
        g00 g00Var3 = new g00("DONE", 2);
        c = g00Var3;
        g00 g00Var4 = new g00("FAILED", 3);
        d = g00Var4;
        e = new g00[]{g00Var, g00Var2, g00Var3, g00Var4};
    }

    public static g00 valueOf(String str) {
        return (g00) Enum.valueOf(g00.class, str);
    }

    public static g00[] values() {
        return (g00[]) e.clone();
    }
}
