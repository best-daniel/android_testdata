package defpackage;

import android.graphics.Canvas;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import io.livekit.android.room.a;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gr extends mv6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr(wsc wscVar, lw6 lw6Var, wsc wscVar2) {
        super(1);
        this.a = 0;
        this.b = wscVar;
        this.d = lw6Var;
        this.c = wscVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        oc4 oc4Var;
        boolean z = true;
        boolean zBooleanValue = false;
        Object[] objArr = 0;
        iccVar = null;
        icc iccVar = null;
        switch (this.a) {
            case 0:
                wsc wscVar = (wsc) this.b;
                lw6 lw6Var = (lw6) this.d;
                wsc wscVar2 = (wsc) this.c;
                qi1 qi1VarB = ((pc4) obj).p0().B();
                if (wscVar.getView().getVisibility() != 8) {
                    wscVar.P1 = true;
                    mp8 mp8Var = lw6Var.B1;
                    zk zkVar = mp8Var instanceof zk ? (zk) mp8Var : null;
                    if (zkVar != null) {
                        Canvas canvasA = dk.a(qi1VarB);
                        zkVar.getAndroidViewsHandler$ui().getClass();
                        wscVar2.draw(canvasA);
                    }
                    wscVar.P1 = false;
                }
                return iic.a;
            case 1:
                return new qs(objArr == true ? 1 : 0, (SnapshotStateList) this.b, this.c, (dt) this.d);
            case 2:
                SnapshotStateList snapshotStateList = (SnapshotStateList) this.b;
                n98 n98Var = (n98) this.c;
                snapshotStateList.add(n98Var);
                return new qs((l44) this.d, n98Var, snapshotStateList);
            case 3:
                sa4 sa4Var = (sa4) obj;
                if (!sa4Var.B1) {
                    return xdc.b;
                }
                if (sa4Var.E1 != null) {
                    o86.b("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                }
                Function1 function1 = sa4Var.C1;
                ta4 ta4Var = function1 != null ? (ta4) function1.invoke((qa4) this.b) : null;
                sa4Var.E1 = ta4Var;
                Object[] objArr2 = ta4Var != null;
                if (objArr2 != false) {
                    ((lm) ((zk) anf.k((sa4) this.c)).m133getDragAndDropManager()).b.add(sa4Var);
                }
                jo9 jo9Var = (jo9) this.d;
                if (!jo9Var.a && objArr2 == false) {
                    z = false;
                }
                jo9Var.a = z;
                return xdc.a;
            case 4:
                ydc ydcVar = (ydc) obj;
                sa4 sa4Var2 = (sa4) ydcVar;
                if (!((lm) ((zk) anf.k((sa4) this.c)).m133getDragAndDropManager()).b.contains(sa4Var2) || !fpd.d(sa4Var2, nof.b((qa4) this.d))) {
                    return xdc.a;
                }
                ((oo9) this.b).a = ydcVar;
                return xdc.c;
            case 5:
                fw9 fw9Var = (fw9) obj;
                ykb ykbVar = (ykb) this.c;
                ykb ykbVar2 = (ykb) this.b;
                fw9Var.b(ykbVar2 != null ? ((Number) ykbVar2.getValue()).floatValue() : 1.0f);
                fw9Var.m(ykbVar != null ? ((Number) ykbVar.getValue()).floatValue() : 1.0f);
                fw9Var.n(ykbVar != null ? ((Number) ykbVar.getValue()).floatValue() : 1.0f);
                ykb ykbVar3 = (ykb) this.d;
                fw9Var.v(ykbVar3 != null ? ((icc) ykbVar3.getValue()).a : icc.b);
                return iic.a;
            case 6:
                hdc hdcVar = ((hq4) this.c).a;
                ht4 ht4Var = (ht4) this.d;
                int iOrdinal = ((xp4) obj).ordinal();
                if (iOrdinal == 0) {
                    haa haaVar = hdcVar.d;
                    if (haaVar != null) {
                        iccVar = new icc(haaVar.b);
                    } else {
                        haa haaVar2 = ht4Var.a.d;
                        if (haaVar2 != null) {
                            iccVar = new icc(haaVar2.b);
                        }
                    }
                } else if (iOrdinal == 1) {
                    iccVar = (icc) this.b;
                } else {
                    if (iOrdinal != 2) {
                        x21.d();
                        return null;
                    }
                    haa haaVar3 = ht4Var.a.d;
                    if (haaVar3 != null) {
                        iccVar = new icc(haaVar3.b);
                    } else {
                        haa haaVar4 = hdcVar.d;
                        if (haaVar4 != null) {
                            iccVar = new icc(haaVar4.b);
                        }
                    }
                }
                return new icc(iccVar != null ? iccVar.a : icc.b);
            case 7:
                l55 l55Var = (l55) obj;
                if (!rg6.d(l55Var, (l55) this.b)) {
                    if (rg6.d(l55Var, ((z45) this.c).c)) {
                        oq3.j("Focus search landed at the root.");
                        return null;
                    }
                    zBooleanValue = ((Boolean) ((Function1) this.d).invoke(l55Var)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            case 8:
                pc4 pc4Var = (pc4) obj;
                nw6 nw6Var = (nw6) this.b;
                si1 si1Var = nw6Var.a;
                oc4 oc4Var2 = nw6Var.b;
                nw6Var.b = (oc4) this.c;
                try {
                    p24 p24VarF = pc4Var.p0().F();
                    vv6 vv6VarH = pc4Var.p0().H();
                    qi1 qi1VarB2 = pc4Var.p0().B();
                    long jL = pc4Var.p0().L();
                    pi5 pi5Var = (pi5) pc4Var.p0().b;
                    Function1 function2 = (Function1) this.d;
                    p24 p24VarF2 = si1Var.b.F();
                    vv6 vv6VarH2 = si1Var.b.H();
                    qi1 qi1VarB3 = si1Var.b.B();
                    long jL2 = si1Var.b.L();
                    b20 b20Var = si1Var.b;
                    try {
                        pi5 pi5Var2 = (pi5) b20Var.b;
                        b20Var.X(p24VarF);
                        b20Var.Z(vv6VarH);
                        b20Var.W(qi1VarB2);
                        b20Var.a0(jL);
                        b20Var.b = pi5Var;
                        qi1VarB2.i();
                        try {
                            function2.invoke(nw6Var);
                            qi1VarB2.o();
                            b20 b20Var2 = si1Var.b;
                            b20Var2.X(p24VarF2);
                            b20Var2.Z(vv6VarH2);
                            b20Var2.W(qi1VarB3);
                            b20Var2.a0(jL2);
                            b20Var2.b = pi5Var2;
                            nw6Var.b = oc4Var2;
                            return iic.a;
                        } catch (Throwable th) {
                            oc4Var = oc4Var2;
                            try {
                                qi1VarB2.o();
                                b20 b20Var3 = si1Var.b;
                                b20Var3.X(p24VarF2);
                                b20Var3.Z(vv6VarH2);
                                b20Var3.W(qi1VarB3);
                                b20Var3.a0(jL2);
                                b20Var3.b = pi5Var2;
                                throw th;
                            } catch (Throwable th2) {
                                th = th2;
                                nw6Var.b = oc4Var;
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        oc4Var = oc4Var2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    oc4Var = oc4Var2;
                }
                break;
            default:
                a aVar = (a) this.b;
                LinkedHashMap linkedHashMap = aVar.k;
                String str = (String) this.c;
                ji1 ji1Var = (ji1) this.d;
                synchronized (linkedHashMap) {
                    if (aVar.k.get(str) == ji1Var) {
                        aVar.k.remove(str);
                    }
                    break;
                }
                return iic.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gr(int i, Object obj, Object obj2, Object obj3) {
        super(1);
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
