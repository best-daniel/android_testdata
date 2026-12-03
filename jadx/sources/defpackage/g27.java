package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g27 {
    private static final /* synthetic */ pq4 $ENTRIES;
    private static final /* synthetic */ g27[] $VALUES;
    public static final e27 Companion;
    public static final g27 ON_ANY;
    public static final g27 ON_CREATE;
    public static final g27 ON_DESTROY;
    public static final g27 ON_PAUSE;
    public static final g27 ON_RESUME;
    public static final g27 ON_START;
    public static final g27 ON_STOP;

    static {
        g27 g27Var = new g27("ON_CREATE", 0);
        ON_CREATE = g27Var;
        g27 g27Var2 = new g27("ON_START", 1);
        ON_START = g27Var2;
        g27 g27Var3 = new g27("ON_RESUME", 2);
        ON_RESUME = g27Var3;
        g27 g27Var4 = new g27("ON_PAUSE", 3);
        ON_PAUSE = g27Var4;
        g27 g27Var5 = new g27("ON_STOP", 4);
        ON_STOP = g27Var5;
        g27 g27Var6 = new g27("ON_DESTROY", 5);
        ON_DESTROY = g27Var6;
        g27 g27Var7 = new g27("ON_ANY", 6);
        ON_ANY = g27Var7;
        g27[] g27VarArr = {g27Var, g27Var2, g27Var3, g27Var4, g27Var5, g27Var6, g27Var7};
        $VALUES = g27VarArr;
        $ENTRIES = new qq4(g27VarArr);
        Companion = new e27();
    }

    public static g27 valueOf(String str) {
        return (g27) Enum.valueOf(g27.class, str);
    }

    public static g27[] values() {
        return (g27[]) $VALUES.clone();
    }

    public final h27 a() {
        switch (f27.a[ordinal()]) {
            case 1:
            case 2:
                return h27.c;
            case 3:
            case 4:
                return h27.d;
            case 5:
                return h27.e;
            case 6:
                return h27.a;
            case 7:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                x21.d();
                return null;
        }
    }
}
