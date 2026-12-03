package defpackage;

import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.drawable.AnimatedImageDrawable;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.pickle.client.interpreter.bundle.DefinitionDeliveryError;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import livekit.org.webrtc.RtpTransceiver;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ca0 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ca0(Object obj, Object obj2, Object obj3, Object obj4, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.d;
        switch (i) {
            case 0:
                return new ca0((ea0) this.b, (byte[]) obj3, (String) obj4, (String) obj2, jf3Var, 0);
            case 1:
                return new ca0((Map) this.b, (y68) obj3, (y68) obj4, (y68) obj2, jf3Var, 1);
            case 2:
                ca0 ca0Var = new ca0((f82) obj3, (jo9) obj4, (b20) obj2, jf3Var, 2);
                ca0Var.b = obj;
                return ca0Var;
            case 3:
                ca0 ca0Var2 = new ca0((Context) obj3, (String) obj4, (File) obj2, jf3Var, 3);
                ca0Var2.b = obj;
                return ca0Var2;
            case 4:
                return new ca0((cl2) this.b, (nc6) obj3, (h9d) obj4, (h9d) obj2, jf3Var, 4);
            case 5:
                return new ca0((Application) this.b, (i14) obj3, (xhc) obj4, (zwa) obj2, jf3Var, 5);
            case 6:
                ca0 ca0Var3 = new ca0((y68) obj3, (rn7) obj4, (o90) obj2, jf3Var, 6);
                ca0Var3.b = obj;
                return ca0Var3;
            case 7:
                ca0 ca0Var4 = new ca0((f59) obj3, (j2c) obj4, (l3c) obj2, jf3Var, 7);
                ca0Var4.b = obj;
                return ca0Var4;
            case 8:
                return new ca0((vy3) this.b, (mz3) obj3, (String) obj4, (String) obj2, jf3Var, 8);
            case 9:
                return new ca0((ymf) this.b, (mz3) obj3, (String) obj4, (List) obj2, jf3Var, 9);
            case 10:
                return new ca0(this.b, obj4, obj2, (byte[]) obj3, jf3Var, 10);
            case 11:
                return new ca0(this.b, obj4, obj2, (byte[]) obj3, jf3Var, 11);
            case 12:
                return new ca0((x23) this.b, (pe7) obj3, (oe7) obj4, (AnimatedImageDrawable) obj2, jf3Var, 12);
            case 13:
                return new ca0((x23) this.b, (pe7) obj4, (byte[]) obj3, (byte[]) obj2, jf3Var, 13, false);
            case 14:
                return new ca0((RtpTransceiver) this.b, (qrc) obj3, (vf7) obj4, (x6b) obj2, jf3Var, 14);
            case 15:
                return new ca0((u67) this.b, (i13) obj3, (exa) obj4, (List) obj2, jf3Var, 15);
            case 16:
                return new ca0((File) this.b, (String) obj4, (byte[]) obj3, (ohc) obj2, jf3Var, 16, false);
            default:
                return new ca0((whc) this.b, (String) obj4, (t04) obj3, (File) obj2, jf3Var, 17, false);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                return ((ca0) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 1:
                ((ca0) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 2:
                ((ca0) create((fja) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 3:
                return ((ca0) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 4:
                ((ca0) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 5:
                return ((ca0) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 6:
                ((ca0) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 7:
                ((ca0) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 8:
                return ((ca0) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 9:
                return ((ca0) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 10:
                return ((ca0) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 11:
                ((ca0) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 12:
                ((ca0) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 13:
                ((ca0) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 14:
                ((ca0) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 15:
                ((ca0) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 16:
                return ((ca0) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            default:
                return ((ca0) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x02fd A[LOOP:6: B:114:0x02f7->B:116:0x02fd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:119:0x0313  */
    /* JADX WARN: Code duplicated, block: B:124:0x032e A[LOOP:8: B:123:0x032c->B:124:0x032e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:183:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:23:0x009c  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:363:0x0324 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x0311 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [jf3] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r15v1, types: [x04] */
    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws Throwable {
        jp6 jp6Var;
        String strE;
        Object ev9Var;
        Long l;
        byte[] bArrF;
        c cVarJ;
        b bVar;
        a aVarG;
        Application application;
        fy3 fy3Var;
        Object ev9Var2;
        long jLongValue;
        Long l2;
        Set setA0;
        Iterator it;
        ArrayList arrayList;
        int size;
        int i;
        int size2;
        Object obj2;
        Object ev9Var3;
        lr8 lr8Var;
        String strP;
        byte[] bArrF2;
        int i2 = this.a;
        long length = 0;
        iic iicVar = iic.a;
        int i3 = 0;
        int i4 = 1;
        ?? r10 = 0;
        strC = null;
        String strC = null;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.d;
        switch (i2) {
            case 0:
                mwc.g(obj);
                File fileH = ((ea0) this.b).h((String) obj5, (String) obj3);
                File file = new File(fileH.getParentFile(), ksb.p(fileH.getName(), ".tmp"));
                sz4.n(file, (byte[]) obj4);
                fileH.delete();
                if (!file.renameTo(fileH)) {
                    sz4.g(file, fileH);
                    file.delete();
                }
                return fileH;
            case 1:
                y68 y68Var = (y68) obj5;
                mwc.g(obj);
                Map map = (Map) this.b;
                if (map != null && (jp6Var = (jp6) map.get("current_bio")) != null && (strE = jp6Var.e()) != null) {
                    nf4 nf4Var = wt1.a;
                    if (((Boolean) ((y68) obj4).getValue()).booleanValue() && !strE.equals((String) y68Var.getValue())) {
                        y68Var.setValue(strE);
                        ((y68) obj3).setValue(Boolean.FALSE);
                    }
                }
                return iicVar;
            case 2:
                b20 b20Var = (b20) obj3;
                fja fjaVar = (fja) this.b;
                mwc.g(obj);
                f82 f82Var = (f82) obj4;
                p07 p07Var = f82Var.a;
                f82Var.A = true;
                for (int i5 = 0; i5 < 4; i5++) {
                    try {
                        Float fK = f82Var.k(p07Var.g(), (String) b20Var.a, d92.a);
                        if (fK != null) {
                            float fFloatValue = fK.floatValue();
                            if (Math.abs(fFloatValue) > 0.5f) {
                                fjaVar.a(fFloatValue);
                            }
                        }
                    } catch (Throwable th) {
                        f82Var.A = false;
                        throw th;
                    }
                }
                ((jo9) obj5).a = f82Var.l(p07Var.g(), (String) b20Var.a);
                f82Var.A = false;
                return iicVar;
            case 3:
                mwc.g(obj);
                ContentResolver contentResolver = ((Context) obj4).getContentResolver();
                ContentValues contentValues = new ContentValues();
                String str = (String) obj5;
                contentValues.put("_display_name", str.length() == 0 ? qq6.g(System.currentTimeMillis(), "pickle-", ".mp4") : str);
                Set set = uc2.o;
                contentValues.put("mime_type", t8f.e(str).equals("mov") ? "video/quicktime" : "video/mp4");
                contentValues.put("relative_path", "Movies/Pickle");
                contentValues.put("is_pending", new Integer(1));
                Uri uriInsert = contentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
                rd2 rd2Var = rd2.b;
                if (uriInsert != null) {
                    File file2 = (File) obj3;
                    try {
                        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                        if (outputStreamOpenOutputStream != null) {
                            try {
                                FileInputStream fileInputStream = new FileInputStream(file2);
                                try {
                                    long jE = tze.e(fileInputStream, outputStreamOpenOutputStream);
                                    fileInputStream.close();
                                    l = new Long(jE);
                                    outputStreamOpenOutputStream.close();
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        fcf.e(fileInputStream, th2);
                                        throw th3;
                                    }
                                }
                            } catch (Throwable th4) {
                                try {
                                    throw th4;
                                } catch (Throwable th5) {
                                    fcf.e(outputStreamOpenOutputStream, th4);
                                    throw th5;
                                }
                            }
                        } else {
                            l = null;
                        }
                        ev9Var = Boolean.valueOf(l != null);
                    } catch (Throwable th6) {
                        ev9Var = new ev9(th6);
                    }
                    Boolean bool = Boolean.FALSE;
                    boolean z = ev9Var instanceof ev9;
                    Object obj6 = ev9Var;
                    if (z) {
                        obj6 = bool;
                    }
                    if (((Boolean) obj6).booleanValue()) {
                        contentValues.clear();
                        contentValues.put("is_pending", new Integer(0));
                        contentResolver.update(uriInsert, contentValues, null, null);
                        return null;
                    }
                    contentResolver.delete(uriInsert, null, null);
                }
                return rd2Var;
            case 4:
                mwc.g(obj);
                o32 o32VarF = ((cl2) this.b).f();
                if (o32VarF != null) {
                    h9d h9dVar = (h9d) obj5;
                    h9d h9dVar2 = (h9d) obj3;
                    hn2 hn2VarI = ((nc6) obj4).c.I();
                    if (((hn2VarI == null || !((Boolean) ((tbb) hn2VarI.r).getValue()).booleanValue()) ? null : hn2VarI) != null) {
                        h9dVar = h9dVar2;
                    }
                    h9dVar.y(o32VarF.a, d92.b, true);
                }
                return iicVar;
            case 5:
                mwc.g(obj);
                Application application2 = (Application) this.b;
                i14 i14Var = (i14) obj4;
                xhc xhcVar = (xhc) obj5;
                zwa zwaVar = (zwa) obj3;
                oy3 oy3Var = i14Var.c;
                String str2 = i14Var.b;
                byte[] bArrF3 = oy3Var.f(str2.concat("/public.ndjson"));
                if (bArrF3 != null) {
                    ike ikeVar = new ike(22);
                    String absolutePath = new File(application2.getFilesDir(), "ui-definitions").getAbsolutePath();
                    absolutePath.getClass();
                    try {
                        nz3 nz3VarI = omf.i(bArrF3);
                        HashMap map2 = nz3VarI.b;
                        x04 x04Var = nz3VarI.a;
                        if (x04Var.b == k14.Public) {
                            ArrayList arrayList2 = x04Var.d;
                            if (!arrayList2.isEmpty()) {
                                int size3 = arrayList2.size();
                                int i6 = 0;
                                while (i6 < size3) {
                                    Object obj7 = arrayList2.get(i6);
                                    i6++;
                                    if (map2.containsKey(((v04) obj7).b)) {
                                    }
                                }
                            }
                            zr2 zr2Var = new zr2(13, ikeVar, absolutePath, new nz3(x04Var, map2));
                            uz3 uz3Var = new uz3(xhcVar.a, "480689");
                            byte[] bArr = fy3.e;
                            String strConcat = str2.concat("/account.seed");
                            oy3 oy3Var2 = i14Var.c;
                            if (oy3Var2.g(strConcat) && (bArrF = oy3Var2.f(str2.concat("/account.seed.json"))) != null) {
                                try {
                                    cVarJ = frf.j(ym6.d.e(new String(bArrF, zq1.a)));
                                } catch (SerializationException unused) {
                                    cVarJ = null;
                                }
                                if (cVarJ != null) {
                                    b bVar2 = (b) cVarJ.get("version");
                                    if (!rg6.b(1.0d, bVar2 != null ? frf.i(bVar2) : null) || (bVar = (b) cVarJ.get("recipients")) == null || (aVarG = frf.g(bVar)) == null) {
                                        application = application2;
                                        fy3Var = null;
                                    } else {
                                        List list = aVarG.a;
                                        if (!list.isEmpty()) {
                                            Iterator it2 = list.iterator();
                                            while (it2.hasNext()) {
                                                if (!(((b) it2.next()) instanceof c)) {
                                                    aVarG = null;
                                                }
                                            }
                                        }
                                        if (aVarG == null) {
                                            application = application2;
                                            fy3Var = null;
                                        } else {
                                            Map mapSingletonMap = Collections.singletonMap("recipients", new a(aVarG));
                                            mapSingletonMap.getClass();
                                            byte[] bytes = new c(mapSingletonMap).toString().getBytes(zq1.a);
                                            bytes.getClass();
                                            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArrF);
                                            char[] cArr = new char[bArrDigest.length * 2];
                                            int length2 = bArrDigest.length;
                                            int i7 = 0;
                                            while (i7 < length2) {
                                                byte b = bArrDigest[i7];
                                                int i8 = i7 * 2;
                                                cArr[i8] = "0123456789abcdef".charAt((b & 255) >>> 4);
                                                cArr[i8 + 1] = "0123456789abcdef".charAt(b & 15);
                                                i7++;
                                                application2 = application2;
                                            }
                                            application = application2;
                                            fy3Var = new fy3(new String(cArr), bytes, oy3Var2, strConcat);
                                        }
                                    }
                                } else {
                                    application = application2;
                                    fy3Var = null;
                                }
                                break;
                            } else {
                                application = application2;
                                fy3Var = null;
                            }
                            return new vy3(zr2Var, uz3Var, fy3Var, new c14(new File(application.getFilesDir(), "ui_seed_key.bin")), i14Var, new du2(zwaVar, 0), new q1(1, hu2.m, gu2.class, "firstScreenEntries", "firstScreenEntries(Lcom/pickle/client/interpreter/vocabulary/CompiledBundle;)Ljava/util/List;", 0, 11));
                        }
                        oq3.j("UI 정의 동봉 seed 형식 위반: 공개 매니페스트의 조각이 다 있지 않다");
                    } catch (DefinitionDeliveryError e) {
                        ms4.k(ch0.i("UI 정의 동봉 seed 해석 실패: ", e.getMessage()), e);
                    }
                } else {
                    oq3.j(oe9.m("UI 정의 동봉 스냅샷에 공개 seed가 없다: ", str2, "/public.ndjson"));
                }
                return null;
            case 6:
                mwc.g(obj);
                if (((l90) ((y68) obj4).getValue()).b) {
                    try {
                        ((rn7) obj5).a(new String[]{"*/*"}, null);
                        ev9Var2 = iicVar;
                    } catch (Throwable th7) {
                        ev9Var2 = new ev9(th7);
                    }
                    o90 o90Var = (o90) obj3;
                    if (gv9.a(ev9Var2) != null) {
                        clb clbVar = o90Var.h;
                        clbVar.k(null, l90.a((l90) clbVar.getValue(), false, false, 1));
                        o90Var.m();
                    }
                }
                return iicVar;
            case 7:
                mwc.g(obj);
                xh3 xh3Var = (xh3) this.b;
                f59 f59Var = (f59) obj4;
                zg3 zg3Var = new zg3(f59Var, (j2c) obj5, r10, i3);
                bi3 bi3Var = bi3.d;
                wye.e(xh3Var, null, bi3Var, zg3Var, 1);
                wye.e(xh3Var, null, bi3Var, new v83(f59Var, (l3c) obj3, (jf3) r10, 7), 1);
                return iicVar;
            case 8:
                mwc.g(obj);
                vy3 vy3Var = (vy3) this.b;
                xhc xhcVar2 = ((mz3) obj4).a;
                String str3 = (String) obj3;
                my3 my3VarM = mmf.m(vy3Var, str3, (String) obj5);
                fy3 fy3Var2 = vy3Var.c;
                hxa hxaVarA = mmf.a(my3VarM, vy3Var, xhcVar2, fy3Var2 != null ? new zr2(fy3Var2, vy3Var.d, str3) : null, null);
                mmf.i(my3VarM, vy3Var, xhcVar2, str3, true);
                nz3 nz3Var = (nz3) my3VarM.g;
                x04 x04Var2 = nz3Var != null ? nz3Var.a : null;
                nz3 nz3Var2 = (nz3) my3VarM.h;
                return new hy3(hxaVarA, x04Var2, nz3Var2 != null ? nz3Var2.a : 0, (ArrayList) my3VarM.d, (String) my3VarM.f);
            case 9:
                mwc.g(obj);
                String str4 = (String) obj5;
                cy2 cy2VarD = nmf.d(((ymf) this.b).h(str4), ((mz3) obj4).a, str4);
                for (Object obj8 : (List) obj3) {
                    obj8.getClass();
                    cy2VarD.f.a((nq4) obj8);
                }
                return cy2VarD;
            case 10:
                File file3 = (File) obj5;
                mwc.g(obj);
                File file4 = (File) this.b;
                if (file4 != null) {
                    sz4.h(file4);
                }
                try {
                    file3.mkdirs();
                    int i9 = tr5.F1;
                    File file5 = new File(file3, prd.b(((ur5) obj3).a));
                    sz4.n(file5, (byte[]) obj4);
                    return file5;
                } catch (IOException unused2) {
                    return null;
                }
            case 11:
                byte[] bArr2 = (byte[]) obj4;
                mwc.g(obj);
                x23 x23Var = (x23) this.b;
                o26 o26VarP = x23Var.p((String) obj5);
                o26 o26Var = rg6.d(((File) o26VarP.b).getName(), (String) x23Var.e) ? o26VarP : null;
                if (o26Var != null) {
                    o26Var.S(bArr2, (String) obj3);
                    Long l3 = (Long) x23Var.b;
                    if (l3 != null) {
                        long jLongValue2 = l3.longValue();
                        Long l4 = (Long) x23Var.g;
                        if (l4 != null) {
                            jLongValue = l4.longValue() + ((long) bArr2.length);
                        } else {
                            ArrayList arrayListH = x23Var.H();
                            int size4 = arrayListH.size();
                            jLongValue = 0;
                            int i10 = 0;
                            while (i10 < size4) {
                                Object obj9 = arrayListH.get(i10);
                                i10++;
                                jLongValue += ((wq5) obj9).b;
                            }
                        }
                        if (jLongValue > jLongValue2) {
                            ArrayList arrayListH2 = x23Var.H();
                            int size5 = arrayListH2.size();
                            long j = 0;
                            int i11 = 0;
                            while (i11 < size5) {
                                Object obj10 = arrayListH2.get(i11);
                                i11++;
                                j += ((wq5) obj10).b;
                            }
                            ArrayList arrayList3 = new ArrayList();
                            for (wq5 wq5Var : jv2.m0(arrayListH2, new p55(23))) {
                                if (j > jLongValue2) {
                                    arrayList3.add(wq5Var.a);
                                    j -= wq5Var.b;
                                } else {
                                    setA0 = jv2.A0(arrayList3);
                                    it = setA0.iterator();
                                    while (it.hasNext()) {
                                        ((File) it.next()).delete();
                                    }
                                    arrayList = new ArrayList();
                                    size = arrayListH2.size();
                                    i = 0;
                                    while (i < size) {
                                        obj2 = arrayListH2.get(i);
                                        i++;
                                        if (!setA0.contains(((wq5) obj2).a)) {
                                            arrayList.add(obj2);
                                        }
                                    }
                                    size2 = arrayList.size();
                                    while (i3 < size2) {
                                        Object obj11 = arrayList.get(i3);
                                        i3++;
                                        length += ((wq5) obj11).b;
                                    }
                                    l2 = new Long(length);
                                }
                            }
                            setA0 = jv2.A0(arrayList3);
                            it = setA0.iterator();
                            while (it.hasNext()) {
                                ((File) it.next()).delete();
                            }
                            arrayList = new ArrayList();
                            size = arrayListH2.size();
                            i = 0;
                            while (i < size) {
                                obj2 = arrayListH2.get(i);
                                i++;
                                if (!setA0.contains(((wq5) obj2).a)) {
                                    arrayList.add(obj2);
                                }
                            }
                            size2 = arrayList.size();
                            while (i3 < size2) {
                                Object obj12 = arrayList.get(i3);
                                i3++;
                                length += ((wq5) obj12).b;
                            }
                            l2 = new Long(length);
                        } else {
                            l2 = new Long(jLongValue);
                        }
                        x23Var.g = l2;
                    }
                }
                return iicVar;
            case 12:
                mwc.g(obj);
                x23 x23Var2 = (x23) this.b;
                pe7 pe7Var = (pe7) obj4;
                ((ny7) x23Var2.d).u(pe7Var, (oe7) obj5);
                if (pe7Var == null) {
                    k20 k20Var = (k20) x23Var2.c;
                    ((tbb) k20Var.d).setValue(le7.b);
                    ((tbb) k20Var.e).setValue((AnimatedImageDrawable) obj3);
                }
                return iicVar;
            case 13:
                pe7 pe7Var2 = (pe7) obj5;
                x23 x23Var3 = (x23) this.b;
                Application application3 = (Application) x23Var3.a;
                mwc.g(obj);
                try {
                    e9f.h(application3, pe7Var2, (byte[]) obj4, (byte[]) obj3);
                    oe7 oe7VarB = e9f.b(application3, pe7Var2);
                    wye.e((cf3) x23Var3.b, null, null, new ca0(x23Var3, (pe7) obj5, oe7VarB, pe7Var2 == null ? m2f.f(application3, oe7VarB) : null, (jf3) null, 12), 3);
                    break;
                } catch (Exception e2) {
                    Log.e("LoadingSplashSnapshotController", "loading splash snapshot write failed", e2);
                    wye.e((cf3) x23Var3.b, null, null, new vp3(x23Var3, pe7Var2, r10, 18), 3);
                }
                return iicVar;
            case 14:
                mwc.g(obj);
                RtpTransceiver rtpTransceiver = (RtpTransceiver) this.b;
                vf7 vf7Var = (vf7) obj5;
                k3a.a(rtpTransceiver, ((qrc) obj4).d, vf7Var.G);
                ((x6b) obj3).c = rtpTransceiver.b;
                vf7Var.z.k();
                return iicVar;
            case 15:
                mwc.g(obj);
                u67 u67Var = (u67) this.b;
                exa exaVar = (exa) obj5;
                List list2 = (List) obj3;
                c31 c31Var = (c31) u67Var.e;
                if (c31Var != null) {
                    try {
                        fc9 fc9Var = new fc9(6, list2, exaVar, c31Var);
                        List list3 = exa.k;
                        exaVar.getClass();
                        fld.f(c31Var, "BEGIN IMMEDIATE");
                        try {
                            fc9Var.invoke();
                            fld.f(c31Var, "COMMIT");
                            ev9Var3 = iicVar;
                        } catch (Throwable th8) {
                            try {
                                fld.f(c31Var, "ROLLBACK");
                                break;
                            } catch (Throwable unused3) {
                            }
                            throw th8;
                        }
                    } catch (Throwable th9) {
                        ev9Var3 = new ev9(th9);
                    }
                    if (ev9Var3 instanceof ev9) {
                        u67Var.b();
                        wye.e(((exa) u67Var.i).d, null, null, new cxa(u67Var, r10, i4), 3);
                    }
                }
                ((i13) obj4).S(iicVar);
                return iicVar;
            case 16:
                mwc.g(obj);
                File file6 = (File) this.b;
                File fileC = oif.c(file6, (String) obj5, (byte[]) obj4);
                if (fileC == null) {
                    return null;
                }
                List list4 = ohc.l;
                File[] fileArrListFiles = file6.listFiles();
                if (fileArrListFiles != null) {
                    ArrayList arrayList4 = new ArrayList();
                    int length3 = fileArrListFiles.length;
                    while (i3 < length3) {
                        File file7 = fileArrListFiles[i3];
                        if (file7.isFile()) {
                            arrayList4.add(file7);
                        }
                        i3++;
                    }
                    List<File> listM0 = jv2.m0(arrayList4, new qx7(21));
                    Iterator it3 = listM0.iterator();
                    while (it3.hasNext()) {
                        length += ((File) it3.next()).length();
                    }
                    for (File file8 : listM0) {
                        if (length > 33554432) {
                            length -= file8.length();
                            file8.delete();
                        }
                    }
                }
                return fileC;
            default:
                mwc.g(obj);
                whc whcVar = (whc) this.b;
                String str5 = (String) obj5;
                t04 t04Var = (t04) obj4;
                File file9 = (File) obj3;
                c60 c60Var = whcVar.a;
                if (t04Var != null) {
                    File file10 = new File(file9, oe9.m(t04Var.a, ".", t04Var.b));
                    if (file10.isFile()) {
                        return new uhc(ch0.i("file://", file10.getAbsolutePath()), false);
                    }
                }
                String str6 = t04Var != null ? t04Var.b : "mp4";
                Iterator it4 = whcVar.b.iterator();
                do {
                    if (it4.hasNext()) {
                        lr8 lr8Var2 = (lr8) it4.next();
                        String str7 = (String) lr8Var2.a;
                        String str8 = str7 + "/videos/" + str5 + "." + str6;
                        lr8Var = c60Var.g(str8) ? new lr8(str8, (String) lr8Var2.b) : null;
                    } else {
                        lr8Var = null;
                    }
                    if (lr8Var != null) {
                        strP = ksb.p((String) lr8Var.b, (String) lr8Var.a);
                    } else {
                        strP = null;
                    }
                    if (t04Var == null) {
                        return new uhc(strP, false);
                    }
                    if (lr8Var != null && (bArrF2 = c60Var.f((String) lr8Var.a)) != null) {
                        byte[] bArrDigest2 = MessageDigest.getInstance("SHA-256").digest(bArrF2);
                        bArrDigest2.getClass();
                        strC = x40.C(bArrDigest2, "", new ihc(i3), 30);
                    }
                    return new uhc(strP, !rg6.d(strC, t04Var.a));
                } while (lr8Var == null);
                if (lr8Var != null) {
                    strP = ksb.p((String) lr8Var.b, (String) lr8Var.a);
                } else {
                    strP = null;
                }
                if (t04Var == null) {
                    return new uhc(strP, false);
                }
                if (lr8Var != null) {
                    byte[] bArrDigest3 = MessageDigest.getInstance("SHA-256").digest(bArrF2);
                    bArrDigest3.getClass();
                    strC = x40.C(bArrDigest3, "", new ihc(i3), 30);
                }
                return new uhc(strP, !rg6.d(strC, t04Var.a));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ca0(Object obj, Object obj2, Object obj3, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ca0(Object obj, Object obj2, Object obj3, Object obj4, jf3 jf3Var, int i, boolean z) {
        super(2, jf3Var);
        this.a = i;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ca0(Object obj, Object obj2, Object obj3, byte[] bArr, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = bArr;
    }
}
