package defpackage;

import android.util.Range;
import androidx.camera.core.internal.CameraUseCaseAdapter$CameraException;
import androidx.compose.runtime.tooling.DiagnosticComposeException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ejf {
    public static final bf4[] a = {new bf4(120000000000L), new bf4(300000000000L)};
    public static hxa b;

    public static b18 a(ExecutorService executorService) {
        if (executorService instanceof b18) {
            return (b18) executorService;
        }
        return executorService instanceof ScheduledExecutorService ? new e18((ScheduledExecutorService) executorService) : new b18(executorService);
    }

    public static final void b(ye1 ye1Var, r34 r34Var, h9d h9dVar) {
        n61 n61VarS;
        hxa hxaVar = b;
        if (hxaVar == null) {
            oq3.j("mCameraUseCaseAdapterProvider must be initialized first!");
            return;
        }
        String strG = ye1Var.g();
        strG.getClass();
        af1 af1VarB = ((ng1) hxaVar.b).b(strG);
        nc ncVar = new nc(af1VarB.q(), ed1.a);
        c96 c96Var = c96.f;
        wh1 wh1Var = new wh1(af1VarB, null, ncVar, null, c96Var, c96Var, (pd1) hxaVar.c, (zw9) hxaVar.e, (hlc) hxaVar.d);
        synchronized (wh1Var.y1) {
        }
        List list = (List) r34Var.c;
        synchronized (wh1Var.y1) {
            wh1Var.X = list;
        }
        synchronized (wh1Var.y1) {
        }
        Range range = (Range) r34Var.d;
        synchronized (wh1Var.y1) {
            wh1Var.Y = range;
        }
        List list2 = (List) r34Var.g;
        s9f.g("CameraUseCaseAdapter", "simulateAddUseCases: appUseCasesToAdd = " + list2 + ", featureGroup = " + h9dVar);
        synchronized (wh1Var.y1) {
            oc ocVar = wh1Var.a;
            bd1 bd1Var = wh1Var.Z;
            ocVar.j(bd1Var);
            oc ocVar2 = wh1Var.b;
            if (ocVar2 != null) {
                ocVar2.j(bd1Var);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(wh1Var.e);
            linkedHashSet.addAll(list2);
            HashMap mapI = wh1.i(linkedHashSet, h9dVar);
            try {
                try {
                    n61VarS = wh1Var.s(linkedHashSet, wh1Var.b != null);
                    wh1.B(mapI);
                } catch (IllegalArgumentException e) {
                    throw new CameraUseCaseAdapter$CameraException(e);
                }
            } catch (Throwable th) {
                wh1.B(mapI);
                throw th;
            }
        }
        n61VarS.getClass();
    }

    public static final boolean c(Throwable th, ma5 ma5Var) {
        List listAsList;
        Object objInvoke;
        th.getClass();
        Integer num = ai6.a;
        DiagnosticComposeException diagnosticComposeException = null;
        if (num == null || num.intValue() >= 19) {
            Throwable[] suppressed = th.getSuppressed();
            suppressed.getClass();
            listAsList = Arrays.asList(suppressed);
            listAsList.getClass();
        } else {
            Method method = h19.b;
            if (method == null || (objInvoke = method.invoke(th, null)) == null) {
                listAsList = bn4.a;
            } else {
                listAsList = Arrays.asList((Throwable[]) objInvoke);
                listAsList.getClass();
            }
        }
        int size = listAsList.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            if (((Throwable) listAsList.get(i)) instanceof DiagnosticComposeException) {
                return false;
            }
        }
        try {
            j43 j43Var = (j43) ma5Var.invoke();
            if (j43Var != null) {
                boolean z2 = j43Var.b;
                List list = j43Var.a;
                if (z2) {
                    int size2 = list.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((k43) list.get(i2)).getClass();
                    }
                } else if (!list.isEmpty()) {
                    z = true;
                }
            }
            if (z) {
                j43Var.getClass();
                diagnosticComposeException = new DiagnosticComposeException(j43Var);
            }
        } catch (Throwable th2) {
            diagnosticComposeException = th2;
        }
        if (diagnosticComposeException != null) {
            yqf.a(th, diagnosticComposeException);
        }
        return z;
    }
}
