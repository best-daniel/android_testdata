package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class an8 {
    public static final an8 a;
    public static final an8 b;
    public static final /* synthetic */ an8[] c;

    static {
        an8 an8Var = new an8("Vertical", 0);
        a = an8Var;
        an8 an8Var2 = new an8("Horizontal", 1);
        b = an8Var2;
        c = new an8[]{an8Var, an8Var2};
    }

    public static an8 valueOf(String str) {
        return (an8) Enum.valueOf(an8.class, str);
    }

    public static an8[] values() {
        return (an8[]) c.clone();
    }
}
