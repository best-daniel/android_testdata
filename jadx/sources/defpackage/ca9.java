package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ca9 {
    public static final ca9 a;
    public static final ca9 b;
    public static final ca9 c;
    public static final ca9 d;
    public static final /* synthetic */ ca9[] e;

    static {
        ca9 ca9Var = new ca9("IMMEDIATE", 0);
        a = ca9Var;
        ca9 ca9Var2 = new ca9("HIGH", 1);
        b = ca9Var2;
        ca9 ca9Var3 = new ca9("NORMAL", 2);
        c = ca9Var3;
        ca9 ca9Var4 = new ca9("LOW", 3);
        d = ca9Var4;
        e = new ca9[]{ca9Var, ca9Var2, ca9Var3, ca9Var4};
    }

    public static ca9 valueOf(String str) {
        return (ca9) Enum.valueOf(ca9.class, str);
    }

    public static ca9[] values() {
        return (ca9[]) e.clone();
    }
}
