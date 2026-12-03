package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f73 {
    public static final f73 a;
    public static final f73 b;
    public static final f73 c;
    public static final /* synthetic */ f73[] d;

    static {
        f73 f73Var = new f73("WAITING", 0);
        a = f73Var;
        f73 f73Var2 = new f73("SETTLED", 1);
        b = f73Var2;
        f73 f73Var3 = new f73("TURN_FAILED", 2);
        c = f73Var3;
        d = new f73[]{f73Var, f73Var2, f73Var3};
    }

    public static f73 valueOf(String str) {
        return (f73) Enum.valueOf(f73.class, str);
    }

    public static f73[] values() {
        return (f73[]) d.clone();
    }
}
