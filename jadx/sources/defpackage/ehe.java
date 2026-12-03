package defpackage;

import com.google.android.libraries.places.internal.zzccy;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ehe {
    public static final w5e M = p3e.a(":status", new cbe());
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public final uge E;
    public final tqf F;
    public final khe G;
    public boolean H;
    public final ike I;
    public xhe J;
    public int K;
    public final /* synthetic */ fhe L;
    public hde a;
    public final Object b;
    public final nge c;
    public final hde d;
    public int e;
    public boolean f;
    public boolean g;
    public final int h;
    public final ige i;
    public boolean j;
    public q8e k;
    public u2e l;
    public boolean m;
    public cn1 n;
    public volatile boolean o;
    public boolean p;
    public boolean q;
    public f7e r;
    public y5e s;
    public Charset t;
    public boolean u;
    public final int v;
    public final Object w;
    public ArrayList x;
    public final z11 y;
    public boolean z;

    public ehe(fhe fheVar, int i, ige igeVar, Object obj, uge ugeVar, tqf tqfVar, khe kheVar, int i2) {
        this.L = fheVar;
        nge ngeVar = fheVar.b;
        this.b = new Object();
        crf.l(ngeVar, "transportTracer");
        this.c = ngeVar;
        hde hdeVar = new hde(this, h2e.a, i, igeVar, ngeVar);
        this.d = hdeVar;
        this.a = hdeVar;
        this.h = 32768;
        this.l = u2e.d;
        this.m = false;
        this.i = igeVar;
        this.t = StandardCharsets.UTF_8;
        this.y = new z11();
        this.z = false;
        this.A = false;
        this.B = false;
        this.H = true;
        this.K = -1;
        crf.l(obj, "lock");
        this.w = obj;
        this.E = ugeVar;
        this.F = tqfVar;
        this.G = kheVar;
        this.C = i2;
        this.D = i2;
        this.v = i2;
        int i3 = hke.a;
        this.I = zje.a;
    }

    public static Charset b(y5e y5eVar) {
        String str = (String) y5eVar.a(abe.i);
        if (str != null) {
            String[] strArrSplit = str.split("charset=", 2);
            try {
                return Charset.forName(strArrSplit[strArrSplit.length - 1].trim());
            } catch (Exception unused) {
            }
        }
        return StandardCharsets.UTF_8;
    }

    public static final f7e d(y5e y5eVar) {
        char cCharAt;
        Integer num = (Integer) y5eVar.a(M);
        if (num == null) {
            return f7e.l.e("Missing HTTP status code");
        }
        String str = (String) y5eVar.a(abe.i);
        if (str != null && str.length() >= 16) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (lowerCase.startsWith("application/grpc") && (lowerCase.length() == 16 || (cCharAt = lowerCase.charAt(16)) == '+' || cCharAt == ';')) {
                return null;
            }
        }
        f7e f7eVarA = abe.a(num.intValue());
        return str == null ? f7eVarA.f("missing content-type in response headers") : f7eVarA.f("invalid content-type: ".concat(str));
    }

    public final void a(int i) {
        int i2 = this.D - i;
        this.D = i2;
        int i3 = this.v;
        if (i2 <= i3 * 0.5f) {
            int i4 = i3 - i2;
            this.C += i4;
            this.D = i2 + i4;
            this.E.p(this.K, i4);
        }
    }

    public final void c(ArrayList arrayList, boolean z) throws EOFException {
        f7e f7eVarF;
        w5e w5eVar = M;
        if (!z) {
            byte[][] bArrA = zhe.a(arrayList);
            int length = bArrA.length >> 1;
            y5e y5eVar = new y5e();
            y5eVar.b = length;
            y5eVar.a = bArrA;
            f7e f7eVar = this.r;
            if (f7eVar != null) {
                this.r = f7eVar.f("headers: ".concat(y5eVar.toString()));
                return;
            }
            try {
                if (this.u) {
                    this.r = f7e.l.e("Received headers twice");
                } else {
                    Integer num = (Integer) y5eVar.a(w5eVar);
                    if (num == null || num.intValue() < 100 || num.intValue() >= 200) {
                        this.u = true;
                        f7e f7eVarD = d(y5eVar);
                        this.r = f7eVarD;
                        if (f7eVarD != null) {
                            this.r = f7eVarD.f("headers: ".concat(y5eVar.toString()));
                            this.s = y5eVar;
                            this.t = b(y5eVar);
                            return;
                        } else {
                            y5eVar.c(w5eVar);
                            y5eVar.c(p4e.b);
                            y5eVar.c(p4e.a);
                            k(y5eVar);
                        }
                    }
                }
                f7e f7eVar2 = this.r;
                if (f7eVar2 != null) {
                    this.r = f7eVar2.f("headers: ".concat(y5eVar.toString()));
                    this.s = y5eVar;
                    this.t = b(y5eVar);
                    return;
                }
                return;
            } catch (Throwable th) {
                f7e f7eVar3 = this.r;
                if (f7eVar3 == null) {
                    throw th;
                }
                this.r = f7eVar3.f("headers: ".concat(y5eVar.toString()));
                this.s = y5eVar;
                this.t = b(y5eVar);
                throw th;
            }
        }
        byte[][] bArrA2 = zhe.a(arrayList);
        int length2 = bArrA2.length >> 1;
        y5e y5eVar2 = new y5e();
        y5eVar2.b = length2;
        y5eVar2.a = bArrA2;
        f7e f7eVarD2 = this.r;
        if (f7eVarD2 == null && !this.u) {
            f7eVarD2 = d(y5eVar2);
            this.r = f7eVarD2;
            if (f7eVarD2 != null) {
                this.s = y5eVar2;
            }
        }
        if (f7eVarD2 != null) {
            f7e f7eVarF2 = f7eVarD2.f("trailers: ".concat(y5eVar2.toString()));
            this.r = f7eVarF2;
            h(f7eVarF2, false, this.s);
            return;
        }
        w5e w5eVar2 = p4e.b;
        f7e f7eVar4 = (f7e) y5eVar2.a(w5eVar2);
        if (f7eVar4 != null) {
            f7eVarF = f7eVar4.e((String) y5eVar2.a(p4e.a));
        } else if (this.u) {
            f7eVarF = f7e.g.e("missing GRPC status in response");
        } else {
            Integer num2 = (Integer) y5eVar2.a(w5eVar);
            f7eVarF = (num2 != null ? abe.a(num2.intValue()) : f7e.l.e("missing HTTP status code")).f("missing GRPC status, inferred error from HTTP status code");
        }
        y5eVar2.c(w5eVar);
        y5eVar2.c(w5eVar2);
        y5eVar2.c(p4e.a);
        if (this.p) {
            Logger logger = u7e.g;
            u7e.g.logp(Level.INFO, "io.grpc.internal.AbstractClientStream$TransportState", "inboundTrailersReceived", "Received trailers on closed stream:\n {1}\n {2}", new Object[]{f7eVarF, y5eVar2});
            return;
        }
        int i = 0;
        while (true) {
            h7e[] h7eVarArr = this.i.a;
            if (i >= h7eVarArr.length) {
                l(f7eVarF, p8e.a, false, y5eVar2);
                return;
            } else {
                i++;
            }
        }
    }

    public final void e(int i, z11 z11Var, boolean z) throws Throwable {
        Throwable th;
        boolean z2;
        int i2 = this.C - (((int) z11Var.b) + i);
        this.C = i2;
        this.D -= i;
        p8e p8eVar = p8e.a;
        if (i2 < 0) {
            this.E.c(this.K, mie.FLOW_CONTROL_ERROR);
            this.G.m(this.K, f7e.l.e("Received data size exceeded our receiving window size"), p8eVar, false, null, null);
            return;
        }
        ohe oheVar = new ohe(z11Var);
        f7e f7eVar = this.r;
        z11 z11Var2 = oheVar.a;
        boolean z3 = false;
        if (f7eVar != null) {
            Charset charset = this.t;
            hee heeVar = iee.a;
            crf.l(charset, "charset");
            int i3 = (int) z11Var2.b;
            byte[] bArr = new byte[i3];
            oheVar.s(bArr, 0, i3);
            this.r = f7eVar.f("DATA-----------------------------\n".concat(new String(bArr, charset)));
            oheVar.close();
            if (this.r.b.length() > 1000 || z) {
                h(this.r, false, this.s);
                return;
            }
            return;
        }
        if (!this.u) {
            oheVar.close();
            h(f7e.l.e("headers not received before payload"), false, new y5e());
            return;
        }
        int i4 = (int) z11Var2.b;
        try {
            if (this.p) {
                u7e.g.logp(Level.INFO, "io.grpc.internal.AbstractClientStream$TransportState", "inboundDataReceived", "Received data on closed stream");
                oheVar.close();
            } else {
                try {
                    hde hdeVar = this.a;
                    hdeVar.getClass();
                    try {
                        d9e d9eVar = hdeVar.Y;
                        if (d9eVar == null || hdeVar.z1) {
                            oheVar.close();
                        } else {
                            d9eVar.z(oheVar);
                            try {
                                hdeVar.a();
                            } catch (Throwable th2) {
                                th = th2;
                                z2 = false;
                                if (z2) {
                                    oheVar.close();
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        z2 = true;
                    }
                } catch (Throwable th4) {
                    try {
                        h(f7e.b(th4), true, new y5e());
                    } catch (Throwable th5) {
                        th = th5;
                        if (!z3) {
                            throw th;
                        }
                        oheVar.close();
                        throw th;
                    }
                }
            }
            if (z) {
                if (i4 > 0) {
                    this.r = f7e.l.e("Received unexpected EOS on non-empty DATA frame from server");
                } else {
                    this.r = f7e.l.e("Received unexpected EOS on empty DATA frame from server");
                }
                y5e y5eVar = new y5e();
                this.s = y5eVar;
                l(this.r, p8eVar, false, y5eVar);
            }
        } catch (Throwable th6) {
            th = th6;
            z3 = true;
        }
    }

    public final void f(z11 z11Var, boolean z, boolean z2) {
        if (this.B) {
            return;
        }
        if (!this.H) {
            crf.o("streamId should be set", this.K != -1);
            this.F.i(z, this.J, z11Var, z2);
        } else {
            this.y.i0(z11Var, (int) z11Var.b);
            this.z |= z;
            this.A |= z2;
        }
    }

    public final void g(y5e y5eVar, String str) {
        f7e f7eVar;
        khe kheVar = this.G;
        int i = 0;
        boolean z = kheVar.z == null;
        tie tieVar = ahe.a;
        crf.l(y5eVar, "headers");
        fhe fheVar = this.L;
        String str2 = fheVar.k;
        ehe eheVar = fheVar.l;
        crf.l(str2, "authority");
        y5eVar.c(abe.i);
        y5eVar.c(abe.j);
        t5e t5eVar = abe.k;
        y5eVar.c(t5eVar);
        Charset charset = p3e.a;
        ArrayList arrayList = new ArrayList(y5eVar.b + 7);
        if (z) {
            arrayList.add(ahe.b);
        } else {
            arrayList.add(ahe.a);
        }
        arrayList.add(ahe.c);
        String str3 = fheVar.i;
        e51 e51Var = tie.h;
        e51 e51Var2 = e51.d;
        arrayList.add(new tie(e51Var, tsf.r(str2)));
        arrayList.add(new tie(tie.f, tsf.r(str)));
        arrayList.add(new tie(t5eVar.a, str3));
        arrayList.add(ahe.d);
        arrayList.add(ahe.e);
        Logger logger = mge.a;
        int i2 = y5eVar.b;
        int i3 = i2 + i2;
        byte[][] bArr = new byte[i3][];
        Object[] objArr = y5eVar.a;
        if (objArr instanceof byte[][]) {
            System.arraycopy(objArr, 0, bArr, 0, i3);
        } else {
            for (int i4 = 0; i4 < y5eVar.b; i4++) {
                Object[] objArr2 = y5eVar.a;
                int i5 = i4 + i4;
                bArr[i5] = (byte[]) objArr2[i5];
                int i6 = i5 + 1;
                Object obj = objArr2[i6];
                if (!(obj instanceof byte[])) {
                    throw ch0.d(obj);
                }
                bArr[i6] = (byte[]) obj;
            }
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < i3) {
            byte[] bArr2 = bArr[i7];
            byte[] bArr3 = bArr[i7 + 1];
            if (mge.a(bArr2, mge.b)) {
                int i9 = i8 + 2;
                int i10 = i8 + 1;
                bArr[i8] = bArr2;
                vp0 vp0Var = p3e.b;
                vp0Var.getClass();
                bArr[i10] = vp0Var.c(bArr3, bArr3.length).getBytes(StandardCharsets.US_ASCII);
                i8 = i9;
            } else {
                int length = bArr3.length;
                int i11 = i;
                while (true) {
                    if (i11 >= length) {
                        bArr[i8] = bArr2;
                        bArr[i8 + 1] = bArr3;
                        i8 += 2;
                        break;
                    }
                    byte b = bArr3[i11];
                    if (b < 32 || b > 126) {
                        String str4 = new String(bArr2, StandardCharsets.US_ASCII);
                        Logger logger2 = mge.a;
                        Level level = Level.WARNING;
                        String string = Arrays.toString(bArr3);
                        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + str4.length() + 21 + 34);
                        qq6.o(sb, "Metadata key=", str4, ", value=", string);
                        sb.append(" contains invalid ASCII characters");
                        logger2.logp(level, "io.grpc.internal.TransportFrameUtil", "toHttp2Headers", sb.toString());
                        break;
                    }
                    i11++;
                }
            }
            i7 += 2;
            i = 0;
        }
        if (i8 != i3) {
            bArr = (byte[][]) Arrays.copyOfRange(bArr, 0, i8);
        }
        for (int i12 = 0; i12 < bArr.length; i12 += 2) {
            byte[] bArr4 = bArr[i12];
            e51 e51Var3 = e51.d;
            e51 e51VarV = tsf.v(bArr4);
            byte[] bArr5 = e51VarV.a;
            if (bArr5.length != 0 && bArr5[0] != 58) {
                arrayList.add(new tie(e51VarV, tsf.v(bArr[i12 + 1])));
            }
        }
        this.x = arrayList;
        String str5 = fheVar.k;
        boolean z2 = khe.O;
        f7e f7eVar2 = kheVar.u;
        if (f7eVar2 != null) {
            eheVar.l(f7eVar2, p8e.d, true, new y5e());
            return;
        }
        if ((kheVar.B instanceof SSLSocket) && !str5.equals(kheVar.d)) {
            jhe jheVar = kheVar.I;
            if (jheVar.containsKey(str5)) {
                f7eVar = (f7e) jheVar.get(str5);
            } else {
                f7e f7eVarE = kheVar.A.verify(str5, ((SSLSocket) kheVar.B).getSession()) ? f7e.e : f7e.m.e("HostNameVerifier verification failed for authority '" + str5 + "'");
                if (!f7eVarE.g() && !z2) {
                    khe.N.logp(Level.WARNING, "io.grpc.okhttp.OkHttpClientTransport", "verifyAuthority", oe9.m("HostNameVerifier verification failed for authority '", str5, "'. This will be an error in the future."));
                }
                if (f7eVarE.g()) {
                    f7eVarE = f7e.m.e("Could not verify authority '" + str5 + "' for the rpc with no X509TrustManager available");
                }
                jheVar.put(str5, f7eVarE);
                f7eVar = f7eVarE;
            }
            if (!f7eVar.g() && z2) {
                eheVar.l(f7eVar, p8e.a, true, new y5e());
                return;
            }
        }
        if (kheVar.n.size() < kheVar.C) {
            kheVar.d(fheVar);
            return;
        }
        kheVar.D.add(fheVar);
        if (!kheVar.x) {
            kheVar.x = true;
        }
        if (fheVar.d) {
            kheVar.J.a(fheVar, true);
        }
    }

    public final void h(f7e f7eVar, boolean z, y5e y5eVar) throws EOFException {
        if (this.B) {
            return;
        }
        this.B = true;
        boolean z2 = this.H;
        p8e p8eVar = p8e.a;
        khe kheVar = this.G;
        if (!z2) {
            kheVar.m(this.K, f7eVar, p8eVar, z, mie.CANCEL, y5eVar);
            return;
        }
        LinkedList linkedList = kheVar.D;
        fhe fheVar = this.L;
        linkedList.remove(fheVar);
        kheVar.i(fheVar);
        this.x = null;
        this.y.h();
        this.H = false;
        if (y5eVar == null) {
            y5eVar = new y5e();
        }
        l(f7eVar, p8eVar, true, y5eVar);
    }

    public final boolean i() {
        boolean z;
        synchronized (this.b) {
            try {
                z = false;
                if (this.f && this.e < this.h && !this.g) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final void j() {
        boolean zI;
        synchronized (this.b) {
            try {
                zI = i();
                if (!zI) {
                    Logger logger = w7e.a;
                    Level level = Level.FINEST;
                    if (logger.isLoggable(level)) {
                        logger.logp(level, "io.grpc.internal.AbstractStream$TransportState", "notifyIfReady", "Stream not ready so skip notifying listener.\ndetails: allocated/deallocated:{0}/{3}, sent queued: {1}, ready thresh: {2}", new Object[]{Boolean.valueOf(this.f), Integer.valueOf(this.e), Integer.valueOf(this.h), Boolean.valueOf(this.g)});
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zI) {
            this.k.zzd();
        }
    }

    public final void k(y5e y5eVar) throws EOFException {
        crf.o("Received headers on closed stream", !this.p);
        int i = 0;
        while (true) {
            h7e[] h7eVarArr = this.i.a;
            if (i >= h7eVarArr.length) {
                break;
            }
            i++;
        }
        String str = (String) y5eVar.a(abe.d);
        if (str != null) {
            t2e t2eVar = (t2e) this.l.a.get(str);
            i2e i2eVar = t2eVar != null ? t2eVar.a : null;
            if (i2eVar == null) {
                h(f7e.b(new zzccy(f7e.l.e("Can't find decompressor for ".concat(str)))), true, new y5e());
                return;
            } else if (i2eVar != h2e.a) {
                hde hdeVar = this.a;
                hdeVar.getClass();
                hdeVar.e = i2eVar;
            }
        }
        this.k.e(y5eVar);
    }

    public final void l(f7e f7eVar, p8e p8eVar, boolean z, y5e y5eVar) {
        crf.l(f7eVar, "status");
        if (this.p) {
            if (!z) {
                return;
            } else {
                z = true;
            }
        }
        this.p = true;
        this.q = f7eVar.g();
        synchronized (this.b) {
            this.g = true;
        }
        if (this.m) {
            this.n = null;
            m(f7eVar, p8eVar, y5eVar);
            return;
        }
        this.n = new cn1(this, f7eVar, p8eVar, y5eVar, 3);
        hde hdeVar = this.a;
        if (z) {
            hdeVar.close();
            return;
        }
        d9e d9eVar = hdeVar.Y;
        if (d9eVar == null) {
            return;
        }
        if (d9eVar.c == 0) {
            hdeVar.close();
        } else {
            hdeVar.z1 = true;
        }
    }

    public final void m(f7e f7eVar, p8e p8eVar, y5e y5eVar) {
        if (this.j) {
            return;
        }
        this.j = true;
        ige igeVar = this.i;
        if (igeVar.b.compareAndSet(false, true)) {
            for (h7e h7eVar : igeVar.a) {
            }
        }
        if (this.c != null) {
            f7eVar.g();
        }
        this.k.d(f7eVar, p8eVar, y5eVar);
    }
}
