package defpackage;

import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import io.livekit.android.room.a;
import io.livekit.android.room.c;
import java.io.File;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import livekit.org.webrtc.PeerConnection;
import livekit.org.webrtc.RTCStatsCollectorCallback;
import livekit.org.webrtc.RtpReceiver;
import livekit.org.webrtc.SessionDescription;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ak9 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ak9(Object obj, Object obj2, Object obj3, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (i) {
            case 0:
                ak9 ak9Var = new ak9((RtpReceiver) obj3, (RTCStatsCollectorCallback) obj2, jf3Var, 0);
                ak9Var.b = obj;
                return ak9Var;
            case 1:
                ak9 ak9Var2 = new ak9((oo9) obj3, (oo9) obj2, jf3Var, 1);
                ak9Var2.b = obj;
                return ak9Var2;
            case 2:
                ak9 ak9Var3 = new ak9((c) obj3, (a) obj2, jf3Var, 2);
                ak9Var3.b = obj;
                return ak9Var3;
            case 3:
                ak9 ak9Var4 = new ak9((Geocoder) obj3, (Location) obj2, jf3Var, 3);
                ak9Var4.b = obj;
                return ak9Var4;
            case 4:
                ak9 ak9Var5 = new ak9((lha) obj3, (w10) obj2, jf3Var, 4);
                ak9Var5.b = obj;
                return ak9Var5;
            case 5:
                ak9 ak9Var6 = new ak9((u67) obj3, (String) obj2, jf3Var, 5);
                ak9Var6.b = obj;
                return ak9Var6;
            case 6:
                return new ak9((List) this.b, (ArrayList) obj3, (Function1) obj2, jf3Var, 6);
            case 7:
                return new ak9((List) this.b, (HashSet) obj3, (Function1) obj2, jf3Var, 7);
            case 8:
                return new ak9((tfb) this.b, (tb2) obj3, (Map) obj2, jf3Var, 8);
            case 9:
                return new ak9((whc) this.b, (File) obj3, (Set) obj2, jf3Var, 9);
            default:
                return new ak9((File) this.b, (t04) obj3, (byte[]) obj2, jf3Var, 10);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                ((ak9) create((PeerConnection) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 1:
                ((ak9) create((PeerConnection) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 2:
                return ((ak9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 3:
                return ((ak9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 4:
                ((ak9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 5:
                return ((ak9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 6:
                return ((ak9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 7:
                return ((ak9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 8:
                ((ak9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 9:
                ((ak9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            default:
                return ((ak9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0156  */
    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        Object ev9Var;
        Object ev9Var2;
        Throwable th;
        int i;
        jec jecVar;
        byte b;
        String strSubstring;
        jec jecVar2;
        String strSubstring2;
        Collection collection;
        int i2 = this.a;
        bn4 bn4Var = bn4.a;
        iic iicVar = iic.a;
        int i3 = 0;
        int i4 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (i2) {
            case 0:
                mwc.g(obj);
                ((PeerConnection) this.b).m((RtpReceiver) obj3, (RTCStatsCollectorCallback) obj2);
                return iicVar;
            case 1:
                mwc.g(obj);
                PeerConnection peerConnection = (PeerConnection) this.b;
                oo9 oo9Var = (oo9) obj3;
                SessionDescription sessionDescriptionI = peerConnection.i();
                oo9Var.a = sessionDescriptionI != null ? gya.a(sessionDescriptionI, null) : null;
                oo9 oo9Var2 = (oo9) obj2;
                SessionDescription sessionDescriptionJ = peerConnection.j();
                oo9Var2.a = sessionDescriptionJ != null ? gya.a(sessionDescriptionJ, null) : null;
                return iicVar;
            case 2:
                mwc.g(obj);
                xh3 xh3Var = (xh3) this.b;
                c cVar = (c) obj3;
                a aVar = (a) obj2;
                jf3 jf3Var = null;
                wye.e(xh3Var, null, null, new mk9(cVar, aVar, jf3Var, 0), 3);
                return wye.e(xh3Var, null, null, new mk9(cVar, aVar, jf3Var, i4), 3);
            case 3:
                mwc.g(obj);
                Location location = (Location) obj2;
                try {
                    List<Address> fromLocation = ((Geocoder) obj3).getFromLocation(location.getLatitude(), location.getLongitude(), 1);
                    ev9Var = fromLocation != null ? (Address) jv2.P(fromLocation) : null;
                    break;
                } catch (Throwable th2) {
                    ev9Var = new ev9(th2);
                }
                if (ev9Var instanceof ev9) {
                    return null;
                }
                return ev9Var;
            case 4:
                xh3 xh3Var2 = (xh3) this.b;
                mwc.g(obj);
                lha lhaVar = (lha) obj3;
                w10 w10Var = (w10) obj2;
                jf3 jf3Var2 = null;
                wye.e(xh3Var2, null, null, new c1a(lhaVar, w10Var, jf3Var2, 0), 3);
                wye.e(xh3Var2, null, null, new c1a(lhaVar, w10Var, jf3Var2, i4), 3);
                return iicVar;
            case 5:
                mwc.g(obj);
                String str = (String) obj2;
                try {
                    c31 c31Var = (c31) ((u67) obj3).e;
                    if (c31Var != null) {
                        p5a p5aVarT0 = c31Var.t0("SELECT body FROM bodies WHERE key = ?");
                        try {
                            f31 f31Var = (f31) p5aVarT0;
                            f31Var.v(1, str);
                            if (f31Var.p0()) {
                                ev9Var2 = f31Var.getBlob(0);
                                th = null;
                            } else {
                                ev9Var2 = null;
                                th = null;
                            }
                            u0e.i(p5aVarT0, th);
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                u0e.i(p5aVarT0, th3);
                                throw th4;
                            }
                        }
                    } else {
                        ev9Var2 = null;
                    }
                } catch (Throwable th5) {
                    ev9Var2 = new ev9(th5);
                }
                if (ev9Var2 instanceof ev9) {
                    return null;
                }
                return ev9Var2;
            case 6:
                mwc.g(obj);
                tm6 tm6Var = tfb.a0;
                List<pcb> list = (List) this.b;
                ArrayList arrayList = (ArrayList) obj3;
                Function1 function1 = (Function1) obj2;
                tm6Var.getClass();
                list.getClass();
                function1.getClass();
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                HashMap map3 = new HashMap();
                for (pcb pcbVar : list) {
                    if (pcbVar.b.length() != 0) {
                        Double d = tm6.f(pcbVar) == null ? null : (Double) function1.invoke(pcbVar);
                        map3.put(pcbVar.a, d);
                        ArrayList arrayList2 = pcbVar.c;
                        ArrayList arrayList3 = new ArrayList(kv2.d(arrayList2, 10));
                        int size = arrayList2.size();
                        int i5 = i3;
                        while (i5 < size) {
                            Object obj4 = arrayList2.get(i5);
                            i5++;
                            arrayList3.add(((ucb) obj4).a);
                        }
                        int size2 = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj5 = arrayList3.get(i6);
                            i6++;
                            String str2 = (String) obj5;
                            map.putIfAbsent(str2, pcbVar.b);
                            if (d != null) {
                                double dDoubleValue = d.doubleValue();
                                Double d2 = (Double) map2.get(str2);
                                if (dDoubleValue > (d2 != null ? d2.doubleValue() : Double.NEGATIVE_INFINITY)) {
                                    map2.put(str2, d);
                                }
                            }
                        }
                        i3 = 0;
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                HashMap map4 = new HashMap();
                int size3 = arrayList.size();
                int i7 = 0;
                while (i7 < size3) {
                    Object obj6 = arrayList.get(i7);
                    i7++;
                    scb scbVar = (scb) obj6;
                    String str3 = scbVar.a.a;
                    scb scbVar2 = (scb) map4.get(str3);
                    if (scbVar2 == null) {
                        arrayList4.add(str3);
                        map4.put(str3, scbVar);
                    } else {
                        ArrayList arrayListE0 = jv2.e0(scbVar2.c, scbVar.c);
                        vf2 vf2Var = scbVar2.a;
                        String str4 = scbVar2.b;
                        vf2Var.getClass();
                        str4.getClass();
                        map4.put(str3, new scb(vf2Var, str4, arrayListE0));
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size4 = arrayList4.size();
                int i8 = 0;
                while (i8 < size4) {
                    Object obj7 = arrayList4.get(i8);
                    i8++;
                    scb scbVar3 = (scb) map4.get((String) obj7);
                    if (scbVar3 != null) {
                        arrayList5.add(scbVar3);
                    }
                }
                ArrayList arrayList6 = new ArrayList(kv2.d(arrayList5, 10));
                int size5 = arrayList5.size();
                int i9 = 0;
                while (i9 < size5) {
                    Object obj8 = arrayList5.get(i9);
                    i9++;
                    scb scbVar4 = (scb) obj8;
                    List list2 = scbVar4.c;
                    hashSet.addAll(list2);
                    vf2 vf2Var2 = scbVar4.a;
                    String str5 = scbVar4.b;
                    ArrayList arrayList7 = new ArrayList();
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        String str6 = (String) map.get((String) it.next());
                        if (str6 != null) {
                            arrayList7.add(str6);
                        }
                    }
                    String str7 = (String) jv2.P(arrayList7);
                    if (str7 == null) {
                        str7 = "";
                    }
                    tcb tcbVar = new tcb(vf2Var2, str5, str7);
                    ArrayList arrayList8 = new ArrayList();
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        Double d3 = (Double) map2.get((String) it2.next());
                        if (d3 != null) {
                            arrayList8.add(d3);
                        }
                    }
                    Double dZ = jv2.Z(arrayList8);
                    arrayList6.add(new lr8(tcbVar, Double.valueOf(dZ != null ? dZ.doubleValue() : Double.NEGATIVE_INFINITY)));
                }
                z40 z40VarC0 = jv2.C0(list);
                ArrayList arrayList9 = new ArrayList();
                Iterator it3 = z40VarC0.iterator();
                while (true) {
                    ne4 ne4Var = (ne4) it3;
                    if (!ne4Var.b.hasNext()) {
                        List listM0 = jv2.m0(arrayList9, new rd0(new qx7(17), 11));
                        List listM1 = jv2.m0(jv2.C0(arrayList6), new rd0(new qx7(18), 12));
                        ArrayList arrayList10 = new ArrayList(kv2.d(listM1, 10));
                        Iterator it4 = listM1.iterator();
                        while (it4.hasNext()) {
                            arrayList10.add((tcb) ((lr8) ((j76) it4.next()).b).a);
                        }
                        ArrayList arrayList11 = new ArrayList(kv2.d(listM0, 10));
                        Iterator it5 = listM0.iterator();
                        while (it5.hasNext()) {
                            arrayList11.add((ocb) ((jec) it5.next()).a);
                        }
                        if (list.isEmpty()) {
                            i = 0;
                        } else {
                            Iterator it6 = list.iterator();
                            i = 0;
                            while (it6.hasNext()) {
                                if (((pcb) it6.next()).b.length() > 0 && (i = i + 1) < 0) {
                                    kv2.r();
                                    throw null;
                                }
                            }
                        }
                        return new wcb(i, arrayList10, arrayList11);
                    }
                    j76 j76Var = (j76) ne4Var.next();
                    int i10 = j76Var.a;
                    pcb pcbVar2 = (pcb) j76Var.b;
                    Double d4 = (Double) map3.get(pcbVar2.a);
                    if (d4 != null) {
                        tfb.a0.getClass();
                        String strF = tm6.f(pcbVar2);
                        if (strF == null) {
                            jecVar = null;
                        } else {
                            ArrayList arrayList12 = pcbVar2.c;
                            if (!arrayList12.isEmpty()) {
                                int size6 = arrayList12.size();
                                int i11 = 0;
                                while (true) {
                                    if (i11 < size6) {
                                        Object obj9 = arrayList12.get(i11);
                                        i11++;
                                        if (hashSet.contains(((ucb) obj9).a)) {
                                            jecVar = null;
                                        }
                                    }
                                }
                            }
                            String str8 = pcbVar2.a;
                            String str9 = pcbVar2.b;
                            tfb.a0.getClass();
                            if (str9.length() == 0) {
                                strSubstring = "";
                                b = -1;
                            } else {
                                BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                                characterInstance.setText(str9);
                                int next = characterInstance.next();
                                b = -1;
                                strSubstring = next == -1 ? str9 : str9.substring(0, next);
                            }
                            jecVar = new jec(new ocb(str8, str9, pcbVar2.d, strSubstring, strF), d4, Integer.valueOf(i10));
                        }
                    } else {
                        jecVar = null;
                    }
                    if (jecVar != null) {
                        arrayList9.add(jecVar);
                    }
                }
                break;
            case 7:
                mwc.g(obj);
                tm6 tm6Var2 = tfb.a0;
                List list3 = (List) this.b;
                HashSet hashSet2 = (HashSet) obj3;
                Function1 function2 = (Function1) obj2;
                tm6Var2.getClass();
                list3.getClass();
                hashSet2.getClass();
                function2.getClass();
                z40 z40VarC1 = jv2.C0(list3);
                ArrayList arrayList13 = new ArrayList();
                Iterator it7 = z40VarC1.iterator();
                while (true) {
                    ne4 ne4Var2 = (ne4) it7;
                    if (!ne4Var2.b.hasNext()) {
                        List listM2 = jv2.m0(arrayList13, new rd0(new qx7(16), 10));
                        ArrayList arrayList14 = new ArrayList(kv2.d(listM2, 10));
                        Iterator it8 = listM2.iterator();
                        while (it8.hasNext()) {
                            arrayList14.add((ocb) ((jec) it8.next()).a);
                        }
                        if (!list3.isEmpty()) {
                            Iterator it9 = list3.iterator();
                            while (it9.hasNext()) {
                                if (((pcb) it9.next()).b.length() > 0 && (i3 = i3 + 1) < 0) {
                                    kv2.r();
                                    throw null;
                                }
                            }
                        }
                        return new wcb(i3, bn4Var, arrayList14);
                    }
                    j76 j76Var2 = (j76) ne4Var2.next();
                    int i12 = j76Var2.a;
                    pcb pcbVar3 = (pcb) j76Var2.b;
                    if (pcbVar3.b.length() == 0 || hashSet2.contains(pcbVar3.a)) {
                        jecVar2 = null;
                    } else {
                        tfb.a0.getClass();
                        String strF2 = tm6.f(pcbVar3);
                        if (strF2 == null) {
                            jecVar2 = null;
                        } else {
                            Double d5 = (Double) function2.invoke(pcbVar3);
                            if (d5 != null) {
                                String str10 = pcbVar3.a;
                                String str11 = pcbVar3.b;
                                if (str11.length() == 0) {
                                    strSubstring2 = "";
                                } else {
                                    BreakIterator characterInstance2 = BreakIterator.getCharacterInstance();
                                    characterInstance2.setText(str11);
                                    int next2 = characterInstance2.next();
                                    strSubstring2 = next2 == -1 ? str11 : str11.substring(0, next2);
                                }
                                jecVar2 = new jec(new ocb(str10, str11, pcbVar3.d, strSubstring2, strF2), d5, Integer.valueOf(i12));
                            } else {
                                jecVar2 = null;
                            }
                        }
                    }
                    if (jecVar2 != null) {
                        arrayList13.add(jecVar2);
                    }
                }
                break;
            case 8:
                mwc.g(obj);
                tfb tfbVar = (tfb) this.b;
                tb2 tb2Var = tfbVar.L;
                zw9 zw9Var = tfbVar.F;
                if (tb2Var == ((tb2) obj3)) {
                    Map map5 = (Map) obj2;
                    List list4 = ((Boolean) tfbVar.j.invoke()).booleanValue() ? tfb.f0 : tfb.g0;
                    int iD = kq7.d(kv2.d(list4, 10));
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iD >= 16 ? iD : 16);
                    for (Object obj10 : list4) {
                        List list5 = (List) map5.get((zo2) obj10);
                        if (list5 == null) {
                            list5 = bn4Var;
                        }
                        linkedHashMap.put(obj10, list5);
                    }
                    tfbVar.P(linkedHashMap);
                    fq6[] fq6VarArr = tfb.b0;
                    fq6 fq6Var = fq6VarArr[13];
                    zw9Var.getClass();
                    fq6Var.getClass();
                    if (!((Boolean) zw9Var.b).booleanValue() && (collection = (Collection) map5.get(zo2.FRIENDS)) != null && !collection.isEmpty()) {
                        zw9Var.L(Boolean.TRUE, fq6VarArr[13]);
                    }
                }
                return iicVar;
            case 9:
                mwc.g(obj);
                Set set = (Set) obj2;
                File[] fileArrListFiles = ((File) obj3).listFiles();
                if (fileArrListFiles != null) {
                    ArrayList arrayList15 = new ArrayList();
                    for (File file : fileArrListFiles) {
                        if (file.isFile()) {
                            String name = file.getName();
                            name.getClass();
                            int iM = sob.M(6, name, ".");
                            if (iM != -1) {
                                name = name.substring(0, iM);
                            }
                            if (!set.contains(name)) {
                                arrayList15.add(file);
                            }
                        }
                    }
                    int size7 = arrayList15.size();
                    while (i3 < size7) {
                        Object obj11 = arrayList15.get(i3);
                        i3++;
                        ((File) obj11).delete();
                    }
                }
                return iicVar;
            default:
                mwc.g(obj);
                t04 t04Var = (t04) obj3;
                return oif.c((File) this.b, oe9.m(t04Var.a, ".", t04Var.b), (byte[]) obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ak9(Object obj, Object obj2, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = obj;
        this.d = obj2;
    }
}
