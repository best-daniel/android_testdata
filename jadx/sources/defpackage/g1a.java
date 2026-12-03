package defpackage;

import android.os.Build;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g1a extends utb implements bb5 {
    public final /* synthetic */ y68 A1;
    public final /* synthetic */ y68 B1;
    public final /* synthetic */ yr C1;
    public final /* synthetic */ y68 D1;
    public final /* synthetic */ y68 E1;
    public final /* synthetic */ y68 F1;
    public final /* synthetic */ xh3 X;
    public final /* synthetic */ Function1 Y;
    public final /* synthetic */ y68 Z;
    public fha a;
    public wr9 b;
    public int c;
    public /* synthetic */ Object d;
    public final /* synthetic */ List e;
    public final /* synthetic */ lha f;
    public final /* synthetic */ View g;
    public final /* synthetic */ y68 y1;
    public final /* synthetic */ y68 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1a(List list, lha lhaVar, View view, xh3 xh3Var, Function1 function1, y68 y68Var, y68 y68Var2, y68 y68Var3, y68 y68Var4, y68 y68Var5, yr yrVar, y68 y68Var6, y68 y68Var7, y68 y68Var8, jf3 jf3Var) {
        super(2, jf3Var);
        this.e = list;
        this.f = lhaVar;
        this.g = view;
        this.X = xh3Var;
        this.Y = function1;
        this.Z = y68Var;
        this.y1 = y68Var2;
        this.z1 = y68Var3;
        this.A1 = y68Var4;
        this.B1 = y68Var5;
        this.C1 = yrVar;
        this.D1 = y68Var6;
        this.E1 = y68Var7;
        this.F1 = y68Var8;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        g1a g1aVar = new g1a(this.e, this.f, this.g, this.X, this.Y, this.Z, this.y1, this.z1, this.A1, this.B1, this.C1, this.D1, this.E1, this.F1, jf3Var);
        g1aVar.d = obj;
        return g1aVar;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((g1a) create((u25) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:50:0x0116  */
    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        WindowInsets rootWindowInsets;
        wr9 wr9Var;
        fha fhaVar;
        u25 u25Var = (u25) this.d;
        int i = this.c;
        y68 y68Var = this.z1;
        yr yrVar = this.C1;
        lha lhaVar = this.f;
        if (i != 0) {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wr9Var = this.b;
            fhaVar = this.a;
            try {
                mwc.g(obj);
                lhaVar.h0();
                this.Y.invoke(fhaVar.a);
                return iic.a;
            } catch (CancellationException e) {
                e = e;
                if (((Boolean) wr9Var.invoke()).booleanValue()) {
                    Set set = i1a.a;
                    this.E1.setValue(Boolean.TRUE);
                    wye.e(this.X, null, null, new ov1(yrVar, null, 8), 3).invokeOnCompletion(new ec(this.f, this.F1, y68Var, this.D1, this.E1));
                } else {
                    lhaVar.h0();
                }
                throw e;
            }
        }
        mwc.g(obj);
        List list = this.e;
        fha fhaVar2 = (fha) jv2.W(list);
        lhaVar.D++;
        Set set2 = i1a.a;
        int i2 = Build.VERSION.SDK_INT;
        Object p1aVar = cjf.a;
        if (i2 >= 31 && (rootWindowInsets = this.g.getRootWindowInsets()) != null) {
            int[] iArr = {0, 1, 2, 3};
            RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(iArr[0]);
            int radius = roundedCorner != null ? roundedCorner.getRadius() : 0;
            int i3 = 1;
            while (true) {
                RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(iArr[i3]);
                int radius2 = roundedCorner2 != null ? roundedCorner2.getRadius() : 0;
                if (radius < radius2) {
                    radius = radius2;
                }
                if (i3 == 3) {
                    break;
                }
                i3++;
            }
            if (radius > 0) {
                p1a p1aVar2 = q1a.a;
                rh9 rh9Var = new rh9(radius);
                p1aVar = new p1a(rh9Var, rh9Var, rh9Var, rh9Var);
            }
        }
        this.Z.setValue(p1aVar);
        this.y1.setValue(Boolean.FALSE);
        y68Var.setValue(fhaVar2.a);
        fha fhaVar3 = (fha) jv2.Q(list.size() - 2, list);
        this.A1.setValue(fhaVar3 != null ? fhaVar3.a : null);
        wr9 wr9Var2 = new wr9(7, this.B1, fhaVar2);
        try {
            gp1 gp1Var = new gp1(wr9Var2, fhaVar2, yrVar, this.D1, 4);
            this.d = null;
            this.a = fhaVar2;
            this.b = wr9Var2;
            this.c = 1;
            Object objCollect = u25Var.collect(gp1Var, this);
            zh3 zh3Var = zh3.a;
            if (objCollect == zh3Var) {
                return zh3Var;
            }
            fhaVar = fhaVar2;
            lhaVar.h0();
            this.Y.invoke(fhaVar.a);
            return iic.a;
        } catch (CancellationException e2) {
            e = e2;
            wr9Var = wr9Var2;
            if (((Boolean) wr9Var.invoke()).booleanValue()) {
                Set set3 = i1a.a;
                this.E1.setValue(Boolean.TRUE);
                wye.e(this.X, null, null, new ov1(yrVar, null, 8), 3).invokeOnCompletion(new ec(this.f, this.F1, y68Var, this.D1, this.E1));
            } else {
                lhaVar.h0();
            }
            throw e;
        }
    }
}
