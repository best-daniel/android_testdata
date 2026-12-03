package defpackage;

import androidx.compose.runtime.g;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ff7 {
    public static final g a;

    static {
        Object ev9Var;
        try {
            ClassLoader classLoader = a37.class.getClassLoader();
            classLoader.getClass();
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof g) {
                        ev9Var = (g) objInvoke;
                        break;
                    }
                } else if (!(annotations[i] instanceof x24)) {
                    i++;
                }
                ev9Var = null;
                break;
            }
        } catch (Throwable th) {
            ev9Var = new ev9(th);
        }
        g nf4Var = (g) (ev9Var instanceof ev9 ? null : ev9Var);
        if (nf4Var == null) {
            nf4Var = new nf4(1, new vn6(10));
        }
        a = nf4Var;
    }
}
