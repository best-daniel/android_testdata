package com.google.android.libraries.places.api.net.kotlin;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.model.CircularBounds;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.PhotoMetadata;
import com.google.android.libraries.places.api.model.Place;
import defpackage.axe;
import defpackage.b66;
import defpackage.bof;
import defpackage.crf;
import defpackage.d4e;
import defpackage.f0f;
import defpackage.flf;
import defpackage.gre;
import defpackage.gye;
import defpackage.hye;
import defpackage.ibf;
import defpackage.j8f;
import defpackage.jbf;
import defpackage.jf3;
import defpackage.jr6;
import defpackage.k8f;
import defpackage.m7e;
import defpackage.mwc;
import defpackage.nl9;
import defpackage.oq3;
import defpackage.pgf;
import defpackage.pi0;
import defpackage.pue;
import defpackage.pvc;
import defpackage.q1f;
import defpackage.q9d;
import defpackage.qj0;
import defpackage.qu6;
import defpackage.que;
import defpackage.r1f;
import defpackage.rj0;
import defpackage.s16;
import defpackage.sj0;
import defpackage.udf;
import defpackage.v4f;
import defpackage.v7f;
import defpackage.vx4;
import defpackage.x24;
import defpackage.y09;
import defpackage.zh3;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class PlacesClientKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object awaitFetchPlace(y09 y09Var, String str, List<? extends Place.Field> list, Function1 function1, jf3<? super d4e> jf3Var) throws Exception {
        que queVar;
        if (jf3Var instanceof que) {
            queVar = (que) jf3Var;
            int i = queVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                queVar.b = i - Integer.MIN_VALUE;
            } else {
                queVar = new que(jf3Var);
            }
        } else {
            queVar = new que(jf3Var);
        }
        Object objA = queVar.a;
        int i2 = queVar.b;
        if (i2 == 0) {
            mwc.g(objA);
            CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
            q9d q9dVarA = vx4.a(str, list);
            q9dVarA.d = cancellationTokenSource.getToken();
            function1.invoke(q9dVarA);
            Task taskD = ((f0f) y09Var).d(q9dVarA.a(), 3);
            taskD.getClass();
            queVar.b = 1;
            objA = v7f.a(taskD, cancellationTokenSource, queVar);
            zh3 zh3Var = zh3.a;
            if (objA == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @x24
    public static final Object awaitFetchResolvedPhotoUri(y09 y09Var, PhotoMetadata photoMetadata, Function1 function1, jf3<? super gre> jf3Var) throws Exception {
        hye hyeVar;
        if (jf3Var instanceof hye) {
            hyeVar = (hye) jf3Var;
            int i = hyeVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                hyeVar.b = i - Integer.MIN_VALUE;
            } else {
                hyeVar = new hye(jf3Var);
            }
        } else {
            hyeVar = new hye(jf3Var);
        }
        Object objA = hyeVar.a;
        int i2 = hyeVar.b;
        if (i2 == 0) {
            mwc.g(objA);
            CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
            pvc pvcVar = new pvc();
            if (photoMetadata == null) {
                s16.u("Null photoMetadata");
                return null;
            }
            pvcVar.b = photoMetadata;
            pvcVar.c = cancellationTokenSource.getToken();
            function1.invoke(pvcVar);
            Task taskC = ((f0f) y09Var).c(pvcVar.a(), 3);
            taskC.getClass();
            hyeVar.b = 1;
            objA = v7f.a(taskC, cancellationTokenSource, hyeVar);
            zh3 zh3Var = zh3.a;
            if (objA == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object awaitFindAutocompletePredictions(y09 y09Var, Function1 function1, jf3<? super gye> jf3Var) throws Exception {
        r1f r1fVar;
        if (jf3Var instanceof r1f) {
            r1fVar = (r1f) jf3Var;
            int i = r1fVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                r1fVar.b = i - Integer.MIN_VALUE;
            } else {
                r1fVar = new r1f(jf3Var);
            }
        } else {
            r1fVar = new r1f(jf3Var);
        }
        Object objA = r1fVar.a;
        int i2 = r1fVar.b;
        if (i2 == 0) {
            mwc.g(objA);
            CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
            pue pueVarA = pi0.a();
            pueVarA.k = cancellationTokenSource.getToken();
            function1.invoke(pueVarA);
            Task taskB = ((f0f) y09Var).b(pueVarA.a(), 3);
            taskB.getClass();
            r1fVar.b = 1;
            objA = v7f.a(taskB, cancellationTokenSource, r1fVar);
            zh3 zh3Var = zh3.a;
            if (objA == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object awaitIsOpen(y09 y09Var, Place place, Long l, jf3<? super j8f> jf3Var) throws Exception {
        k8f k8fVar;
        q1f q1fVar;
        if (jf3Var instanceof k8f) {
            k8fVar = (k8f) jf3Var;
            int i = k8fVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                k8fVar.b = i - Integer.MIN_VALUE;
            } else {
                k8fVar = new k8f(jf3Var);
            }
        } else {
            k8fVar = new k8f(jf3Var);
        }
        Object objA = k8fVar.a;
        int i2 = k8fVar.b;
        if (i2 == 0) {
            mwc.g(objA);
            CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
            place.getClass();
            if (l == null) {
                q1fVar = new q1f();
                q1fVar.a = place;
                q1fVar.c = System.currentTimeMillis();
                q1fVar.e = (byte) 1;
            } else {
                long jLongValue = l.longValue();
                q1fVar = new q1f();
                q1fVar.a = place;
                q1fVar.c = jLongValue;
                q1fVar.e = (byte) 1;
            }
            q1fVar.d = cancellationTokenSource.getToken();
            Task taskE = ((f0f) y09Var).e(q1fVar.a());
            taskE.getClass();
            k8fVar.b = 1;
            objA = v7f.a(taskE, cancellationTokenSource, k8fVar);
            zh3 zh3Var = zh3.a;
            if (objA == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object awaitSearchByText(y09 y09Var, String str, List<? extends Place.Field> list, Function1 function1, jf3<? super rj0> jf3Var) throws Exception {
        jbf jbfVar;
        List list2;
        List list3;
        String str2;
        if (jf3Var instanceof jbf) {
            jbfVar = (jbf) jf3Var;
            int i = jbfVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                jbfVar.b = i - Integer.MIN_VALUE;
            } else {
                jbfVar = new jbf(jf3Var);
            }
        } else {
            jbfVar = new jbf(jf3Var);
        }
        Object objA = jbfVar.a;
        int i2 = jbfVar.b;
        if (i2 == 0) {
            mwc.g(objA);
            CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
            ibf ibfVar = new ibf();
            ibfVar.f = (byte) (ibfVar.f | 1);
            if (list == null) {
                s16.u("Null placeFields");
                return null;
            }
            ibfVar.b = list;
            ibfVar.c = new ArrayList();
            if (str == null) {
                s16.u("Null textQuery");
                return null;
            }
            ibfVar.d = str;
            byte b = (byte) (((byte) (((byte) (ibfVar.f | 2)) | 4)) | 8);
            ibfVar.e = 1;
            ibfVar.f = (byte) (((byte) (b | 32)) | 16);
            ibfVar.a = cancellationTokenSource.getToken();
            function1.invoke(ibfVar);
            Double dValueOf = Double.valueOf(5.0d);
            Double dValueOf2 = Double.valueOf(1.0d);
            List list4 = ibfVar.b;
            if (list4 == null) {
                oq3.j("Property \"placeFields\" has not been set");
                return null;
            }
            b66 b66VarQ = b66.q(list4);
            if (b66VarQ == null) {
                s16.u("Null placeFields");
                return null;
            }
            ibfVar.b = b66VarQ;
            List list5 = ibfVar.c;
            if (list5 == null) {
                oq3.j("Property \"priceLevels\" has not been set");
                return null;
            }
            b66 b66VarQ2 = b66.q(list5);
            if (b66VarQ2 == null) {
                s16.u("Null priceLevels");
                return null;
            }
            ibfVar.c = b66VarQ2;
            if (!b66VarQ2.isEmpty()) {
                int size = b66VarQ2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = b66VarQ2.get(i3);
                    i3++;
                    Integer num = (Integer) obj;
                    crf.g(nl9.a(0, 4).b(num), "Price level must not be out of range of %s to %s, but was: %s.", dValueOf2, dValueOf, num);
                }
            }
            if (ibfVar.f != 63 || (list2 = ibfVar.b) == null || (list3 = ibfVar.c) == null || (str2 = ibfVar.d) == null) {
                StringBuilder sb = new StringBuilder();
                if ((ibfVar.f & 1) == 0) {
                    sb.append(" openNow");
                }
                if (ibfVar.b == null) {
                    sb.append(" placeFields");
                }
                if (ibfVar.c == null) {
                    sb.append(" priceLevels");
                }
                if ((ibfVar.f & 2) == 0) {
                    sb.append(" strictTypeFiltering");
                }
                if (ibfVar.d == null) {
                    sb.append(" textQuery");
                }
                if ((ibfVar.f & 4) == 0) {
                    sb.append(" routingSummariesIncluded");
                }
                if ((ibfVar.f & 8) == 0) {
                    sb.append(" pureServiceAreaBusinessesIncluded");
                }
                if ((ibfVar.f & 16) == 0) {
                    sb.append(" searchUriIncluded");
                }
                if ((ibfVar.f & 32) == 0) {
                    sb.append(" requestPageIndex");
                }
                oq3.j("Missing required properties:".concat(sb.toString()));
                return null;
            }
            qj0 qj0Var = new qj0(ibfVar.a, list2, list3, str2, ibfVar.e);
            f0f f0fVar = (f0f) y09Var;
            f0fVar.getClass();
            try {
                Task taskContinueWithTask = f0fVar.b.c(qj0Var).continueWith(new m7e(f0fVar, qj0Var, new axe(), 9)).continueWithTask(jr6.a);
                taskContinueWithTask.getClass();
                jbfVar.b = 1;
                objA = v7f.a(taskContinueWithTask, cancellationTokenSource, jbfVar);
                zh3 zh3Var = zh3.a;
                if (objA == zh3Var) {
                    return zh3Var;
                }
            } catch (Error | RuntimeException e) {
                pgf.b(e);
                throw e;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static final Object awaitSearchNearby(y09 y09Var, LocationRestriction locationRestriction, List<? extends Place.Field> list, Function1 function1, jf3<? super bof> jf3Var) throws Exception {
        udf udfVar;
        LocationRestriction locationRestriction2;
        List list2;
        if (jf3Var instanceof udf) {
            udfVar = (udf) jf3Var;
            int i = udfVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                udfVar.b = i - Integer.MIN_VALUE;
            } else {
                udfVar = new udf(jf3Var);
            }
        } else {
            udfVar = new udf(jf3Var);
        }
        Object objA = udfVar.a;
        int i2 = udfVar.b;
        if (i2 == 0) {
            mwc.g(objA);
            CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
            flf flfVar = new flf();
            if (locationRestriction == null) {
                s16.u("Null locationRestriction");
                return null;
            }
            flfVar.e = locationRestriction;
            if (list == null) {
                s16.u("Null placeFields");
                return null;
            }
            flfVar.f = list;
            flfVar.h = (byte) 1;
            flfVar.g = cancellationTokenSource.getToken();
            function1.invoke(flfVar);
            List list3 = flfVar.f;
            if (list3 == null) {
                oq3.j("Property \"placeFields\" has not been set");
                return null;
            }
            LocationRestriction locationRestriction3 = flfVar.e;
            if (locationRestriction3 == null) {
                oq3.j("Property \"locationRestriction\" has not been set");
                return null;
            }
            b66 b66Var = flfVar.a;
            b66 b66Var2 = flfVar.b;
            b66 b66Var3 = flfVar.c;
            b66 b66Var4 = flfVar.d;
            crf.c("LocationRestriction must be of type CircularBounds.", locationRestriction3 instanceof CircularBounds);
            b66 b66VarQ = b66.q(list3);
            if (b66VarQ == null) {
                s16.u("Null placeFields");
                return null;
            }
            flfVar.f = b66VarQ;
            if (b66Var != null) {
                flfVar.a = b66.q(b66Var);
            }
            if (b66Var2 != null) {
                flfVar.b = b66.q(b66Var2);
            }
            if (b66Var3 != null) {
                flfVar.c = b66.q(b66Var3);
            }
            if (b66Var4 != null) {
                flfVar.d = b66.q(b66Var4);
            }
            if (flfVar.h != 1 || (locationRestriction2 = flfVar.e) == null || (list2 = flfVar.f) == null) {
                StringBuilder sb = new StringBuilder();
                if (flfVar.e == null) {
                    sb.append(" locationRestriction");
                }
                if (flfVar.f == null) {
                    sb.append(" placeFields");
                }
                if (flfVar.h == 0) {
                    sb.append(" routingSummariesIncluded");
                }
                oq3.j("Missing required properties:".concat(sb.toString()));
                return null;
            }
            sj0 sj0Var = new sj0(flfVar.a, flfVar.b, flfVar.c, flfVar.d, locationRestriction2, list2, flfVar.g);
            f0f f0fVar = (f0f) y09Var;
            f0fVar.getClass();
            try {
                Task taskContinueWithTask = f0fVar.b.h(sj0Var).continueWith(new m7e(f0fVar, sj0Var, new axe(), 10)).continueWithTask(qu6.c);
                taskContinueWithTask.getClass();
                udfVar.b = 1;
                objA = v7f.a(taskContinueWithTask, cancellationTokenSource, udfVar);
                zh3 zh3Var = zh3.a;
                if (objA == zh3Var) {
                    return zh3Var;
                }
            } catch (Error | RuntimeException e) {
                pgf.b(e);
                throw e;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object awaitIsOpen(y09 y09Var, String str, Long l, jf3<? super j8f> jf3Var) throws Exception {
        v4f v4fVar;
        q1f q1fVar;
        if (jf3Var instanceof v4f) {
            v4fVar = (v4f) jf3Var;
            int i = v4fVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                v4fVar.b = i - Integer.MIN_VALUE;
            } else {
                v4fVar = new v4f(jf3Var);
            }
        } else {
            v4fVar = new v4f(jf3Var);
        }
        Object objA = v4fVar.a;
        int i2 = v4fVar.b;
        if (i2 == 0) {
            mwc.g(objA);
            CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
            str.getClass();
            if (l == null) {
                q1fVar = new q1f();
                q1fVar.b = str;
                q1fVar.c = System.currentTimeMillis();
                q1fVar.e = (byte) 1;
            } else {
                long jLongValue = l.longValue();
                q1fVar = new q1f();
                q1fVar.b = str;
                q1fVar.c = jLongValue;
                q1fVar.e = (byte) 1;
            }
            q1fVar.d = cancellationTokenSource.getToken();
            Task taskE = ((f0f) y09Var).e(q1fVar.a());
            taskE.getClass();
            v4fVar.b = 1;
            objA = v7f.a(taskE, cancellationTokenSource, v4fVar);
            zh3 zh3Var = zh3.a;
            if (objA == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objA);
        }
        objA.getClass();
        return objA;
    }
}
