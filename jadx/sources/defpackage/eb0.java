package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class eb0 {
    public static final eb0 a;
    public static final eb0 b;
    public static final /* synthetic */ eb0[] c;

    static {
        eb0 eb0Var = new eb0("PREPARING", 0);
        a = eb0Var;
        eb0 eb0Var2 = new eb0("UPLOADING", 1);
        b = eb0Var2;
        c = new eb0[]{eb0Var, eb0Var2};
    }

    public static eb0 valueOf(String str) {
        return (eb0) Enum.valueOf(eb0.class, str);
    }

    public static eb0[] values() {
        return (eb0[]) c.clone();
    }
}
