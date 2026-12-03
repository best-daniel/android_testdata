package defpackage;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ey1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ey1(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:187:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:189:0x0704  */
    /* JADX WARN: Code duplicated, block: B:190:0x070b  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        b54 b54Var;
        int i;
        boolean z;
        float f;
        float fC;
        long j;
        Set setA0;
        int i2 = 6;
        int i3 = 14;
        char c = ' ';
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b = 0;
        int i4 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                String str = (String) this.c;
                eua euaVar = (eua) obj;
                euaVar.getClass();
                cua.c(ou6.f(arrayList.size()).a(), euaVar);
                cua.j(str, euaVar);
                return iic.a;
            case 1:
                nc6 nc6Var = (nc6) this.b;
                jh2 jh2Var = (jh2) this.c;
                String str2 = (String) obj;
                str2.getClass();
                nc6Var.i0.invoke(str2, jh2Var.a);
                return iic.a;
            case 2:
                z43 z43Var = (z43) this.b;
                ma5 ma5Var = (ma5) this.c;
                fw9 fw9Var = (fw9) obj;
                fw9Var.getClass();
                fw9Var.b(z43Var.g ? 1.0f : 1.0f - ((Number) ma5Var.invoke()).floatValue());
                return iic.a;
            case 3:
                c54 c54Var = (c54) this.b;
                y58 y58Var = (y58) this.c;
                pc4 pc4Var = (pc4) obj;
                pc4Var.getClass();
                synchronized (c54Var.a) {
                    b54Var = c54Var.j;
                    if (b54Var == null || c54Var.i != c54Var.h) {
                        b54Var = new b54(new ArrayList(c54Var.b), c54Var.c, c54Var.d);
                        c54Var.j = b54Var;
                        c54Var.i = c54Var.h;
                    }
                    break;
                }
                long jK = ((qbb) y58Var).k();
                long j2 = b54Var.c;
                int i5 = b54Var.b;
                double dB = j2 <= 0 ? i5 : pj1.b(((jK - j2) / 1.0E9d) / 0.05d, 0.0d, 1.0d) + ((double) i5);
                double dC = pc4Var.c();
                float f2 = (float) (3.0d * dC);
                float f3 = (float) (6.0d * dC);
                float f4 = (float) (dC * 12.0d);
                y68 y68Var = azc.a;
                long jD = tcf.d(4290295992L);
                long j3 = qv2.e;
                long j4 = 4294967295L;
                long jB = azc.b(jD, qv2.c(0.48f, j3));
                long jB2 = azc.b(tcf.d(4292467161L), qv2.c(0.35f, j3));
                int iFloor = (int) Math.floor(dB);
                int iIntBitsToFloat = (iFloor - ((int) (Float.intBitsToFloat((int) (pc4Var.f() >> 32)) / f3))) - 2;
                int size = b54Var.b - b54Var.a.size();
                while (iFloor >= iIntBitsToFloat) {
                    char c2 = c;
                    float f5 = f4;
                    float f6 = f2 / 2.0f;
                    b54 b54Var2 = b54Var;
                    int i6 = iFloor;
                    float fIntBitsToFloat = (Float.intBitsToFloat((int) (pc4Var.f() >> c2)) + f6) - ((float) ((dB - ((double) iFloor)) * ((double) f3)));
                    if (fIntBitsToFloat < (-f2) / 2.0f) {
                        return iic.a;
                    }
                    b54Var = b54Var2;
                    if (i6 >= 0) {
                        i = i6;
                        z = i < b54Var.b;
                        if (z || i < size) {
                            f = f5;
                            fC = f2;
                        } else {
                            f = f5;
                            fC = hh3.c(f, f2, ((Number) b54Var.a.get(i - size)).floatValue(), f2);
                        }
                        if (z) {
                            j = jB;
                        } else {
                            j = jB2;
                        }
                        pc4.D0(pc4Var, j, (((long) Float.floatToRawIntBits(fIntBitsToFloat - f6)) << c2) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (pc4Var.f() & j4)) - fC) / 2.0f)) & j4), (((long) Float.floatToRawIntBits(f2)) << c2) | (((long) Float.floatToRawIntBits(fC)) & j4), (((long) Float.floatToRawIntBits(f6)) << c2) | (((long) Float.floatToRawIntBits(f6)) & j4), null, 240);
                        iFloor = i - 1;
                        dB = dB;
                        f4 = f;
                        c = c2;
                        j4 = j4;
                    } else {
                        i = i6;
                    }
                    if (z) {
                        f = f5;
                        fC = f2;
                    } else {
                        f = f5;
                        fC = f2;
                    }
                    if (z) {
                        j = jB;
                    } else {
                        j = jB2;
                    }
                    pc4.D0(pc4Var, j, (((long) Float.floatToRawIntBits(fIntBitsToFloat - f6)) << c2) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (pc4Var.f() & j4)) - fC) / 2.0f)) & j4), (((long) Float.floatToRawIntBits(f2)) << c2) | (((long) Float.floatToRawIntBits(fC)) & j4), (((long) Float.floatToRawIntBits(f6)) << c2) | (((long) Float.floatToRawIntBits(f6)) & j4), null, 240);
                    iFloor = i - 1;
                    dB = dB;
                    f4 = f;
                    c = c2;
                    j4 = j4;
                }
                return iic.a;
            case 4:
                rn2 rn2Var = (rn2) this.b;
                sn2 sn2Var = (sn2) this.c;
                uv6 uv6Var = (uv6) obj;
                uv6Var.getClass();
                sn2Var.getClass();
                rn2Var.a.put(sn2Var, uv6Var);
                return iic.a;
            case 5:
                h9d h9dVar = (h9d) this.b;
                f82 f82Var = (f82) this.c;
                ((b94) obj).getClass();
                h9dVar.b = f82Var;
                return new ip(i2, f82Var, h9dVar);
            case 6:
                String str3 = (String) this.c;
                l92 l92Var = (l92) this.b;
                ybc ybcVar = (ybc) obj;
                ybcVar.getClass();
                return Integer.valueOf(ybcVar.a("rooms", str3, "UPDATE rooms SET read_acked_seq = max(read_acked_seq, ?) WHERE room_id = ? AND log_epoch IS ?", Integer.valueOf(l92Var.a), str3, l92Var.b));
            case 7:
                qr9 qr9Var = (qr9) this.b;
                tb2 tb2Var = (tb2) this.c;
                ybc ybcVar2 = (ybc) obj;
                ybcVar2.getClass();
                j5a j5aVar = ybcVar2.a;
                Set setA1 = jv2.A0(qr9Var.c);
                boolean z2 = qr9Var.b;
                if (z2) {
                    Object[] objArr3 = new Object[0];
                    j5aVar.getClass();
                    p5a p5aVarT0 = j5aVar.t0("SELECT path FROM removed_files");
                    try {
                        vb2.a(p5aVarT0, objArr3);
                        ArrayList arrayListG = new bl3(p5aVarT0).g();
                        u0e.i(p5aVarT0, null);
                        setA0 = jv2.A0(arrayListG);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            u0e.i(p5aVarT0, th);
                            throw th2;
                        }
                    }
                } else {
                    setA0 = fn4.a;
                }
                List listL0 = jv2.l0(q2b.e(setA1, setA0));
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listL0) {
                    if (ybcVar2.a("removed_files", null, "INSERT OR IGNORE INTO removed_files (path) VALUES (?)", (String) obj2) > 0) {
                        arrayList2.add(obj2);
                    }
                }
                List listL1 = jv2.l0(z2 ? q2b.e(setA0, setA1) : jv2.A0(qr9Var.d));
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : listL1) {
                    if (ybcVar2.a("removed_files", null, "DELETE FROM removed_files WHERE path = ?", (String) obj3) > 0) {
                        arrayList3.add(obj3);
                    }
                }
                String str4 = qr9Var.a;
                vb2.k(j5aVar, "UPDATE removed_files_sync SET cursor = ? WHERE cursor IS NOT ?", str4, str4);
                if (!arrayList2.isEmpty() || !arrayList3.isEmpty()) {
                    int i7 = 0;
                    vb2.k(j5aVar, "UPDATE removed_files_sync SET generation = hex(randomblob(16))", new Object[0]);
                    Object[] objArr4 = {"character"};
                    p5a p5aVarT1 = j5aVar.t0("SELECT room_id FROM rooms WHERE listed = 1 AND kind = ?");
                    try {
                        vb2.a(p5aVarT1, objArr4);
                        ArrayList arrayListG2 = new bl3(p5aVarT1).g();
                        u0e.i(p5aVarT1, null);
                        int size2 = arrayListG2.size();
                        while (i7 < size2) {
                            Object obj4 = arrayListG2.get(i7);
                            i7++;
                            tb2Var.y(ybcVar2, (String) obj4);
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            u0e.i(p5aVarT1, th3);
                            throw th4;
                        }
                    }
                }
                return new ga2(arrayList2, arrayList3);
            case 8:
                oo9 oo9Var = (oo9) this.b;
                oo9 oo9Var2 = (oo9) this.c;
                bl3 bl3Var = (bl3) obj;
                bl3Var.getClass();
                if (bl3Var.a.p0()) {
                    oo9Var.a = bl3Var.f("id");
                    oo9Var2.a = bl3Var.d("seq");
                }
                return iic.a;
            case 9:
                w28 w28Var = (w28) this.b;
                w28 w28Var2 = (w28) this.c;
                ((dt) obj).getClass();
                te3 te3VarG = to3.g(cq4.b(q8f.m(w28Var), 2), cq4.c(q8f.m(w28Var2), 2));
                te3VarG.d = new p8b(false, new eo(w28Var, 11));
                return te3VarG;
            case 10:
                ((tbb) ((hd2) this.b).a).setValue(((bu1) ((sf2) this.c).a.get(((Integer) obj).intValue())).a.a);
                return iic.a;
            case 11:
                kd2 kd2Var = (kd2) this.b;
                p24 p24Var = (p24) this.c;
                ((p24) obj).getClass();
                return new pa6((((long) qr7.n((kd2Var.a - (kd2Var.c / 2.0d)) * ((double) p24Var.c()))) << 32) | (((long) qr7.n((kd2Var.b - (kd2Var.d / 2.0d)) * ((double) p24Var.c()))) & 4294967295L));
            case 12:
                wye.e((xh3) this.b, null, null, new v11((xu3) this.c, ((Integer) obj).intValue(), objArr == true ? 1 : 0, i2), 3);
                return iic.a;
            case 13:
                ((tbb) ((zd6) this.b).a).setValue((String) ((List) this.c).get(((Integer) obj).intValue()));
                return iic.a;
            case 14:
                return (Bitmap) ((Map) this.b).get(((List) this.c).get(((Integer) obj).intValue()));
            case 15:
                ma5 ma5Var2 = (ma5) this.b;
                List<e9c> list = (List) this.c;
                nw6 nw6Var = (nw6) obj;
                nw6Var.getClass();
                si1 si1Var = nw6Var.a;
                float fFloatValue = ((Number) ma5Var2.invoke()).floatValue();
                float f7 = 0.0f;
                if (fFloatValue > 0.0f && !list.isEmpty()) {
                    int iCeil = (int) Math.ceil(Float.intBitsToFloat((int) (si1Var.f() >> 32)));
                    long jF = si1Var.f();
                    b20 b20Var = si1Var.b;
                    int iCeil2 = (int) Math.ceil(Float.intBitsToFloat((int) (4294967295L & jF)));
                    if (iCeil > 0 && iCeil2 > 0) {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap.getClass();
                        qi1 qi1VarB = b20Var.B();
                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                        Canvas canvas2 = dk.a;
                        ck ckVar = new ck();
                        ckVar.a = canvas;
                        b20Var.W(ckVar);
                        try {
                            nw6Var.a();
                            b20Var.W(qi1VarB);
                            for (e9c e9cVar : list) {
                                long jA = lf5.a(e9cVar.a, qv2.b);
                                float fD = qv2.d(jA) * fFloatValue;
                                if (fD > f7) {
                                    float f8 = f7;
                                    double d = fFloatValue;
                                    byte b2 = b;
                                    Bitmap bitmap = bitmapCreateBitmap;
                                    float fC2 = (float) (e9cVar.b * d * ((double) si1Var.c()));
                                    float f9 = fC2 > 0.5f ? (fC2 - 0.5f) / 0.57735f : f8;
                                    Paint paint = new Paint(i4);
                                    if (f9 > f8) {
                                        paint.setMaskFilter(new BlurMaskFilter(f9, BlurMaskFilter.Blur.NORMAL));
                                    }
                                    int[] iArr = new int[2];
                                    Bitmap bitmapExtractAlpha = bitmap.extractAlpha(paint, iArr);
                                    bitmapExtractAlpha.getClass();
                                    Paint paint2 = new Paint(i4);
                                    paint2.setColor(tcf.n(qv2.c(fD, jA)));
                                    Canvas canvasA = dk.a(si1Var.b.B());
                                    canvasA.save();
                                    int i8 = i4;
                                    canvasA.translate((float) (e9cVar.c * d * ((double) si1Var.c())), (float) (e9cVar.d * d * ((double) si1Var.c())));
                                    canvasA.drawBitmap(bitmapExtractAlpha, iArr[b2], iArr[i8], paint2);
                                    canvasA.restore();
                                    bitmapExtractAlpha.recycle();
                                    f7 = f8;
                                    bitmapCreateBitmap = bitmap;
                                    b = b2;
                                    i4 = i8;
                                }
                            }
                            bitmapCreateBitmap.recycle();
                        } catch (Throwable th5) {
                            b20Var.W(qi1VarB);
                            throw th5;
                        }
                    }
                }
                nw6Var.a();
                return iic.a;
            case 16:
                rd6 rd6Var = (rd6) this.b;
                gl2 gl2Var = (gl2) this.c;
                Boolean bool = (Boolean) obj;
                bool.getClass();
                rd6Var.a.h(gl2Var.c, tn6.a(bool), null);
                return iic.a;
            case 17:
                id0 id0Var = (id0) this.b;
                xh3 xh3Var = (xh3) this.c;
                long j5 = ((nh8) obj).a;
                xh3Var.getClass();
                if (id0Var.g() == rx1.b && !((Boolean) ((tbb) ((y68) id0Var.h)).getValue()).booleanValue()) {
                    wye.e(xh3Var, null, null, new ir(id0Var, j5, (jf3) null, 3), 3);
                }
                return iic.a;
            case 18:
                nc6 nc6Var2 = (nc6) this.b;
                tg2 tg2Var = (tg2) this.c;
                ks1 ks1Var = (ks1) obj;
                ks1Var.getClass();
                nc6Var2.y.invoke(ks1Var, tg2Var.a.b);
                return iic.a;
            case 19:
                cl2 cl2Var = (cl2) this.b;
                nc6 nc6Var3 = (nc6) this.c;
                List list2 = (List) obj;
                list2.getClass();
                cl2Var.e.k(new mw1(12, nc6Var3, list2));
                return iic.a;
            case 20:
                v7 v7Var = (v7) this.b;
                sf2 sf2Var = (sf2) this.c;
                jd2 jd2Var = (jd2) sf2Var.c.get(((bu1) sf2Var.a.get(((Integer) obj).intValue())).a.a);
                ((tbb) ((y68) v7Var.c)).setValue(jd2Var != null ? jd2Var.a : null);
                return iic.a;
            case 21:
                dm2 dm2Var = (dm2) this.b;
                w02 w02Var = (w02) this.c;
                Uri uri = (Uri) obj;
                uri.getClass();
                a73 a73Var = dm2Var.a.i0;
                String string = uri.toString();
                string.getClass();
                a73Var.invoke(string, w02Var.a);
                return iic.a;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                String str5 = (String) this.c;
                Boolean bool2 = (Boolean) this.b;
                eua euaVar2 = (eua) obj;
                euaVar2.getClass();
                cua.g(euaVar2, 0);
                cua.c(str5, euaVar2);
                if (bool2 != null) {
                    cua.h(euaVar2, bool2.booleanValue());
                }
                return iic.a;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                p76 p76Var = (p76) this.b;
                jo9 jo9Var = (jo9) this.c;
                boolean z3 = jo9Var.a || ((wd5) obj).C(p76Var);
                jo9Var.a = z3;
                return Boolean.valueOf(!z3);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                b59 b59Var = (b59) this.b;
                jo9 jo9Var2 = (jo9) this.c;
                boolean z4 = jo9Var2.a || ((wd5) obj).Y(b59Var);
                jo9Var2.a = z4;
                return Boolean.valueOf(!z4);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                List list3 = (List) this.b;
                wg wgVar = (wg) this.c;
                f07 f07Var = (f07) obj;
                f07Var.getClass();
                f07Var.a.c(list3.size(), new e07(new pr0(4, new vg(28, b), list3), new fd2(list3, 1), new z23(new zu2(list3, wgVar), true, 2039820996)));
                return iic.a;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                h53 h53Var = (h53) this.b;
                Function1 function1 = (Function1) this.c;
                ((b94) obj).getClass();
                h53Var.a = function1;
                return new fc(h53Var, i3);
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                h73 h73Var = (h73) this.b;
                d2b d2bVar = (d2b) this.c;
                a2b a2bVar = (a2b) obj;
                a2bVar.getClass();
                return Boolean.valueOf(h73Var.o.contains(a2bVar) || d2bVar.c(a2bVar) != null);
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                p73 p73Var = (p73) this.b;
                lha lhaVar = (lha) this.c;
                String str6 = (String) obj;
                str6.getClass();
                rea reaVar = ega.a;
                Map mapSingletonMap = Collections.singletonMap("call_id", tn6.c(str6));
                mapSingletonMap.getClass();
                cy2 cy2Var = (cy2) p73Var.a.o0.j.getValue();
                reaVar.getClass();
                ega egaVarB = rea.b("phoneCallTranscript", mapSingletonMap, cy2Var);
                if (egaVarB != null) {
                    lha.P(lhaVar, egaVarB, null, null, 14);
                }
                return iic.a;
            default:
                xh3 xh3Var2 = (xh3) this.b;
                s54 s54Var = (s54) this.c;
                l64 l64Var = (l64) obj;
                l64Var.getClass();
                wye.e(xh3Var2, null, null, new v83(s54Var, (Object) l64Var, (jf3) (objArr2 == true ? 1 : 0), i4), 3);
                return iic.a;
        }
    }

    public /* synthetic */ ey1(String str, int i, Object obj) {
        this.a = i;
        this.c = str;
        this.b = obj;
    }
}
