package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g59 {
    public static final g59 a;
    public static final g59 b;
    public static final g59 c;
    public static final /* synthetic */ g59[] d;

    static {
        g59 g59Var = new g59("Unknown", 0);
        a = g59Var;
        g59 g59Var2 = new g59("Dispatching", 1);
        b = g59Var2;
        g59 g59Var3 = new g59("NotDispatching", 2);
        c = g59Var3;
        d = new g59[]{g59Var, g59Var2, g59Var3};
    }

    public static g59 valueOf(String str) {
        return (g59) Enum.valueOf(g59.class, str);
    }

    public static g59[] values() {
        return (g59[]) d.clone();
    }
}
