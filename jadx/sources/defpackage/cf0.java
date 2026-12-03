package defpackage;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import androidx.media3.common.b;
import androidx.media3.transformer.ExportException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cf0 extends v8a {
    public final ks3 e;
    public final qe0 f;
    public final gr3 g;
    public final gr3 h;
    public final ae0 i;
    public final ce0 j;
    public final b k;
    public boolean l;
    public long m;
    public gr3 n;

    public cf0(b bVar, b bVar2, mcc mccVar, jj4 jj4Var, b66 b66Var, mnf mnfVar, yt2 yt2Var, t78 t78Var, v7 v7Var, LogSessionId logSessionId) throws ExportException {
        ce0 ce0VarH;
        super(bVar, t78Var);
        wgb wgbVar = new wgb(false);
        x56 x56Var = new x56(4);
        x56Var.d(b66Var);
        x56Var.b(wgbVar);
        up9 up9VarG = x56Var.g();
        ae0 ae0Var = new ae0();
        ae0Var.e = new ArrayList();
        ae0Var.f = new wr3();
        ae0Var.h = qe0.e;
        ae0Var.i = te0.a;
        ae0Var.g = new pe0(up9VarG);
        this.i = ae0Var;
        this.k = bVar2;
        ce0 ce0VarH2 = ae0Var.H(jj4Var, bVar2);
        pe0 pe0Var = (pe0) ae0Var.g;
        qe0 qe0Var = pe0Var.d;
        boolean zEquals = qe0Var.equals(qe0.e);
        int i = qe0Var.a;
        crf.q(!zEquals);
        e75 e75Var = new e75();
        mcc mccVarI = mccVar;
        String str = mccVarI.b;
        if (str == null) {
            str = bVar.p;
            str.getClass();
        }
        e75Var.o = vy7.l(str);
        e75Var.K = i;
        e75Var.I = qe0Var.b;
        e75Var.L = qe0Var.c;
        b bVar3 = new b(e75Var);
        e75 e75VarA = bVar3.a();
        e75VarA.o = vy7.l(v8a.h(bVar3, ((n66) t78Var.b.a).a(1)));
        ks3 ks3VarD = yt2Var.d(new b(e75VarA), logSessionId);
        b bVar4 = ks3VarD.c;
        this.e = ks3VarD;
        try {
            int i2 = new qe0(ks3.a(ks3VarD.d.getInputFormat(), ks3VarD.g, bVar4.m)).a;
            if (i2 != i) {
                ae0Var.I();
                crf.f(i2 == -1 || i2 > 0);
                wgbVar.c = i2;
                ce0VarH = ae0Var.H(jj4Var, bVar2);
                qe0Var = pe0Var.d;
            } else {
                ce0VarH = ce0VarH2;
            }
            this.j = ce0VarH;
            this.f = qe0Var;
            this.g = new gr3(0);
            this.h = new gr3(0);
            if (!Objects.equals(bVar3.p, bVar4.p)) {
                w0 w0VarA = mccVarI.a();
                w0VarA.W(bVar4.p);
                mccVarI = w0VarA.i();
            }
            v7Var.L(mccVarI);
        } catch (RuntimeException e) {
            q8f.n(e);
            throw ks3VarD.b(e);
        }
    }

    @Override // defpackage.v8a
    public final wh5 i(jj4 jj4Var, b bVar, int i) {
        if (this.l) {
            return this.i.H(jj4Var, bVar);
        }
        this.l = true;
        crf.q(bVar.equals(this.k));
        return this.j;
    }

    @Override // defpackage.v8a
    public final gr3 j() {
        ks3 ks3Var = this.e;
        ByteBuffer byteBufferC = ks3Var.c();
        gr3 gr3Var = this.h;
        gr3Var.e = byteBufferC;
        if (byteBufferC == null) {
            return null;
        }
        MediaCodec.BufferInfo bufferInfo = ks3Var.f(false) ? ks3Var.a : null;
        bufferInfo.getClass();
        gr3Var.g = bufferInfo.presentationTimeUs;
        gr3Var.b = 1;
        return gr3Var;
    }

    @Override // defpackage.v8a
    public final b k() throws ExportException {
        ks3 ks3Var = this.e;
        ks3Var.f(false);
        return ks3Var.j;
    }

    @Override // defpackage.v8a
    public final boolean l() {
        return this.e.d();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    @Override // defpackage.v8a
    public final boolean m() throws ExportException {
        boolean z;
        gr3 gr3Var = this.n;
        gr3 gr3Var2 = this.g;
        ks3 ks3Var = this.e;
        if (gr3Var == null && !ks3Var.e(gr3Var2)) {
            return false;
        }
        if (!this.i.g()) {
            return p();
        }
        if (this.n != null) {
            p();
        }
        mq3.a();
        if (this.n == null) {
            ByteBuffer byteBuffer = gr3Var2.e;
            byteBuffer.getClass();
            if (byteBuffer.position() == 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        crf.q(z);
        long j = this.m;
        qe0 qe0Var = this.f;
        gr3Var2.g = ((j / ((long) qe0Var.d)) * 1000000) / ((long) qe0Var.a);
        gr3Var2.d(4);
        gr3Var2.p();
        ks3Var.g(gr3Var2);
        return false;
    }

    @Override // defpackage.v8a
    public final void n() {
        this.i.I();
        this.e.h();
    }

    @Override // defpackage.v8a
    public final void o() throws ExportException {
        this.e.i();
    }

    public final boolean p() throws ExportException {
        ae0 ae0Var;
        gr3 gr3Var = this.n;
        if (gr3Var == null) {
            gr3Var = this.g;
        }
        ByteBuffer byteBuffer = gr3Var.e;
        byteBuffer.getClass();
        while (true) {
            ae0Var = this.i;
            if (ae0Var.g() || !ae0Var.d().hasRemaining() || byteBuffer.remaining() <= 0) {
                break;
            }
            ByteBuffer byteBufferD = ae0Var.d();
            int iMin = Math.min(byteBufferD.remaining(), byteBuffer.remaining());
            int iLimit = byteBufferD.limit();
            byteBufferD.limit(byteBufferD.position() + iMin);
            byteBuffer.put(byteBufferD);
            byteBufferD.limit(iLimit);
        }
        if (byteBuffer.remaining() != 0 && !ae0Var.g()) {
            this.n = gr3Var;
            return false;
        }
        long j = this.m;
        qe0 qe0Var = this.f;
        gr3Var.g = ((j / ((long) qe0Var.d)) * 1000000) / ((long) qe0Var.a);
        this.m = j + ((long) byteBuffer.position());
        gr3Var.b = 0;
        gr3Var.p();
        this.e.g(gr3Var);
        this.n = null;
        return true;
    }
}
