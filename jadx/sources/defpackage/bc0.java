package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bc0 {
    public static final bc0 a;
    public static final bc0 b;
    public static final bc0 c;
    public static final bc0 d;
    public static final /* synthetic */ bc0[] e;

    static {
        bc0 bc0Var = new bc0("PREPARING", 0);
        a = bc0Var;
        bc0 bc0Var2 = new bc0("UPLOADING", 1);
        b = bc0Var2;
        bc0 bc0Var3 = new bc0("UPLOADED", 2);
        c = bc0Var3;
        bc0 bc0Var4 = new bc0("FAILED", 3);
        d = bc0Var4;
        e = new bc0[]{bc0Var, bc0Var2, bc0Var3, bc0Var4};
    }

    public static bc0 valueOf(String str) {
        return (bc0) Enum.valueOf(bc0.class, str);
    }

    public static bc0[] values() {
        return (bc0[]) e.clone();
    }
}
