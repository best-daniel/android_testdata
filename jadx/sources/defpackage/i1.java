package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class i1 {
    public static final i1 a;
    public static final i1 b;
    public static final i1 c;
    public static final /* synthetic */ i1[] d;

    static {
        i1 i1Var = new i1("STARTED", 0);
        a = i1Var;
        i1 i1Var2 = new i1("ACTIVATED", 1);
        b = i1Var2;
        i1 i1Var3 = new i1("STOPPED", 2);
        c = i1Var3;
        d = new i1[]{i1Var, i1Var2, i1Var3};
    }

    public static i1 valueOf(String str) {
        return (i1) Enum.valueOf(i1.class, str);
    }

    public static i1[] values() {
        return (i1[]) d.clone();
    }
}
