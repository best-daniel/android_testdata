package defpackage;

import android.os.Looper;
import java.io.File;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dp4 implements sf5 {
    public volatile Object a;
    public final Object b;

    public dp4(Looper looper, Object obj, String str) {
        this.b = new dn5(looper);
        brf.e(str);
        this.a = new p67(obj, str);
    }

    public a84 a() {
        if (((a84) this.a) == null) {
            synchronized (this) {
                try {
                    if (((a84) this.a) == null) {
                        File cacheDir = ((nh5) ((o26) this.b).b).b.getCacheDir();
                        hxa hxaVar = null;
                        File file = cacheDir == null ? null : new File(cacheDir, "image_manager_disk_cache");
                        if (file != null && (file.isDirectory() || file.mkdirs())) {
                            hxaVar = new hxa(file);
                        }
                        this.a = hxaVar;
                    }
                    if (((a84) this.a) == null) {
                        this.a = new mm5();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (a84) this.a;
    }

    public void b(q67 q67Var) {
        ((Executor) this.b).execute(new zle(10, this, q67Var));
    }

    @Override // defpackage.sf5
    public Object get() {
        if (this.a == null) {
            synchronized (this) {
                try {
                    if (this.a == null) {
                        Object obj = ((sf5) this.b).get();
                        arf.c(obj, "Argument must not be null");
                        this.a = obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.a;
    }

    public /* synthetic */ dp4(Object obj) {
        this.b = obj;
    }

    public dp4(ime imeVar) {
        this.b = dre.a;
        brf.e("GetCurrentLocation");
        this.a = new p67(imeVar, "GetCurrentLocation");
    }
}
