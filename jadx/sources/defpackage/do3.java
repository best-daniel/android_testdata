package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.SystemClock;
import androidx.camera.camera2.compat.quirk.AfRegionFlipHorizontallyQuirk;
import androidx.camera.camera2.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class do3 implements ye9 {
    public final /* synthetic */ int a;
    public final int b;
    public final Object c;
    public final Object d;

    public /* synthetic */ do3(Object obj, Object obj2, int i, int i2) {
        this.a = i2;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    @Override // defpackage.ze9
    public final Object get() {
        Object cf1Var;
        Object llcVar;
        Object ci5Var;
        Object zsbVar;
        int i = 2;
        int i2 = 0;
        int i3 = 1;
        switch (this.a) {
            case 0:
                co3 co3Var = (co3) this.c;
                eo3 eo3Var = (eo3) this.d;
                int i4 = this.b;
                switch (i4) {
                    case 0:
                        wf wfVar = eo3Var.a;
                        wfVar.getClass();
                        cf1Var = new cf1(wfVar, (llc) eo3Var.H.get(), (ye1) eo3Var.F.get(), (kd1) eo3Var.I.get(), (plc) eo3Var.k.get(), (tg1) eo3Var.y.get());
                        return cf1Var;
                    case 1:
                        x7a x7aVar = co3Var.a;
                        x7a x7aVar2 = co3Var.a;
                        rf1 rf1Var = (rf1) x7aVar.c;
                        erf.b(rf1Var);
                        pd1 pd1Var = (pd1) x7aVar2.e;
                        erf.b(pd1Var);
                        pz0 pz0Var = new pz0(27, co3Var, eo3Var);
                        n5d n5dVar = (n5d) eo3Var.f.get();
                        zl7 zl7Var = (zl7) eo3Var.n.get();
                        sn4 sn4Var = new sn4(1);
                        sn4Var.a(eo3Var.p.get());
                        sn4Var.a(eo3Var.r.get());
                        sn4Var.a(eo3Var.s.get());
                        sn4Var.a(eo3Var.l.get());
                        sn4Var.a(eo3Var.t.get());
                        sn4Var.a(eo3Var.q.get());
                        sn4Var.a(eo3Var.n.get());
                        sn4Var.a(eo3Var.u.get());
                        sn4Var.a(eo3Var.v.get());
                        ArrayList arrayList = sn4Var.a;
                        Set setSingleton = arrayList.isEmpty() ? Collections.EMPTY_SET : arrayList.size() == 1 ? Collections.singleton(arrayList.get(0)) : Collections.unmodifiableSet(new HashSet(arrayList));
                        ma1 ma1Var = (ma1) eo3Var.x.get();
                        tg1 tg1Var = (tg1) eo3Var.y.get();
                        t14 t14Var = eo3Var.z;
                        ye9 ye9Var = eo3Var.k;
                        ye9 ye9Var2 = eo3Var.F;
                        pn4 pn4Var = (pn4) eo3Var.D.get();
                        qf1 qf1Var = (qf1) eo3Var.e.get();
                        di1 di1Var = (di1) x7aVar2.f;
                        le1 le1Var = (le1) eo3Var.G.get();
                        Context context = (Context) x7aVar2.a;
                        llcVar = new llc(rf1Var, pd1Var, pz0Var, n5dVar, zl7Var, setSingleton, ma1Var, tg1Var, t14Var, ye9Var, ye9Var2, pn4Var, qf1Var, di1Var, le1Var, context, t84.g.y(context));
                        return llcVar;
                    case 2:
                        qf1 qf1Var2 = (qf1) eo3Var.e.get();
                        qf1Var2.getClass();
                        return new p5d(qf1Var2);
                    case 3:
                        wf wfVar2 = eo3Var.a;
                        wfVar2.getClass();
                        return new qf1(wfVar2, (gf1) eo3Var.d.get());
                    case 4:
                        rf1 rf1Var2 = (rf1) co3Var.a.c;
                        erf.b(rf1Var2);
                        wf wfVar3 = eo3Var.a;
                        wfVar3.getClass();
                        return sd1.b(rf1Var2.b(), wfVar3.b);
                    case 5:
                        return new zl7((gf1) eo3Var.d.get(), (xkb) eo3Var.l.get(), (plc) eo3Var.k.get(), (yw2) eo3Var.m.get());
                    case 6:
                        qf1 qf1Var3 = (qf1) eo3Var.e.get();
                        mg1 mg1Var = (mg1) eo3Var.j.get();
                        mg1Var.getClass();
                        return new xkb(qf1Var3, (v34.a().b(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) == null && !mg1Var.a().a(ImageCaptureFailWithAutoFlashQuirk.class)) ? mm5.I1 : qff.b, (plc) eo3Var.k.get());
                    case 7:
                        return new mg1((gf1) eo3Var.d.get(), (cnb) eo3Var.i.get());
                    case 8:
                        return new cnb((StreamConfigurationMap) eo3Var.g.get(), (ko8) eo3Var.h.get());
                    case 9:
                        gf1 gf1Var = (gf1) eo3Var.d.get();
                        if (gf1Var == null) {
                            return null;
                        }
                        CameraCharacteristics.Key key = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                        key.getClass();
                        return (StreamConfigurationMap) ((ya1) gf1Var).d(key);
                    case 10:
                        gf1 gf1Var2 = (gf1) eo3Var.d.get();
                        return new ko8(gf1Var2);
                    case 11:
                        wf wfVar4 = eo3Var.a;
                        wfVar4.getClass();
                        Executor executor = ((wh0) co3Var.a.b).a;
                        executor.getClass();
                        oh3 oh3VarK = brf.k(executor);
                        llcVar = new plc(qkf.a(jkf.u(f6f.b(), oh3VarK).plus(new th3("CXCP-UseCase-" + wfVar4.b))), executor, oh3VarK);
                        return llcVar;
                    case 12:
                        return new yw2();
                    case 13:
                        return new ir4((kr4) eo3Var.o.get());
                    case 14:
                        return new kr4((qf1) eo3Var.e.get(), (plc) eo3Var.k.get(), (yw2) eo3Var.m.get());
                    case 15:
                        qf1 qf1Var4 = (qf1) eo3Var.e.get();
                        xkb xkbVar = (xkb) eo3Var.l.get();
                        plc plcVar = (plc) eo3Var.k.get();
                        gac gacVar = (gac) eo3Var.q.get();
                        mg1 mg1Var2 = (mg1) eo3Var.j.get();
                        mg1Var2.getClass();
                        cf1Var = new z15(qf1Var4, xkbVar, plcVar, gacVar, mg1Var2.a().a(TorchFlashRequiredFor3aUpdateQuirk.class) ? pt2.y1 : mnf.X);
                        return cf1Var;
                    case 16:
                        return new gac((qf1) eo3Var.e.get(), (xkb) eo3Var.l.get(), (plc) eo3Var.k.get());
                    case 17:
                        qf1 qf1Var5 = (qf1) eo3Var.e.get();
                        mg1 mg1Var3 = (mg1) eo3Var.j.get();
                        mg1Var3.getClass();
                        llcVar = new w45(qf1Var5, mg1Var3.a().a(AfRegionFlipHorizontallyQuirk.class) ? j48.f : j48.g, (xkb) eo3Var.l.get(), (plc) eo3Var.k.get(), eo3Var.b());
                        return llcVar;
                    case 18:
                        return new mmb((z15) eo3Var.r.get(), (plc) eo3Var.k.get());
                    case 19:
                        return new dsc();
                    case 20:
                        return new j5d(eo3Var.b());
                    case 21:
                        na1 na1Var = (na1) eo3Var.w.get();
                        plc plcVar2 = (plc) eo3Var.k.get();
                        yw2 yw2Var = (yw2) eo3Var.m.get();
                        na1Var.getClass();
                        plcVar2.getClass();
                        yw2Var.getClass();
                        llcVar = new ma1(na1Var, plcVar2, yw2Var);
                        return llcVar;
                    case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                        return new na1();
                    case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                        return new tg1();
                    case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                        qf1 qf1Var6 = (qf1) eo3Var.e.get();
                        wf wfVar5 = eo3Var.a;
                        wfVar5.getClass();
                        return new xe1(qf1Var6, wfVar5, (tg1) eo3Var.y.get(), (ld1) eo3Var.A.get(), (ic1) eo3Var.B.get(), (w45) eo3Var.s.get(), (mg1) eo3Var.j.get(), (pn4) eo3Var.D.get(), (cnb) eo3Var.i.get(), (pg6) eo3Var.E.get(), eo3Var.b);
                    case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                        j5d j5dVar = (j5d) eo3Var.v.get();
                        ir4 ir4Var = (ir4) eo3Var.p.get();
                        gac gacVar2 = (gac) eo3Var.q.get();
                        zl7 zl7Var2 = (zl7) eo3Var.n.get();
                        j5dVar.getClass();
                        ir4Var.getClass();
                        gacVar2.getClass();
                        zl7Var2.getClass();
                        return new ld1();
                    case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                        return new ic1();
                    case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                        String str = (String) eo3Var.C.get();
                        mg1 mg1Var4 = (mg1) eo3Var.j.get();
                        str.getClass();
                        mg1Var4.getClass();
                        return new qn4(str, mg1Var4.a());
                    case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                        wf wfVar6 = eo3Var.a;
                        wfVar6.getClass();
                        String str2 = wfVar6.b;
                        erf.b(str2);
                        return str2;
                    case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                        return new pg6(co3Var.a());
                    case 30:
                        ic1 ic1Var = (ic1) eo3Var.B.get();
                        yw2 yw2Var2 = (yw2) eo3Var.m.get();
                        wf wfVar7 = eo3Var.a;
                        wfVar7.getClass();
                        mg1 mg1Var5 = (mg1) eo3Var.j.get();
                        n5d n5dVar2 = (n5d) eo3Var.f.get();
                        z0c z0cVarA = eo3Var.a();
                        gf1 gf1Var3 = (gf1) eo3Var.d.get();
                        x7a x7aVar3 = co3Var.a;
                        llcVar = new le1(ic1Var, yw2Var2, wfVar7, mg1Var5, n5dVar2, z0cVarA, gf1Var3, (di1) x7aVar3.f, (pz0) x7aVar3.d);
                        return llcVar;
                    case 31:
                        return new hd1((qf1) eo3Var.e.get(), (ir4) eo3Var.p.get(), (z15) eo3Var.r.get(), (w45) eo3Var.s.get(), (mmb) eo3Var.t.get(), (gac) eo3Var.q.get(), (zl7) eo3Var.n.get(), (j5d) eo3Var.v.get(), (n5d) eo3Var.f.get(), (ma1) eo3Var.x.get(), (llc) eo3Var.H.get(), (plc) eo3Var.k.get(), (dsc) eo3Var.u.get());
                    default:
                        throw new AssertionError(i4);
                }
            case 1:
                io3 io3Var = (io3) this.c;
                bn1 bn1Var = (bn1) this.d;
                x7a x7aVar4 = (x7a) bn1Var.a;
                int i5 = this.b;
                switch (i5) {
                    case 0:
                        xh3 xh3Var = (xh3) ((ye9) bn1Var.c).get();
                        f7c f7cVar = (f7c) ((ye9) io3Var.f).get();
                        hob hobVar = (hob) ((ye9) io3Var.o).get();
                        ge1 ge1Var = (ge1) x7aVar4.b;
                        ci5 ci5Var2 = (ci5) x7aVar4.c;
                        zsb zsbVar2 = (zsb) x7aVar4.e;
                        ab1 ab1Var = (ab1) ((ye9) bn1Var.d).get();
                        ok1 ok1Var = (ok1) ((ye9) bn1Var.j).get();
                        io3 io3Var2 = (io3) bn1Var.b;
                        return new sa1(xh3Var, f7cVar, hobVar, ge1Var, ci5Var2, zsbVar2, ab1Var, ok1Var, new v7((f7c) ((ye9) io3Var2.f).get(), (ge1) x7aVar4.b, (knb) x7aVar4.d, (vb1) ((ye9) io3Var2.p).get(), (hob) ((ye9) io3Var2.o).get()), (uf9) ((ye9) io3Var.u).get(), (oh1) ((ye9) io3Var.y).get(), (vb1) ((ye9) io3Var.p).get(), (oxb) ((ye9) io3Var.m).get(), (me1) x7aVar4.a, (ha1) x7aVar4.f, (knb) x7aVar4.d, (p63) ((ye9) io3Var.z).get());
                    case 1:
                        f7c f7cVar2 = (f7c) ((ye9) io3Var.f).get();
                        dm6 dm6Var = (dm6) ((ye9) io3Var.d).get();
                        f7cVar2.getClass();
                        dm6Var.getClass();
                        return qkf.a(jkf.u(new xrb(dm6Var), jkf.u(f7cVar2.f, new th3("CXCP-Camera2Controller"))));
                    case 2:
                        ye9 ye9Var3 = (ye9) io3Var.g;
                        f7c f7cVar3 = (f7c) ((ye9) io3Var.f).get();
                        ge1 ge1Var2 = (ge1) x7aVar4.b;
                        dm6 dm6Var2 = (dm6) ((ye9) io3Var.d).get();
                        ye9Var3.getClass();
                        f7cVar3.getClass();
                        dm6Var2.getClass();
                        return new ab1(ye9Var3, f7cVar3, ge1Var2.a, dm6Var2);
                    case 3:
                        do3 do3Var = (do3) bn1Var.e;
                        do3 do3Var2 = (do3) bn1Var.f;
                        do3 do3Var3 = (do3) bn1Var.g;
                        do3 do3Var4 = (do3) bn1Var.h;
                        do3 do3Var5 = (do3) bn1Var.i;
                        ge1 ge1Var3 = (ge1) x7aVar4.b;
                        do3Var.getClass();
                        do3Var2.getClass();
                        do3Var3.getClass();
                        do3Var4.getClass();
                        do3Var5.getClass();
                        if (ge1Var3.h != 2) {
                            return (ok1) do3Var4.get();
                        }
                        if (Build.VERSION.SDK_INT >= 31) {
                            return (ok1) do3Var5.get();
                        }
                        oq3.j("Cannot use Extension sessions below Android S");
                        return null;
                    case 4:
                        return new tn((f7c) ((ye9) io3Var.f).get(), (knb) x7aVar4.d, (ge1) x7aVar4.b, 0);
                    case 5:
                        return new sn((knb) x7aVar4.d, (f7c) ((ye9) io3Var.f).get());
                    case 6:
                        return new tn((f7c) ((ye9) io3Var.f).get(), (knb) x7aVar4.d, (ge1) x7aVar4.b, 1);
                    case 7:
                        return new bo((f7c) ((ye9) io3Var.f).get(), (ge1) x7aVar4.b, (knb) x7aVar4.d);
                    case 8:
                        return new sm((f7c) ((ye9) io3Var.f).get(), (ge1) x7aVar4.b, (knb) x7aVar4.d, (ub1) ((ye9) io3Var.n).get(), (hob) ((ye9) io3Var.o).get());
                    default:
                        throw new AssertionError(i5);
                }
            default:
                int i6 = this.b;
                int i7 = 3;
                switch (i6) {
                    case 0:
                        go3 go3Var = (go3) this.d;
                        ge1 ge1Var4 = (ge1) go3Var.a.b;
                        gf1 gf1Var4 = (gf1) go3Var.c.get();
                        ci5 ci5Var3 = (ci5) ((go3) this.d).e.get();
                        ci5 ci5Var4 = (ci5) ((go3) this.d).e.get();
                        knb knbVar = (knb) ((go3) this.d).f.get();
                        zsb zsbVar3 = (zsb) ((go3) this.d).h.get();
                        sa1 sa1Var = (sa1) ((go3) this.d).g.get();
                        l95 l95Var = (l95) ((go3) this.d).k.get();
                        g95 g95Var = (g95) ((go3) this.d).i.get();
                        af0 af0Var = (af0) ((ye9) ((io3) this.c).r).get();
                        go3 go3Var2 = (go3) this.d;
                        return new oe1(ge1Var4, gf1Var4, ci5Var3, ci5Var4, knbVar, zsbVar3, sa1Var, l95Var, g95Var, af0Var, (me1) go3Var2.a.c, (pe1) go3Var2.o.get(), (qe1) ((go3) this.d).p.get(), (fi5) ((go3) this.d).m.get(), (xh3) ((go3) this.d).n.get(), (xf3) ((go3) this.d).r.get());
                    case 1:
                        go3 go3Var3 = (go3) this.d;
                        ge1 ge1Var5 = (ge1) go3Var3.a.b;
                        ha1 ha1Var = (ha1) go3Var3.b.get();
                        ha1Var.getClass();
                        String str3 = ge1Var5.a;
                        str3.getClass();
                        return ha1Var.c.a(str3);
                    case 2:
                        bc1 bc1Var = (bc1) ((ye9) ((io3) this.c).v).get();
                        pz0 pz0Var2 = ((go3) this.d).a;
                        yf1 yf1Var = (yf1) ((ye9) ((io3) this.c).x).get();
                        bc1Var.getClass();
                        yf1Var.getClass();
                        ha1 ha1Var2 = bc1Var.d;
                        erf.b(ha1Var2);
                        return ha1Var2;
                    case 3:
                        f7c f7cVar4 = (f7c) ((ye9) ((io3) this.c).f).get();
                        go3 go3Var4 = (go3) this.d;
                        pz0 pz0Var3 = go3Var4.a;
                        ci5Var = new ci5(f7cVar4, (me1) pz0Var3.c, (ge1) pz0Var3.b, (o67) go3Var4.d.get(), (List) ((go3) this.d).l.get(), (vb1) ((ye9) ((io3) this.c).p).get());
                        return ci5Var;
                    case 4:
                        return new o67();
                    case 5:
                        go3 go3Var5 = (go3) this.d;
                        ge1 ge1Var6 = (ge1) go3Var5.a.b;
                        o67 o67Var = (o67) go3Var5.d.get();
                        l95 l95Var2 = (l95) ((go3) this.d).k.get();
                        o67Var.getClass();
                        l95Var2.getClass();
                        ArrayList arrayListP = kv2.p(o67Var);
                        arrayListP.add(o67Var);
                        arrayListP.add(l95Var2);
                        arrayListP.addAll(ge1Var6.j);
                        zsbVar = arrayListP;
                        return zsbVar;
                    case 6:
                        knb knbVar2 = (knb) ((go3) this.d).f.get();
                        g95 g95Var2 = (g95) ((go3) this.d).i.get();
                        gf1 gf1Var5 = (gf1) ((go3) this.d).c.get();
                        exb exbVar = (exb) ((go3) this.d).j.get();
                        knbVar2.getClass();
                        g95Var2.getClass();
                        gf1Var5.getClass();
                        exbVar.getClass();
                        CameraCharacteristics.Key key2 = CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE;
                        key2.getClass();
                        Integer num = (Integer) ((ya1) gf1Var5).d(key2);
                        if (num != null) {
                            num.intValue();
                        }
                        return new l95(knbVar2, g95Var2);
                    case 7:
                        gf1 gf1Var6 = (gf1) ((go3) this.d).c.get();
                        ge1 ge1Var7 = (ge1) ((go3) this.d).a.b;
                        ((f7c) ((ye9) ((io3) this.c).f).get()).getClass();
                        ci5Var = new knb(gf1Var6, ge1Var7, new qff(), ((go3) this.d).g);
                        return ci5Var;
                    case 8:
                        go3 go3Var6 = (go3) this.d;
                        pz0 pz0Var4 = go3Var6.a;
                        me1 me1Var = (me1) pz0Var4.c;
                        ge1 ge1Var8 = (ge1) pz0Var4.b;
                        ha1 ha1Var3 = (ha1) go3Var6.b.get();
                        yf1 yf1Var2 = (yf1) ((ye9) ((io3) this.c).x).get();
                        ci5 ci5Var5 = (ci5) ((go3) this.d).e.get();
                        knb knbVar3 = (knb) ((go3) this.d).f.get();
                        zsb zsbVar4 = (zsb) ((go3) this.d).h.get();
                        ha1Var3.getClass();
                        yf1Var2.getClass();
                        ci5Var5.getClass();
                        knbVar3.getClass();
                        zsbVar4.getClass();
                        h9d h9dVar = ha1Var3.e;
                        x7a x7aVar5 = new x7a();
                        x7aVar5.a = me1Var;
                        x7aVar5.b = ge1Var8;
                        x7aVar5.c = ci5Var5;
                        x7aVar5.d = knbVar3;
                        x7aVar5.e = zsbVar4;
                        x7aVar5.f = ha1Var3;
                        io3 io3Var3 = (io3) h9dVar.b;
                        bn1 bn1Var2 = new bn1();
                        bn1Var2.b = io3Var3;
                        bn1Var2.a = x7aVar5;
                        bn1Var2.c = y94.a(new do3(io3Var3, bn1Var2, i3, i3));
                        bn1Var2.d = y94.a(new do3(io3Var3, bn1Var2, i, i3));
                        bn1Var2.e = new do3(io3Var3, bn1Var2, 4, i3);
                        bn1Var2.f = new do3(io3Var3, bn1Var2, 5, i3);
                        bn1Var2.g = new do3(io3Var3, bn1Var2, 6, i3);
                        bn1Var2.h = new do3(io3Var3, bn1Var2, 7, i3);
                        bn1Var2.i = new do3(io3Var3, bn1Var2, 8, i3);
                        bn1Var2.j = y94.a(new do3(io3Var3, bn1Var2, i7, i3));
                        bn1Var2.k = y94.a(new do3(io3Var3, bn1Var2, i2, i3));
                        sa1 sa1Var2 = (sa1) ((ye9) bn1Var2.k).get();
                        synchronized (ha1Var3.f) {
                            ha1Var3.g.add(sa1Var2);
                        }
                        erf.b(sa1Var2);
                        return sa1Var2;
                    case 9:
                        knb knbVar4 = (knb) ((go3) this.d).f.get();
                        t14 t14Var2 = ((go3) this.d).g;
                        oh1 oh1Var = (oh1) ((ye9) ((io3) this.c).y).get();
                        knbVar4.getClass();
                        t14Var2.getClass();
                        oh1Var.getClass();
                        zsbVar = new zsb(knbVar4, t14Var2, oh1Var, knbVar4.e);
                        return zsbVar;
                    case 10:
                        return new g95();
                    case 11:
                        long j = Long.MAX_VALUE;
                        long j2 = Long.MAX_VALUE;
                        for (int i8 = 0; i8 < 3; i8++) {
                            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                            System.currentTimeMillis();
                            long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos;
                            if (jElapsedRealtimeNanos2 < j2) {
                                j2 = jElapsedRealtimeNanos2;
                            }
                        }
                        while (i2 < 3) {
                            long jNanoTime = System.nanoTime();
                            SystemClock.elapsedRealtimeNanos();
                            long jNanoTime2 = System.nanoTime() - jNanoTime;
                            if (jNanoTime2 < j) {
                                j = jNanoTime2;
                            }
                            i2++;
                        }
                        return new exb();
                    case 12:
                        ci5Var = new pe1((fi5) ((go3) this.d).m.get(), (ci5) ((go3) this.d).e.get(), (xh3) ((go3) this.d).n.get());
                        return ci5Var;
                    case 13:
                        return new fi5();
                    case 14:
                        f7c f7cVar5 = (f7c) ((ye9) ((io3) this.c).f).get();
                        dm6 dm6Var3 = (dm6) ((ye9) ((io3) this.c).d).get();
                        f7cVar5.getClass();
                        dm6Var3.getClass();
                        return qkf.a(jkf.u(new xrb(dm6Var3), jkf.u(f7cVar5.f, new th3("CXCP-Graph"))));
                    case 15:
                        ci5Var = new qe1((fi5) ((go3) this.d).m.get(), (ci5) ((go3) this.d).e.get(), (xh3) ((go3) this.d).n.get());
                        return ci5Var;
                    case 16:
                        ci5Var = new xf3((ci5) ((go3) this.d).e.get(), (gf1) ((go3) this.d).c.get(), (ki5) ((go3) this.d).q.get(), (o67) ((go3) this.d).d.get());
                        return ci5Var;
                    case 17:
                        return new ki5();
                    default:
                        throw new AssertionError(i6);
                }
        }
    }
}
