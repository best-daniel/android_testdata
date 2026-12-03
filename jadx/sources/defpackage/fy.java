package defpackage;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.concurrent.futures.b;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.internal.zzse;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fy implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public fy(x57 x57Var, int i, n67 n67Var) {
        this.a = 2;
        this.d = x57Var;
        this.b = i;
        this.c = n67Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0063  */
    /* JADX WARN: Code duplicated, block: B:14:0x0077  */
    /* JADX WARN: Code duplicated, block: B:16:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:17:0x00bd  */
    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        b bVar;
        ArrayList arrayList2;
        CancellationTokenSource cancellationTokenSource;
        qmf qmfVar;
        y09 y09Var;
        pue pueVarA;
        zzse zzseVar;
        b66 b66VarG;
        b66 b66VarJ;
        Task taskContinueWithTask;
        int i = this.a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                ((TextView) obj2).setTypeface((Typeface) obj, i2);
                return;
            case 1:
                ((BottomSheetBehavior) obj).M((View) obj2, i2, false);
                return;
            case 2:
                x57 x57Var = (x57) obj;
                n67 n67Var = (n67) obj2;
                boolean z = x57Var.c;
                AtomicInteger atomicInteger = x57Var.d;
                ArrayList arrayList3 = x57Var.b;
                if (x57Var.isDone() || arrayList3 == null) {
                    frf.e("Future was done before all dependencies completed", z);
                    return;
                }
                try {
                    frf.e("Tried to set value from future which is not done", n67Var.isDone());
                    arrayList3.set(i2, p2f.c(n67Var));
                    int iDecrementAndGet = atomicInteger.decrementAndGet();
                    frf.e("Less than 0 remaining futures", iDecrementAndGet >= 0);
                    if (iDecrementAndGet == 0) {
                        if (arrayList != null) {
                            bVar = x57Var.f;
                            arrayList2 = new ArrayList(arrayList);
                            bVar.a(arrayList2);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (RuntimeException e) {
                    if (z) {
                        x57Var.f.c(e);
                    }
                    int iDecrementAndGet2 = atomicInteger.decrementAndGet();
                    frf.e("Less than 0 remaining futures", iDecrementAndGet2 >= 0);
                    if (iDecrementAndGet2 == 0) {
                        if (arrayList != null) {
                            bVar = x57Var.f;
                            arrayList2 = new ArrayList(arrayList);
                        }
                        return;
                    }
                    return;
                } catch (ExecutionException e2) {
                    if (z) {
                        x57Var.f.c(e2.getCause());
                    }
                    int iDecrementAndGet3 = atomicInteger.decrementAndGet();
                    frf.e("Less than 0 remaining futures", iDecrementAndGet3 >= 0);
                    if (iDecrementAndGet3 == 0) {
                        if (arrayList != null) {
                            bVar = x57Var.f;
                            arrayList2 = new ArrayList(arrayList);
                        }
                        return;
                    }
                    return;
                } catch (Error e3) {
                    x57Var.f.c(e3);
                    int iDecrementAndGet4 = atomicInteger.decrementAndGet();
                    frf.e("Less than 0 remaining futures", iDecrementAndGet4 >= 0);
                    if (iDecrementAndGet4 == 0) {
                        if (arrayList != null) {
                            bVar = x57Var.f;
                            arrayList2 = new ArrayList(arrayList);
                        }
                        return;
                    }
                    return;
                } catch (CancellationException unused) {
                    if (z) {
                        x57Var.cancel(false);
                    }
                    int iDecrementAndGet5 = atomicInteger.decrementAndGet();
                    frf.e("Less than 0 remaining futures", iDecrementAndGet5 >= 0);
                    if (iDecrementAndGet5 == 0) {
                        if (arrayList != null) {
                            bVar = x57Var.f;
                            arrayList2 = new ArrayList(arrayList);
                        }
                        return;
                    }
                    return;
                } finally {
                    int iDecrementAndGet6 = atomicInteger.decrementAndGet();
                    frf.e("Less than 0 remaining futures", iDecrementAndGet6 >= 0);
                    if (iDecrementAndGet6 == 0) {
                        arrayList = x57Var.b;
                        if (arrayList != null) {
                            x57Var.f.a(new ArrayList(arrayList));
                        } else {
                            frf.e(null, x57Var.isDone());
                        }
                    }
                }
            default:
                lnf lnfVar = (lnf) obj2;
                String str = (String) obj;
                rbc rbcVar = lnfVar.a;
                rbcVar.getClass();
                crf.f(!TextUtils.isEmpty(str));
                qmf qmfVar2 = (qmf) rbcVar.f;
                if (qmfVar2 == null) {
                    cancellationTokenSource = new CancellationTokenSource();
                    qmfVar = new qmf(cancellationTokenSource, str);
                    rbcVar.f = qmfVar;
                    y09Var = (y09) rbcVar.c;
                    pueVarA = pi0.a();
                    pueVarA.a = str;
                    zzseVar = (zzse) rbcVar.d;
                    pueVarA.b = zzseVar.e();
                    pueVarA.c = zzseVar.f();
                    b66VarG = zzseVar.g();
                    if (b66VarG != null) {
                        s16.u("Null countries");
                        return;
                    }
                    pueVarA.e = b66VarG;
                    pueVarA.i = zzseVar.k();
                    pueVarA.h = Integer.valueOf(i2);
                    b66VarJ = zzseVar.j();
                    if (b66VarJ != null) {
                        s16.u("Null typesFilter");
                        return;
                    }
                    pueVarA.g = b66VarJ;
                    pueVarA.f = (AutocompleteSessionToken) rbcVar.e;
                    pueVarA.k = cancellationTokenSource.getToken();
                    pueVarA.d = zzseVar.b();
                    pueVarA.j = zzseVar.m();
                    pueVarA.l = (byte) 1;
                    taskContinueWithTask = ((f0f) y09Var).b(pueVarA.a(), rbcVar.b).continueWithTask(new wtc(qmfVar, 17));
                    qmfVar.a = taskContinueWithTask;
                } else if (qmfVar2.c.equals(str)) {
                    taskContinueWithTask = qmfVar2.a;
                    taskContinueWithTask.getClass();
                } else {
                    qmfVar2.b.cancel();
                    cancellationTokenSource = new CancellationTokenSource();
                    qmfVar = new qmf(cancellationTokenSource, str);
                    rbcVar.f = qmfVar;
                    y09Var = (y09) rbcVar.c;
                    pueVarA = pi0.a();
                    pueVarA.a = str;
                    zzseVar = (zzse) rbcVar.d;
                    pueVarA.b = zzseVar.e();
                    pueVarA.c = zzseVar.f();
                    b66VarG = zzseVar.g();
                    if (b66VarG != null) {
                        s16.u("Null countries");
                        return;
                    }
                    pueVarA.e = b66VarG;
                    pueVarA.i = zzseVar.k();
                    pueVarA.h = Integer.valueOf(i2);
                    b66VarJ = zzseVar.j();
                    if (b66VarJ != null) {
                        s16.u("Null typesFilter");
                        return;
                    }
                    pueVarA.g = b66VarJ;
                    pueVarA.f = (AutocompleteSessionToken) rbcVar.e;
                    pueVarA.k = cancellationTokenSource.getToken();
                    pueVarA.d = zzseVar.b();
                    pueVarA.j = zzseVar.m();
                    pueVarA.l = (byte) 1;
                    taskContinueWithTask = ((f0f) y09Var).b(pueVarA.a(), rbcVar.b).continueWithTask(new wtc(qmfVar, 17));
                    qmfVar.a = taskContinueWithTask;
                }
                taskContinueWithTask.addOnCompleteListener(new m7e(24, lnfVar, str));
                return;
        }
    }

    public /* synthetic */ fy(Object obj, Object obj2, int i, int i2) {
        this.a = i2;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public fy(BottomSheetBehavior bottomSheetBehavior, View view, int i) {
        this.a = 1;
        this.d = bottomSheetBehavior;
        this.c = view;
        this.b = i;
    }
}
