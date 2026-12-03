package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bi3 {
    public static final bi3 a;
    public static final bi3 b;
    public static final bi3 c;
    public static final bi3 d;
    public static final /* synthetic */ bi3[] e;

    static {
        bi3 bi3Var = new bi3("DEFAULT", 0);
        a = bi3Var;
        bi3 bi3Var2 = new bi3("LAZY", 1);
        b = bi3Var2;
        bi3 bi3Var3 = new bi3("ATOMIC", 2);
        c = bi3Var3;
        bi3 bi3Var4 = new bi3("UNDISPATCHED", 3);
        d = bi3Var4;
        e = new bi3[]{bi3Var, bi3Var2, bi3Var3, bi3Var4};
    }

    public static bi3 valueOf(String str) {
        return (bi3) Enum.valueOf(bi3.class, str);
    }

    public static bi3[] values() {
        return (bi3[]) e.clone();
    }
}
