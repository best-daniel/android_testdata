package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class at2 {
    public static final at2 a;
    public static final /* synthetic */ at2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    at2 EF0;

    static {
        at2 at2Var = new at2("UNKNOWN", 0);
        at2 at2Var2 = new at2("ANDROID_FIREBASE", 1);
        a = at2Var2;
        b = new at2[]{at2Var, at2Var2};
    }

    public static at2 valueOf(String str) {
        return (at2) Enum.valueOf(at2.class, str);
    }

    public static at2[] values() {
        return (at2[]) b.clone();
    }
}
