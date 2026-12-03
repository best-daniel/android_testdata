package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g52 {
    public static final g52 a;
    public static final g52 b;
    public static final g52 c;
    public static final /* synthetic */ g52[] d;

    static {
        g52 g52Var = new g52("PRESERVED", 0);
        a = g52Var;
        g52 g52Var2 = new g52("SOFT", 1);
        b = g52Var2;
        g52 g52Var3 = new g52("SEPARATE_BLOCKS", 2);
        c = g52Var3;
        d = new g52[]{g52Var, g52Var2, g52Var3};
    }

    public static g52 valueOf(String str) {
        return (g52) Enum.valueOf(g52.class, str);
    }

    public static g52[] values() {
        return (g52[]) d.clone();
    }
}
