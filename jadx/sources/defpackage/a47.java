package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a47 {
    public static final a47 a;
    public static final /* synthetic */ a47[] b;

    /* JADX INFO: Fake field, exist only in values array */
    a47 EF0;

    static {
        a47 a47Var = new a47("email", 0);
        a47 a47Var2 = new a47("qrCode", 1);
        a = a47Var2;
        b = new a47[]{a47Var, a47Var2};
    }

    public static a47 valueOf(String str) {
        return (a47) Enum.valueOf(a47.class, str);
    }

    public static a47[] values() {
        return (a47[]) b.clone();
    }
}
