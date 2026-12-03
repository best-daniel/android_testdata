package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ax5 {
    public static final /* synthetic */ ax5[] X;
    public static final ax5 a;
    public static final ax5 b;
    public static final ax5 c;
    public static final ax5 d;
    public static final ax5 e;
    public static final ax5 f;
    public static final ax5 g;

    static {
        ax5 ax5Var = new ax5("IDLE", 0);
        a = ax5Var;
        ax5 ax5Var2 = new ax5("OPENING", 1);
        b = ax5Var2;
        ax5 ax5Var3 = new ax5("LOADING", 2);
        c = ax5Var3;
        ax5 ax5Var4 = new ax5("READY", 3);
        d = ax5Var4;
        ax5 ax5Var5 = new ax5("LEAVING", 4);
        e = ax5Var5;
        ax5 ax5Var6 = new ax5("FAILED", 5);
        f = ax5Var6;
        ax5 ax5Var7 = new ax5("CLOSED", 6);
        g = ax5Var7;
        X = new ax5[]{ax5Var, ax5Var2, ax5Var3, ax5Var4, ax5Var5, ax5Var6, ax5Var7};
    }

    public static ax5 valueOf(String str) {
        return (ax5) Enum.valueOf(ax5.class, str);
    }

    public static ax5[] values() {
        return (ax5[]) X.clone();
    }
}
