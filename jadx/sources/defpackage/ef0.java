package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ef0 {
    public static final ef0 a;
    public static final ef0 b;
    public static final ef0 c;
    public static final ef0 d;
    public static final /* synthetic */ ef0[] e;

    static {
        ef0 ef0Var = new ef0("NONE", 0);
        a = ef0Var;
        ef0 ef0Var2 = new ef0("TELECOM_PENDING", 1);
        b = ef0Var2;
        ef0 ef0Var3 = new ef0("TELECOM", 2);
        c = ef0Var3;
        ef0 ef0Var4 = new ef0("AUDIO_MANAGER", 3);
        d = ef0Var4;
        e = new ef0[]{ef0Var, ef0Var2, ef0Var3, ef0Var4};
    }

    public static ef0 valueOf(String str) {
        return (ef0) Enum.valueOf(ef0.class, str);
    }

    public static ef0[] values() {
        return (ef0[]) e.clone();
    }
}
