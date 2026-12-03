package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bc5 {
    public static final bc5 a;
    public static final bc5 b;
    public static final bc5 c;
    public static final /* synthetic */ bc5[] d;

    static {
        bc5 bc5Var = new bc5("UNKNOWN", 0);
        a = bc5Var;
        bc5 bc5Var2 = new bc5("DEFAULT", 1);
        b = bc5Var2;
        bc5 bc5Var3 = new bc5("YUV", 2);
        c = bc5Var3;
        d = new bc5[]{bc5Var, bc5Var2, bc5Var3};
    }

    public static bc5 valueOf(String str) {
        return (bc5) Enum.valueOf(bc5.class, str);
    }

    public static bc5[] values() {
        return (bc5[]) d.clone();
    }
}
