package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ea4 {
    public static final ea4 a;
    public static final ea4 b;
    public static final ea4 c;
    public static final ea4 d;
    public static final /* synthetic */ ea4[] e;

    static {
        ea4 ea4Var = new ea4("Up", 0);
        a = ea4Var;
        ea4 ea4Var2 = new ea4("Drag", 1);
        b = ea4Var2;
        ea4 ea4Var3 = new ea4("Timeout", 2);
        c = ea4Var3;
        ea4 ea4Var4 = new ea4("Cancel", 3);
        d = ea4Var4;
        e = new ea4[]{ea4Var, ea4Var2, ea4Var3, ea4Var4};
    }

    public static ea4 valueOf(String str) {
        return (ea4) Enum.valueOf(ea4.class, str);
    }

    public static ea4[] values() {
        return (ea4[]) e.clone();
    }
}
