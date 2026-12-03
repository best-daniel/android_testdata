package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class af8 {
    public static final af8 a;
    public static final af8 b;
    public static final /* synthetic */ af8[] c;

    static {
        af8 af8Var = new af8("Min", 0);
        a = af8Var;
        af8 af8Var2 = new af8("Max", 1);
        b = af8Var2;
        c = new af8[]{af8Var, af8Var2};
    }

    public static af8 valueOf(String str) {
        return (af8) Enum.valueOf(af8.class, str);
    }

    public static af8[] values() {
        return (af8[]) c.clone();
    }
}
