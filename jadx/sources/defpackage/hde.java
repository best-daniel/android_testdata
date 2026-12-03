package defpackage;

import com.google.android.libraries.places.internal.zzccy;
import java.io.Closeable;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hde implements Closeable {
    public d9e X;
    public long Z;
    public ehe a;
    public int b;
    public final ige c;
    public final nge d;
    public i2e e;
    public boolean g;
    public int A1 = 1;
    public int f = 5;
    public d9e Y = new d9e();
    public boolean y1 = false;
    public boolean z1 = false;

    public hde(ehe eheVar, i2e i2eVar, int i, ige igeVar, nge ngeVar) {
        this.a = eheVar;
        crf.l(i2eVar, "decompressor");
        this.e = i2eVar;
        this.b = i;
        this.c = igeVar;
        crf.l(ngeVar, "transportTracer");
        this.d = ngeVar;
    }

    public final void a() {
        int i;
        Object geeVar;
        ige igeVar = this.c;
        h7e[] h7eVarArr = igeVar.a;
        if (this.y1) {
            return;
        }
        boolean z = true;
        this.y1 = true;
        loop0: while (this.Z > 0) {
            try {
                try {
                    if (this.f > 0 && this.Y.c == 0) {
                        break;
                    }
                    if (this.X == null) {
                        this.X = new d9e();
                    }
                    i = 0;
                    while (true) {
                        try {
                            int i2 = this.f - this.X.c;
                            if (i2 > 0) {
                                int i3 = this.Y.c;
                                if (i3 == 0) {
                                    if (i <= 0) {
                                        break loop0;
                                    }
                                    this.a.a(i);
                                    if (this.A1 != 2) {
                                        break loop0;
                                    }
                                    for (h7e h7eVar : h7eVarArr) {
                                    }
                                    break loop0;
                                }
                                int iMin = Math.min(i2, i3);
                                i += iMin;
                                this.X.z(this.Y.u(iMin));
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (i > 0) {
                                this.a.a(i);
                                if (this.A1 == 2) {
                                    for (h7e h7eVar2 : h7eVarArr) {
                                    }
                                }
                            }
                            throw th;
                        }
                    }
                    if (i > 0) {
                        this.a.a(i);
                        if (this.A1 == 2) {
                            for (h7e h7eVar3 : h7eVarArr) {
                            }
                        }
                    }
                    int i4 = this.A1;
                    int i5 = i4 - 1;
                    if (i4 == 0) {
                        throw null;
                    }
                    if (i5 == 0) {
                        int iL = this.X.l();
                        if ((iL & 254) != 0) {
                            throw new zzccy(f7e.l.e("gRPC frame header malformed: reserved bits not zero"));
                        }
                        this.g = 1 == (iL & 1);
                        d9e d9eVar = this.X;
                        d9eVar.h(4);
                        int iL2 = d9eVar.l() | (d9eVar.l() << 24) | (d9eVar.l() << 16) | (d9eVar.l() << 8);
                        this.f = iL2;
                        if (iL2 < 0 || iL2 > this.b) {
                            f7e f7eVar = f7e.j;
                            Locale locale = Locale.US;
                            throw new zzccy(f7eVar.e("gRPC message exceeds maximum size " + this.b + ": " + iL2));
                        }
                        for (h7e h7eVar4 : h7eVarArr) {
                        }
                        nge ngeVar = this.d;
                        ngeVar.b.zza();
                        ngeVar.a.zza();
                        this.A1 = 2;
                    } else {
                        if (i5 != 1) {
                            String str = i4 != 1 ? "BODY" : "HEADER";
                            StringBuilder sb = new StringBuilder(str.length() + 15);
                            sb.append("Invalid state: ");
                            sb.append(str);
                            throw new AssertionError(sb.toString());
                        }
                        for (h7e h7eVar5 : h7eVarArr) {
                        }
                        if (this.g) {
                            i2e i2eVar = this.e;
                            if (i2eVar == h2e.a) {
                                throw new zzccy(f7e.l.e("Can't decode compressed gRPC message as compression not configured"));
                            }
                            try {
                                d9e d9eVar2 = this.X;
                                hee heeVar = iee.a;
                                geeVar = new gde(i2eVar.b(new gee(d9eVar2)), this.b, igeVar);
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        } else {
                            int i6 = this.X.c;
                            for (h7e h7eVar6 : h7eVarArr) {
                            }
                            d9e d9eVar3 = this.X;
                            hee heeVar2 = iee.a;
                            geeVar = new gee(d9eVar3);
                        }
                        this.X = null;
                        ehe eheVar = this.a;
                        wtc wtcVar = new wtc(9);
                        wtcVar.b = geeVar;
                        eheVar.k.a(wtcVar);
                        this.A1 = 1;
                        this.f = 5;
                        this.Z--;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i = 0;
                }
            } catch (Throwable th3) {
                this.y1 = false;
                throw th3;
            }
        }
        if (this.z1) {
            if (this.Y.c != 0) {
                z = false;
            }
            if (z) {
                close();
            }
        }
        this.y1 = false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        d9e d9eVar = this.Y;
        if (d9eVar == null) {
            return;
        }
        d9e d9eVar2 = this.X;
        boolean z = false;
        if (d9eVar2 != null && d9eVar2.c > 0) {
            z = true;
        }
        if (d9eVar != null) {
            try {
                d9eVar.close();
            } catch (Throwable th) {
                this.Y = null;
                this.X = null;
                throw th;
            }
        }
        d9e d9eVar3 = this.X;
        if (d9eVar3 != null) {
            d9eVar3.close();
        }
        this.Y = null;
        this.X = null;
        ehe eheVar = this.a;
        p8e p8eVar = p8e.a;
        boolean z2 = eheVar.o;
        khe kheVar = eheVar.G;
        int i = eheVar.K;
        if (z2) {
            kheVar.m(i, null, p8eVar, false, null, null);
        } else {
            kheVar.m(i, null, p8eVar, false, mie.CANCEL, null);
        }
        crf.o("status should have been reported on deframer closed", eheVar.p);
        eheVar.m = true;
        if (eheVar.q && z) {
            eheVar.l(f7e.l.e("Encountered end-of-stream mid-frame"), p8eVar, true, new y5e());
        }
        cn1 cn1Var = eheVar.n;
        if (cn1Var != null) {
            cn1Var.run();
            eheVar.n = null;
        }
    }
}
