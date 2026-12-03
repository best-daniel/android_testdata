package defpackage;

import android.view.View;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hu4 {
    public final /* synthetic */ int a = 1;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public Object f;

    public hu4(int i) {
        this.b = i;
        byte[] bArr = new byte[131];
        this.f = bArr;
        bArr[2] = 1;
    }

    public void a(byte[] bArr, int i, int i2) {
        if (this.d) {
            int i3 = i2 - i;
            byte[] bArrCopyOf = (byte[]) this.f;
            int length = bArrCopyOf.length;
            int i4 = this.c + i3;
            if (length < i4) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i4 * 2);
                this.f = bArrCopyOf;
            }
            System.arraycopy(bArr, i, bArrCopyOf, this.c, i3);
            this.c += i3;
        }
    }

    public void b() {
        boolean z = this.d;
        bl4 bl4Var = (bl4) this.f;
        this.c = z ? bl4Var.g() : bl4Var.k();
    }

    public void c(View view, int i) {
        bl4 bl4Var = (bl4) this.f;
        int iL = Integer.MIN_VALUE == bl4Var.a ? 0 : bl4Var.l() - bl4Var.a;
        if (iL >= 0) {
            boolean z = this.d;
            bl4 bl4Var2 = (bl4) this.f;
            if (z) {
                int iB = bl4Var2.b(view);
                bl4 bl4Var3 = (bl4) this.f;
                this.c = (Integer.MIN_VALUE != bl4Var3.a ? bl4Var3.l() - bl4Var3.a : 0) + iB;
            } else {
                this.c = bl4Var2.e(view);
            }
            this.b = i;
            return;
        }
        this.b = i;
        boolean z2 = this.d;
        bl4 bl4Var4 = (bl4) this.f;
        if (!z2) {
            int iE = bl4Var4.e(view);
            int iK = iE - ((bl4) this.f).k();
            this.c = iE;
            if (iK > 0) {
                int iG = (((bl4) this.f).g() - Math.min(0, (((bl4) this.f).g() - iL) - ((bl4) this.f).b(view))) - (((bl4) this.f).c(view) + iE);
                if (iG < 0) {
                    this.c -= Math.min(iK, -iG);
                    return;
                }
                return;
            }
            return;
        }
        int iG2 = (bl4Var4.g() - iL) - ((bl4) this.f).b(view);
        this.c = ((bl4) this.f).g() - iG2;
        if (iG2 > 0) {
            int iC = this.c - ((bl4) this.f).c(view);
            int iK2 = ((bl4) this.f).k();
            int iMin = iC - (Math.min(((bl4) this.f).e(view) - iK2, 0) + iK2);
            if (iMin < 0) {
                this.c = Math.min(iG2, -iMin) + this.c;
            }
        }
    }

    public boolean d(int i) {
        if (!this.d) {
            return false;
        }
        this.c -= i;
        this.d = false;
        this.e = true;
        return true;
    }

    public void e(int i) {
        this.d |= i > 0;
        this.b += i;
    }

    public void f() {
        switch (this.a) {
            case 1:
                this.b = -1;
                this.c = Integer.MIN_VALUE;
                this.d = false;
                this.e = false;
                break;
            default:
                this.d = false;
                this.e = false;
                break;
        }
    }

    public void g(int i) {
        crf.q(!this.d);
        boolean z = i == this.b;
        this.d = z;
        if (z) {
            this.c = 3;
            this.e = false;
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder("AnchorInfo{mPosition=");
                sb.append(this.b);
                sb.append(", mCoordinate=");
                sb.append(this.c);
                sb.append(", mLayoutFromEnd=");
                sb.append(this.d);
                sb.append(", mValid=");
                return oe9.o(sb, this.e, '}');
            default:
                return super.toString();
        }
    }

    public hu4(a39 a39Var) {
        this.f = a39Var;
    }

    public hu4() {
        f();
    }
}
