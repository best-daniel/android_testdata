package defpackage;

import android.content.Context;
import com.pickle.client.platform.audio.a;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d70 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d70(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (i) {
            case 0:
                d70 d70Var = new d70((v1b) obj5, (z68) obj4, (z68) obj3, (w10) obj2, jf3Var, 0);
                d70Var.b = obj;
                return d70Var;
            case 1:
                d70 d70Var2 = new d70((File) obj5, (File) obj4, (String) obj3, (a) obj2, jf3Var, 1);
                d70Var2.b = obj;
                return d70Var2;
            case 2:
                d70 d70Var3 = new d70((jz0) obj5, (we8) obj4, (rk) obj3, (ol0) obj2, jf3Var, 2);
                d70Var3.b = obj;
                return d70Var3;
            case 3:
                return new d70((List) this.b, (s32) obj5, (h9d) obj4, (nc6) obj3, (y68) obj2, jf3Var, 3);
            case 4:
                d70 d70Var4 = new d70((o90) obj5, (Context) obj4, (y68) obj3, (rn7) obj2, jf3Var, 4);
                d70Var4.b = obj;
                return d70Var4;
            case 5:
                return new d70((fy3) this.b, (wu5) obj5, (vy3) obj4, (mz3) obj3, (String) obj2, jf3Var, 5);
            case 6:
                d70 d70Var5 = new d70((ny7) obj5, (byte[]) obj4, (q21) obj3, (ArrayList) obj2, jf3Var, 6);
                d70Var5.b = obj;
                return d70Var5;
            case 7:
                d70 d70Var6 = new d70((jg7) obj5, (s71) obj4, (byte[]) obj3, (File) obj2, jf3Var, 7);
                d70Var6.b = obj;
                return d70Var6;
            case 8:
                return new d70((fdc) this.b, (ha8) obj5, (Map) obj4, (ykb) obj3, (y33) obj2, jf3Var, 8);
            default:
                return new d70((ohc) this.b, (String) obj5, (String) obj4, (t04) obj3, (File) obj2, jf3Var, 9);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        xh3 xh3Var = (xh3) obj;
        jf3 jf3Var = (jf3) obj2;
        switch (i) {
            case 0:
                ((d70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return iicVar;
            case 1:
                return ((d70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            case 2:
                return ((d70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            case 3:
                ((d70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return iicVar;
            case 4:
                ((d70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return iicVar;
            case 5:
                return ((d70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            case 6:
                return ((d70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            case 7:
                return ((d70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            case 8:
                ((d70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return iicVar;
            default:
                return ((d70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:168:0x035f  */
    /* JADX WARN: Code duplicated, block: B:227:0x049e  */
    /* JADX WARN: Code duplicated, block: B:230:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:231:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:233:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:288:0x0366 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x009c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [jf3] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        Object ev9Var;
        f82 f82Var;
        w02 w02Var;
        t32 t32Var;
        Object ev9Var2;
        Object ev9Var3;
        xwa xwaVar;
        Object ev9Var4;
        String strC;
        byte[] bArrF;
        boolean z = true;
        z = true;
        int i = 0;
        ?? r6 = 0;
        Object ev9Var5 = null;
        switch (this.a) {
            case 0:
                xh3 xh3Var = (xh3) this.b;
                mwc.g(obj);
                v1b v1bVar = (v1b) this.c;
                wye.e(xh3Var, null, null, new b70(v1bVar, (z68) this.d, r6, i), 3);
                z68 z68Var = (z68) this.e;
                wye.e(xh3Var, null, null, new b70(v1bVar, z68Var, r6, z ? 1 : 0), 3);
                w10 w10Var = (w10) this.f;
                wye.e(xh3Var, null, null, new c70(w10Var, z68Var, r6, i), 3);
                wye.e(xh3Var, null, null, new c70(w10Var, z68Var, r6, z ? 1 : 0), 3);
                return iic.a;
            case 1:
                String str = (String) this.e;
                mwc.g(obj);
                File file = (File) this.c;
                file.delete();
                File file2 = (File) this.d;
                if (!file2.renameTo(file)) {
                    try {
                        sz4.g(file2, file);
                        ev9Var = Boolean.TRUE;
                    } catch (Throwable th) {
                        ev9Var = new ev9(th);
                    }
                    Boolean bool = Boolean.FALSE;
                    boolean z2 = ev9Var instanceof ev9;
                    Object obj2 = ev9Var;
                    if (z2) {
                        obj2 = bool;
                    }
                    if (!((Boolean) obj2).booleanValue()) {
                        z = false;
                    }
                    break;
                }
                if (z && str != null) {
                    new File(((a) this.f).b, str).delete();
                }
                return Boolean.valueOf(z);
            case 2:
                mwc.g(obj);
                xh3 xh3Var2 = (xh3) this.b;
                jz0 jz0Var = (jz0) this.c;
                jf3 jf3Var = null;
                wye.e(xh3Var2, null, null, new r1(jz0Var, (we8) this.d, (rk) this.e, jf3Var, 16), 3);
                return wye.e(xh3Var2, null, null, new p1(jz0Var, (ol0) this.f, jf3Var, 18), 3);
            case 3:
                b12 b12Var = ((nc6) this.e).a;
                s32 s32Var = (s32) this.c;
                iic iicVar = iic.a;
                mwc.g(obj);
                List list = (List) this.b;
                tm2 tm2Var = (tm2) jv2.X(list);
                y68 y68Var = (y68) this.f;
                String str2 = (String) y68Var.getValue();
                y68Var.setValue(tm2Var != null ? tm2Var.a : null);
                if (tm2Var != null) {
                    if (str2 == null) {
                        if ((tm2Var.d instanceof rm2) && s32Var.a()) {
                            for (Object obj3 : b12Var.g().e) {
                                if (rg6.d(((w02) obj3).a, tm2Var.b)) {
                                    r6 = obj3;
                                    w02Var = (w02) r6;
                                    if (w02Var != null) {
                                        t32Var = new t32(w02Var, b12Var.i(), b12Var.g().u);
                                        if (s32Var.a()) {
                                            ((tbb) s32Var.d).setValue(t32Var);
                                        }
                                    }
                                }
                            }
                            w02Var = (w02) r6;
                            if (w02Var != null) {
                                t32Var = new t32(w02Var, b12Var.i(), b12Var.g().u);
                                if (s32Var.a()) {
                                    ((tbb) s32Var.d).setValue(t32Var);
                                }
                            }
                        } else {
                            f82Var = (f82) ((h9d) this.d).b;
                            if (f82Var != null) {
                                f82Var.w = null;
                                f82Var.n(z72.a, a92.a);
                            }
                        }
                    } else if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (rg6.d(((tm2) it.next()).a, str2)) {
                                if (tm2Var.d instanceof rm2) {
                                    f82Var = (f82) ((h9d) this.d).b;
                                    if (f82Var != null) {
                                        f82Var.w = null;
                                        f82Var.n(z72.a, a92.a);
                                    }
                                } else {
                                    f82Var = (f82) ((h9d) this.d).b;
                                    if (f82Var != null) {
                                        f82Var.w = null;
                                        f82Var.n(z72.a, a92.a);
                                    }
                                }
                            }
                        }
                    }
                }
                return iicVar;
            case 4:
                Context context = (Context) this.d;
                o90 o90Var = (o90) this.c;
                iic iicVar2 = iic.a;
                mwc.g(obj);
                if (((l90) ((y68) this.e).getValue()).a) {
                    int iMax = Math.max(1, o90Var.a - ((List) o90Var.c.getValue()).size());
                    mz8 mz8VarA = npf.a((o90Var.l || o90Var.f()) ? ub.a : vb.a, 10);
                    try {
                        ((rn7) this.f).a(iMax <= 1 ? new sb(2).a(context, mz8VarA) : new tb(iMax).createIntent(context, mz8VarA), null);
                        ev9Var2 = iicVar2;
                    } catch (Throwable th2) {
                        ev9Var2 = new ev9(th2);
                    }
                    if (gv9.a(ev9Var2) != null) {
                        clb clbVar = o90Var.h;
                        clbVar.k(null, l90.a((l90) clbVar.getValue(), false, false, 2));
                        o90Var.m();
                    }
                }
                return iicVar2;
            case 5:
                mwc.g(obj);
                return mmf.l((fy3) this.b, (wu5) this.c, (vy3) this.d, ((mz3) this.e).a, (String) this.f);
            case 6:
                mwc.g(obj);
                q21 q21Var = (q21) this.e;
                byte[] bArr = (byte[]) this.d;
                try {
                    ev9Var3 = new Integer(q21Var.read(bArr, 0, bArr.length));
                    break;
                } catch (Throwable th3) {
                    ev9Var3 = new ev9(th3);
                }
                Integer num = new Integer(-1);
                boolean z3 = ev9Var3 instanceof ev9;
                Object obj4 = ev9Var3;
                if (z3) {
                    obj4 = num;
                }
                int iIntValue = ((Number) obj4).intValue();
                for (int i2 = 0; i2 < iIntValue; i2++) {
                    ny7 ny7Var = (ny7) this.c;
                    byte b = bArr[i2];
                    ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) ny7Var.a;
                    if (b != 10) {
                        byteArrayOutputStream.write(b);
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.reset();
                        byteArray.getClass();
                        if (byteArray.length != 0) {
                            if (byteArray.length == 0) {
                                g8a.j("Array is empty.");
                                return null;
                            }
                            if (byteArray[byteArray.length - 1] == 13) {
                                byteArray = Arrays.copyOf(byteArray, byteArray.length - 1);
                            }
                        }
                        String strI = zob.i(byteArray);
                        String str3 = "";
                        ArrayList arrayList = (ArrayList) ny7Var.c;
                        if (strI.length() == 0) {
                            xwaVar = (((String) ny7Var.b).length() <= 0 || arrayList.isEmpty()) ? null : new xwa((String) ny7Var.b, jv2.V(arrayList, "\n", null, null, null, 62));
                            ny7Var.b = "";
                            arrayList.clear();
                        } else if (!zob.t(strI, ":", false)) {
                            int iH = sob.H(strI, ':', 0, 6);
                            if (iH >= 0) {
                                String strSubstring = strI.substring(0, iH);
                                String strSubstring2 = strI.substring(iH + 1);
                                if (zob.t(strSubstring2, " ", false)) {
                                    strSubstring2 = strSubstring2.substring(1);
                                }
                                str3 = strSubstring2;
                                strI = strSubstring;
                            }
                            int iHashCode = strI.hashCode();
                            if (iHashCode != 3076010) {
                                if (iHashCode != 96891546) {
                                    if (iHashCode == 108405416 && strI.equals("retry") && str3.length() > 0) {
                                        int i3 = 0;
                                        while (true) {
                                            if (i3 < str3.length()) {
                                                char cCharAt = str3.charAt(i3);
                                                if ('0' <= cCharAt && cCharAt < ':') {
                                                    i3++;
                                                }
                                            } else {
                                                Double dH = yob.h(str3);
                                                if (dH != null) {
                                                    ny7Var.d = Double.valueOf(dH.doubleValue() / 1000.0d);
                                                }
                                            }
                                        }
                                    }
                                } else if (strI.equals("event")) {
                                    ny7Var.b = str3;
                                }
                            } else if (strI.equals("data")) {
                                arrayList.add(str3);
                            }
                        }
                        if (xwaVar != null) {
                            ((ArrayList) this.f).add(xwaVar);
                        }
                    }
                    xwaVar = null;
                    if (xwaVar != null) {
                        ((ArrayList) this.f).add(xwaVar);
                    }
                }
                return new Integer(iIntValue);
            case 7:
                mwc.g(obj);
                jg7 jg7Var = (jg7) this.c;
                s71 s71Var = (s71) this.d;
                byte[] bArr2 = (byte[]) this.e;
                File file3 = (File) this.f;
                try {
                    File file4 = jg7.m;
                    jg7Var.c().mkdirs();
                    File file5 = new File(jg7Var.c(), s71Var.b.concat(".tmp"));
                    sz4.n(file5, bArr2);
                    file3.delete();
                    if (!file5.renameTo(file3)) {
                        throw new IllegalStateException("rename failed");
                    }
                    File[] fileArrListFiles = jg7Var.c().listFiles();
                    if (fileArrListFiles != null) {
                        int length = fileArrListFiles.length;
                        while (i < length) {
                            File file6 = fileArrListFiles[i];
                            if (!rg6.d(file6.getName(), file3.getName())) {
                                file6.delete();
                            }
                            i++;
                        }
                        ev9Var5 = iic.a;
                    }
                    return Boolean.valueOf(!(ev9Var5 instanceof ev9));
                } catch (Throwable th4) {
                    ev9Var5 = new ev9(th4);
                }
                break;
            case 8:
                Map map = (Map) this.d;
                ha8 ha8Var = (ha8) this.c;
                mwc.g(obj);
                fdc fdcVar = (fdc) this.b;
                Object objU = fdcVar.a.u();
                y68 y68Var2 = fdcVar.d;
                if (rg6.d(objU, ((tbb) y68Var2).getValue()) && (((n98) ha8Var.g.n()) == null || rg6.d(((tbb) y68Var2).getValue(), (n98) ha8Var.g.n()))) {
                    List list2 = (List) ((ykb) this.e).getValue();
                    y33 y33Var = (y33) this.f;
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        y33Var.b().b((n98) it2.next());
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        if (!rg6.d(entry.getKey(), ((n98) ((tbb) y68Var2).getValue()).f)) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Iterator it3 = linkedHashMap.entrySet().iterator();
                    while (it3.hasNext()) {
                        map.remove(((Map.Entry) it3.next()).getKey());
                    }
                }
                return iic.a;
            default:
                mwc.g(obj);
                ohc ohcVar = (ohc) this.b;
                String str4 = (String) this.c;
                String str5 = (String) this.d;
                t04 t04Var = (t04) this.e;
                File file7 = (File) this.f;
                List list3 = ohc.l;
                File file8 = new File(file7, str4);
                try {
                    File file9 = file8.isFile() ? file8 : null;
                    ev9Var4 = file9 != null ? sz4.k(file9) : null;
                    break;
                } catch (Throwable th5) {
                    ev9Var4 = new ev9(th5);
                }
                boolean z4 = ev9Var4 instanceof ev9;
                Object obj5 = ev9Var4;
                if (z4) {
                    obj5 = null;
                }
                byte[] bArr3 = (byte[]) obj5;
                if (bArr3 != null) {
                    file8.setLastModified(System.currentTimeMillis());
                } else {
                    Iterator it4 = ohcVar.b.iterator();
                    while (it4.hasNext()) {
                        String str6 = ((String) it4.next()) + "/images/" + str5 + "." + t04Var.b;
                        String str7 = t04Var.a;
                        synchronized (ohcVar) {
                            strC = (String) ohcVar.k.get(str6);
                        }
                        if ((strC == null || strC.equals(str7)) && (bArrF = ohcVar.a.f(str6)) != null) {
                            if (strC == null) {
                                byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArrF);
                                bArrDigest.getClass();
                                strC = x40.C(bArrDigest, "", new ihc(i), 30);
                                synchronized (ohcVar) {
                                    ohcVar.k.put(str6, strC);
                                }
                            }
                            if (!strC.equals(str7)) {
                                bArrF = null;
                            }
                        } else {
                            bArrF = null;
                        }
                        if (bArrF != null) {
                            bArr3 = bArrF;
                        }
                    }
                    bArr3 = null;
                }
                if (bArr3 != null) {
                    return ohc.b(bArr3);
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d70(Object obj, Object obj2, Object obj3, Object obj4, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
