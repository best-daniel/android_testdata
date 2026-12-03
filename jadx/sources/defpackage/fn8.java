package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fn8 {
    public static final fn8 a;
    public static final fn8 b;
    public static final /* synthetic */ fn8[] c;

    static {
        fn8 fn8Var = new fn8("Natural", 0);
        a = fn8Var;
        fn8 fn8Var2 = new fn8("Revealed", 1);
        b = fn8Var2;
        c = new fn8[]{fn8Var, fn8Var2};
    }

    public static fn8 valueOf(String str) {
        return (fn8) Enum.valueOf(fn8.class, str);
    }

    public static fn8[] values() {
        return (fn8[]) c.clone();
    }
}
