package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gbf extends tpf {
    @Override // defpackage.tpf
    public final void e(bef befVar, bef befVar2) {
        befVar.b = befVar2;
    }

    @Override // defpackage.tpf
    public final void f(bef befVar, Thread thread) {
        befVar.a = thread;
    }

    @Override // defpackage.tpf
    public final boolean g(qhf qhfVar, fye fyeVar, fye fyeVar2) {
        synchronized (qhfVar) {
            try {
                if (qhfVar.b != fyeVar) {
                    return false;
                }
                qhfVar.b = fyeVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.tpf
    public final boolean h(qhf qhfVar, Object obj, Object obj2) {
        synchronized (qhfVar) {
            try {
                if (qhfVar.a != obj) {
                    return false;
                }
                qhfVar.a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.tpf
    public final boolean i(qhf qhfVar, bef befVar, bef befVar2) {
        synchronized (qhfVar) {
            try {
                if (qhfVar.c != befVar) {
                    return false;
                }
                qhfVar.c = befVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
