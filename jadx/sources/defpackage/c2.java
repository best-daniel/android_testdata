package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import io.livekit.android.room.a;
import io.livekit.android.room.c;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c2 extends mv6 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(k44 k44Var, n98 n98Var) {
        super(2);
        this.a = 9;
        this.b = n98Var;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:65:0x0107  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c6  */
    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        r08 r08Var = r08.b;
        boolean z = false;
        iic iicVar = iic.a;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Number) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ((d2) obj3).a(qc5Var, 0);
                } else {
                    qc5Var.Y();
                }
                return iicVar;
            case 1:
                ((ul) obj3).h(((Number) obj).intValue(), (vta) obj2);
                return iicVar;
            case 2:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                qc5 qc5Var2 = (qc5) composer2;
                if (qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    Object objS = qc5Var2.S();
                    if (objS == s43.a) {
                        objS = jb.C1;
                        qc5Var2.o0(objS);
                    }
                    i48.c(sta.b(r08Var, false, (Function1) objS), (bb5) ((y68) obj3).getValue(), qc5Var2, 0);
                } else {
                    qc5Var2.Y();
                }
                return iicVar;
            case 3:
                ((Number) obj2).intValue();
                ((np) obj3).c((Composer) obj, 9);
                return iicVar;
            case 4:
                xp4 xp4Var = (xp4) obj;
                xp4 xp4Var2 = (xp4) obj2;
                xp4 xp4Var3 = xp4.c;
                if (xp4Var == xp4Var3 && xp4Var2 == xp4Var3 && !((ht4) obj3).a.e) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 5:
                String str = (String) obj;
                str.getClass();
                return Boolean.valueOf(str.equals((String) obj3));
            case 6:
                zf1 zf1Var = (zf1) obj2;
                ((String) obj).getClass();
                return Boolean.valueOf(zf1Var == ((zf1) obj3));
            case 7:
                ((Number) obj2).intValue();
                ((n43) obj3).a((Composer) obj, bc3.h(1));
                return iicVar;
            case 8:
                Modifier modifier = (Modifier) obj;
                Modifier modifierE = (s08) obj2;
                Composer composer3 = (Composer) obj3;
                if (modifierE instanceof r43) {
                    Function3 function3 = ((r43) modifierE).b;
                    gfc.d(3, function3);
                    modifierE = gjf.e(composer3, (Modifier) function3.invoke(r08Var, composer3, 0));
                }
                return modifier.e(modifierE);
            case 9:
                Composer composer4 = (Composer) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    qc5 qc5Var3 = (qc5) composer4;
                    if (qc5Var3.G()) {
                        qc5Var3.Y();
                    } else {
                        j33.a.invoke((n98) obj3, composer4, 0);
                    }
                } else {
                    j33.a.invoke((n98) obj3, composer4, 0);
                }
                return iicVar;
            case 10:
                ((Number) obj2).intValue();
                nnf.a((l44) obj3, (Composer) obj, bc3.h(1));
                return iicVar;
            case 11:
                ((Number) obj2).intValue();
                ((j44) obj3).a((Composer) obj, bc3.h(1));
                return iicVar;
            case 12:
                um4 um4Var = (um4) obj2;
                ((rl4) obj).getClass();
                um4Var.getClass();
                gm4 gm4Var = (gm4) obj3;
                nd3 nd3Var = gm4Var.B1;
                if (nd3Var != null) {
                    nd3Var.accept(um4Var);
                }
                gm4Var.e.i(um4Var.a);
                gm4Var.f = true;
                return iicVar;
            case 13:
                Composer composer5 = (Composer) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                qc5 qc5Var4 = (qc5) composer5;
                if (qc5Var4.V(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    List list = (List) obj3;
                    int size = list.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        bb5 bb5Var = (bb5) list.get(i2);
                        int iHashCode = Long.hashCode(qc5Var4.T);
                        m43.r.getClass();
                        h1 h1Var = l43.c;
                        qc5Var4.i0();
                        if (qc5Var4.S) {
                            qc5Var4.l(h1Var);
                        } else {
                            qc5Var4.r0();
                        }
                        bjf.j(l43.g, qc5Var4, Integer.valueOf(iHashCode));
                        bb5Var.invoke(qc5Var4, 0);
                        qc5Var4.q(true);
                    }
                } else {
                    qc5Var4.Y();
                }
                return iicVar;
            case 14:
                Composer composer6 = (Composer) obj;
                if ((((Number) obj2).intValue() & 11) == 2) {
                    qc5 qc5Var5 = (qc5) composer6;
                    if (qc5Var5.G()) {
                        qc5Var5.Y();
                    } else {
                        ((z23) obj3).invoke(composer6, 6);
                    }
                } else {
                    ((z23) obj3).invoke(composer6, 6);
                }
                return iicVar;
            case 15:
                Composer composer7 = (Composer) obj;
                if ((((Number) obj2).intValue() & 11) == 2) {
                    qc5 qc5Var6 = (qc5) composer7;
                    if (qc5Var6.G()) {
                        qc5Var6.Y();
                    } else {
                        ((hp) obj3).Content(composer7, 8);
                    }
                } else {
                    ((hp) obj3).Content(composer7, 8);
                }
                return iicVar;
            case 16:
                ((Number) obj2).intValue();
                ((y59) obj3).a((Composer) obj, bc3.h(1));
                return iicVar;
            case 17:
                rb3 rb3Var = (rb3) obj;
                rb3 rb3Var2 = (rb3) obj2;
                a aVar = (a) obj3;
                rb3Var.getClass();
                rb3Var2.getClass();
                if (rb3Var != rb3Var2) {
                    int iOrdinal = rb3Var.ordinal();
                    fi7 fi7Var = g7f.a;
                    fi7 fi7Var2 = fi7.b;
                    if (iOrdinal == 1) {
                        rb3 rb3Var3 = rb3.c;
                        kx9 kx9Var = kx9.b;
                        if (rb3Var2 == rb3Var3 || rb3Var2 == rb3.a) {
                            if (fi7Var2.compareTo(fi7Var) >= 0) {
                                ou6.d(fi7Var2, null, "primary ICE connected");
                            }
                            c cVar = aVar.e;
                            if (cVar != null) {
                                cVar.t(kx9Var);
                                pz0 pz0Var = cVar.q;
                                gy9 gy9Var = new gy9();
                                cf3 cf3Var = cVar.p;
                                if (cf3Var == null) {
                                    rg6.l("coroutineScope");
                                    throw null;
                                }
                                pz0Var.p(gy9Var, cf3Var);
                            }
                        } else if (rb3Var2 == rb3.d) {
                            if (fi7Var2.compareTo(fi7Var) >= 0) {
                                ou6.d(fi7Var2, null, "primary ICE reconnected");
                            }
                            c cVar2 = aVar.e;
                            if (cVar2 != null) {
                                cVar2.t(kx9Var);
                                pz0 pz0Var2 = cVar2.q;
                                py9 py9Var = new py9();
                                cf3 cf3Var2 = cVar2.p;
                                if (cf3Var2 == null) {
                                    rg6.l("coroutineScope");
                                    throw null;
                                }
                                pz0Var2.p(py9Var, cf3Var2);
                            }
                        }
                    } else if (iOrdinal == 2) {
                        if (fi7Var2.compareTo(fi7Var) >= 0) {
                            ou6.d(fi7Var2, null, "primary ICE disconnected");
                        }
                        if (rb3Var2 == rb3.b) {
                            aVar.l();
                        }
                    }
                }
                return iicVar;
            default:
                rac racVar = (rac) obj;
                rac racVar2 = (rac) obj2;
                racVar.getClass();
                racVar2.getClass();
                if (racVar != racVar2) {
                    vac vacVar = (vac) obj3;
                    ((c4b) vacVar.b.b).d(new abc(vacVar, racVar));
                }
                return iicVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c2(Object obj, int i) {
        super(2);
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c2(Object obj, int i, int i2) {
        super(2);
        this.a = i2;
        this.b = obj;
    }
}
