package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b8f {
    public final mff a;
    public final lvd b;
    public final nh5 c;
    public final kff d;
    public final n9f e;
    public final gaf f;
    public final aj0 g;
    public final aqd h;
    public final f0e i;
    public final mff j;

    public b8f(mff mffVar, mff mffVar2, q5e q5eVar, kff kffVar, n9f n9fVar, qu6 qu6Var, nh5 nh5Var, gaf gafVar, aj0 aj0Var, aqd aqdVar, f0e f0eVar) {
        this.j = mffVar;
        this.a = mffVar2;
        this.b = new lvd(q5eVar, u1e.h.a(qje.b, pje.a));
        this.c = nh5Var;
        this.d = kffVar;
        this.e = n9fVar;
        this.f = gafVar;
        this.g = aj0Var;
        this.h = aqdVar;
        this.i = f0eVar;
    }

    public final p56 a() {
        crf.o("ApiConfig must be initialized.", this.j.d());
        return he9.c(dle.a);
    }

    public final s2 b(final int i, final String str, p56 p56Var, f0e f0eVar) {
        n74 n74Var = n74.a;
        if (i != 4) {
            return m4.p(p56Var, new xa5() { // from class: n6f
                @Override // defpackage.xa5
                public final /* synthetic */ Object apply(Object obj) {
                    return this.a.j(i, str, (dle) obj, null);
                }
            }, n74Var);
        }
        try {
            final n67 n67VarK = k(f0eVar);
            return m4.q(p56Var, new o70() { // from class: r6f
                @Override // defpackage.o70
                public final n67 apply(Object obj) {
                    final dle dleVar = (dle) obj;
                    final b8f b8fVar = this.a;
                    final int i2 = i;
                    final String str2 = str;
                    return m4.p(n67VarK, new xa5() { // from class: y6f
                        @Override // defpackage.xa5
                        public final Object apply(Object obj2) {
                            String str3 = (String) obj2;
                            str3.getClass();
                            return b8fVar.j(i2, str2, dleVar, str3);
                        }
                    }, n74.a);
                }
            }, n74Var);
        } catch (RuntimeException e) {
            m56 m56Var = new m56();
            m56Var.n(e);
            return m56Var;
        }
    }

    public final Task c(qj0 qj0Var) {
        List list = qj0Var.b;
        if (list.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Place fields must not be empty.", null, null)));
        }
        if (qj0Var.d.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Text query must not be an empty string.", null, null)));
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList = new ArrayList();
        arrayList.add(k2f.a);
        String strP = qu6.p(v9f.a(list), true, arrayList);
        p56 p56VarA = a();
        k4 k4VarQ = m4.q(b(3, strP, p56VarA, this.i), new b4f(this, qj0Var, 5), n74.a);
        CancellationToken cancellationToken = qj0Var.a;
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(new r0d(k4VarQ, 11));
        }
        return kqf.c(k4VarQ).onSuccessTask(new m7e(15, this, qj0Var)).continueWithTask(new n5f(this, qj0Var, jElapsedRealtime, p56VarA, 0));
    }

    public final Task d(pi0 pi0Var, int i) {
        String str = pi0Var.a;
        if (str == null) {
            return Tasks.forException(new ApiException(new Status(9012, "Query must not be null.", null, null)));
        }
        if (TextUtils.isEmpty(str.trim())) {
            f45 f45Var = b66.b;
            return Tasks.forResult(new gye(b66.q(up9.e)));
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        p56 p56VarA = a();
        k4 k4VarQ = m4.q(b(i, "", p56VarA, this.i), new b4f(this, pi0Var, 3), n74.a);
        CancellationToken cancellationToken = pi0Var.k;
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(new k4f(k4VarQ, 1));
        }
        return kqf.c(k4VarQ).onSuccessTask(new vm6(23)).continueWithTask(new i4f(this, jElapsedRealtime, i, p56VarA, 2));
    }

    public final Task e(hhf hhfVar) {
        if (hhfVar.a.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Place resource name must not be empty.", null, null)));
        }
        return kqf.c(m4.q(b(4, "", he9.c(dle.a), this.i), new b4f(this, hhfVar, 4), n74.a)).onSuccessTask(new oo6(23)).continueWithTask(new k6f(this, hhfVar, SystemClock.elapsedRealtime(), 1));
    }

    public final Task f(ymd ymdVar, int i) {
        if (ymdVar.a.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Place id must not be an empty string.", null, null)));
        }
        List list = ymdVar.b;
        if (list.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Place fields must not be empty.", null, null)));
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList = new ArrayList(v9f.a(list));
        arrayList.add("attributions");
        String strP = qu6.p(arrayList, false, new ArrayList());
        p56 p56VarA = a();
        k4 k4VarQ = m4.q(b(i, strP, p56VarA, this.i), new b4f(this, ymdVar, 0), n74.a);
        CancellationToken cancellationToken = ymdVar.d;
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(new k4f(k4VarQ, 0));
        }
        return kqf.c(k4VarQ).onSuccessTask(new r0d(this, 10)).continueWithTask(new i4f(this, jElapsedRealtime, i, p56VarA, 0));
    }

    public final Task g(ioe ioeVar, int i) {
        aj0 aj0Var = this.g;
        if (i == 4 && ((f0e) aj0Var.g) == null) {
            return Tasks.forException(new ApiException(new Status(9012, "Get Photo Media for Places UI Kit but widget type is null", null, null)));
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        p56 p56VarA = a();
        k4 k4VarQ = m4.q(b(i, "", p56VarA, (f0e) aj0Var.g), new mve(ioeVar, 2), n74.a);
        CancellationToken cancellationToken = ioeVar.d;
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(new wtc(k4VarQ, 15));
        }
        return kqf.c(k4VarQ).onSuccessTask(tm6.c).continueWithTask(new i4f(this, jElapsedRealtime, i, p56VarA, 1));
    }

    public final Task h(sj0 sj0Var) {
        List list = sj0Var.f;
        if (list.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Place fields must not be empty.", null, null)));
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strP = qu6.p(v9f.a(list), true, new ArrayList());
        p56 p56VarA = a();
        k4 k4VarQ = m4.q(b(3, strP, p56VarA, this.i), new b4f(this, sj0Var, 1), n74.a);
        CancellationToken cancellationToken = sj0Var.g;
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(new jcc(k4VarQ, 17));
        }
        return kqf.c(k4VarQ).onSuccessTask(new lpc(this, sj0Var)).continueWithTask(new n5f(this, sj0Var, jElapsedRealtime, p56VarA, 1));
    }

    public final Task i(pqf pqfVar) {
        return kqf.c(m4.q(b(4, "", he9.c(dle.a), this.i), new b4f(this, pqfVar, 2), n74.a)).onSuccessTask(new um6(23)).continueWithTask(new k6f(this, pqfVar, SystemClock.elapsedRealtime(), 0));
    }

    public final lvd j(int i, String str, dle dleVar, String str2) {
        y5e y5eVar;
        nh5 nh5Var = this.c;
        if (i == 4) {
            str2.getClass();
            y5eVar = new y5e();
            s5e s5eVar = y5e.d;
            BitSet bitSet = v5e.c;
            y5eVar.b(new t5e("Authorization", s5eVar), "Bearer ".concat(str2));
            if (!str.isEmpty()) {
                y5eVar.b(new t5e("X-Goog-FieldMask", s5eVar), str);
            }
            nh5Var.j(y5eVar);
        } else {
            String strA = this.j.a();
            y5e y5eVar2 = new y5e();
            s5e s5eVar2 = y5e.d;
            BitSet bitSet2 = v5e.c;
            y5eVar2.b(new t5e("X-Goog-Api-Key", s5eVar2), strA);
            nh5Var.j(y5eVar2);
            if (!str.isEmpty()) {
                y5eVar2.b(new t5e("X-Goog-FieldMask", s5eVar2), str);
            }
            y5eVar = y5eVar2;
        }
        aqd aqdVar = new aqd(y5eVar, 1);
        dleVar.getClass();
        aqd aqdVar2 = new aqd(new y5e(), 1);
        up9 up9VarU = b66.u(mte.a);
        up9VarU.getClass();
        jrd jrdVarQ = nrd.q();
        jrdVarQ.getClass();
        f45 f45VarListIterator = up9VarU.listIterator(0);
        while (f45VarListIterator.hasNext()) {
            if (((mte) f45VarListIterator.next()).ordinal() != 0) {
                x21.d();
                return null;
            }
            Collections.unmodifiableList(((nrd) jrdVarQ.b).p()).getClass();
            gfc.d(0, ik0.e);
            HashSet hashSet = ete.a;
            hashSet.getClass();
            jrdVarQ.i();
            ((nrd) jrdVarQ.b).r(hashSet);
        }
        nrd nrdVar = (nrd) jrdVarQ.d();
        y5e y5eVar3 = new y5e();
        s5e s5eVar3 = y5e.d;
        BitSet bitSet3 = v5e.c;
        y5eVar3.b(new t5e("x-goog-gmp-client-signals", s5eVar3), Base64.getEncoder().encodeToString(nrdVar.a()));
        aqd[] aqdVarArr = {aqdVar, aqdVar2, new aqd(y5eVar3, 1), this.h};
        lvd lvdVar = this.b;
        v1e z1eVar = (v1e) lvdVar.a;
        List listAsList = Arrays.asList(aqdVarArr);
        crf.l(z1eVar, "channel");
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            z1eVar = new z1e(z1eVar, (aqd) it.next());
        }
        return new lvd(z1eVar, (u1e) lvdVar.b);
    }

    public final n67 k(final f0e f0eVar) {
        String str;
        final aj0 aj0Var = this.g;
        gaf gafVar = (gaf) aj0Var.d;
        char c = 1;
        n74 n74Var = n74.a;
        f0e f0eVar2 = f0e.PLACE_AUTOCOMPLETE;
        if (f0eVar == f0eVar2) {
            f0eVar.getClass();
            if (f0eVar != f0eVar2) {
                oq3.n("Only Autocomplete widget should call getOrRefreshToken()");
                return null;
            }
            f0e f0eVar3 = (f0e) aj0Var.g;
            if (f0eVar3 != null && f0eVar3 != f0eVar) {
                oq3.n(ch0.j("Token type ", f0eVar3.name(), " does not match requested type ", f0eVar.name()));
                return null;
            }
            Long l = (Long) aj0Var.b;
            if (!(l != null ? Instant.ofEpochSecond(l.longValue()).isBefore(Instant.now()) : true) && (str = (String) aj0Var.a) != null) {
                return he9.c(str);
            }
            n67 n67VarA = gafVar.a();
            int i = e45.X;
            final int i2 = 0;
            return m4.p(m4.q(n67VarA instanceof e45 ? (e45) n67VarA : new n75(n67VarA), new o70() { // from class: uaf
                @Override // defpackage.o70
                public final /* synthetic */ n67 apply(Object obj) {
                    int i3 = i2;
                    f0e f0eVar4 = f0eVar;
                    aj0 aj0Var2 = aj0Var;
                    String str2 = (String) obj;
                    switch (i3) {
                        case 0:
                            break;
                    }
                    return aj0Var2.e(str2, f0eVar4);
                }
            }, n74Var), ste.b, n74Var);
        }
        f0eVar.getClass();
        if (f0eVar == f0eVar2) {
            oq3.n("Autocomplete widget should call getOrRefreshToken()");
            return null;
        }
        if (((String) aj0Var.a) != null) {
            Long l2 = (Long) aj0Var.b;
            if (l2 == null ? true : Instant.ofEpochSecond(l2.longValue()).isBefore(Instant.now())) {
                oq3.j("Token is expired");
                return null;
            }
        }
        f0e f0eVar4 = (f0e) aj0Var.g;
        if (f0eVar4 != null && f0eVar4 != f0eVar) {
            oq3.n(ch0.j("Token type ", f0eVar4.name(), " does not match requested type ", f0eVar.name()));
            return null;
        }
        String str2 = (String) aj0Var.a;
        if (str2 != null) {
            return he9.c(str2);
        }
        n67 n67VarA2 = gafVar.a();
        int i3 = e45.X;
        e45 n75Var = n67VarA2 instanceof e45 ? (e45) n67VarA2 : new n75(n67VarA2);
        final char c2 = c == true ? 1 : 0;
        return m4.p(m4.q(n75Var, new o70() { // from class: uaf
            @Override // defpackage.o70
            public final /* synthetic */ n67 apply(Object obj) {
                int i4 = c2;
                f0e f0eVar5 = f0eVar;
                aj0 aj0Var2 = aj0Var;
                String str3 = (String) obj;
                switch (i4) {
                    case 0:
                        break;
                }
                return aj0Var2.e(str3, f0eVar5);
            }
        }, n74Var), ste.c, n74Var);
    }
}
