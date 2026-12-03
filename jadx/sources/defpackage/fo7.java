package defpackage;

import com.google.android.libraries.places.internal.zzbtc;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fo7 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public fo7(int i) {
        switch (i) {
            case 2:
                this.c = 100;
                break;
            default:
                if (oo6.c == null) {
                    oo6.c = new oo6(14);
                }
                break;
        }
    }

    public static xxd g(byte[] bArr, int i) {
        xxd xxdVar = new xxd(bArr, i);
        try {
            xxdVar.F(i);
            return xxdVar;
        } catch (zzbtc e) {
            s16.t(e);
            return null;
        }
    }

    public abstract int A();

    public abstract long B();

    public abstract int C();

    public abstract long D();

    public abstract int E();

    public abstract int F(int i);

    public abstract void G(int i);

    public int a(int i) {
        if (i < this.c) {
            return ((ByteBuffer) this.d).getShort(this.b + i);
        }
        return 0;
    }

    public void b() {
        if (((go7) this.d).X == this.c) {
            return;
        }
        oq3.e();
    }

    public void c() {
        while (true) {
            int i = this.a;
            go7 go7Var = (go7) this.d;
            if (i >= go7Var.f || go7Var.c[i] >= 0) {
                return;
            } else {
                this.a = i + 1;
            }
        }
    }

    public abstract int d();

    public abstract boolean e();

    public abstract int f();

    public void h() throws zzbtc {
        if (this.a + this.b < this.c) {
            return;
        }
        omc.i("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public boolean hasNext() {
        return this.a < ((go7) this.d).f;
    }

    public void i() throws zzbtc {
        boolean zM;
        do {
            int iK = k();
            if (iK == 0) {
                return;
            }
            h();
            this.b++;
            zM = m(iK);
            this.b--;
        } while (zM);
    }

    public abstract int k();

    public abstract void l(int i);

    public abstract boolean m(int i);

    public abstract double n();

    public abstract float o();

    public abstract long p();

    public abstract long q();

    public abstract int r();

    public void remove() {
        go7 go7Var = (go7) this.d;
        b();
        if (this.b == -1) {
            oq3.j("Call next() before removing element from the iterator.");
            return;
        }
        go7Var.c();
        go7Var.l(this.b);
        this.b = -1;
        this.c = go7Var.X;
    }

    public abstract long s();

    public abstract int t();

    public abstract boolean u();

    public abstract String v();

    public abstract String w();

    public abstract vxd x();

    public abstract int y();

    public abstract int z();
}
