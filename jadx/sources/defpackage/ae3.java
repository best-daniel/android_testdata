package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ae3 {
    public static final ae3 a;
    public static final ae3 b;
    public static final /* synthetic */ ae3[] c;

    static {
        ae3 ae3Var = new ae3("VIEW_APPEAR", 0);
        a = ae3Var;
        ae3 ae3Var2 = new ae3("VIEW_DISAPPEAR", 1);
        b = ae3Var2;
        c = new ae3[]{ae3Var, ae3Var2};
    }

    public static ae3 valueOf(String str) {
        return (ae3) Enum.valueOf(ae3.class, str);
    }

    public static ae3[] values() {
        return (ae3[]) c.clone();
    }
}
