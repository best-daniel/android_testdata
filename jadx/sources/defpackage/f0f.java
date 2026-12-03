package defpackage;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.j0;
import com.google.android.libraries.places.internal.zzccy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f0f implements y09 {
    public final kff a;
    public final b8f b;

    public f0f(kff kffVar, b8f b8fVar, lwe lweVar) {
        this.a = kffVar;
        this.b = b8fVar;
        iue iueVar = lweVar.b;
        int i = 0;
        l4 l4VarP = m4.p(iueVar.c, new ste(0), iueVar.b);
        int i2 = 1;
        mve mveVar = new mve(new rve(lweVar, i2), i);
        b18 b18Var = lweVar.c;
        k4 k4VarQ = m4.q(m4.q(l4VarP, mveVar, b18Var), new mve(new rve(lweVar, i), i2), b18Var);
        k4VarQ.a(new zle(3, k4VarQ, new um6(21)), b18Var);
    }

    public static Task a(Task task) {
        ApiException apiExceptionD;
        Exception exception = task.getException();
        if (exception == null) {
            return task;
        }
        if (exception instanceof ApiException) {
            apiExceptionD = (ApiException) exception;
        } else if (exception instanceof zzccy) {
            apiExceptionD = erf.d((zzccy) exception);
        } else {
            apiExceptionD = ((exception instanceof ExecutionException) && (exception.getCause() instanceof zzccy)) ? erf.d((zzccy) exception.getCause()) : new ApiException(new Status(13, exception.toString(), null, null));
        }
        return Tasks.forException(apiExceptionD);
    }

    public final Task b(pi0 pi0Var, int i) {
        try {
            return this.b.d(pi0Var, i).continueWith(new jn(this, pi0Var, i, new axe(), 27)).continueWithTask(ir6.b);
        } catch (Error | RuntimeException e) {
            pgf.b(e);
            throw e;
        }
    }

    public final Task c(ioe ioeVar, int i) {
        try {
            return this.b.g(ioeVar, i).continueWith(new the(this, ioeVar, i, new axe())).continueWithTask(vm6.b);
        } catch (Error | RuntimeException e) {
            pgf.b(e);
            throw e;
        }
    }

    public final Task d(ymd ymdVar, int i) {
        try {
            return this.b.f(ymdVar, i).continueWith(new jn(this, ymdVar, i, new axe(), 26)).continueWithTask(oo6.e);
        } catch (Error | RuntimeException e) {
            pgf.b(e);
            throw e;
        }
    }

    public final Task e(u4f u4fVar) {
        List listAsList;
        try {
            Place place = u4fVar.a;
            String strN = u4fVar.b;
            long j = u4fVar.c;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            Place.Field field = Place.Field.D2;
            Place.Field field2 = Place.Field.W1;
            Place.Field field3 = Place.Field.Z;
            Place.Field field4 = Place.Field.f;
            if (place == null) {
                e66 e66Var = j0.a;
                listAsList = Arrays.asList(field4, field3, field2, field);
            } else {
                e66 e66Var2 = j0.a;
                ArrayList arrayList = new ArrayList();
                Place.BusinessStatus businessStatusJ = place.j();
                if (businessStatusJ == null || businessStatusJ == Place.BusinessStatus.a) {
                    if (businessStatusJ == null) {
                        arrayList.add(field4);
                    }
                    if (place.n() == null) {
                        arrayList.add(field3);
                    }
                    if (place.U() == null) {
                        arrayList.add(field2);
                    }
                    if (place.E0() == null) {
                        arrayList.add(field);
                    }
                }
                listAsList = arrayList;
            }
            if (listAsList.isEmpty()) {
                place.getClass();
                taskCompletionSource.setResult(new j8f(j0.a(place, j)));
                return taskCompletionSource.getTask();
            }
            if (place != null) {
                strN = place.N();
            }
            strN.getClass();
            q9d q9dVarA = vx4.a(strN, listAsList);
            q9dVarA.d = u4fVar.d;
            ymd ymdVarA = q9dVarA.a();
            Task taskContinueWith = this.b.f(ymdVarA, 3).continueWith(new m7e(this, ymdVarA, new axe(), 13));
            re0 re0Var = new re0();
            re0Var.b = place;
            re0Var.a = j;
            re0Var.c = taskCompletionSource;
            return taskContinueWith.onSuccessTask(re0Var).continueWithTask(ir6.c);
        } catch (Error | RuntimeException e) {
            pgf.b(e);
            throw e;
        }
    }

    public final Task f(hhf hhfVar) {
        try {
            return this.b.e(hhfVar).continueWith(new m7e(this, hhfVar, new axe(), 11)).continueWithTask(sm6.c);
        } catch (Error | RuntimeException e) {
            pgf.b(e);
            throw e;
        }
    }

    public final Task g(pqf pqfVar) {
        try {
            return this.b.i(pqfVar).continueWith(new m7e(this, pqfVar, new axe(), 12)).continueWithTask(um6.c);
        } catch (Error | RuntimeException e) {
            pgf.b(e);
            throw e;
        }
    }
}
