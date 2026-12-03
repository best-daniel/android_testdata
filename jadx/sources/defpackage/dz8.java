package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dz8 {
    public static final dz8 a;
    public static final dz8 b;
    public static final dz8 c;
    public static final dz8 d;
    public static final /* synthetic */ dz8[] e;

    static {
        dz8 dz8Var = new dz8("NOT_AN_IMAGE", 0);
        a = dz8Var;
        dz8 dz8Var2 = new dz8("LOAD_FAILED", 1);
        b = dz8Var2;
        dz8 dz8Var3 = new dz8("DECODE_FAILED", 2);
        c = dz8Var3;
        dz8 dz8Var4 = new dz8("TOO_LARGE", 3);
        d = dz8Var4;
        e = new dz8[]{dz8Var, dz8Var2, dz8Var3, dz8Var4};
    }

    public static dz8 valueOf(String str) {
        return (dz8) Enum.valueOf(dz8.class, str);
    }

    public static dz8[] values() {
        return (dz8[]) e.clone();
    }
}
