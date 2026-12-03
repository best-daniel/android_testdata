package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d64 {
    public static final d64 a;
    public static final d64 b;
    public static final /* synthetic */ d64[] c;

    static {
        d64 d64Var = new d64("TOKENS", 0);
        a = d64Var;
        d64 d64Var2 = new d64("SEGMENTS", 1);
        b = d64Var2;
        c = new d64[]{d64Var, d64Var2};
    }

    public static d64 valueOf(String str) {
        return (d64) Enum.valueOf(d64.class, str);
    }

    public static d64[] values() {
        return (d64[]) c.clone();
    }
}
