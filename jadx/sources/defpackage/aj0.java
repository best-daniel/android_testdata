package defpackage;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Base64;
import android.util.Log;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.maps.GoogleMapOptions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class aj0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;

    /* JADX WARN: Code duplicated, block: B:38:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:47:0x0101  */
    /* JADX WARN: Code duplicated, block: B:57:0x0146  */
    /* JADX WARN: Code duplicated, block: B:58:0x014b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0158  */
    /* JADX WARN: Code duplicated, block: B:62:0x015d  */
    /* JADX WARN: Code duplicated, block: B:65:0x016a  */
    /* JADX WARN: Code duplicated, block: B:66:0x016f  */
    /* JADX WARN: Code duplicated, block: B:69:0x017c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0180  */
    /* JADX WARN: Code duplicated, block: B:72:0x0183  */
    /* JADX WARN: Code duplicated, block: B:74:0x0186  */
    /* JADX WARN: Code duplicated, block: B:75:0x0189  */
    /* JADX WARN: Code duplicated, block: B:78:0x0196  */
    /* JADX WARN: Code duplicated, block: B:79:0x019b  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a8  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v4 java.lang.Object, still in use, count: 2, list:
          (r2v4 java.lang.Object) from 0x0135: PHI (r2 I:??) = (r2v1 java.lang.Object), (r2v4 java.lang.Object) binds: [B:54:0x0134, B:89:0x0135] A[DONT_GENERATE, DONT_INLINE]
          (r2v4 java.lang.Object) from 0x0129: CHECK_CAST (t3b) (r2v4 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public aj0(defpackage.iz2 r5, int r6) {
        /*
            Method dump skipped, instruction units count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aj0.<init>(iz2, int):void");
    }

    public static void b(FrameLayout frameLayout) {
        yg5 yg5Var = yg5.e;
        Context context = frameLayout.getContext();
        int iC = yg5Var.c(context, zg5.a);
        String strB = w7d.b(context, iC);
        String strC = w7d.c(context, iC);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        int i = 1;
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(strB);
        linearLayout.addView(textView);
        Intent intentA = yg5Var.a(iC, context, null);
        if (intentA != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(strC);
            linearLayout.addView(button);
            button.setOnClickListener(new n9c(i, context, intentA));
        }
    }

    /* JADX WARN: Code duplicated, block: B:172:0x0560  */
    public void a(fk0 fk0Var, int i) {
        fk0 fk0Var2;
        o5a o5aVar;
        i46 i46Var;
        long jMax;
        sdc sdcVar;
        i46 i46Var2;
        o5a o5aVar2;
        sh0 sh0Var;
        String str;
        sh0 sh0Var2;
        sh0 sh0Var3;
        int i2;
        String str2;
        kn1 kn1VarH;
        String str3;
        Integer numValueOf;
        String str4;
        aj0 aj0Var;
        int i3;
        final aj0 aj0Var2 = this;
        final fk0 fk0Var3 = fk0Var;
        byte[] bArr = fk0Var3.b;
        i46 i46Var3 = (i46) aj0Var2.e;
        o5a o5aVar3 = (o5a) aj0Var2.g;
        sdc sdcVarA = ((by7) aj0Var2.c).a(fk0Var3.a);
        while (true) {
            final int i4 = 0;
            final int i5 = 1;
            if (!((Boolean) o5aVar3.l(new wub(aj0Var2) { // from class: rjc
                public final /* synthetic */ aj0 b;

                {
                    this.b = aj0Var2;
                }

                @Override // defpackage.wub
                public final Object c() {
                    int i6 = i4;
                    fk0 fk0Var4 = fk0Var3;
                    aj0 aj0Var3 = this.b;
                    switch (i6) {
                        case 0:
                            o5a o5aVar4 = (o5a) aj0Var3.d;
                            o5aVar4.getClass();
                            Boolean bool = (Boolean) o5aVar4.f(new k5a(o5aVar4, fk0Var4, 0));
                            bool.booleanValue();
                            return bool;
                        default:
                            o5a o5aVar5 = (o5a) aj0Var3.d;
                            o5aVar5.getClass();
                            return (Iterable) o5aVar5.f(new k5a(o5aVar5, fk0Var4, 1));
                    }
                }
            })).booleanValue()) {
                fk0Var2 = fk0Var3;
                o5aVar = o5aVar3;
                i46Var = i46Var3;
                jMax = 0;
                break;
            }
            Iterable iterable = (Iterable) o5aVar3.l(new wub(aj0Var2) { // from class: rjc
                public final /* synthetic */ aj0 b;

                {
                    this.b = aj0Var2;
                }

                @Override // defpackage.wub
                public final Object c() {
                    int i6 = i5;
                    fk0 fk0Var4 = fk0Var3;
                    aj0 aj0Var3 = this.b;
                    switch (i6) {
                        case 0:
                            o5a o5aVar4 = (o5a) aj0Var3.d;
                            o5aVar4.getClass();
                            Boolean bool = (Boolean) o5aVar4.f(new k5a(o5aVar4, fk0Var4, 0));
                            bool.booleanValue();
                            return bool;
                        default:
                            o5a o5aVar5 = (o5a) aj0Var3.d;
                            o5aVar5.getClass();
                            return (Iterable) o5aVar5.f(new k5a(o5aVar5, fk0Var4, 1));
                    }
                }
            });
            ArrayList arrayList = new ArrayList();
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (sdcVarA == null) {
                u9f.i("Uploader", "Unknown backend for %s, deleting event batch for it...", fk0Var3);
                sh0Var3 = new sh0(-1L, 3, null);
                bArr = bArr;
                i46Var2 = i46Var3;
                o5aVar2 = o5aVar3;
                sdcVar = sdcVarA;
            } else {
                ArrayList arrayList2 = new ArrayList();
                ki0 ki0Var = ((ij0) iterable.iterator().next()).c;
                String str5 = ki0Var.h;
                String str6 = ki0Var.l;
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    ij0 ij0Var = (ij0) it.next();
                    ki0 ki0Var2 = ij0Var.c;
                    String str7 = ki0Var2.h;
                    Iterator it2 = it;
                    String str8 = ki0Var2.l;
                    if (Objects.equals(str5, str7) && Objects.equals(str6, str8)) {
                        arrayList2.add(ki0Var2);
                        arrayList.add(ij0Var);
                    }
                    it = it2;
                }
                String str9 = "proto";
                if (bArr != null) {
                    o5a o5aVar4 = (o5a) aj0Var2.i;
                    Objects.requireNonNull(o5aVar4);
                    ct2 ct2Var = (ct2) o5aVar3.l(new qjc(o5aVar4, 0));
                    ji0 ji0Var = new ji0();
                    ji0Var.i = new HashMap();
                    ji0Var.g = Long.valueOf(((mt2) aj0Var2.a).a());
                    ji0Var.h = Long.valueOf(((mt2) aj0Var2.h).a());
                    ji0Var.a = "GDT_CLIENT_METRICS";
                    ji0Var.b = str5;
                    un4 un4Var = new un4("proto");
                    ct2Var.getClass();
                    ose oseVar = ee9.a;
                    oseVar.getClass();
                    sdcVar = sdcVarA;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        oseVar.b(ct2Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    ji0Var.f = new jn4(un4Var, byteArrayOutputStream.toByteArray());
                    arrayList2.add(((ln1) sdcVar).a(ji0Var.b()));
                } else {
                    sdcVar = sdcVarA;
                }
                ln1 ln1Var = (ln1) sdcVar;
                HashMap map = new HashMap();
                int i6 = 0;
                for (int size = arrayList2.size(); i6 < size; size = size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    ki0 ki0Var3 = (ki0) obj;
                    String str10 = ki0Var3.a;
                    if (map.containsKey(str10)) {
                        ((List) map.get(str10)).add(ki0Var3);
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(ki0Var3);
                        map.put(str10, arrayList3);
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = map.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    Iterator it4 = it3;
                    ki0 ki0Var4 = (ki0) ((List) entry.getValue()).get(0);
                    zh9 zh9Var = zh9.a;
                    long jA = ln1Var.f.a();
                    long jA2 = ln1Var.e.a();
                    yh0 yh0Var = new yh0(new qh0(Integer.valueOf(ki0Var4.b("sdk-version")), ki0Var4.a("model"), ki0Var4.a("hardware"), ki0Var4.a("device"), ki0Var4.a("product"), ki0Var4.a("os-uild"), ki0Var4.a("manufacturer"), ki0Var4.a("fingerprint"), ki0Var4.a("locale"), ki0Var4.a("country"), ki0Var4.a("mcc_mnc"), ki0Var4.a("application_build")));
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str3 = null;
                    } catch (NumberFormatException unused2) {
                        str3 = (String) entry.getKey();
                        numValueOf = null;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    for (ki0 ki0Var5 : (List) entry.getValue()) {
                        yh0 yh0Var2 = yh0Var;
                        jn4 jn4Var = ki0Var5.c;
                        i46 i46Var4 = i46Var3;
                        List list = ki0Var5.k;
                        byte[] bArr2 = ki0Var5.j;
                        o5a o5aVar5 = o5aVar3;
                        un4 un4Var2 = jn4Var.a;
                        byte[] bArr3 = jn4Var.b;
                        if (un4Var2.equals(new un4(str9))) {
                            aj0Var = new aj0();
                            aj0Var.g = bArr3;
                            str4 = str9;
                        } else {
                            str4 = str9;
                            if (un4Var2.equals(new un4("json"))) {
                                String str11 = new String(bArr3, Charset.forName("UTF-8"));
                                aj0Var = new aj0();
                                aj0Var.a = str11;
                            } else {
                                String strConcat = "TRuntime.".concat("CctTransportBackend");
                                if (Log.isLoggable(strConcat, 5)) {
                                    Log.w(strConcat, "Received event of unsupported encoding " + un4Var2 + ". Skipping...");
                                }
                            }
                            yh0Var = yh0Var2;
                            i46Var3 = i46Var4;
                            o5aVar3 = o5aVar5;
                            str9 = str4;
                        }
                        aj0Var.b = Long.valueOf(ki0Var5.d);
                        aj0Var.c = Long.valueOf(ki0Var5.e);
                        String str12 = (String) ki0Var5.f.get("tz-offset");
                        aj0Var.d = Long.valueOf(str12 == null ? 0L : Long.valueOf(str12).longValue());
                        aj0Var.h = new ej0((ed8) ed8.a.get(ki0Var5.b("net-type")), (dd8) dd8.a.get(ki0Var5.b("mobile-subtype")));
                        Integer num = ki0Var5.b;
                        if (num != null) {
                            aj0Var.e = num;
                        }
                        Integer num2 = ki0Var5.g;
                        if (num2 != null) {
                            oi0 oi0Var = new oi0(new ni0(num2));
                            p13 p13Var = p13.a;
                            aj0Var.f = new zh0(oi0Var);
                        }
                        byte[] bArr4 = ki0Var5.i;
                        if (bArr4 != null || bArr2 != null || list != null) {
                            if (bArr4 == null) {
                                bArr4 = null;
                            }
                            ArrayList arrayList6 = new ArrayList();
                            if (list != null) {
                                ArrayList arrayList7 = new ArrayList(list.size());
                                for (Iterator it5 = list.iterator(); it5.hasNext(); it5 = it5) {
                                    arrayList7.add(Base64.encodeToString((byte[]) it5.next(), 2));
                                }
                                i3 = 2;
                                arrayList6.addAll(arrayList7);
                            } else {
                                i3 = 2;
                            }
                            if (bArr2 != null) {
                                arrayList6.add(Base64.encodeToString(bArr2, i3));
                            }
                            if (arrayList6.isEmpty()) {
                                arrayList6 = null;
                            }
                            aj0Var.i = new mi0(bArr4, arrayList6);
                        }
                        String strConcat2 = ((Long) aj0Var.b) == null ? " eventTimeMs" : "";
                        if (((Long) aj0Var.c) == null) {
                            strConcat2 = strConcat2.concat(" eventUptimeMs");
                        }
                        if (((Long) aj0Var.d) == null) {
                            strConcat2 = strConcat2.concat(" timezoneOffsetSeconds");
                        }
                        if (!strConcat2.isEmpty()) {
                            oq3.j("Missing required properties:".concat(strConcat2));
                            return;
                        }
                        arrayList5.add(new bj0(((Long) aj0Var.b).longValue(), (Integer) aj0Var.e, (zh0) aj0Var.f, ((Long) aj0Var.c).longValue(), (byte[]) aj0Var.g, (String) aj0Var.a, ((Long) aj0Var.d).longValue(), (ej0) aj0Var.h, (mi0) aj0Var.i));
                        yh0Var = yh0Var2;
                        i46Var3 = i46Var4;
                        o5aVar3 = o5aVar5;
                        str9 = str4;
                    }
                    arrayList4.add(new cj0(jA, jA2, yh0Var, numValueOf, str3, arrayList5));
                    it3 = it4;
                    str9 = str9;
                }
                i46Var2 = i46Var3;
                o5aVar2 = o5aVar3;
                th0 th0Var = new th0(arrayList4);
                URL urlB = ln1Var.d;
                if (bArr != 0) {
                    try {
                        h51 h51VarA = h51.a(bArr);
                        String str13 = h51VarA.b;
                        if (str13 == null) {
                            str13 = null;
                        }
                        urlB = ln1.b(h51VarA.a);
                        str = str13;
                    } catch (IllegalArgumentException unused3) {
                        sh0Var = new sh0(-1L, 3, null);
                    }
                } else {
                    str = null;
                }
                URL url = urlB;
                Iterator it6 = arrayList2.iterator();
                if (it6.hasNext()) {
                    String str14 = ((ki0) it6.next()).h;
                    int size2 = arrayList2.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size2) {
                            i2 = 5;
                            str2 = str14;
                            break;
                        }
                        Object obj2 = arrayList2.get(i7);
                        i7++;
                        String str15 = ((ki0) obj2).h;
                        if (!Objects.equals(str14, str15)) {
                            String strConcat3 = "TRuntime.".concat("CctTransportBackend");
                            i2 = 5;
                            if (Log.isLoggable(strConcat3, 5)) {
                                Log.w(strConcat3, "Invalid pseudonymous id event found: " + str15);
                            }
                            str2 = null;
                            break;
                        }
                    }
                } else {
                    str2 = null;
                    i2 = 5;
                }
                try {
                    hxa hxaVar = new hxa(11, url, th0Var, str, str2);
                    gh3 gh3Var = new gh3(ln1Var, 9);
                    do {
                        kn1VarH = gh3Var.h(hxaVar);
                        URL url2 = (URL) kn1VarH.c;
                        if (url2 != null) {
                            u9f.i("CctTransportBackend", "Following redirect to: %s", url2);
                            hxaVar = new hxa(11, url2, (th0) hxaVar.d, (String) hxaVar.e, (String) hxaVar.b);
                        } else {
                            hxaVar = null;
                        }
                        if (hxaVar == null) {
                            break;
                        } else {
                            i2--;
                        }
                    } while (i2 >= 1);
                    int i8 = kn1VarH.a;
                    if (i8 == 200) {
                        sh0Var2 = new sh0(kn1VarH.b, 1, (String) kn1VarH.d);
                    } else {
                        if (i8 >= 500 || i8 == 404) {
                            sh0Var = new sh0(-1L, 2, null);
                        } else if (i8 == 400) {
                            try {
                                sh0Var = new sh0(-1L, 4, null);
                            } catch (IOException e) {
                                e = e;
                                u9f.j("CctTransportBackend", "Could not make request to the backend", e);
                                sh0Var = new sh0(-1L, 2, null);
                            }
                        } else {
                            sh0Var = new sh0(-1L, 3, null);
                        }
                        sh0Var2 = sh0Var;
                    }
                } catch (IOException e2) {
                    e = e2;
                }
                if (str6 == null || sh0Var2.c == null) {
                    aj0Var2 = this;
                } else {
                    try {
                        Class<?> cls = Class.forName(str6);
                        if (zf9.class.isAssignableFrom(cls)) {
                            aj0Var2 = this;
                            try {
                                if (cls.getConstructor(Context.class).newInstance((Context) aj0Var2.b) != null) {
                                    throw new ClassCastException();
                                }
                            } catch (Exception e3) {
                                e = e3;
                                u9f.j("Uploader", "Could not update pseudonymous id via ".concat(str6), e);
                            }
                        } else {
                            aj0Var2 = this;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        aj0Var2 = this;
                    }
                }
                sh0Var3 = sh0Var2;
            }
            int i9 = sh0Var3.a;
            if (i9 == 2) {
                o5aVar2.l(new ev3(aj0Var2, arrayList, fk0Var, 10));
                i46Var2.H(fk0Var, i + 1, true);
                return;
            }
            fk0Var2 = fk0Var;
            i46Var = i46Var2;
            o5aVar = o5aVar2;
            o5aVar.l(new q00(22, aj0Var2, arrayList));
            if (i9 == 1) {
                jMax = Math.max(0L, sh0Var3.b);
                if (bArr == null) {
                    break;
                }
                o5aVar.l(new uyb(aj0Var2, 4));
                break;
            }
            if (i9 == 4) {
                HashMap map2 = new HashMap();
                int size3 = arrayList.size();
                int i10 = 0;
                while (i10 < size3) {
                    Object obj3 = arrayList.get(i10);
                    i10++;
                    String str16 = ((ij0) obj3).c.a;
                    if (map2.containsKey(str16)) {
                        map2.put(str16, Integer.valueOf(((Integer) map2.get(str16)).intValue() + 1));
                    } else {
                        map2.put(str16, 1);
                    }
                }
                o5aVar.l(new q00(23, aj0Var2, map2));
            }
            fk0Var3 = fk0Var2;
            i46Var3 = i46Var;
            sdcVarA = sdcVar;
            o5aVar3 = o5aVar;
            bArr = bArr;
        }
        o5aVar.l(new l5a(aj0Var2, jMax, fk0Var2));
        o5a o5aVar6 = (o5a) aj0Var2.d;
        o5aVar6.getClass();
        if (((Boolean) o5aVar6.f(new k5a(o5aVar6, fk0Var2, 0))).booleanValue()) {
            i46Var.H(fk0Var2, i, true);
        }
    }

    public void c(int i) {
        while (!((LinkedList) this.d).isEmpty() && ((d8d) ((LinkedList) this.d).getLast()).a() >= i) {
            ((LinkedList) this.d).removeLast();
        }
    }

    public void d(Bundle bundle, d8d d8dVar) {
        if (((yaa) this.b) != null) {
            d8dVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.d;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.d = linkedList;
        }
        linkedList.add(d8dVar);
        if (bundle != null) {
            Bundle bundle2 = (Bundle) this.c;
            if (bundle2 == null) {
                this.c = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        wtc wtcVar = (wtc) this.e;
        this.a = wtcVar;
        if (wtcVar == null || ((yaa) this.b) != null) {
            return;
        }
        try {
            Context context = (Context) this.g;
            synchronized (iq7.class) {
                iq7.i(context);
            }
            hbf hbfVarP = k6e.a(context).p(new dh8(context), (GoogleMapOptions) this.h);
            if (hbfVarP == null) {
                return;
            }
            ((wtc) this.a).a(new yaa((dq7) this.f, hbfVarP));
            ArrayList arrayList = (ArrayList) this.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((yaa) this.b).r((ih5) obj);
            }
            arrayList.clear();
        } catch (RemoteException e) {
            omc.l(e);
        } catch (GooglePlayServicesNotAvailableException unused) {
        }
    }

    public synchronized n67 e(String str, f0e f0eVar) {
        oje ojeVar = (oje) this.h;
        if (ojeVar != null) {
            return ojeVar;
        }
        e0e e0eVarP = g0e.p();
        e0eVarP.i();
        ((g0e) e0eVarP.b).r(f0eVar);
        e0eVarP.i();
        ((g0e) e0eVarP.b).s(str);
        String packageName = ((Context) this.c).getPackageName();
        e0eVarP.i();
        ((g0e) e0eVarP.b).t(packageName);
        e0eVarP.i();
        ((g0e) e0eVarP.b).u(4);
        g0e g0eVar = (g0e) e0eVarP.d();
        h0e h0eVar = (h0e) this.e;
        nh5 nh5Var = (nh5) this.f;
        String strA = ((mff) this.i).a();
        y5e y5eVar = new y5e();
        s5e s5eVar = y5e.d;
        BitSet bitSet = v5e.c;
        y5eVar.b(new t5e("X-Goog-Api-Key", s5eVar), strA);
        nh5Var.j(y5eVar);
        aqd[] aqdVarArr = {new aqd(y5eVar, 1)};
        v1e z1eVar = (v1e) h0eVar.a;
        List listAsList = Arrays.asList(aqdVarArr);
        crf.l(z1eVar, "channel");
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            z1eVar = new z1e(z1eVar, (aqd) it.next());
        }
        h0e h0eVar2 = new h0e(z1eVar, (u1e) h0eVar.b);
        oje ojeVarA = qje.a(((v1e) h0eVar2.a).d(i0e.p(), (u1e) h0eVar2.b), g0eVar);
        this.h = ojeVarA;
        m7e m7eVar = new m7e(this, f0eVar);
        ojeVarA.a(new zle(3, ojeVarA, m7eVar), n74.a);
        return ojeVarA;
    }
}
