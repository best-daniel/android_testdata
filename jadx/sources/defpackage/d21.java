package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d21 {
    public static final d21 a;
    public static final d21 b;
    public static final d21 c;
    public static final /* synthetic */ d21[] d;

    static {
        d21 d21Var = new d21("SUSPEND", 0);
        a = d21Var;
        d21 d21Var2 = new d21("DROP_OLDEST", 1);
        b = d21Var2;
        d21 d21Var3 = new d21("DROP_LATEST", 2);
        c = d21Var3;
        d = new d21[]{d21Var, d21Var2, d21Var3};
    }

    public static d21 valueOf(String str) {
        return (d21) Enum.valueOf(d21.class, str);
    }

    public static d21[] values() {
        return (d21[]) d.clone();
    }
}
