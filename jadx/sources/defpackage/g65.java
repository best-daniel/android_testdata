package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g65 implements el4 {
    public final Context a;
    public final f65 b;
    public final Object c = new Object();
    public Handler d;
    public ThreadPoolExecutor e;
    public ThreadPoolExecutor f;
    public tpf g;

    public g65(Context context, f65 f65Var) {
        frf.d(context, "Context cannot be null");
        this.a = context.getApplicationContext();
        this.b = f65Var;
    }

    public final void a() {
        synchronized (this.c) {
            try {
                this.g = null;
                Handler handler = this.d;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.d = null;
                ThreadPoolExecutor threadPoolExecutor = this.f;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.e = null;
                this.f = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.el4
    public final void b(tpf tpfVar) {
        synchronized (this.c) {
            this.g = tpfVar;
        }
        synchronized (this.c) {
            try {
                if (this.g == null) {
                    return;
                }
                ThreadPoolExecutor threadPoolExecutor = this.e;
                if (threadPoolExecutor == null) {
                    ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new m63("emojiCompat", 0));
                    threadPoolExecutor2.allowCoreThreadTimeOut(true);
                    this.f = threadPoolExecutor2;
                    this.e = threadPoolExecutor2;
                    threadPoolExecutor = threadPoolExecutor2;
                }
                threadPoolExecutor.execute(new hw3(this, 18));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final z65 c() {
        try {
            Context context = this.a;
            Object[] objArr = {this.b};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            y65 y65VarA = e65.a(context, Collections.unmodifiableList(arrayList));
            int i = y65VarA.a;
            if (i != 0) {
                ms4.h(qq6.f(i, "fetchFonts failed (", ")"));
                return null;
            }
            z65[] z65VarArr = (z65[]) y65VarA.b.get(0);
            if (z65VarArr != null && z65VarArr.length != 0) {
                return z65VarArr[0];
            }
            ms4.h("fetchFonts failed (empty result)");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            lb8.p("provider not found", e);
            return null;
        }
    }
}
