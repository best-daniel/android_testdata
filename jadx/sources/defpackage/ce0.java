package defpackage;

import android.util.SparseArray;
import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import androidx.media3.common.b;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ce0 implements wh5 {
    public final qe0 a;
    public final ConcurrentLinkedQueue b;
    public final ConcurrentLinkedQueue c;
    public final ConcurrentLinkedQueue d;
    public final AtomicLong e;
    public final q6b f;
    public pe0 g;
    public pe0 h;
    public boolean i;
    public boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public boolean n;

    public ce0(qe0 qe0Var, jj4 jj4Var, b bVar) throws AudioProcessor$UnhandledAudioFormatException {
        qe0 qe0Var2 = new qe0(bVar);
        crf.c(qe0Var2, (qe0Var2.c == -1 || qe0Var2.a == -1 || qe0Var2.b == -1) ? false : true);
        this.b = new ConcurrentLinkedQueue();
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
        for (int i = 0; i < 10; i++) {
            gr3 gr3Var = new gr3(2);
            gr3Var.e = byteBufferOrder;
            this.b.add(gr3Var);
        }
        this.c = new ConcurrentLinkedQueue();
        this.d = new ConcurrentLinkedQueue();
        q6b q6bVar = new q6b();
        qe0 qe0Var3 = qe0.e;
        q6bVar.d = qe0Var3;
        q6bVar.e = qe0Var3;
        q6bVar.b = -9223372036854775807L;
        q6bVar.c = -9223372036854775807L;
        ByteBuffer byteBuffer = te0.a;
        q6bVar.f = byteBuffer;
        q6bVar.g = byteBuffer;
        q6bVar.h = byteBuffer;
        this.f = q6bVar;
        pe0 pe0Var = new pe0(jj4Var.h);
        this.g = pe0Var;
        qe0 qe0VarA = pe0Var.a(qe0Var2);
        pe0 pe0Var2 = this.g;
        se0 se0Var = se0.d;
        pe0Var2.b(se0Var);
        pe0 pe0VarH = h(jj4Var, bVar.m, qe0VarA, qe0Var, q6bVar);
        this.h = pe0VarH;
        pe0VarH.b(se0Var);
        qe0 qe0Var4 = this.h.d;
        this.a = qe0Var4;
        crf.c(qe0Var4, qe0Var4.c == 2);
        this.e = new AtomicLong(-9223372036854775807L);
        this.k = -9223372036854775807L;
    }

    public static pe0 h(jj4 jj4Var, zx7 zx7Var, qe0 qe0Var, qe0 qe0Var2, q6b q6bVar) throws AudioProcessor$UnhandledAudioFormatException {
        int i;
        x56 x56Var = new x56(4);
        x56Var.b(q6bVar);
        jj4Var.getClass();
        x56Var.d(jj4Var.f.a);
        int i2 = qe0Var2.a;
        int i3 = qe0Var2.b;
        if (i2 != -1) {
            wgb wgbVar = new wgb(false);
            crf.f(i2 == -1 || i2 > 0);
            wgbVar.c = i2;
            x56Var.b(wgbVar);
        }
        if (i3 == 1 || i3 == 2) {
            jp1 jp1Var = new jp1();
            kp1 kp1VarA = kp1.a(1, i3);
            int i4 = kp1VarA.a;
            SparseArray sparseArray = jp1Var.i;
            sparseArray.put(i4, kp1VarA);
            kp1 kp1VarA2 = kp1.a(2, i3);
            sparseArray.put(kp1VarA2.a, kp1VarA2);
            x56Var.b(jp1Var);
        }
        pe0 pe0Var = new pe0(x56Var.g());
        qe0 qe0VarA = pe0Var.a(qe0Var);
        if ((i2 == -1 || i2 == qe0VarA.a) && ((i3 == -1 || i3 == qe0VarA.b) && ((i = qe0Var2.c) == -1 || i == qe0VarA.c))) {
            return pe0Var;
        }
        throw new AudioProcessor$UnhandledAudioFormatException("Audio can not be modified to match downstream format", qe0Var);
    }

    @Override // defpackage.u8a
    public final gr3 a() {
        crf.q(!this.m);
        if (this.d.isEmpty()) {
            return (gr3) this.b.peek();
        }
        return null;
    }

    @Override // defpackage.u8a
    public final boolean e() {
        crf.q(!this.m);
        crf.q(this.d.isEmpty());
        gr3 gr3Var = (gr3) this.b.remove();
        this.c.add(gr3Var);
        this.e.compareAndSet(-9223372036854775807L, gr3Var.g);
        Integer.toHexString(hashCode());
        LinkedHashMap linkedHashMap = mq3.a;
        synchronized (mq3.class) {
        }
        return true;
    }

    @Override // defpackage.xi8
    public final void g(jj4 jj4Var, long j, b bVar, boolean z) {
        crf.q(!this.m);
        if (bVar == null) {
            crf.o("Could not generate silent audio because duration is unknown.", j != -9223372036854775807L);
        } else {
            crf.q(vy7.h(bVar.p));
            qe0 qe0Var = new qe0(bVar);
            crf.o(qe0Var, (qe0Var.c == -1 || qe0Var.a == -1 || qe0Var.b == -1) ? false : true);
        }
        this.d.add(new be0(jj4Var, j, bVar, z));
    }

    public final ByteBuffer i() {
        ByteBuffer byteBufferJ;
        ByteBuffer byteBufferD;
        ByteBuffer byteBufferK;
        zx7 zx7Var;
        boolean z;
        qe0 qe0Var;
        crf.q(!this.m);
        if (this.i) {
            if (this.g.f()) {
                pe0 pe0Var = this.g;
                do {
                    byteBufferK = k();
                    if (!byteBufferK.hasRemaining()) {
                        if (!m()) {
                            break;
                        }
                        pe0Var.h();
                        break;
                    }
                    pe0Var.i(byteBufferK);
                } while (!byteBufferK.hasRemaining());
            }
            if (this.h.f()) {
                pe0 pe0Var2 = this.h;
                do {
                    byteBufferJ = j();
                    if (!byteBufferJ.hasRemaining()) {
                        if (!(this.g.f() ? this.g.e() : m())) {
                            break;
                        }
                        pe0Var2.h();
                        break;
                    }
                    pe0Var2.i(byteBufferJ);
                } while (!byteBufferJ.hasRemaining());
                byteBufferD = this.h.d();
            } else {
                byteBufferD = j();
            }
        } else {
            byteBufferD = te0.a;
        }
        if (byteBufferD.hasRemaining()) {
            Integer.toHexString(hashCode());
            byteBufferD.remaining();
            LinkedHashMap linkedHashMap = mq3.a;
            synchronized (mq3.class) {
            }
            return byteBufferD;
        }
        if (!l() && !this.d.isEmpty()) {
            q6b q6bVar = this.f;
            qe0 qe0Var2 = this.a;
            be0 be0Var = (be0) this.d.poll();
            be0Var.getClass();
            long j = be0Var.b;
            jj4 jj4Var = be0Var.a;
            this.l = be0Var.d;
            b bVar = be0Var.c;
            if (bVar != null) {
                this.k = j;
                qe0Var = new qe0(bVar);
                zx7Var = bVar.m;
                z = false;
            } else {
                if (jj4Var.f.a.isEmpty()) {
                    this.k = jj4Var.b(j);
                } else {
                    this.k = j;
                }
                this.e.compareAndSet(-9223372036854775807L, 0L);
                zx7Var = null;
                z = true;
                qe0Var = qe0Var2;
            }
            long j2 = this.k;
            crf.f(j2 >= 0 || j2 == -9223372036854775807L);
            q6bVar.c = j2;
            if (this.i) {
                pe0 pe0Var3 = new pe0(jj4Var.h);
                this.g = pe0Var3;
                this.h = h(jj4Var, zx7Var, pe0Var3.a(qe0Var), qe0Var2, q6bVar);
            }
            re0 re0Var = new re0(0);
            re0Var.a = 0L;
            se0 se0VarB = re0Var.b();
            this.g.b(se0VarB);
            this.h.b(se0VarB);
            this.j = false;
            this.i = true;
            if (z) {
                this.g.j();
                this.h.h();
            }
        }
        if (!this.n && n()) {
            Integer.toHexString(hashCode());
            LinkedHashMap linkedHashMap2 = mq3.a;
            synchronized (mq3.class) {
            }
            this.n = true;
        }
        return te0.a;
    }

    public final ByteBuffer j() {
        return this.g.f() ? this.g.d() : k();
    }

    public final ByteBuffer k() {
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = this.c;
            gr3 gr3Var = (gr3) concurrentLinkedQueue.peek();
            if (gr3Var == null) {
                return te0.a;
            }
            boolean zG = gr3Var.g(4);
            this.j = zG;
            ConcurrentLinkedQueue concurrentLinkedQueue2 = this.b;
            if (zG) {
                gr3 gr3Var2 = (gr3) concurrentLinkedQueue.remove();
                gr3Var2.m();
                gr3Var2.g = 0L;
                concurrentLinkedQueue2.add(gr3Var2);
                return te0.a;
            }
            ByteBuffer byteBuffer = gr3Var.e;
            byteBuffer.getClass();
            if (byteBuffer.hasRemaining()) {
                return byteBuffer;
            }
            gr3 gr3Var3 = (gr3) concurrentLinkedQueue.remove();
            gr3Var3.m();
            gr3Var3.g = 0L;
            concurrentLinkedQueue2.add(gr3Var3);
        }
    }

    public final boolean l() {
        if (!this.i) {
            return false;
        }
        if (!this.c.isEmpty()) {
            return true;
        }
        if (!this.h.f() || this.h.e()) {
            return this.g.f() && !this.g.e();
        }
        return true;
    }

    public final boolean m() {
        return this.j || !this.d.isEmpty();
    }

    public final boolean n() {
        if (this.m) {
            return true;
        }
        if (!l() && this.d.isEmpty()) {
            return this.k != -9223372036854775807L ? this.l : this.j;
        }
        return false;
    }
}
