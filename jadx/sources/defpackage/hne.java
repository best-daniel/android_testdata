package defpackage;

import com.google.android.gms.internal.play_billing.a;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hne extends pke implements tme {
    public tme X;
    public ScheduledFuture Y;

    public static Object e(Object obj) throws ExecutionException {
        if (obj instanceof ake) {
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(((ake) obj).b);
            throw cancellationException;
        }
        if (obj instanceof a) {
            throw new ExecutionException(((a) obj).a);
        }
        if (obj == pke.d) {
            return null;
        }
        return obj;
    }

    public static boolean g(Object obj) {
        return !(obj instanceof bke);
    }

    public static Object h(tme tmeVar) {
        Object obj;
        Throwable thD;
        if (tmeVar instanceof hne) {
            Object akeVar = ((hne) tmeVar).a;
            if (akeVar instanceof ake) {
                ake akeVar2 = (ake) akeVar;
                if (akeVar2.a) {
                    Throwable th = akeVar2.b;
                    akeVar = th != null ? new ake(th, false) : ake.d;
                }
            }
            Objects.requireNonNull(akeVar);
            return akeVar;
        }
        if ((tmeVar instanceof pke) && (thD = ((pke) tmeVar).d()) != null) {
            return new a(thD);
        }
        boolean zIsCancelled = tmeVar.isCancelled();
        boolean z = true;
        if ((!pke.f) && zIsCancelled) {
            ake akeVar3 = ake.d;
            Objects.requireNonNull(akeVar3);
            return akeVar3;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = tmeVar.get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th2) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            } catch (Error | Exception e) {
                return new a(e);
            } catch (CancellationException e2) {
                return !zIsCancelled ? new a(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(tmeVar)), e2)) : new ake(e2, false);
            } catch (ExecutionException e3) {
                return zIsCancelled ? new ake(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(tmeVar)), e3), false) : new a(e3.getCause());
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (zIsCancelled) {
            return new ake(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(tmeVar))), false);
        }
        return obj == null ? pke.d : obj;
    }

    public static void j(hne hneVar) {
        cke ckeVar = null;
        while (true) {
            hneVar.getClass();
            for (nke nkeVarH = pke.g.h(hneVar); nkeVarH != null; nkeVarH = nkeVarH.b) {
                Thread thread = nkeVarH.a;
                if (thread != null) {
                    nkeVarH.a = null;
                    LockSupport.unpark(thread);
                }
            }
            tme tmeVar = hneVar.X;
            if ((hneVar.a instanceof ake) & (tmeVar != null)) {
                Object obj = hneVar.a;
                tmeVar.cancel((obj instanceof ake) && ((ake) obj).a);
            }
            ScheduledFuture scheduledFuture = hneVar.Y;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            hneVar.X = null;
            hneVar.Y = null;
            cke ckeVar2 = ckeVar;
            cke ckeVarG = pke.g.g(hneVar);
            cke ckeVar3 = ckeVar2;
            while (ckeVarG != null) {
                cke ckeVar4 = ckeVarG.c;
                ckeVarG.c = ckeVar3;
                ckeVar3 = ckeVarG;
                ckeVarG = ckeVar4;
            }
            while (ckeVar3 != null) {
                Runnable runnable = ckeVar3.a;
                cke ckeVar5 = ckeVar3.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof bke) {
                    bke bkeVar = (bke) runnable;
                    hneVar = bkeVar.a;
                    if (hneVar.a != bkeVar) {
                        continue;
                    } else if (pke.g.l(hneVar, bkeVar, h(bkeVar.b))) {
                        ckeVar = ckeVar5;
                    }
                } else {
                    Executor executor = ckeVar3.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                ckeVar3 = ckeVar5;
            }
            return;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            pke.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", ch0.j("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // defpackage.tme
    public final void b(Runnable runnable, Executor executor) {
        cke ckeVar;
        cke ckeVar2 = cke.d;
        if (executor == null) {
            s16.u("Executor was null.");
            return;
        }
        if (!isDone() && (ckeVar = this.b) != ckeVar2) {
            cke ckeVar3 = new cke(runnable, executor);
            do {
                ckeVar3.c = ckeVar;
                if (pke.g.k(this, ckeVar, ckeVar3)) {
                    return;
                } else {
                    ckeVar = this.b;
                }
            } while (ckeVar != ckeVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ake akeVar;
        Object obj = this.a;
        if (!(obj instanceof bke) && !(obj == null)) {
            return false;
        }
        if (pke.f) {
            akeVar = new ake(new CancellationException("Future.cancel() was called."), z);
        } else {
            akeVar = z ? ake.c : ake.d;
            Objects.requireNonNull(akeVar);
        }
        boolean z2 = false;
        while (true) {
            if (pke.g.l(this, obj, akeVar)) {
                j(this);
                if (obj instanceof bke) {
                    tme tmeVar = ((bke) obj).b;
                    if (tmeVar instanceof hne) {
                        this = (hne) tmeVar;
                        obj = this.a;
                        if ((obj == null) | (obj instanceof bke)) {
                            z2 = true;
                        }
                    } else {
                        tmeVar.cancel(z);
                    }
                }
                return true;
            }
            obj = this.a;
            if (g(obj)) {
                return z2;
            }
        }
    }

    @Override // defpackage.pke
    public final Throwable d() {
        if (!(this instanceof hne)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof a) {
            return ((a) obj).a;
        }
        return null;
    }

    public final String f() {
        tme tmeVar = this.X;
        ScheduledFuture scheduledFuture = this.Y;
        if (tmeVar == null) {
            return null;
        }
        String strM = oe9.m("inputFuture=[", tmeVar.toString(), "]");
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                return strM + ", remaining delay=[" + delay + " ms]";
            }
        }
        return strM;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long j2;
        nke nkeVar = nke.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if ((obj != null) && g(obj)) {
            return e(obj);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            nke nkeVar2 = this.c;
            if (nkeVar2 != nkeVar) {
                nke nkeVar3 = new nke();
                while (true) {
                    lpf lpfVar = pke.g;
                    lpfVar.i(nkeVar3, nkeVar2);
                    if (lpfVar.m(this, nkeVar2, nkeVar3)) {
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                c(nkeVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        c(nkeVar3);
                        break;
                    }
                    long j4 = j3;
                    nkeVar2 = this.c;
                    if (nkeVar2 != nkeVar) {
                        j3 = j4;
                    }
                }
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.a;
            if ((obj4 != null) && g(obj4)) {
                return e(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strConcat = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < j2) {
            String strConcat2 = strConcat.concat(" (plus ");
            long j5 = -nanos;
            long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == j2 || nanos2 > 1000;
            if (jConvert > j2) {
                String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                if (z) {
                    strConcat3 = strConcat3.concat(",");
                }
                strConcat2 = strConcat3.concat(" ");
            }
            if (z) {
                strConcat2 = qq6.g(nanos2, strConcat2, " nanoseconds ");
            }
            strConcat = strConcat2.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(oe9.m(strConcat, " for ", string));
    }

    public final void i(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (ExecutionException e) {
                sb.append("FAILURE, cause=[");
                sb.append(e.getCause());
                sb.append("]");
                return;
            } catch (Exception e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        if (obj == null) {
            sb.append("null");
        } else if (obj == this) {
            sb.append("this future");
        } else {
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof ake;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.a;
        return (obj != null) & g(obj);
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (this.a instanceof ake) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof bke) {
                sb.append(", setFuture=[");
                tme tmeVar = ((bke) obj).b;
                try {
                    if (tmeVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(tmeVar);
                    }
                } catch (Throwable th) {
                    if ((th instanceof Error) && !(th instanceof StackOverflowError)) {
                        throw th;
                    }
                    sb.append("Exception thrown from implementation: ");
                    sb.append(th.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strConcat = f();
                    if (strConcat == null || strConcat.isEmpty()) {
                        strConcat = null;
                    }
                } catch (Throwable th2) {
                    if ((th2 instanceof Error) && !(th2 instanceof StackOverflowError)) {
                        throw th2;
                    }
                    strConcat = "Exception thrown from implementation: ".concat(String.valueOf(th2.getClass()));
                }
                if (strConcat != null) {
                    hh3.A(sb, ", info=[", strConcat, "]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                i(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        nke nkeVar = nke.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            nke nkeVar2 = this.c;
            if (nkeVar2 != nkeVar) {
                nke nkeVar3 = new nke();
                do {
                    lpf lpfVar = pke.g;
                    lpfVar.i(nkeVar3, nkeVar2);
                    if (lpfVar.m(this, nkeVar2, nkeVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                c(nkeVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    nkeVar2 = this.c;
                } while (nkeVar2 != nkeVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
