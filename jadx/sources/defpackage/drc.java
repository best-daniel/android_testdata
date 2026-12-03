package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.b;
import androidx.media3.transformer.ExportException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class drc extends v8a {
    public final crc e;
    public final upc f;
    public final gr3 g;
    public volatile long h;
    public long i;
    public boolean j;

    public drc(Context context, b bVar, mcc mccVar, gj4 gj4Var, List list, hx3 hx3Var, yt2 yt2Var, t78 t78Var, uyb uybVar, v7 v7Var, long j, boolean z, b66 b66Var, LogSessionId logSessionId) throws ExportException {
        tv2 tv2Var;
        super(bVar, t78Var);
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        tv2 tv2Var2 = bVar.H;
        tv2Var2.getClass();
        if (Objects.equals(bVar.p, "image/jpeg_r") && tv2Var2.c == 2) {
            tv2Var = new tv2(6, 1, 7, null, -1, -1);
        } else {
            int i = tv2Var2.c;
            tv2Var = (i == 2 || i == 10) ? tv2.h : tv2Var2;
        }
        e75 e75VarA = bVar.a();
        e75VarA.G = tv2Var;
        upc upcVar = new upc(yt2Var, new b(e75VarA), b66Var, ((n66) t78Var.b.a).a(2), mccVar, v7Var, logSessionId);
        this.f = upcVar;
        this.g = new gr3(0);
        if (upcVar.h == 2 && tv2.h(tv2Var2)) {
            tv2Var = tv2.h;
        }
        try {
            crc crcVar = new crc(this, context, z ? new f7b(hx3Var, 1) : new f7b(hx3Var, 0), tv2Var, gj4Var, list, uybVar, j, true);
            this.e = crcVar;
            crcVar.a.b();
        } catch (VideoFrameProcessingException e) {
            throw new ExportException("Video frame processing error", e, 5001, 0);
        }
    }

    @Override // defpackage.v8a
    public final wh5 i(jj4 jj4Var, b bVar, int i) throws ExportException {
        try {
            crc crcVar = this.e;
            qqc qqcVar = crcVar.a;
            qqcVar.i(i);
            return new spc(qqcVar, i, crcVar.e);
        } catch (VideoFrameProcessingException e) {
            throw new ExportException("Video frame processing error", e, 5001, 0);
        }
    }

    @Override // defpackage.v8a
    public final gr3 j() {
        gr3 gr3Var = this.g;
        upc upcVar = this.f;
        MediaCodec.BufferInfo bufferInfo = null;
        gr3Var.e = upcVar.k != null ? upcVar.k.c() : null;
        if (this.g.e == null) {
            return null;
        }
        upc upcVar2 = this.f;
        if (upcVar2.k != null) {
            ks3 ks3Var = upcVar2.k;
            if (ks3Var.f(false)) {
                bufferInfo = ks3Var.a;
            }
        }
        bufferInfo.getClass();
        if (bufferInfo.presentationTimeUs == 0 && this.e.a.m() == this.j && this.h != -9223372036854775807L && bufferInfo.size > 0) {
            bufferInfo.presentationTimeUs = this.h;
        }
        gr3 gr3Var2 = this.g;
        long j = bufferInfo.presentationTimeUs;
        gr3Var2.g = j;
        gr3Var2.b = bufferInfo.flags;
        this.i = j;
        return gr3Var2;
    }

    @Override // defpackage.v8a
    public final b k() throws ExportException {
        upc upcVar = this.f;
        if (upcVar.k == null) {
            return null;
        }
        ks3 ks3Var = upcVar.k;
        ks3Var.f(false);
        b bVar = ks3Var.j;
        if (bVar == null || upcVar.l == 0) {
            return bVar;
        }
        e75 e75VarA = bVar.a();
        e75VarA.B = upcVar.l;
        return new b(e75VarA);
    }

    @Override // defpackage.v8a
    public final boolean l() {
        boolean z;
        upc upcVar = this.f;
        if (upcVar.k == null || !upcVar.k.d()) {
            crc crcVar = this.e;
            if (crcVar.d) {
                z = false;
            } else {
                boolean z2 = crcVar.h.h != -9223372036854775807L;
                synchronized (crcVar.b) {
                    z = crcVar.f == 0 && z2;
                }
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.v8a
    public final void n() {
        this.e.a.release();
        upc upcVar = this.f;
        if (upcVar.k != null) {
            upcVar.k.h();
        }
        upcVar.m = true;
    }

    @Override // defpackage.v8a
    public final void o() throws ExportException {
        if (this.i == 0) {
            this.j = true;
        }
        upc upcVar = this.f;
        if (upcVar.k != null) {
            upcVar.k.i();
        }
        crc crcVar = this.e;
        if (crcVar.d) {
            return;
        }
        synchronized (crcVar.b) {
            crf.q(crcVar.f > 0);
            crcVar.f--;
        }
        crcVar.f();
    }
}
