package defpackage;

import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.engine.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class chb implements xo3, wo3 {
    public final vq3 a;
    public final a b;
    public volatile int c;
    public volatile lo3 d;
    public volatile Object e;
    public volatile j08 f;
    public volatile mo3 g;

    public chb(vq3 vq3Var, a aVar) {
        this.a = vq3Var;
        this.b = aVar;
    }

    @Override // defpackage.wo3
    public final void a(rq6 rq6Var, Object obj, vo3 vo3Var, int i, rq6 rq6Var2) {
        this.b.a(rq6Var, obj, vo3Var, this.f.c.e(), rq6Var);
    }

    @Override // defpackage.wo3
    public final void b(rq6 rq6Var, Exception exc, vo3 vo3Var, int i) {
        this.b.b(rq6Var, exc, vo3Var, this.f.c.e());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    @Override // defpackage.xo3
    public final boolean c() {
        boolean z;
        if (this.e == null) {
            if (this.d != null) {
            }
            this.d = null;
            this.f = null;
            z = false;
            while (!z) {
                ArrayList arrayListB = this.a.b();
                int i = this.c;
                this.c = i + 1;
                this.f = (j08) arrayListB.get(i);
                if (this.f == null) {
                }
            }
            return z;
        }
        Object obj = this.e;
        this.e = null;
        try {
            if (d(obj)) {
                if (this.d != null || !this.d.c()) {
                    this.d = null;
                    this.f = null;
                    z = false;
                    while (!z && this.c < this.a.b().size()) {
                        ArrayList arrayListB2 = this.a.b();
                        int i2 = this.c;
                        this.c = i2 + 1;
                        this.f = (j08) arrayListB2.get(i2);
                        if (this.f == null && (this.a.p.a(this.f.c.e()) || this.a.c(this.f.c.a()) != null)) {
                            this.f.c.c(this.a.o, new zw9(this, this.f, false, 15));
                            z = true;
                        }
                    }
                    return z;
                }
            }
        } catch (IOException e) {
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e);
            }
        }
        return true;
    }

    @Override // defpackage.xo3
    public final void cancel() {
        j08 j08Var = this.f;
        if (j08Var != null) {
            j08Var.c.cancel();
        }
    }

    public final boolean d(Object obj) throws Throwable {
        Throwable th;
        int i = di7.b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        boolean z = false;
        try {
            ep3 ep3VarG = this.a.c.a().g(obj);
            Object objD = ep3VarG.d();
            nn4 nn4VarD = this.a.d(objD);
            zr2 zr2Var = new zr2(7, nn4VarD, objD, this.a.i);
            rq6 rq6Var = this.f.a;
            vq3 vq3Var = this.a;
            mo3 mo3Var = new mo3(rq6Var, vq3Var.n);
            a84 a84VarA = vq3Var.h.a();
            a84VarA.j(mo3Var, zr2Var);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + mo3Var + ", data: " + obj + ", encoder: " + nn4VarD + ", duration: " + di7.a(jElapsedRealtimeNanos));
            }
            if (a84VarA.e(mo3Var) != null) {
                this.g = mo3Var;
                this.d = new lo3(Collections.singletonList(this.f.a), this.a, this);
                this.f.c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.g + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.b.a(this.f.a, ep3VarG.d(), this.f.c, this.f.c.e(), this.f.a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z = true;
                if (z) {
                    throw th;
                }
                this.f.c.b();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
