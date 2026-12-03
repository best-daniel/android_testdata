package defpackage;

import android.util.Log;
import androidx.camera.camera2.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.camera2.compat.quirk.UseTorchAsFlashQuirk;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fo3 implements ye9 {
    public final co3 a;
    public final eo3 b;
    public final ej c;
    public final int d;

    public fo3(co3 co3Var, eo3 eo3Var, ej ejVar, int i) {
        this.a = co3Var;
        this.b = eo3Var;
        this.c = ejVar;
        this.d = i;
    }

    @Override // defpackage.ze9
    public final Object get() {
        slc slcVar;
        co3 co3Var = this.a;
        ej ejVar = this.c;
        eo3 eo3Var = this.b;
        int i = this.d;
        switch (i) {
            case 0:
                jlc jlcVar = (jlc) ((ye9) ejVar.b).get();
                plc plcVar = (plc) eo3Var.k.get();
                if (((ye9) ejVar.c).get() == null) {
                    return new lkc(jlcVar, plcVar, (okc) ((ye9) ejVar.l).get(), (ye9) ejVar.j, (ye9) ejVar.i, (ye9) ejVar.h);
                }
                lb8.a();
                return null;
            case 1:
                ikc ikcVar = (ikc) ejVar.a;
                tg1 tg1Var = (tg1) eo3Var.y.get();
                ikcVar.getClass();
                tg1Var.getClass();
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "Prepared UseCaseGraphContext (Deferred)");
                }
                return new jlc(new hkc(ikcVar, 0), tg1Var, ikcVar.b, new hkc(ikcVar, 1));
            case 2:
                ((ikc) ejVar.a).getClass();
                return null;
            case 3:
                return new dy3((ye9) ejVar.k, (plc) eo3Var.k.get());
            case 4:
                return new wkc((ye9) ejVar.h, (ye9) ejVar.e, (jlc) ((ye9) ejVar.b).get(), (ye9) ejVar.j, (plc) eo3Var.k.get(), (di1) co3Var.a.f);
            case 5:
                ye9 ye9Var = (ye9) ejVar.f;
                ye9 ye9Var2 = (ye9) ejVar.g;
                ye9Var.getClass();
                ye9Var2.getClass();
                if (jk1.f) {
                    Object obj = ye9Var2.get();
                    obj.getClass();
                    return (fj1) obj;
                }
                Object obj2 = ye9Var.get();
                obj2.getClass();
                return (fj1) obj2;
            case 6:
                zi1 zi1Var = (zi1) ((ye9) ejVar.d).get();
                z15 z15Var = (z15) eo3Var.r.get();
                gac gacVar = (gac) eo3Var.q.get();
                dsc dscVar = (dsc) eo3Var.u.get();
                plc plcVar2 = (plc) eo3Var.k.get();
                yw2 yw2Var = (yw2) eo3Var.m.get();
                mg1 mg1Var = (mg1) eo3Var.j.get();
                sd1 sd1VarA = eo3Var.c.a();
                pg6 pg6Var = (pg6) eo3Var.E.get();
                mg1Var.getClass();
                pg6Var.getClass();
                if (mg1Var.a().a(UseTorchAsFlashQuirk.class)) {
                    ny7 ny7Var = new ny7();
                    ny7Var.a = mg1Var;
                    ny7Var.b = sd1VarA;
                    ny7Var.c = pg6Var;
                    ny7Var.d = new xub(new eda(ny7Var, 26));
                    slcVar = ny7Var;
                } else {
                    slcVar = tsf.Z;
                }
                return new hk1(zi1Var, z15Var, gacVar, dscVar, plcVar2, yw2Var, slcVar, (qf1) eo3Var.e.get(), (ye9) ejVar.e, (jlc) ((ye9) ejVar.b).get());
            case 7:
                return new zi1((qf1) eo3Var.e.get(), (jlc) ((ye9) ejVar.b).get(), (n5d) eo3Var.f.get(), (plc) eo3Var.k.get(), eo3Var.a());
            case 8:
                return new blc((jlc) ((ye9) ejVar.b).get(), eo3Var.a());
            case 9:
                return new jk1((qf1) eo3Var.e.get(), (ye9) ejVar.f, (plc) eo3Var.k.get(), (gac) eo3Var.q.get());
            case 10:
                plc plcVar3 = (plc) eo3Var.k.get();
                rf1 rf1Var = (rf1) co3Var.a.c;
                erf.b(rf1Var);
                mg1 mg1Var2 = (mg1) eo3Var.j.get();
                mg1Var2.getClass();
                ui9 ui9VarA = mg1Var2.a();
                return new olc(plcVar3, rf1Var, (ui9VarA.a(ConfigureSurfaceToSecondarySessionFailQuirk.class) || ui9VarA.a(PreviewOrientationIncorrectQuirk.class) || ui9VarA.a(TextureViewIsClosedQuirk.class)) ? new u66() : i08.f, (vxa) ((ye9) ejVar.i).get());
            case 11:
                return ((ikc) ejVar.a).c;
            default:
                throw new AssertionError(i);
        }
    }
}
