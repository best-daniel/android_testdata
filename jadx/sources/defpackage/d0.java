package defpackage;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class d0 extends q0 {
    public final byte[] a;

    public d0(byte[] bArr) {
        if (bArr.length < 4) {
            oq3.n("GeneralizedTime string too short");
            throw null;
        }
        this.a = bArr;
        if (w(0) && w(1) && w(2) && w(3)) {
            return;
        }
        oq3.n("illegal characters in GeneralizedTime string");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0032 A[PHI: r1
      0x0032: PHI (r1v1 int) = (r1v0 int), (r1v8 int), (r1v10 int) binds: [B:9:0x0019, B:13:0x0029, B:16:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051 A[PHI: r1
      0x0051: PHI (r1v2 int) = (r1v1 int), (r1v6 int), (r1v1 int) binds: [B:17:0x0032, B:28:0x0050, B:21:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005c, code lost:
    
        if ((r1 + 1) == r0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0080, code lost:
    
        if (defpackage.jrf.h(r5, r1) <= 14) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.d0 v(byte[] r5) {
        /*
            int r0 = r5.length
            r1 = 10
            if (r0 < r1) goto L88
            r2 = 0
            boolean r2 = defpackage.jrf.e(r5, r2, r1)
            if (r2 == 0) goto L88
            r2 = 4
            boolean r2 = defpackage.jrf.j(r5, r2)
            if (r2 == 0) goto L88
            boolean r2 = defpackage.jrf.i(r5, r1)
            r3 = 14
            if (r2 == 0) goto L32
            int r1 = defpackage.jrf.h(r5, r1)
            r2 = 59
            if (r1 > r2) goto L88
            r1 = 12
            boolean r4 = defpackage.jrf.i(r5, r1)
            if (r4 == 0) goto L32
            int r1 = defpackage.jrf.h(r5, r1)
            if (r1 > r2) goto L88
            r1 = r3
        L32:
            if (r1 >= r0) goto L51
            r2 = r5[r1]
            r4 = 46
            if (r2 == r4) goto L3e
            r4 = 44
            if (r2 != r4) goto L51
        L3e:
            int r1 = r1 + 1
            r2 = r1
        L41:
            if (r2 >= r0) goto L4e
            r4 = r5[r2]
            boolean r4 = defpackage.jrf.d(r4)
            if (r4 == 0) goto L4e
            int r2 = r2 + 1
            goto L41
        L4e:
            if (r2 == r1) goto L88
            r1 = r2
        L51:
            if (r1 != r0) goto L54
            goto L82
        L54:
            r2 = r5[r1]
            r4 = 90
            if (r2 != r4) goto L5f
            int r1 = r1 + 1
            if (r1 != r0) goto L88
            goto L82
        L5f:
            boolean r0 = defpackage.jrf.f(r5, r1)
            if (r0 != 0) goto L82
            int r0 = r1 + 3
            int r2 = r5.length
            if (r0 != r2) goto L88
            r0 = r5[r1]
            r2 = 43
            if (r0 == r2) goto L74
            r2 = 45
            if (r0 != r2) goto L88
        L74:
            int r1 = r1 + 1
            boolean r0 = defpackage.jrf.i(r5, r1)
            if (r0 == 0) goto L88
            int r0 = defpackage.jrf.h(r5, r1)
            if (r0 > r3) goto L88
        L82:
            d0 r0 = new d0
            r0.<init>(r5)
            return r0
        L88:
            java.lang.String r5 = "invalid GeneralizedTime format"
            defpackage.oq3.n(r5)
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d0.v(byte[]):d0");
    }

    @Override // defpackage.q0, defpackage.i0
    public final int hashCode() {
        return hrd.n(this.a);
    }

    @Override // defpackage.q0
    public final boolean l(q0 q0Var) {
        if (!(q0Var instanceof d0)) {
            return false;
        }
        return Arrays.equals(this.a, ((d0) q0Var).a);
    }

    @Override // defpackage.q0
    public void n(pm7 pm7Var, boolean z) throws IOException {
        pm7Var.e0(24, z, this.a);
    }

    @Override // defpackage.q0
    public final boolean o() {
        return false;
    }

    @Override // defpackage.q0
    public int q(boolean z) {
        return pm7.S(this.a.length, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (r7[r0 - 2] != 48) goto L37;
     */
    @Override // defpackage.q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.q0 t() {
        /*
            r7 = this;
            java.lang.String r0 = "org.bouncycastle.asn1.allow_non_der_time"
            r1 = 0
            java.lang.String r0 = defpackage.ld9.b(r0)     // Catch: java.security.AccessControlException -> L10
            if (r0 != 0) goto Lb
            r0 = 1
            goto L11
        Lb:
            boolean r0 = defpackage.ld9.e(r0)     // Catch: java.security.AccessControlException -> L10
            goto L11
        L10:
            r0 = r1
        L11:
            byte[] r7 = r7.a
            if (r0 != 0) goto L5a
            int r0 = r7.length
            r2 = 15
            if (r0 < r2) goto L52
            int r3 = r0 + (-1)
            r4 = r7[r3]
            r5 = 90
            if (r4 != r5) goto L52
        L22:
            r4 = 57
            r5 = 14
            r6 = 48
            if (r1 == r5) goto L33
            r5 = r7[r1]
            if (r5 < r6) goto L52
            if (r5 > r4) goto L52
            int r1 = r1 + 1
            goto L22
        L33:
            if (r0 != r2) goto L36
            goto L5a
        L36:
            r1 = r7[r5]
            r5 = 46
            if (r1 != r5) goto L52
            r1 = 17
            if (r0 < r1) goto L52
        L40:
            if (r2 == r3) goto L4b
            r1 = r7[r2]
            if (r1 < r6) goto L52
            if (r1 > r4) goto L52
            int r2 = r2 + 1
            goto L40
        L4b:
            int r0 = r0 + (-2)
            r0 = r7[r0]
            if (r0 == r6) goto L52
            goto L5a
        L52:
            org.bouncycastle.asn1.DEREncodingException r7 = new org.bouncycastle.asn1.DEREncodingException
            java.lang.String r0 = "cannot emit GeneralizedTime as DER: not in DER format (see Properties.ASN1_ALLOW_NON_DER_TIME)"
            r7.<init>(r0)
            throw r7
        L5a:
            pm3 r0 = new pm3
            r0.<init>(r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d0.t():q0");
    }

    public final boolean w(int i) {
        byte b;
        byte[] bArr = this.a;
        return bArr.length > i && (b = bArr[i]) >= 48 && b <= 57;
    }
}
