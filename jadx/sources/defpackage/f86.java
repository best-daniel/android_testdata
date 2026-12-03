package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f86 implements ygb {
    public final cm9 a;
    public final Inflater b;
    public int c;
    public boolean d;

    public f86(cm9 cm9Var, Inflater inflater) {
        this.a = cm9Var;
        this.b = inflater;
    }

    @Override // defpackage.ygb
    public final long H(z11 z11Var, long j) throws IOException {
        z11Var.getClass();
        do {
            long jA = a(z11Var, j);
            if (jA > 0) {
                return jA;
            }
            Inflater inflater = this.b;
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.a.q());
        throw new EOFException("source exhausted prematurely");
    }

    public final long a(z11 z11Var, long j) throws IOException {
        Inflater inflater = this.b;
        z11Var.getClass();
        if (j < 0) {
            oq3.m(px3.h(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.d) {
            oq3.j("closed");
            return 0L;
        }
        if (j != 0) {
            try {
                fra fraVarR0 = z11Var.r0(1);
                int iMin = (int) Math.min(j, 8192 - fraVarR0.c);
                boolean zNeedsInput = inflater.needsInput();
                cm9 cm9Var = this.a;
                if (zNeedsInput && !cm9Var.q()) {
                    fra fraVar = cm9Var.b.a;
                    fraVar.getClass();
                    int i = fraVar.c;
                    int i2 = fraVar.b;
                    int i3 = i - i2;
                    this.c = i3;
                    inflater.setInput(fraVar.a, i2, i3);
                }
                int iInflate = inflater.inflate(fraVarR0.a, fraVarR0.c, iMin);
                int i4 = this.c;
                if (i4 != 0) {
                    int remaining = i4 - inflater.getRemaining();
                    this.c -= remaining;
                    cm9Var.skip(remaining);
                }
                if (iInflate > 0) {
                    fraVarR0.c += iInflate;
                    long j2 = iInflate;
                    z11Var.b += j2;
                    return j2;
                }
                if (fraVarR0.b == fraVarR0.c) {
                    z11Var.a = fraVarR0.a();
                    kra.a(fraVarR0);
                }
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.d) {
            return;
        }
        this.b.end();
        this.d = true;
        this.a.close();
    }

    @Override // defpackage.ygb
    public final e8c d() {
        return this.a.a.d();
    }
}
