package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ia0 {
    public static final ia0 a;
    public static final ia0 b;
    public static final ia0 c;
    public static final /* synthetic */ ia0[] d;

    static {
        ia0 ia0Var = new ia0("WORKSPACE", 0);
        a = ia0Var;
        ia0 ia0Var2 = new ia0("BLOBS", 1);
        b = ia0Var2;
        ia0 ia0Var3 = new ia0("ISSUE_REPORTS", 2);
        c = ia0Var3;
        d = new ia0[]{ia0Var, ia0Var2, ia0Var3};
    }

    public static ia0 valueOf(String str) {
        return (ia0) Enum.valueOf(ia0.class, str);
    }

    public static ia0[] values() {
        return (ia0[]) d.clone();
    }
}
