package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bf8 {
    public static final bf8 a;
    public static final bf8 b;
    public static final /* synthetic */ bf8[] c;

    static {
        bf8 bf8Var = new bf8("Width", 0);
        a = bf8Var;
        bf8 bf8Var2 = new bf8("Height", 1);
        b = bf8Var2;
        c = new bf8[]{bf8Var, bf8Var2};
    }

    public static bf8 valueOf(String str) {
        return (bf8) Enum.valueOf(bf8.class, str);
    }

    public static bf8[] values() {
        return (bf8[]) c.clone();
    }
}
