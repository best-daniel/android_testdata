package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d73 {
    public static final d73 a;
    public static final d73 b;
    public static final d73 c;
    public static final d73 d;
    public static final /* synthetic */ d73[] e;

    static {
        d73 d73Var = new d73("CONNECTING", 0);
        a = d73Var;
        d73 d73Var2 = new d73("FAILED", 1);
        b = d73Var2;
        d73 d73Var3 = new d73("CONNECTED", 2);
        c = d73Var3;
        d73 d73Var4 = new d73("UPDATE_REQUIRED", 3);
        d = d73Var4;
        e = new d73[]{d73Var, d73Var2, d73Var3, d73Var4};
    }

    public static d73 valueOf(String str) {
        return (d73) Enum.valueOf(d73.class, str);
    }

    public static d73[] values() {
        return (d73[]) e.clone();
    }
}
