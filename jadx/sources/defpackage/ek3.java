package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ek3 {
    public static final ek3 a;
    public static final ek3 b;
    public static final ek3 c;
    public static final /* synthetic */ ek3[] d;

    static {
        ek3 ek3Var = new ek3("CROSSED", 0);
        a = ek3Var;
        ek3 ek3Var2 = new ek3("NOT_CROSSED", 1);
        b = ek3Var2;
        ek3 ek3Var3 = new ek3("COLLAPSED", 2);
        c = ek3Var3;
        d = new ek3[]{ek3Var, ek3Var2, ek3Var3};
    }

    public static ek3 valueOf(String str) {
        return (ek3) Enum.valueOf(ek3.class, str);
    }

    public static ek3[] values() {
        return (ek3[]) d.clone();
    }
}
