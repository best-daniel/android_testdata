package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class al5 {
    public static final /* synthetic */ int a = 0;
    private static volatile Choreographer choreographer;

    static {
        Object ev9Var;
        try {
            ev9Var = new yk5(a(Looper.getMainLooper()));
        } catch (Throwable th) {
            ev9Var = new ev9(th);
        }
        if (ev9Var instanceof ev9) {
            ev9Var = null;
        }
    }

    public static final Handler a(Looper looper) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        objInvoke.getClass();
        return (Handler) objInvoke;
    }

    public static final Object b(utb utbVar) {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 != null) {
            ji1 ji1Var = new ji1(1, kxe.j(utbVar));
            ji1Var.u();
            choreographer2.postFrameCallback(new zk5(ji1Var, 0));
            return ji1Var.s();
        }
        ji1 ji1Var2 = new ji1(1, kxe.j(utbVar));
        ji1Var2.u();
        if (Looper.myLooper() == Looper.getMainLooper()) {
            c(ji1Var2);
        } else {
            fv3 fv3Var = q84.a;
            in7.a.f(ji1Var2.e, new i6(ji1Var2, 15));
        }
        return ji1Var2.s();
    }

    public static final void c(ji1 ji1Var) {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 == null) {
            choreographer2 = Choreographer.getInstance();
            choreographer2.getClass();
            choreographer = choreographer2;
        }
        choreographer2.postFrameCallback(new zk5(ji1Var, 0));
    }
}
