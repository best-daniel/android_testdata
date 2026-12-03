package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import javax.security.auth.Destroyable;

/* JADX INFO: loaded from: classes2.dex */
public final class a4d extends w4a implements hn4, Destroyable {
    public volatile long X;
    public volatile kn0 Y;
    public volatile boolean Z;
    public final v3d c;
    public final byte[] d;
    public final byte[] e;
    public final byte[] f;
    public final byte[] g;

    /* JADX WARN: Illegal instructions before constructor call */
    public a4d(y3d y3dVar) {
        v3d v3dVar = y3dVar.a;
        h4d h4dVar = v3dVar.b;
        super(true, h4dVar.e);
        this.c = v3dVar;
        int i = h4dVar.f;
        byte[] bArr = y3dVar.i;
        if (bArr != null) {
            int i2 = v3dVar.c;
            t85 t85VarA = t85.a((i2 + 7) / 8, bArr, i2, i);
            this.X = t85VarA.a;
            this.d = (byte[]) t85VarA.b;
            this.e = (byte[]) t85VarA.c;
            byte[] bArr2 = (byte[]) t85VarA.d;
            this.f = bArr2;
            byte[] bArr3 = (byte[]) t85VarA.e;
            this.g = bArr3;
            try {
                kn0 kn0Var = (kn0) nmf.j((byte[]) t85VarA.f, kn0.class, bArr2);
                long j = kn0Var.b;
                j = j < 0 ? (1 << i2) - 1 : j;
                h4d h4dVar2 = v3dVar.b;
                this.Y = kn0Var.f(j, h4dVar2.d, h4dVar2.f);
                this.Y.c(v3dVar, this.X);
                this.Y.e(v3dVar, bArr3);
                return;
            } catch (IOException e) {
                throw lqf.c(e.getMessage(), e);
            } catch (ClassNotFoundException e2) {
                throw lqf.c(e2.getMessage(), e2);
            } catch (IllegalStateException e3) {
                throw lqf.c(e3.getMessage(), e3);
            }
        }
        this.X = y3dVar.b;
        byte[] bArr4 = y3dVar.d;
        this.d = nmf.o(i, "secretKeySeed", bArr4);
        this.e = nmf.o(i, "secretKeyPRF", y3dVar.e);
        byte[] bArr5 = y3dVar.f;
        this.f = nmf.o(i, "publicSeed", bArr5);
        this.g = nmf.o(i, "root", y3dVar.g);
        kn0 kn0Var2 = y3dVar.h;
        if (kn0Var2 == null) {
            long j2 = y3dVar.b;
            int i3 = v3dVar.c;
            if (!jmf.c(i3, j2)) {
                oq3.n("index out of bounds");
                throw null;
            }
            long j3 = (1 << i3) - 1;
            kn0Var2 = j2 > j3 ? new kn0(j3) : new kn0(v3dVar, j2, bArr5, bArr4);
        }
        this.Y = kn0Var2;
        long j4 = y3dVar.c;
        if (j4 >= 0 && j4 != this.Y.b) {
            oq3.n("maxIndex set but not reflected in state");
            throw null;
        }
        try {
            this.Y.c(v3dVar, y3dVar.b);
            if (y3dVar.h != null) {
                this.Y.e(v3dVar, y3dVar.g);
            }
        } catch (IllegalStateException e4) {
            throw lqf.c(e4.getMessage(), e4);
        }
    }

    public final byte[] b(byte[] bArr) {
        byte[] bArrE = hrd.e(bArr);
        if (!this.Z) {
            return bArrE;
        }
        oq3.j("key destroyed");
        return null;
    }

    public final j4d c() {
        long j;
        synchronized (this) {
            m0 m0Var = this.c.b.d;
            long j2 = this.X;
            synchronized (this) {
                j = (this.Y.b - this.X) + 1;
            }
            return new j4d(m0Var, j2, j, this.f, this.g, this.d, this.e);
        }
        return new j4d(m0Var, j2, j, this.f, this.g, this.d, this.e);
    }

    public final zq d() {
        zq zqVar;
        synchronized (this) {
            try {
                try {
                    zqVar = new zq(this.X, nmf.n(this.Y, this.f), 11);
                } catch (IOException e) {
                    throw lqf.d("error encoding BDS state map", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zqVar;
    }

    @Override // javax.security.auth.Destroyable
    public final synchronized void destroy() {
        if (!this.Z) {
            this.Z = true;
            hrd.d(this.d);
            hrd.d(this.e);
            kn0 kn0Var = this.Y;
            synchronized (kn0Var) {
                try {
                    Iterator it = kn0Var.a.values().iterator();
                    while (it.hasNext()) {
                        pvc pvcVar = ((hn0) it.next()).a;
                        if (pvcVar != null) {
                            Arrays.fill((byte[]) pvcVar.b, (byte) 0);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final byte[] e() {
        byte[] bArrB;
        synchronized (this) {
            try {
                if (this.Z) {
                    throw new IllegalStateException("key destroyed");
                }
                this.Y.d(this.c, this.X);
                zq zqVarD = d();
                bArrB = t85.b(zqVarD.b, (this.c.c + 7) / 8, this.d, this.e, this.f, this.g, (byte[]) zqVarD.c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrB;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && a4d.class == obj.getClass()) {
                a4d a4dVar = (a4d) obj;
                if (t85.c(c(), a4dVar.c())) {
                    zq zqVarD = d();
                    zq zqVarD2 = a4dVar.d();
                    if (hrd.k((byte[]) zqVarD.c, (byte[]) zqVarD2.c) & (zqVarD.b == zqVarD2.b)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.hn4
    public final byte[] getEncoded() {
        byte[] bArrE;
        synchronized (this) {
            bArrE = e();
        }
        return bArrE;
    }

    public final int hashCode() {
        return hrd.n(this.f) + ((hrd.n(this.g) + (hrd.n(this.c.b.d.a) * 31)) * 31);
    }

    @Override // javax.security.auth.Destroyable
    public final boolean isDestroyed() {
        return this.Z;
    }
}
