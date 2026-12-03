package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cr extends cu2 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cr(ViewGroup viewGroup, int i) {
        super(1);
        this.d = i;
        this.e = viewGroup;
    }

    @Override // defpackage.cu2
    public final n0d p(n0d n0dVar, List list) {
        int i = this.d;
        ViewGroup viewGroup = this.e;
        switch (i) {
            case 0:
                return ((wsc) viewGroup).l(n0dVar);
            default:
                j44 j44Var = (j44) viewGroup;
                if (j44Var.D1) {
                    return n0dVar;
                }
                View childAt = j44Var.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, j44Var.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, j44Var.getHeight() - childAt.getBottom());
                return (iMax == 0 && iMax2 == 0 && iMax3 == 0 && iMax4 == 0) ? n0dVar : n0dVar.a.r(iMax, iMax2, iMax3, iMax4);
        }
    }

    @Override // defpackage.cu2
    public final u5c q(uzc uzcVar, u5c u5cVar) {
        int i = this.d;
        ViewGroup viewGroup = this.e;
        switch (i) {
            case 0:
                v86 v86Var = (v86) ((wsc) viewGroup).Q1.T1.d;
                if (!v86Var.g2.B1) {
                    return u5cVar;
                }
                long jF = gwe.f(v86Var.P(0L));
                int i2 = (int) (jF >> 32);
                if (i2 < 0) {
                    i2 = 0;
                }
                int i3 = (int) (jF & 4294967295L);
                if (i3 < 0) {
                    i3 = 0;
                }
                long jM = j3f.e(v86Var).m();
                int i4 = (int) (jM >> 32);
                int i5 = (int) (jM & 4294967295L);
                long j = v86Var.c;
                long jF2 = gwe.f(v86Var.P((((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L)));
                int i6 = i4 - ((int) (jF2 >> 32));
                if (i6 < 0) {
                    i6 = 0;
                }
                int i7 = i5 - ((int) (jF2 & 4294967295L));
                int i8 = i7 >= 0 ? i7 : 0;
                return (i2 == 0 && i3 == 0 && i6 == 0 && i8 == 0) ? u5cVar : new u5c(15, kr.k((r96) u5cVar.b, i2, i3, i6, i8), kr.k((r96) u5cVar.c, i2, i3, i6, i8));
            default:
                j44 j44Var = (j44) viewGroup;
                if (j44Var.D1) {
                    return u5cVar;
                }
                View childAt = j44Var.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, j44Var.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, j44Var.getHeight() - childAt.getBottom());
                if (iMax == 0 && iMax2 == 0 && iMax3 == 0 && iMax4 == 0) {
                    return u5cVar;
                }
                r96 r96VarC = r96.c(iMax, iMax2, iMax3, iMax4);
                int i9 = r96VarC.a;
                r96 r96Var = (r96) u5cVar.b;
                int i10 = r96VarC.b;
                int i11 = r96VarC.c;
                int i12 = r96VarC.d;
                return new u5c(15, n0d.e(r96Var, i9, i10, i11, i12), n0d.e((r96) u5cVar.c, i9, i10, i11, i12));
        }
    }
}
