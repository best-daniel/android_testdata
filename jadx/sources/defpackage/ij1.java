package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ij1 {
    public static final ij1 a;
    public static final ij1 b;
    public static final ij1 c;
    public static final /* synthetic */ ij1[] d;

    static {
        ij1 ij1Var = new ij1("PRE_CAPTURE", 0);
        a = ij1Var;
        ij1 ij1Var2 = new ij1("MAIN_CAPTURE", 1);
        b = ij1Var2;
        ij1 ij1Var3 = new ij1("POST_CAPTURE", 2);
        c = ij1Var3;
        d = new ij1[]{ij1Var, ij1Var2, ij1Var3};
    }

    public static ij1 valueOf(String str) {
        return (ij1) Enum.valueOf(ij1.class, str);
    }

    public static ij1[] values() {
        return (ij1[]) d.clone();
    }
}
