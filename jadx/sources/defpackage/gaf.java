package defpackage;

import android.content.Context;
import java.time.Instant;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gaf {
    public final Context a;
    public final h0e b;
    public final ScheduledExecutorService c = Executors.newSingleThreadScheduledExecutor();
    public Long d;
    public uzd e;
    public String f;

    public gaf(Context context, q5e q5eVar) {
        this.a = context;
        this.b = new h0e(q5eVar, u1e.h.a(qje.b, pje.a));
    }

    public final n67 a() {
        uzd uzdVar = this.e;
        if (uzdVar == null || uzdVar.p() < Instant.now().getEpochSecond()) {
            return m4.p(b(), new zte(this, 2), n74.a);
        }
        String str = this.f;
        if (str != null) {
            return he9.c(str);
        }
        oq3.j("Signature not generated.");
        return null;
    }

    public final oje b() {
        Context context = this.a;
        j0e j0eVarP = k0e.p();
        String packageName = context.getPackageName();
        j0eVarP.i();
        ((k0e) j0eVarP.b).r(packageName);
        k0e k0eVar = (k0e) j0eVarP.d();
        h0e h0eVar = this.b;
        v1e v1eVar = (v1e) h0eVar.a;
        z71 z71VarA = i0e.a;
        if (z71VarA == null) {
            synchronized (i0e.class) {
                try {
                    z71VarA = i0e.a;
                    if (z71VarA == null) {
                        z5e z5eVarJ = z71.j();
                        z5eVarJ.c = a6e.a;
                        z5eVarJ.d = z71.i("google.internal.maps.gmpsdksbackend.v1.GmpSdksBackendService", "InitMapsJwt");
                        z5eVarJ.e = true;
                        k0e k0eVarQ = k0e.q();
                        dyd dydVar = jje.a;
                        z5eVarJ.a = new ije(k0eVarQ);
                        z5eVarJ.b = new ije(l0e.r());
                        z71VarA = z5eVarJ.a();
                        i0e.a = z71VarA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        oje ojeVarA = qje.a(v1eVar.d(z71VarA, (u1e) h0eVar.b), k0eVar);
        jcc jccVar = new jcc(this, 18);
        ojeVarA.a(new zle(3, ojeVarA, jccVar), n74.a);
        return ojeVarA;
    }
}
