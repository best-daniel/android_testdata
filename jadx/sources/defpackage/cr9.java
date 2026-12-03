package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.camera2.CaptureRequest;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;
import com.pickle.client.platform.media.VideoTranscodeException;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cr9 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cr9(jf3 jf3Var, Object obj, Object obj2, int i) {
        super(2, jf3Var);
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                return new cr9((er9) this.b, (String) obj2, jf3Var, 0);
            case 1:
                cr9 cr9Var = new cr9((w10) obj2, jf3Var, 1);
                cr9Var.b = obj;
                return cr9Var;
            case 2:
                return new cr9((sha) this.b, (Bitmap) obj2, jf3Var, 2);
            case 3:
                return new cr9((vwa) this.b, (byte[]) obj2, jf3Var, 3);
            case 4:
                return new cr9((u67) this.b, (zmb) obj2, jf3Var, 4);
            case 5:
                cr9 cr9Var2 = new cr9((u67) obj2, jf3Var, 5);
                cr9Var2.b = obj;
                return cr9Var2;
            case 6:
                return new cr9((exa) this.b, (String) obj2, jf3Var, 6);
            case 7:
                cr9 cr9Var3 = new cr9((Set) obj2, jf3Var, 7);
                cr9Var3.b = obj;
                return cr9Var3;
            case 8:
                return new cr9((List) this.b, (String) obj2, jf3Var, 8);
            case 9:
                return new cr9(jf3Var, (Set) this.b, (xkb) obj2, 9);
            case 10:
                return new cr9(jf3Var, (xkb) this.b, (no9) obj2, 10);
            case 11:
                return new cr9((pnb) this.b, (d54) obj2, jf3Var, 11);
            case 12:
                return new cr9((ohc) this.b, (List) obj2, jf3Var, 12);
            case 13:
                return new cr9((vxa) this.b, (DeferrableSurface$SurfaceClosedException) obj2, jf3Var, 13);
            case 14:
                return new cr9((File) this.b, (kpc) obj2, jf3Var, 14);
            default:
                return new cr9((vxc) this.b, (String) obj2, jf3Var, 15);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) throws VideoTranscodeException {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                return ((cr9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 1:
                ((cr9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 2:
                return ((cr9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 3:
                return ((cr9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 4:
                ((cr9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 5:
                ((cr9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 6:
                ((cr9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 7:
                return ((cr9) create((l68) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 8:
                return ((cr9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 9:
                ((cr9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 10:
                ((cr9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 11:
                ((cr9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 12:
                return ((cr9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 13:
                ((cr9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 14:
                return ((cr9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            default:
                ((cr9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:209:0x032e  */
    /* JADX WARN: Code duplicated, block: B:222:0x037e  */
    /* JADX WARN: Code duplicated, block: B:226:0x0386  */
    /* JADX WARN: Code duplicated, block: B:237:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:240:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:243:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:244:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:246:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:249:0x0413  */
    /* JADX WARN: Code duplicated, block: B:339:0x05d9  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws VideoTranscodeException {
        Object ev9Var;
        boolean z;
        int iIntValue;
        xkb xkbVar;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        boolean z4;
        Integer num;
        Integer num2;
        List listV0;
        l83 l83Var;
        int i3;
        vrc vrcVar;
        int i4;
        int i5;
        String lowerCase;
        int i6;
        double d;
        double d2;
        double d3;
        double dMin;
        boolean z5;
        int i7;
        MediaFormat mediaFormat;
        Object ev9Var2;
        MediaFormat mediaFormat2;
        Object ev9Var3;
        Object ev9Var4;
        Long lX;
        Integer numV;
        Integer numV2;
        double d4;
        Double dH;
        Double dH2;
        Integer numV3;
        Map mapD;
        jp6 jp6Var;
        String strE;
        bnb bnbVar;
        String strE2;
        jp6 jp6Var2;
        Double dC;
        jp6 jp6VarB;
        bnb bnbVar2;
        bnb bnbVar3;
        int i8 = 7;
        int iIntValue2 = 3;
        boolean z6 = false;
        switch (this.a) {
            case 0:
                mwc.g(obj);
                byte[] bArrH = ((er9) this.b).a.H((String) this.c);
                if (bArrH == null) {
                    return null;
                }
                return bArrH;
            case 1:
                xh3 xh3Var = (xh3) this.b;
                mwc.g(obj);
                w10 w10Var = (w10) this.c;
                jf3 jf3Var = null;
                wye.e(xh3Var, null, null, new pz(w10Var, jf3Var, 6), 3);
                wye.e(xh3Var, null, null, new pz(w10Var, jf3Var, i8), 3);
                return iic.a;
            case 2:
                mwc.g(obj);
                Context context = ((sha) this.b).a;
                Bitmap bitmap = (Bitmap) this.c;
                bitmap.getClass();
                return q2b.c(context, bitmap, "screenshot-share.png");
            case 3:
                mwc.g(obj);
                return ((vwa) this.b).b.invoke((byte[]) this.c);
            case 4:
                Object obj2 = iic.a;
                mwc.g(obj);
                u67 u67Var = (u67) this.b;
                zmb zmbVar = (zmb) this.c;
                c31 c31Var = (c31) u67Var.e;
                if (c31Var != null) {
                    try {
                        p5a p5aVarT0 = c31Var.t0("INSERT OR REPLACE INTO session_source (id, language, schema, body) VALUES (0, ?, ?, ?)");
                        try {
                            p5aVarT0.v(1, zmbVar.a);
                            p5aVarT0.y(2, zmbVar.b);
                            p5aVarT0.Q(zmbVar.c, 3);
                            p5aVarT0.p0();
                            u0e.i(p5aVarT0, null);
                            ev9Var = obj2;
                            if (ev9Var instanceof ev9) {
                                u67Var.b();
                                wye.e(((exa) u67Var.i).d, null, null, new cxa(u67Var, null, 1), 3);
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                u0e.i(p5aVarT0, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        ev9Var = new ev9(th3);
                    }
                }
                return obj2;
            case 5:
                mwc.g(obj);
                u67 u67Var2 = (u67) this.c;
                try {
                    c31 c31Var2 = (c31) u67Var2.e;
                    if (c31Var2 != null) {
                        c31Var2.close();
                    }
                    break;
                } catch (Throwable unused) {
                }
                u67Var2.e = null;
                return iic.a;
            case 6:
                mwc.g(obj);
                exa exaVar = (exa) this.b;
                List list = exa.k;
                String strA = exaVar.a();
                String str = (String) this.c;
                if (rg6.d(strA, str)) {
                    exaVar.c();
                }
                sz4.h(new File(new File(exaVar.a, str), "server-values"));
                return iic.a;
            case 7:
                mwc.g(obj);
                Set setKeySet = ((l68) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(kv2.d(setKeySet, 10));
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((u69) it.next()).a);
                }
                Set set = (Set) this.c;
                if (set == i4b.a) {
                    z = true;
                } else {
                    Set set2 = set;
                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                        Iterator it2 = set2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (!arrayList.contains((String) it2.next())) {
                                    z = true;
                                }
                            }
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            case 8:
                mwc.g(obj);
                tm6 tm6Var = tfb.a0;
                List<pcb> list2 = (List) this.b;
                String str2 = (String) this.c;
                tm6Var.getClass();
                ArrayList arrayList2 = new ArrayList(kv2.d(list2, 10));
                for (pcb pcbVar : list2) {
                    lr8 lr8Var = new lr8("id", new ip6(pcbVar.a));
                    tm6 tm6Var2 = tfb.a0;
                    String strSubstring = pcbVar.b;
                    tm6Var2.getClass();
                    if (strSubstring.codePointCount(0, strSubstring.length()) > 120) {
                        strSubstring = strSubstring.substring(0, strSubstring.offsetByCodePoints(0, 120));
                    }
                    lr8 lr8Var2 = new lr8("name", new ip6(strSubstring));
                    List listN0 = jv2.n0(pcbVar.c, 20);
                    ArrayList arrayList3 = new ArrayList(kv2.d(listN0, 10));
                    Iterator it3 = listN0.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new ip6(((ucb) it3.next()).a));
                    }
                    arrayList2.add(new hp6(jq7.g(lr8Var, lr8Var2, new lr8("phones", new cp6(arrayList3)))));
                }
                ArrayList arrayList4 = new ArrayList();
                int i9 = 0;
                while (true) {
                    int i10 = i9 + 1000;
                    arrayList4.add(new hp6(jq7.g(new lr8("entries", new cp6(arrayList2.subList(i9, Math.min(i10, arrayList2.size())))), new lr8("region", new ip6(str2)))).a());
                    if (i10 >= arrayList2.size()) {
                        return arrayList4;
                    }
                    i9 = i10;
                }
                break;
            case 9:
                mwc.g(obj);
                if (!((Set) this.b).isEmpty()) {
                    vxa vxaVar = new vxa((Set) this.b, true);
                    txa txaVar = ((sxa) vxaVar.e.getValue()).c() ? (txa) vxaVar.f.getValue() : null;
                    if (txaVar != null) {
                        int i11 = txaVar.g.c;
                        Integer numValueOf = i11 != -1 ? Integer.valueOf(i11) : null;
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = 1;
                        }
                    } else {
                        iIntValue = 1;
                    }
                    synchronized (((xkb) this.c).d) {
                        xkbVar = (xkb) this.c;
                        if (xkbVar.i != iIntValue) {
                            xkbVar.i = iIntValue;
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    if (z2) {
                        xkbVar.f();
                    }
                }
                return iic.a;
            case 10:
                mwc.g(obj);
                xkb xkbVar2 = (xkb) this.b;
                long j = ((no9) this.c).a;
                okc okcVar = xkbVar2.e;
                if (okcVar == null) {
                    xkbVar2.c(new CameraControl$OperationCanceledException("Camera is not active."));
                } else {
                    synchronized (xkbVar2.d) {
                        z3 = j == xkbVar2.g;
                    }
                    if (z3) {
                        synchronized (xkbVar2.d) {
                            i = xkbVar2.h;
                            i2 = xkbVar2.i;
                            z4 = xkbVar2.j;
                            num = xkbVar2.k;
                            num2 = xkbVar2.l;
                        }
                        int iD = xkbVar2.d(i, num, z4);
                        int i12 = 4;
                        if (num2 != null) {
                            iIntValue2 = num2.intValue();
                        } else if (i2 == 1 || i2 != 3) {
                            iIntValue2 = 4;
                        }
                        lr8 lr8Var3 = new lr8(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(n1f.e(xkbVar2.a.b, iD)));
                        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_MODE;
                        gf1 gf1Var = xkbVar2.a.b;
                        gf1Var.getClass();
                        if (n1f.c(gf1Var).contains(Integer.valueOf(iIntValue2))) {
                            i12 = iIntValue2;
                        } else if (!n1f.c(gf1Var).contains(4)) {
                            i12 = n1f.c(gf1Var).contains(1) ? 1 : 0;
                        }
                        lr8 lr8Var4 = new lr8(key, Integer.valueOf(i12));
                        CaptureRequest.Key key2 = CaptureRequest.CONTROL_AWB_MODE;
                        gf1 gf1Var2 = xkbVar2.a.b;
                        gf1Var2.getClass();
                        try {
                            wx3 wx3VarJ = okcVar.j(jq7.g(lr8Var3, lr8Var4, new lr8(key2, Integer.valueOf((n1f.d(gf1Var2).contains(1) || n1f.d(gf1Var2).contains(1)) ? 1 : 0))), nkc.b, mkc.b);
                            synchronized (xkbVar2.d) {
                                listV0 = jv2.v0(xkbVar2.f);
                            }
                            wx3VarJ.invokeOnCompletion(new lta(13, listV0, xkbVar2));
                        } catch (Exception e) {
                            xkbVar2.c(e);
                        }
                    }
                }
                return iic.a;
            case 11:
                mwc.g(obj);
                pnb pnbVar = (pnb) this.b;
                if (!pnbVar.k && (l83Var = pnbVar.i) != null) {
                    l83Var.invoke((d54) this.c);
                }
                return iic.a;
            case 12:
                mwc.g(obj);
                ohc ohcVar = (ohc) this.b;
                pv2 pv2Var = new pv2(ohcVar.b, 0);
                t11 t11Var = new t11((List) this.c, 5);
                bva bvaVar = bva.a;
                wz4 wz4Var = new wz4(zua.f(zua.f(new pz4(pv2Var, t11Var), new e4c(ohcVar, i8)), new ihc(ohcVar, 1)));
                if (wz4Var.hasNext()) {
                    return wz4Var.next();
                }
                return null;
            case 13:
                mwc.g(obj);
                ((vxa) this.b).a(((DeferrableSurface$SurfaceClosedException) this.c).a);
                return iic.a;
            case 14:
                mwc.g(obj);
                File file = (File) this.b;
                kpc kpcVar = (kpc) this.c;
                file.getClass();
                kpcVar.getClass();
                long j2 = kpcVar.a;
                int i13 = kpcVar.d;
                int iMin = kpcVar.c;
                MediaExtractor mediaExtractor = new MediaExtractor();
                Object objValueOf = Double.valueOf(0.0d);
                try {
                    try {
                        try {
                            mediaExtractor.setDataSource(file.getAbsolutePath());
                            int trackCount = mediaExtractor.getTrackCount();
                            i3 = 2;
                            boolean z7 = false;
                            int i14 = 0;
                            boolean zEquals = false;
                            double dDoubleValue = 0.0d;
                            double dDoubleValue2 = 0.0d;
                            boolean z8 = true;
                            while (i14 < trackCount) {
                                try {
                                    MediaFormat trackFormat = mediaExtractor.getTrackFormat(i14);
                                    trackFormat.getClass();
                                    String string = trackFormat.getString("mime");
                                    if (string != null) {
                                        if (zob.t(string, "video/", z6) && !z7) {
                                            zEquals = string.equals("video/avc");
                                            if (trackFormat.containsKey("frame-rate")) {
                                                try {
                                                    mediaFormat = trackFormat;
                                                    try {
                                                        ev9Var2 = Double.valueOf(trackFormat.getInteger("frame-rate"));
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        ev9Var2 = new ev9(th);
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    mediaFormat = trackFormat;
                                                }
                                                if (gv9.a(ev9Var2) == null) {
                                                    mediaFormat2 = mediaFormat;
                                                } else {
                                                    mediaFormat2 = mediaFormat;
                                                    try {
                                                        ev9Var3 = Double.valueOf(mediaFormat2.getFloat("frame-rate"));
                                                    } catch (Throwable th6) {
                                                        ev9Var3 = new ev9(th6);
                                                    }
                                                    if (ev9Var3 instanceof ev9) {
                                                        ev9Var3 = objValueOf;
                                                    }
                                                    ev9Var2 = Double.valueOf(((Number) ev9Var3).doubleValue());
                                                }
                                                dDoubleValue = ((Number) ev9Var2).doubleValue();
                                            } else {
                                                mediaFormat2 = trackFormat;
                                            }
                                            if (mediaFormat2.containsKey("bitrate")) {
                                                try {
                                                    ev9Var4 = Double.valueOf(mediaFormat2.getInteger("bitrate"));
                                                } catch (Throwable th7) {
                                                    ev9Var4 = new ev9(th7);
                                                }
                                                if (ev9Var4 instanceof ev9) {
                                                    ev9Var4 = objValueOf;
                                                }
                                                dDoubleValue2 = ((Number) ev9Var4).doubleValue();
                                            }
                                            z7 = true;
                                            break;
                                        } else if (zob.t(string, "audio/", false) && !string.equals("audio/mp4a-latm")) {
                                            z8 = false;
                                        }
                                    }
                                    i14++;
                                    z6 = false;
                                } catch (Exception unused2) {
                                    mediaExtractor.release();
                                    vrcVar = null;
                                    if (vrcVar != null) {
                                        throw new VideoTranscodeException(trc.a);
                                    }
                                    i4 = vrcVar.b;
                                    i5 = vrcVar.c;
                                    lowerCase = sz4.i(file).toLowerCase(Locale.ROOT);
                                    lowerCase.getClass();
                                    long length = file.length();
                                    if (!x40.O(new String[]{"mp4", "m4v", "mov"}).contains(lowerCase)) {
                                        i6 = i4;
                                    } else {
                                        i6 = i4;
                                    }
                                    d = vrcVar.f;
                                    if (d > 0.0d) {
                                        iMin = Math.min(iMin, Math.max(1, (int) Math.round(d / 1000.0d)));
                                    }
                                    d2 = vrcVar.a;
                                    if (d2 <= 0.0d) {
                                    }
                                    d3 = vrcVar.e;
                                    if (d3 <= 0.0d) {
                                        d3 = 0.0d;
                                    }
                                    dMin = kpcVar.e;
                                    if (d3 > 0.0d) {
                                        dMin = Math.min(d3, dMin);
                                    }
                                    double d5 = dMin;
                                    z5 = vrcVar.d;
                                    if (z5) {
                                        i7 = i5;
                                    } else {
                                        i7 = i6;
                                    }
                                    if (z5) {
                                        i5 = i6;
                                    }
                                    double dMin2 = Math.min(1.0d, ((double) kpcVar.b) / ((double) Math.max(Math.max(i7, i5), 1)));
                                    int iRound = ((int) Math.round((((double) i7) * dMin2) / 2.0d)) * 2;
                                    int i15 = i3;
                                    return new xrc(Math.max(i15, iRound), Math.max(i15, ((int) Math.round((((double) i5) * dMin2) / 2.0d)) * i15), d5, d3, iMin * 1000);
                                }
                            }
                            try {
                                mediaExtractor.release();
                                break;
                            } catch (Throwable unused3) {
                            }
                            if (z7) {
                                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                                try {
                                    mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                                    if (strExtractMetadata != null && (lX = zob.x(10, strExtractMetadata)) != null) {
                                        long jLongValue = lX.longValue();
                                        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(18);
                                        if (strExtractMetadata2 != null && (numV = zob.v(10, strExtractMetadata2)) != null) {
                                            int iIntValue3 = numV.intValue();
                                            String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                                            if (strExtractMetadata3 != null && (numV2 = zob.v(10, strExtractMetadata3)) != null) {
                                                int iIntValue4 = numV2.intValue();
                                                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(24);
                                                int iIntValue5 = (strExtractMetadata4 == null || (numV3 = zob.v(10, strExtractMetadata4)) == null) ? 0 : numV3.intValue();
                                                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(20);
                                                double dDoubleValue3 = (strExtractMetadata5 == null || (dH2 = yob.h(strExtractMetadata5)) == null) ? 0.0d : dH2.doubleValue();
                                                if (dDoubleValue <= 0.0d) {
                                                    String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(25);
                                                    dDoubleValue = (strExtractMetadata6 == null || (dH = yob.h(strExtractMetadata6)) == null) ? 0.0d : dH.doubleValue();
                                                }
                                                double d6 = dDoubleValue;
                                                double d7 = jLongValue / 1000.0d;
                                                double d8 = (dDoubleValue2 > 0.0d || dDoubleValue3 <= 0.0d) ? dDoubleValue2 : dDoubleValue3;
                                                boolean z9 = iIntValue5 % 180 != 0;
                                                if (dDoubleValue3 > 0.0d) {
                                                    d4 = dDoubleValue3;
                                                } else if (d7 > 0.0d) {
                                                    dDoubleValue3 = (file.length() * 8) / d7;
                                                    d4 = dDoubleValue3;
                                                } else {
                                                    d4 = 0.0d;
                                                }
                                                vrc vrcVar2 = new vrc(d7, iIntValue3, iIntValue4, z9, d6, d8, d4, zEquals, z8);
                                                try {
                                                    mediaMetadataRetriever.release();
                                                    break;
                                                } catch (Throwable unused4) {
                                                }
                                                vrcVar = vrcVar2;
                                            }
                                        }
                                    }
                                } catch (Exception unused5) {
                                } catch (Throwable th8) {
                                    try {
                                        mediaMetadataRetriever.release();
                                        break;
                                    } catch (Throwable unused6) {
                                    }
                                    throw th8;
                                }
                                mediaMetadataRetriever.release();
                                vrcVar = null;
                            } else {
                                vrcVar = null;
                            }
                        } catch (Throwable th9) {
                            try {
                                mediaExtractor.release();
                                break;
                            } catch (Throwable unused7) {
                            }
                            throw th9;
                        }
                    } catch (Exception unused8) {
                        i3 = 2;
                    }
                } catch (Throwable unused9) {
                }
                if (vrcVar != null) {
                    throw new VideoTranscodeException(trc.a);
                }
                i4 = vrcVar.b;
                i5 = vrcVar.c;
                lowerCase = sz4.i(file).toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                long length2 = file.length();
                if (!x40.O(new String[]{"mp4", "m4v", "mov"}).contains(lowerCase) && vrcVar.h && vrcVar.i) {
                    double d9 = vrcVar.g;
                    if (d9 > 0.0d) {
                        i6 = i4;
                        if (d9 < ((double) (iMin + i13)) * 1000.0d * 1.2d && length2 <= j2) {
                            return wrc.a;
                        }
                    } else {
                        i6 = i4;
                    }
                } else {
                    i6 = i4;
                }
                d = vrcVar.f;
                if (d > 0.0d) {
                    iMin = Math.min(iMin, Math.max(1, (int) Math.round(d / 1000.0d)));
                }
                d2 = vrcVar.a;
                if (d2 <= 0.0d && ((long) (((((double) (i13 + iMin)) * 1000.0d) / 8.0d) * d2)) > j2) {
                    throw new VideoTranscodeException(src.a);
                }
                d3 = vrcVar.e;
                if (d3 <= 0.0d) {
                    d3 = 0.0d;
                }
                dMin = kpcVar.e;
                if (d3 > 0.0d) {
                    dMin = Math.min(d3, dMin);
                }
                double d10 = dMin;
                z5 = vrcVar.d;
                if (z5) {
                    i7 = i5;
                } else {
                    i7 = i6;
                }
                if (z5) {
                    i5 = i6;
                }
                double dMin3 = Math.min(1.0d, ((double) kpcVar.b) / ((double) Math.max(Math.max(i7, i5), 1)));
                int iRound2 = ((int) Math.round((((double) i7) * dMin3) / 2.0d)) * 2;
                int i16 = i3;
                return new xrc(Math.max(i16, iRound2), Math.max(i16, ((int) Math.round((((double) i5) * dMin3) / 2.0d)) * i16), d10, d3, iMin * 1000);
            default:
                mwc.g(obj);
                vxc vxcVar = (vxc) this.b;
                String str3 = (String) this.c;
                jp6.Companion.getClass();
                jp6 jp6VarB2 = ep6.b(str3);
                if (jp6VarB2 != null && (mapD = jp6VarB2.d()) != null) {
                    jp6 jp6Var3 = (jp6) mapD.get("kind");
                    String strE3 = jp6Var3 != null ? jp6Var3.e() : null;
                    if (strE3 != null) {
                        switch (strE3.hashCode()) {
                            case -1299764335:
                                if (strE3.equals("command_result") && (jp6Var = (jp6) mapD.get("id")) != null && (strE = jp6Var.e()) != null) {
                                    jp6 jp6Var4 = (jp6) mapD.get("status");
                                    String str4 = rg6.d(jp6Var4 != null ? jp6Var4.e() : null, "rejected") ? "rejected" : "applied";
                                    bnb bnbVar4 = vxcVar.c;
                                    if (bnbVar4 != null) {
                                        e21 e21Var = (e21) bnbVar4.d;
                                        jp6 jp6Var5 = (jp6) mapD.get("reason");
                                        e21Var.invoke(strE, str4, jp6Var5 != null ? jp6Var5.e() : null);
                                    }
                                }
                                break;
                            case -902467928:
                                if (strE3.equals("signal") && (bnbVar = vxcVar.c) != null) {
                                    e4c e4cVar = (e4c) bnbVar.b;
                                    jp6 jp6Var6 = (jp6) mapD.get("text");
                                    if (jp6Var6 == null || (strE2 = jp6Var6.e()) == null) {
                                        strE2 = "";
                                    }
                                    e4cVar.invoke(strE2);
                                }
                                break;
                            case 3522941:
                                if (strE3.equals("save") && (jp6Var2 = (jp6) mapD.get("id")) != null && (dC = jp6Var2.c()) != null) {
                                    double dDoubleValue4 = dC.doubleValue();
                                    jp6 jp6Var7 = (jp6) mapD.get("data");
                                    String strE4 = jp6Var7 != null ? jp6Var7.e() : null;
                                    bnb bnbVar5 = vxcVar.c;
                                    if (bnbVar5 == null) {
                                        vxcVar.b(dDoubleValue4, "closed");
                                    } else {
                                        Map mapD2 = (strE4 == null || (jp6VarB = ep6.b(strE4)) == null) ? null : jp6VarB.d();
                                        if (mapD2 == null) {
                                            vxcVar.b(dDoubleValue4, "invalid_state");
                                        } else {
                                            xh3 xh3Var2 = vxcVar.a;
                                            fv3 fv3Var = q84.a;
                                            wye.e(xh3Var2, in7.a.f, null, new ob0(bnbVar5, mapD2, vxcVar, dDoubleValue4, (jf3) null), 2);
                                        }
                                    }
                                }
                                break;
                            case 94756344:
                                if (strE3.equals("close") && (bnbVar2 = vxcVar.c) != null) {
                                    ((myc) bnbVar2.c).invoke();
                                }
                                break;
                            case 108386723:
                                if (strE3.equals("ready") && (bnbVar3 = vxcVar.c) != null) {
                                    ((myc) bnbVar3.e).invoke();
                                }
                                break;
                        }
                    }
                }
                return iic.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cr9(Object obj, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cr9(Object obj, Object obj2, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }
}
