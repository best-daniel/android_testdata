package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g54 {
    public static final g54 a;
    public static final g54 b;
    public static final g54 c;
    public static final g54 d;
    public static final /* synthetic */ g54[] e;

    static {
        g54 g54Var = new g54("NONE", 0);
        a = g54Var;
        g54 g54Var2 = new g54("PENDING", 1);
        b = g54Var2;
        g54 g54Var3 = new g54("NATIVE", 2);
        c = g54Var3;
        g54 g54Var4 = new g54("STREAM", 3);
        d = g54Var4;
        e = new g54[]{g54Var, g54Var2, g54Var3, g54Var4};
    }

    public static g54 valueOf(String str) {
        return (g54) Enum.valueOf(g54.class, str);
    }

    public static g54[] values() {
        return (g54[]) e.clone();
    }
}
