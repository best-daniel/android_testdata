package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h55 {
    public static final h55 a;
    public static final h55 b;
    public static final h55 c;
    public static final /* synthetic */ h55[] d;

    static {
        h55 h55Var = new h55("Active", 0);
        a = h55Var;
        h55 h55Var2 = new h55("ActiveParent", 1);
        b = h55Var2;
        h55 h55Var3 = new h55("Captured", 2);
        h55 h55Var4 = new h55("Inactive", 3);
        c = h55Var4;
        d = new h55[]{h55Var, h55Var2, h55Var3, h55Var4};
    }

    public static h55 valueOf(String str) {
        return (h55) Enum.valueOf(h55.class, str);
    }

    public static h55[] values() {
        return (h55[]) d.clone();
    }

    public final boolean a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return true;
        }
        if (iOrdinal == 3) {
            return false;
        }
        x21.d();
        return false;
    }

    public final boolean b() {
        int iOrdinal = ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return false;
                }
                x21.d();
                return false;
            }
        }
        return true;
    }
}
