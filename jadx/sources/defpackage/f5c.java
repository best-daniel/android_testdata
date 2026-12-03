package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f5c {
    public final e5c a;
    public final m48 b;
    public final long c;
    public final float d;
    public final float e;
    public final ArrayList f;

    public f5c(e5c e5cVar, m48 m48Var, long j) {
        this.a = e5cVar;
        this.b = m48Var;
        this.c = j;
        ArrayList arrayList = m48Var.h;
        float fD = 0.0f;
        this.d = arrayList.isEmpty() ? 0.0f : ((pr8) arrayList.get(0)).a.d.d(0);
        if (!arrayList.isEmpty()) {
            pr8 pr8Var = (pr8) jv2.W(arrayList);
            d5c d5cVar = pr8Var.a.d;
            fD = d5cVar.d(d5cVar.g - 1) + pr8Var.f;
        }
        this.e = fD;
        this.f = m48Var.g;
    }

    public final eu9 a(int i) {
        m48 m48Var = this.b;
        m48Var.k(i);
        int length = ((su) m48Var.a.b).b.length();
        ArrayList arrayList = m48Var.h;
        pr8 pr8Var = (pr8) arrayList.get(i == length ? arrayList.size() - 1 : njf.b(i, arrayList));
        return pr8Var.a.d.f.isRtlCharAt(pr8Var.d(i)) ? eu9.b : eu9.a;
    }

    public final fn9 b(int i) {
        float fJ;
        float fJ2;
        float fI;
        float fI2;
        m48 m48Var = this.b;
        m48Var.j(i);
        ArrayList arrayList = m48Var.h;
        pr8 pr8Var = (pr8) arrayList.get(njf.b(i, arrayList));
        fo foVar = pr8Var.a;
        int iD = pr8Var.d(i);
        CharSequence charSequence = foVar.e;
        if (iD < 0 || iD >= charSequence.length()) {
            StringBuilder sbM = px3.m(iD, "offset(", ") is out of bounds [0,");
            sbM.append(charSequence.length());
            sbM.append(')');
            p86.a(sbM.toString());
        }
        d5c d5cVar = foVar.d;
        int iG = d5cVar.g(iD);
        float fH = d5cVar.h(iG);
        float fE = d5cVar.e(iG);
        Layout layout = d5cVar.f;
        boolean z = layout.getParagraphDirection(iG) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iD);
        if (!z || zIsRtlCharAt) {
            if (z && zIsRtlCharAt) {
                fI = d5cVar.j(iD, false);
                fI2 = d5cVar.j(iD + 1, true);
            } else if (zIsRtlCharAt) {
                fI = d5cVar.i(iD, false);
                fI2 = d5cVar.i(iD + 1, true);
            } else {
                fJ = d5cVar.j(iD, false);
                fJ2 = d5cVar.j(iD + 1, true);
            }
            float f = fI;
            fJ = fI2;
            fJ2 = f;
        } else {
            fJ = d5cVar.i(iD, false);
            fJ2 = d5cVar.i(iD + 1, true);
        }
        RectF rectF = new RectF(fJ, fH, fJ2, fE);
        return pr8Var.a(new fn9(rectF.left, rectF.top, rectF.right, rectF.bottom));
    }

    public final fn9 c(int i) {
        m48 m48Var = this.b;
        m48Var.k(i);
        int length = ((su) m48Var.a.b).b.length();
        ArrayList arrayList = m48Var.h;
        pr8 pr8Var = (pr8) arrayList.get(i == length ? arrayList.size() - 1 : njf.b(i, arrayList));
        fo foVar = pr8Var.a;
        int iD = pr8Var.d(i);
        CharSequence charSequence = foVar.e;
        d5c d5cVar = foVar.d;
        if (iD < 0 || iD > charSequence.length()) {
            StringBuilder sbM = px3.m(iD, "offset(", ") is out of bounds [0,");
            sbM.append(charSequence.length());
            sbM.append(']');
            p86.a(sbM.toString());
        }
        float fI = d5cVar.i(iD, false);
        int iG = d5cVar.g(iD);
        return pr8Var.a(new fn9(fI, d5cVar.h(iG), fI, d5cVar.e(iG)));
    }

    public final boolean d() {
        m48 m48Var = this.b;
        return m48Var.c || ((float) ((int) (this.c & 4294967295L))) < m48Var.e;
    }

    public final boolean e() {
        return ((float) ((int) (this.c >> 32))) < this.b.d || d();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f5c) {
            f5c f5cVar = (f5c) obj;
            if (rg6.d(this.a, f5cVar.a) && this.b == f5cVar.b && xa6.a(this.c, f5cVar.c) && this.d == f5cVar.d && this.e == f5cVar.e && this.f.equals(f5cVar.f)) {
                return true;
            }
        }
        return false;
    }

    public final float f(int i) {
        m48 m48Var = this.b;
        m48Var.l(i);
        ArrayList arrayList = m48Var.h;
        pr8 pr8Var = (pr8) arrayList.get(njf.c(i, arrayList));
        fo foVar = pr8Var.a;
        int i2 = i - pr8Var.d;
        d5c d5cVar = foVar.d;
        return d5cVar.f.getLineLeft(i2) + (i2 == d5cVar.g + (-1) ? d5cVar.j : 0.0f);
    }

    public final float g(int i) {
        m48 m48Var = this.b;
        m48Var.l(i);
        ArrayList arrayList = m48Var.h;
        pr8 pr8Var = (pr8) arrayList.get(njf.c(i, arrayList));
        fo foVar = pr8Var.a;
        int i2 = i - pr8Var.d;
        d5c d5cVar = foVar.d;
        return d5cVar.f.getLineRight(i2) + (i2 == d5cVar.g + (-1) ? d5cVar.k : 0.0f);
    }

    public final int h(int i) {
        m48 m48Var = this.b;
        m48Var.l(i);
        ArrayList arrayList = m48Var.h;
        pr8 pr8Var = (pr8) arrayList.get(njf.c(i, arrayList));
        fo foVar = pr8Var.a;
        return foVar.d.f.getLineStart(i - pr8Var.d) + pr8Var.b;
    }

    public final int hashCode() {
        return this.f.hashCode() + ksb.f(ksb.f(hh3.e((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31), this.d, 31), this.e, 31);
    }

    public final eu9 i(int i) {
        m48 m48Var = this.b;
        m48Var.k(i);
        int length = ((su) m48Var.a.b).b.length();
        ArrayList arrayList = m48Var.h;
        pr8 pr8Var = (pr8) arrayList.get(i == length ? arrayList.size() - 1 : njf.b(i, arrayList));
        fo foVar = pr8Var.a;
        int iD = pr8Var.d(i);
        d5c d5cVar = foVar.d;
        return d5cVar.f.getParagraphDirection(d5cVar.g(iD)) == 1 ? eu9.a : eu9.b;
    }

    public final ko j(int i, int i2) {
        m48 m48Var = this.b;
        su suVar = (su) m48Var.a.b;
        if (i < 0 || i > i2 || i2 > suVar.b.length()) {
            StringBuilder sbN = ch0.n("Start(", i, ") or End(", i2, ") is out of range [0..");
            sbN.append(suVar.b.length());
            sbN.append("), or start > end!");
            p86.a(sbN.toString());
        }
        if (i == i2) {
            return oo.a();
        }
        ko koVarA = oo.a();
        njf.e(m48Var.h, faf.d(i, i2), new xe2(koVarA, i, i2, 2));
        return koVarA;
    }

    public final long k(int i) {
        int iT;
        int iE;
        int iE2;
        m48 m48Var = this.b;
        m48Var.k(i);
        int length = ((su) m48Var.a.b).b.length();
        ArrayList arrayList = m48Var.h;
        pr8 pr8Var = (pr8) arrayList.get(i == length ? arrayList.size() - 1 : njf.b(i, arrayList));
        fo foVar = pr8Var.a;
        int iD = pr8Var.d(i);
        w0 w0VarK = foVar.d.k();
        if (w0VarK.B(w0VarK.T(iD))) {
            w0VarK.k(iD);
            iT = iD;
            while (iT != -1 && (!w0VarK.B(iT) || w0VarK.x(iT))) {
                iT = w0VarK.T(iT);
            }
        } else {
            w0VarK.k(iD);
            if (w0VarK.A(iD)) {
                iT = (!w0VarK.y(iD) || w0VarK.w(iD)) ? w0VarK.T(iD) : iD;
            } else {
                iT = w0VarK.w(iD) ? w0VarK.T(iD) : -1;
            }
        }
        if (iT == -1) {
            iT = iD;
        }
        if (w0VarK.x(w0VarK.E(iD))) {
            w0VarK.k(iD);
            iE = iD;
            while (iE != -1 && (w0VarK.B(iE) || !w0VarK.x(iE))) {
                iE = w0VarK.E(iE);
            }
        } else {
            w0VarK.k(iD);
            if (w0VarK.w(iD)) {
                if (!w0VarK.y(iD) || w0VarK.A(iD)) {
                    iE2 = w0VarK.E(iD);
                    iE = iE2;
                } else {
                    iE = iD;
                }
            } else if (w0VarK.A(iD)) {
                iE2 = w0VarK.E(iD);
                iE = iE2;
            } else {
                iE = -1;
            }
        }
        if (iE != -1) {
            iD = iE;
        }
        return pr8Var.b(faf.d(iT, iD), false);
    }

    public final boolean l(int i) {
        m48 m48Var = this.b;
        m48Var.l(i);
        ArrayList arrayList = m48Var.h;
        Layout layout = ((pr8) arrayList.get(njf.c(i, arrayList))).a.d.f;
        ThreadLocal threadLocal = h5c.a;
        return layout.getEllipsisCount(i) > 0;
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.a + ", multiParagraph=" + this.b + ", size=" + ((Object) xa6.b(this.c)) + ", firstBaseline=" + this.d + ", lastBaseline=" + this.e + ", placeholderRects=" + this.f + ')';
    }
}
