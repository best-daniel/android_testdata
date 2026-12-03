package defpackage;

import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ep9 extends zec {
    public final LinkedHashMap a;

    public ep9(LinkedHashMap linkedHashMap) {
        this.a = linkedHashMap;
    }

    @Override // defpackage.zec
    public final Object a(so6 so6Var) throws IOException {
        if (so6Var.r0() == 9) {
            so6Var.c0();
            return null;
        }
        Object objB = b();
        try {
            so6Var.c();
            while (so6Var.t()) {
                dp9 dp9Var = (dp9) this.a.get(so6Var.K());
                if (dp9Var == null || !dp9Var.c) {
                    so6Var.C0();
                } else {
                    d(objB, so6Var, dp9Var);
                }
            }
            so6Var.l();
            return c(objB);
        } catch (IllegalAccessException e) {
            qg6 qg6Var = cp9.a;
            lb8.p("Unexpected IllegalAccessException occurred (Gson 2.10). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
            return null;
        } catch (IllegalStateException e2) {
            throw new JsonSyntaxException(e2);
        }
    }

    public abstract Object b();

    public abstract Object c(Object obj);

    public abstract void d(Object obj, so6 so6Var, dp9 dp9Var);
}
