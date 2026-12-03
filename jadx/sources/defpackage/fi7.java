package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fi7 {
    public static final fi7 a;
    public static final fi7 b;
    public static final fi7 c;
    public static final fi7 d;
    public static final fi7 e;
    public static final fi7 f;
    public static final /* synthetic */ fi7[] g;

    static {
        fi7 fi7Var = new fi7("VERBOSE", 0);
        a = fi7Var;
        fi7 fi7Var2 = new fi7("DEBUG", 1);
        b = fi7Var2;
        fi7 fi7Var3 = new fi7("INFO", 2);
        c = fi7Var3;
        fi7 fi7Var4 = new fi7("WARN", 3);
        d = fi7Var4;
        fi7 fi7Var5 = new fi7("ERROR", 4);
        e = fi7Var5;
        fi7 fi7Var6 = new fi7("WTF", 5);
        fi7 fi7Var7 = new fi7("OFF", 6);
        f = fi7Var7;
        g = new fi7[]{fi7Var, fi7Var2, fi7Var3, fi7Var4, fi7Var5, fi7Var6, fi7Var7};
    }

    public static fi7 valueOf(String str) {
        return (fi7) Enum.valueOf(fi7.class, str);
    }

    public static fi7[] values() {
        return (fi7[]) g.clone();
    }
}
