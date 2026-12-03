package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.InvalidMarkException;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d9e extends v7e {
    public final ArrayDeque a;
    public ArrayDeque b;
    public int c;
    public boolean d;
    public int e;
    public static final u8e f = new u8e();
    public static final v8e g = new v8e();
    public static final w8e X = new w8e();
    public static final x8e Y = new x8e();

    public d9e() {
        this.e = 0;
        this.a = new ArrayDeque();
    }

    public final void B(int i) throws IOException {
        ArrayDeque arrayDeque;
        if (this.d) {
            return;
        }
        v7e[] v7eVarArr = new v7e[i];
        int i2 = i - 1;
        int i3 = 0;
        while (true) {
            arrayDeque = this.a;
            if (i2 < 0) {
                break;
            }
            v7e v7eVar = (v7e) arrayDeque.pollLast();
            v7eVarArr[i2] = v7eVar;
            i3 += v7eVar.i();
            i2--;
        }
        byte[] bArr = new byte[i3];
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            v7e v7eVar2 = v7eVarArr[i5];
            int i6 = v7eVar2.i();
            v7eVar2.s(bArr, i4, i6);
            i4 += i6;
            v7eVar2.close();
        }
        hee heeVar = iee.a;
        arrayDeque.add(new hee(bArr, 0, i3));
    }

    public final int C(c9e c9eVar, int i, Object obj, int i2) throws IOException {
        h(i);
        ArrayDeque arrayDeque = this.a;
        if (!arrayDeque.isEmpty() && ((v7e) arrayDeque.peek()).i() == 0) {
            J();
        }
        while (i > 0 && !arrayDeque.isEmpty()) {
            v7e v7eVar = (v7e) arrayDeque.peek();
            int iMin = Math.min(i, v7eVar.i());
            i2 = c9eVar.a(v7eVar, iMin, obj, i2);
            i -= iMin;
            this.c -= iMin;
            if (((v7e) arrayDeque.peek()).i() == 0) {
                J();
            }
        }
        if (i <= 0) {
            return i2;
        }
        oq3.h("Failed executing read operation");
        return 0;
    }

    public final int D(b9e b9eVar, int i, Object obj, int i2) {
        try {
            return C(b9eVar, i, obj, i2);
        } catch (IOException e) {
            oq3.h(e);
            return 0;
        }
    }

    public final void J() throws IOException {
        boolean z = this.d;
        ArrayDeque arrayDeque = this.a;
        if (z) {
            this.b.add((v7e) arrayDeque.remove());
            v7e v7eVar = (v7e) arrayDeque.peek();
            if (v7eVar != null) {
                v7eVar.c();
            }
        } else {
            ((v7e) arrayDeque.remove()).close();
        }
        if (this.e > arrayDeque.size()) {
            this.e = arrayDeque.size();
        }
    }

    @Override // defpackage.v7e
    public final boolean a() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (!((v7e) it.next()).a()) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.v7e
    public final void c() throws IOException {
        ArrayDeque arrayDeque = this.b;
        ArrayDeque arrayDeque2 = this.a;
        if (arrayDeque == null) {
            this.b = new ArrayDeque(Math.min(arrayDeque2.size(), 16));
        }
        while (!this.b.isEmpty()) {
            ((v7e) this.b.remove()).close();
        }
        this.d = true;
        v7e v7eVar = (v7e) arrayDeque2.peek();
        if (v7eVar != null) {
            v7eVar.c();
        }
    }

    @Override // defpackage.v7e, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        while (true) {
            ArrayDeque arrayDeque = this.a;
            if (arrayDeque.isEmpty()) {
                break;
            } else {
                ((v7e) arrayDeque.remove()).close();
            }
        }
        if (this.b != null) {
            while (!this.b.isEmpty()) {
                ((v7e) this.b.remove()).close();
            }
        }
        this.e = 0;
    }

    @Override // defpackage.v7e
    public final void f() {
        if (!this.d) {
            throw new InvalidMarkException();
        }
        ArrayDeque arrayDeque = this.a;
        v7e v7eVar = (v7e) arrayDeque.peek();
        if (v7eVar != null) {
            int i = v7eVar.i();
            v7eVar.f();
            this.c = (v7eVar.i() - i) + this.c;
        }
        while (true) {
            v7e v7eVar2 = (v7e) this.b.pollLast();
            if (v7eVar2 == null) {
                return;
            }
            v7eVar2.f();
            arrayDeque.addFirst(v7eVar2);
            this.c = v7eVar2.i() + this.c;
        }
    }

    @Override // defpackage.v7e
    public final int i() {
        return this.c;
    }

    @Override // defpackage.v7e
    public final int l() {
        return D(f, 1, null, 0);
    }

    @Override // defpackage.v7e
    public final void p(int i) {
        D(g, i, null, 0);
    }

    @Override // defpackage.v7e
    public final void s(byte[] bArr, int i, int i2) {
        D(X, i2, bArr, i);
    }

    @Override // defpackage.v7e
    public final void t(OutputStream outputStream, int i) throws IOException {
        C(Y, i, outputStream, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        r1 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [v7e] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [v7e] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [d9e] */
    /* JADX WARN: Type inference failed for: r1v3, types: [d9e] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // defpackage.v7e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.v7e u(int r9) throws java.io.IOException {
        /*
            r8 = this;
            if (r9 > 0) goto L5
            hee r8 = defpackage.iee.a
            return r8
        L5:
            r8.h(r9)
            int r0 = r8.c
            int r0 = r0 - r9
            r8.c = r0
            r0 = 0
            r1 = r0
        Lf:
            java.util.ArrayDeque r2 = r8.a
            java.lang.Object r3 = r2.peek()
            v7e r3 = (defpackage.v7e) r3
            int r4 = r3.i()
            if (r4 <= r9) goto L23
            v7e r9 = r3.u(r9)
            r3 = 0
            goto L47
        L23:
            boolean r5 = r8.d
            if (r5 == 0) goto L2f
            v7e r3 = r3.u(r4)
            r8.J()
            goto L43
        L2f:
            java.lang.Object r3 = r2.poll()
            v7e r3 = (defpackage.v7e) r3
            int r5 = r8.e
            int r6 = r2.size()
            if (r5 <= r6) goto L43
            int r5 = r2.size()
            r8.e = r5
        L43:
            int r9 = r9 - r4
            r7 = r3
            r3 = r9
            r9 = r7
        L47:
            if (r0 != 0) goto L4b
            r0 = r9
            goto L68
        L4b:
            if (r1 != 0) goto L65
            d9e r1 = new d9e
            r4 = 2
            if (r3 != 0) goto L53
            goto L5e
        L53:
            int r2 = r2.size()
            int r2 = r2 + r4
            r4 = 16
            int r4 = java.lang.Math.min(r2, r4)
        L5e:
            r1.<init>(r4)
            r1.z(r0)
            r0 = r1
        L65:
            r1.z(r9)
        L68:
            if (r3 > 0) goto L6b
            return r0
        L6b:
            r9 = r3
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d9e.u(int):v7e");
    }

    public final void z(v7e v7eVar) throws IOException {
        boolean z = this.d;
        ArrayDeque arrayDeque = this.a;
        boolean z2 = z && arrayDeque.isEmpty();
        int i = v7eVar.i();
        if (i >= 1024) {
            int i2 = this.e;
            if (i2 > 1) {
                B(i2);
            }
            this.e = 0;
            arrayDeque.add(v7eVar);
            this.c += i;
        } else {
            arrayDeque.add(v7eVar);
            this.c += i;
            int i3 = this.e + 1;
            this.e = i3;
            if (i3 >= 1000) {
                B(i3);
                this.e = 0;
            }
        }
        if (z2) {
            ((v7e) arrayDeque.peek()).c();
        }
    }

    public d9e(int i) {
        this.e = 0;
        this.a = new ArrayDeque(i);
    }
}
