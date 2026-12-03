package defpackage;

import androidx.datastore.preferences.protobuf.f;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b79 extends f {
    private static final b79 DEFAULT_INSTANCE;
    private static volatile ss8 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private tb6 strings_ = re9.d;

    static {
        b79 b79Var = new b79();
        DEFAULT_INSTANCE = b79Var;
        f.j(b79.class, b79Var);
    }

    public static b79 m() {
        return DEFAULT_INSTANCE;
    }

    public static a79 o() {
        return (a79) ((gd5) DEFAULT_INSTANCE.c(5));
    }

    @Override // androidx.datastore.preferences.protobuf.f
    public final Object c(int i) {
        ss8 jd5Var;
        switch (hh3.B(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new rl9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new b79();
            case 4:
                return new a79(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                ss8 ss8Var = PARSER;
                if (ss8Var != null) {
                    return ss8Var;
                }
                synchronized (b79.class) {
                    try {
                        jd5Var = PARSER;
                        if (jd5Var == null) {
                            jd5Var = new jd5();
                            PARSER = jd5Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return jd5Var;
            default:
                s16.e();
                return null;
        }
    }

    public final void l(Iterable iterable) {
        tb6 tb6VarF = this.strings_;
        if (!((re9) tb6VarF).a) {
            re9 re9Var = (re9) tb6VarF;
            int i = re9Var.c;
            tb6VarF = re9Var.f(i == 0 ? 10 : i * 2);
            this.strings_ = tb6VarF;
        }
        Charset charset = wb6.a;
        if (iterable instanceof c17) {
            ((c17) iterable).b();
            lb8.a();
            return;
        }
        if (iterable instanceof t99) {
            ((re9) tb6VarF).addAll((Collection) iterable);
            return;
        }
        if ((tb6VarF instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) tb6VarF).ensureCapacity(((Collection) iterable).size() + ((re9) tb6VarF).c);
        }
        re9 re9Var2 = (re9) tb6VarF;
        int i2 = re9Var2.c;
        for (Object obj : iterable) {
            if (obj == null) {
                String str = "Element at index " + (re9Var2.c - i2) + " is null.";
                for (int i3 = re9Var2.c - 1; i3 >= i2; i3--) {
                    re9Var2.remove(i3);
                }
                s16.u(str);
                return;
            }
            re9Var2.add(obj);
        }
    }

    public final tb6 n() {
        return this.strings_;
    }
}
