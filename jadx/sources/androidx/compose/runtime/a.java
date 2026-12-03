package androidx.compose.runtime;

import defpackage.bb5;
import defpackage.dv9;
import defpackage.g68;
import defpackage.gfc;
import defpackage.ih1;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.n58;
import defpackage.oe9;
import defpackage.oq3;
import defpackage.xua;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends dv9 implements bb5 {
    public int b;
    public int c;
    public int d;
    public int e;
    public /* synthetic */ Object f;
    public final /* synthetic */ ComposePausableCompositionException g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ComposePausableCompositionException composePausableCompositionException, jf3 jf3Var) {
        super(2, jf3Var);
        this.g = composePausableCompositionException;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        a aVar = new a(this.g, jf3Var);
        aVar.f = obj;
        return aVar;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((a) create((xua) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        xua xuaVar;
        int i;
        int i2;
        int i3;
        String strJ;
        int i4;
        int i5;
        String str;
        ComposePausableCompositionException composePausableCompositionException = this.g;
        g68 g68Var = composePausableCompositionException.a;
        n58 n58Var = composePausableCompositionException.c;
        int i6 = this.e;
        if (i6 == 0) {
            mwc.g(obj);
            xuaVar = (xua) this.f;
            i = 0;
            i2 = 0;
            i3 = 0;
        } else {
            if (i6 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.d;
            i2 = this.c;
            i3 = this.b;
            xuaVar = (xua) this.f;
            mwc.g(obj);
        }
        if (i3 >= Math.min(composePausableCompositionException.d + 10, n58Var.b)) {
            return iic.a;
        }
        int i7 = i3 + 1;
        int iC = n58Var.c(i3);
        switch (iC) {
            case 0:
                strJ = "up";
                break;
            case 1:
                String strH = ih1.h(g68Var.f(i2), "down ");
                i2++;
                strJ = strH;
                break;
            case 2:
                strJ = "remove " + n58Var.c(i7) + ' ' + n58Var.c(i3 + 2);
                i7 = i3 + 3;
                break;
            case 3:
                strJ = "move " + n58Var.c(i7) + ' ' + n58Var.c(i3 + 2) + ' ' + n58Var.c(i3 + 3);
                i7 = i3 + 4;
                break;
            case 4:
                strJ = "clear";
                break;
            case 5:
                i4 = i3 + 2;
                int iC2 = n58Var.c(i7);
                i5 = i2 + 1;
                str = "insertBottomUp " + iC2 + ' ' + g68Var.f(i2);
                int i8 = i4;
                strJ = str;
                i7 = i8;
                i2 = i5;
                break;
            case 6:
                i4 = i3 + 2;
                int iC3 = n58Var.c(i7);
                i5 = i2 + 1;
                str = "insertTopDown " + iC3 + ' ' + g68Var.f(i2);
                int i9 = i4;
                strJ = str;
                i7 = i9;
                i2 = i5;
                break;
            case 7:
                Object objF = g68Var.f(i2);
                objF.getClass();
                gfc.d(2, objF);
                i2 += 2;
                strJ = "apply " + ((bb5) objF);
                break;
            case 8:
                strJ = "reuse " + composePausableCompositionException.b.f(i);
                i++;
                break;
            case 9:
                strJ = "recompose pending";
                break;
            default:
                strJ = oe9.j(iC, "unknown op: ");
                break;
        }
        this.f = xuaVar;
        this.b = i7;
        this.c = i2;
        this.d = i;
        this.e = 1;
        xuaVar.b(this, i3 + ": " + strJ);
        return zh3.a;
    }
}
