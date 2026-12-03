package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fq2 {
    public static final fq2 a;
    public static final fq2 b;
    public static final /* synthetic */ fq2[] c;

    static {
        fq2 fq2Var = new fq2("LIVE", 0);
        a = fq2Var;
        fq2 fq2Var2 = new fq2("SYNC", 1);
        b = fq2Var2;
        c = new fq2[]{fq2Var, fq2Var2};
    }

    public static fq2 valueOf(String str) {
        return (fq2) Enum.valueOf(fq2.class, str);
    }

    public static fq2[] values() {
        return (fq2[]) c.clone();
    }
}
