package defpackage;

import android.content.Context;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.transformer.ExportException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class crc implements pqc {
    public final qqc a;
    public final Object b = new Object();
    public final uyb c;
    public final boolean d;
    public final long e;
    public int f;
    public int g;
    public final /* synthetic */ drc h;

    public crc(drc drcVar, Context context, f7b f7bVar, tv2 tv2Var, gj4 gj4Var, List list, uyb uybVar, long j, boolean z) {
        this.h = drcVar;
        this.c = uybVar;
        this.d = z;
        this.e = j;
        qqc qqcVarA = f7bVar.a(context, tv2Var, this, n74.a, j, z);
        this.a = qqcVarA;
        qqcVarA.g(list);
        qqcVarA.h(gj4Var);
    }

    @Override // defpackage.pqc
    public final void a(VideoFrameProcessingException videoFrameProcessingException) {
        this.c.accept(new ExportException("Video frame processing error", videoFrameProcessingException, 5001, 0));
    }

    @Override // defpackage.pqc
    public final void b(int i, int i2) {
        atb atbVarA;
        try {
            atbVarA = this.h.f.a(i, i2);
        } catch (ExportException e) {
            this.c.accept(e);
            atbVarA = null;
        }
        this.a.n(atbVarA);
    }

    @Override // defpackage.pqc
    public final void c(long j, boolean z) {
        if (this.d) {
            return;
        }
        synchronized (this.b) {
            this.g++;
        }
        f();
    }

    @Override // defpackage.pqc
    public final void e(long j) {
        this.h.h = j;
        try {
            this.h.f.b();
        } catch (ExportException e) {
            this.c.accept(e);
        }
    }

    public final void f() {
        boolean z;
        int i;
        synchronized (this.b) {
            try {
                int i2 = this.g;
                if (i2 <= 0 || (i = this.f) >= -1) {
                    z = false;
                } else {
                    z = true;
                    this.f = i + 1;
                    this.g = i2 - 1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.a.k(-3L);
        }
    }
}
