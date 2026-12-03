package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.media.ImageWriter;
import android.os.Handler;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import android.view.Surface;
import io.jsonwebtoken.JwtParser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eb1 {
    public final sc1 a;
    public final f7c b;
    public final Map c;
    public final Map d;
    public final knb e;
    public final hob f;
    public final boolean g;
    public final int h;
    public final Object i;
    public boolean j;
    public db1 k;
    public final in l;

    public eb1(sc1 sc1Var, f7c f7cVar, Map map, Map map2, knb knbVar, hob hobVar, boolean z) {
        sc1Var.getClass();
        f7cVar.getClass();
        map.getClass();
        map2.getClass();
        hobVar.getClass();
        this.a = sc1Var;
        this.b = f7cVar;
        this.c = map;
        this.d = map2;
        this.e = knbVar;
        this.f = hobVar;
        this.g = z;
        f90 f90Var = fb1.a;
        f90Var.getClass();
        this.h = f90.b.incrementAndGet(f90Var);
        this.i = new Object();
        List list = knbVar.f;
        in inVar = null;
        if (!list.isEmpty()) {
            hnb hnbVar = (hnb) jv2.N(list);
            Surface inputSurface = sc1Var.getInputSurface();
            if (inputSurface == null) {
                oq3.j("inputSurface is required to create instance of imageWriter.");
                throw null;
            }
            try {
                int i = hnbVar.a;
                int i2 = hnbVar.b;
                Handler handlerA = f7cVar.a();
                handlerA.getClass();
                ImageWriter imageWriterNewInstance = ImageWriter.newInstance(inputSurface, 1, i2);
                imageWriterNewInstance.getClass();
                in inVar2 = new in(imageWriterNewInstance, i);
                imageWriterNewInstance.setOnImageReleasedListener(inVar2, handlerA);
                inVar = inVar2;
            } catch (RuntimeException e) {
                Log.e("CXCP", "Failed to create ImageWriter for session " + this.a + "! Reprocessing will not be supported!", e);
            }
            if (inVar != null) {
                Log.d("CXCP", "Created ImageWriter " + inVar + " for session " + this.a);
            }
        }
        this.l = inVar;
    }

    public final void a(db1 db1Var) {
        Log.d("CXCP", "Waiting for the last repeating request sequence: " + db1Var);
        if (((iic) this.b.b(2000L, new fa(db1Var, null, 1))) == null) {
            Log.e("CXCP", this + "#close: awaitStarted on last repeating request timed out, lastSingleRepeatingRequestSequence = " + db1Var);
        }
    }

    public final db1 b(boolean z, List list, Map map, Map map2, Map map3, vz9 vz9Var, List list2) {
        CaptureRequest.Builder builderK;
        char c;
        ArrayMap arrayMap;
        Iterator it;
        ArrayMap arrayMap2;
        long j;
        boolean zA;
        boolean zIsTerminated;
        Iterator it2;
        boolean z2;
        boolean z3;
        Map map4 = map;
        Map map5 = map3;
        map2.getClass();
        map5.getClass();
        list2.getClass();
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayMap arrayMap3 = new ArrayMap();
        ArrayMap arrayMap4 = new ArrayMap();
        ArrayMap arrayMap5 = new ArrayMap();
        sc1 sc1Var = this.a;
        knb knbVar = this.e;
        if (list.isEmpty()) {
            oq3.j("build(...) should never be called with an empty request list!");
            return null;
        }
        if (sc1Var instanceof vj) {
            Iterator it3 = list.iterator();
            Boolean bool = null;
            Boolean bool2 = null;
            while (it3.hasNext()) {
                us9 us9Var = (us9) it3.next();
                List list3 = us9Var.a;
                if (list3 == null || !list3.isEmpty()) {
                    Iterator it4 = list3.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            int i = ((lnb) it4.next()).a;
                            ArrayList arrayList3 = knbVar.X;
                            if (arrayList3 == null || !arrayList3.isEmpty()) {
                                int size = arrayList3.size();
                                it2 = it3;
                                int i2 = 0;
                                while (true) {
                                    if (i2 < size) {
                                        Object obj = arrayList3.get(i2);
                                        int i3 = i2 + 1;
                                        jnb jnbVar = (jnb) obj;
                                        Iterator it5 = it4;
                                        ro8 ro8Var = jnbVar.g;
                                        so8 so8Var = jnbVar.i;
                                        if (!(ro8Var == null ? false : ro8.a(ro8Var.a, 1L))) {
                                            if (!(so8Var == null ? false : so8.a(so8Var.a, 0L)) && so8Var != null) {
                                                it4 = it5;
                                                i2 = i3;
                                                arrayList3 = arrayList3;
                                                arrayList = arrayList;
                                                size = size;
                                            }
                                        }
                                        z2 = true;
                                    }
                                }
                            } else {
                                it2 = it3;
                            }
                            it3 = it2;
                            it4 = it4;
                            arrayList = arrayList;
                        } else {
                            it2 = it3;
                            arrayList = arrayList;
                            z2 = false;
                        }
                    }
                } else {
                    it2 = it3;
                    arrayList = arrayList;
                    z2 = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z2);
                if (bool != null && !bool.equals(boolValueOf)) {
                    Log.e("CXCP", "The previous high speed request and the current high speed request must both have a preview stream use case or hint. Previous request contains preview stream use case or hint: " + bool.booleanValue() + ". Current request contains preview stream use case or hint: " + z2 + JwtParser.SEPARATOR_CHAR);
                }
                List list4 = us9Var.a;
                if (list4 == null || !list4.isEmpty()) {
                    Iterator it6 = list4.iterator();
                    while (true) {
                        if (it6.hasNext()) {
                            int i4 = ((lnb) it6.next()).a;
                            ArrayList arrayList4 = knbVar.X;
                            if (arrayList4 == null || !arrayList4.isEmpty()) {
                                int size2 = arrayList4.size();
                                int i5 = 0;
                                while (true) {
                                    if (i5 < size2) {
                                        Object obj2 = arrayList4.get(i5);
                                        int i6 = i5 + 1;
                                        jnb jnbVar2 = (jnb) obj2;
                                        ro8 ro8Var2 = jnbVar2.g;
                                        if (!(ro8Var2 == null ? false : ro8.a(ro8Var2.a, 3L))) {
                                            so8 so8Var2 = jnbVar2.i;
                                            if (!(so8Var2 == null ? false : so8.a(so8Var2.a, 1L))) {
                                                boolValueOf = boolValueOf;
                                                size2 = size2;
                                                i5 = i6;
                                            }
                                        }
                                        z3 = true;
                                    }
                                }
                            }
                            boolValueOf = boolValueOf;
                        } else {
                            boolValueOf = boolValueOf;
                            z3 = false;
                        }
                    }
                } else {
                    boolValueOf = boolValueOf;
                    z3 = false;
                }
                Object objValueOf = Boolean.valueOf(z3);
                Boolean bool3 = bool2;
                if (bool3 != null && !bool3.equals(objValueOf)) {
                    Log.e("CXCP", "The previous high speed request and the current high speed request do not have the same video stream use case. Previous request contains video stream use case: " + bool3.booleanValue() + ". Current request contains video stream use case: " + z3 + JwtParser.SEPARATOR_CHAR);
                }
                ArrayList arrayList5 = knbVar.X;
                if (arrayList5 == null || !arrayList5.isEmpty()) {
                    int size3 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        Object obj3 = arrayList5.get(i7);
                        i7++;
                        if (!((jnb) obj3).a()) {
                            Log.e("CXCP", "HIGH_SPEED CameraGraph must only contain Preview and/or Video streams. Configured outputs are " + knbVar.X);
                            return null;
                        }
                    }
                }
                bool2 = objValueOf;
                it3 = it2;
                bool = boolValueOf;
                arrayList = arrayList;
            }
        }
        ArrayList arrayList6 = arrayList;
        String str = "Required value was null.";
        if (list.isEmpty()) {
            oq3.j("build(...) should never be called with an empty request list!");
            return null;
        }
        Iterator it7 = list.iterator();
        while (it7.hasNext()) {
            us9 us9Var2 = (us9) it7.next();
            boolean z4 = false;
            for (lnb lnbVar : us9Var2.a) {
                int i8 = lnbVar.a;
                if (!arrayMap5.containsKey(lnbVar)) {
                    Surface surface = (Surface) this.c.get(lnbVar);
                    if (surface != null) {
                        arrayMap3.put(surface, lnbVar);
                        arrayMap5.put(lnbVar, surface);
                        kh1 kh1VarA = this.e.a(i8);
                        if (kh1VarA == null) {
                            oq3.j(str);
                            return null;
                        }
                        ArrayList arrayList7 = kh1VarA.b;
                        int size4 = arrayList7.size();
                        int i9 = 0;
                        while (i9 < size4) {
                            Object obj4 = arrayList7.get(i9);
                            i9++;
                            jnb jnbVar3 = (jnb) obj4;
                            String str2 = str;
                            Iterator it8 = it7;
                            Object obj5 = this.d.get(new fo8(jnbVar3.a));
                            if (obj5 == null) {
                                oq3.j(str2);
                                return null;
                            }
                            arrayMap4.put((Surface) obj5, new fo8(jnbVar3.a));
                            str = str2;
                            it7 = it8;
                        }
                    } else {
                        continue;
                    }
                }
                z4 = true;
            }
            String str3 = str;
            Iterator it9 = it7;
            if (!z4) {
                Log.i("CXCP", "  Failed to bind any surfaces for " + us9Var2 + '!');
                return null;
            }
            if (!z4) {
                oq3.j("Check failed.");
                return null;
            }
            str = str3;
            it7 = it9;
        }
        Iterator it10 = list.iterator();
        while (it10.hasNext()) {
            us9 us9Var3 = (us9) it10.next();
            Log.d("CXCP", "Building CaptureRequest for " + us9Var3);
            qt9 qt9Var = us9Var3.e;
            int i10 = qt9Var != null ? qt9Var.a : 1;
            sc1 sc1Var2 = this.a;
            i96 i96Var = us9Var3.f;
            if (i96Var != null) {
                TotalCaptureResult totalCaptureResult = (TotalCaptureResult) i96Var.b.l(yo9.a(TotalCaptureResult.class));
                if (totalCaptureResult == null) {
                    x21.m("Failed to unwrap FrameInfo ", i96Var.b, " as TotalCaptureResult");
                    return null;
                }
                builderK = sc1Var2.O().s(totalCaptureResult);
            } else {
                builderK = sc1Var2.O().K(i10);
            }
            if (builderK == null) {
                if (i96Var != null) {
                    StringBuilder sb = new StringBuilder("Failed to create a ReprocessingCaptureRequest.Builder from ");
                    sb.append(i96Var.b);
                    c = '!';
                    sb.append('!');
                    Log.i("CXCP", sb.toString());
                } else {
                    c = '!';
                    Log.i("CXCP", "Failed to create a CaptureRequest.Builder from " + ((Object) qt9.b(i10)) + '!');
                }
                builderK = null;
            } else {
                c = '!';
            }
            if (builderK == null) {
                return null;
            }
            yx7 yx7Var = sf1.b;
            Object obj6 = map5.get(yx7Var);
            if (obj6 == null) {
                obj6 = map4.get(yx7Var);
            }
            builderK.setTag(obj6);
            int size5 = us9Var3.a.size();
            boolean z5 = false;
            for (int i11 = 0; i11 < size5; i11++) {
                Surface surface2 = (Surface) arrayMap5.get(us9Var3.a.get(i11));
                if (surface2 != null) {
                    builderK.addTarget(surface2);
                    z5 = true;
                }
            }
            if (!z5) {
                oq3.j("Check failed.");
                return null;
            }
            i96 i96Var2 = us9Var3.f;
            if (i96Var2 != null) {
                if (this.l == null) {
                    Log.e("CXCP", "Failed to queue request to ImageWriter - No ImageWriter available!");
                    return null;
                }
                j56 j56Var = i96Var2.a;
                synchronized (this.i) {
                    if (this.j) {
                        Log.w("CXCP", this + " disconnected. " + j56Var + " can't be queued to " + this.l);
                        return null;
                    }
                    Log.d("CXCP", "Queuing image " + j56Var + " for reprocessing to ImageWriter " + this.l);
                    in inVar = this.l;
                    inVar.getClass();
                    try {
                        Image image = (Image) j56Var.l(yo9.a(Image.class));
                        if (image == null) {
                            Log.w("CXCP", "Failed to unwrap image wrapper " + j56Var);
                        } else {
                            inVar.a.queueInputImage(image);
                            gfc.k(builderK, us9Var3.b);
                        }
                    } catch (Throwable th) {
                        Log.w("CXCP", "Failed to queue image to " + inVar + " due to error " + th.getMessage() + ". Ignoring failure and closing " + j56Var);
                        if (j56Var instanceof AutoCloseable) {
                            j56Var.close();
                        } else {
                            if (!(j56Var instanceof ExecutorService)) {
                                g8a.b();
                                return null;
                            }
                            ExecutorService executorService = (ExecutorService) j56Var;
                            if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                                executorService.shutdown();
                                boolean z6 = false;
                                while (!zIsTerminated) {
                                    try {
                                        zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                    } catch (InterruptedException unused) {
                                        if (!z6) {
                                            executorService.shutdownNow();
                                            z6 = true;
                                        }
                                    }
                                }
                                if (z6) {
                                    Thread.currentThread().interrupt();
                                }
                            }
                        }
                    }
                    Log.d("CXCP", "Failed to queue image " + j56Var + " for reprocessing to ImageWriter " + this.l);
                    return null;
                }
            }
            gfc.k(builderK, map4);
            gfc.k(builderK, map2);
            gfc.k(builderK, us9Var3.b);
            gfc.k(builderK, map5);
            h90 h90Var = fb1.c;
            h90Var.getClass();
            long jIncrementAndGet = h90.b.incrementAndGet(h90Var);
            CaptureRequest captureRequestBuild = builderK.build();
            captureRequestBuild.getClass();
            sc1 sc1Var3 = this.a;
            if (sc1Var3 instanceof vj) {
                vj vjVar = (vj) sc1Var3;
                wj wjVar = vjVar.a;
                arrayMap = arrayMap4;
                try {
                    Trace.beginSection("CXCP#createHighSpeedRequestList");
                    List<CaptureRequest> listCreateHighSpeedRequestList = vjVar.e.createHighSpeedRequestList(captureRequestBuild);
                    try {
                        Trace.endSection();
                    } catch (IllegalArgumentException unused2) {
                        Log.w("CXCP", "Failed to createHighSpeedRequestList from " + wjVar + " because the output surface was destroyed before calling createHighSpeedRequestList.");
                        listCreateHighSpeedRequestList = null;
                    } catch (IllegalStateException unused3) {
                        Log.w("CXCP", "Failed to createHighSpeedRequestList. " + wjVar + " may be closed.");
                        listCreateHighSpeedRequestList = null;
                    } catch (UnsupportedOperationException unused4) {
                        Log.w("CXCP", "Failed to createHighSpeedRequestList from " + wjVar + " because the output surface was not available.");
                        listCreateHighSpeedRequestList = null;
                    }
                    if (listCreateHighSpeedRequestList == null) {
                        return null;
                    }
                    List list5 = us9Var3.a;
                    if (list5 == null || !list5.isEmpty()) {
                        Iterator it11 = list5.iterator();
                        while (true) {
                            if (it11.hasNext()) {
                                int i12 = ((lnb) it11.next()).a;
                                ArrayList arrayList8 = this.e.X;
                                if (arrayList8 == null || !arrayList8.isEmpty()) {
                                    int size6 = arrayList8.size();
                                    int i13 = 0;
                                    while (true) {
                                        if (i13 < size6) {
                                            Object obj7 = arrayList8.get(i13);
                                            i13++;
                                            jnb jnbVar4 = (jnb) obj7;
                                            Iterator it12 = it11;
                                            ro8 ro8Var3 = jnbVar4.g;
                                            if (ro8Var3 == null ? false : ro8.a(ro8Var3.a, 3L)) {
                                                j = 1;
                                            } else {
                                                so8 so8Var3 = jnbVar4.i;
                                                if (so8Var3 == null) {
                                                    zA = false;
                                                    j = 1;
                                                } else {
                                                    j = 1;
                                                    zA = so8.a(so8Var3.a, 1L);
                                                }
                                                if (!zA) {
                                                    it11 = it12;
                                                    arrayList8 = arrayList8;
                                                    size6 = size6;
                                                }
                                            }
                                            int size7 = listCreateHighSpeedRequestList.size();
                                            int i14 = 0;
                                            while (i14 < size7) {
                                                int i15 = size7;
                                                Iterator it13 = it10;
                                                int i16 = i14;
                                                wb1 wb1Var = new wb1(this.a, listCreateHighSpeedRequestList.get(i14), map, map2, map5, arrayMap5, z, us9Var3, jIncrementAndGet);
                                                arrayList2.add(listCreateHighSpeedRequestList.get(i16));
                                                arrayList6.add(wb1Var);
                                                int i17 = i16 + 1;
                                                map5 = map3;
                                                it10 = it13;
                                                j = j;
                                                arrayMap3 = arrayMap3;
                                                i14 = i17;
                                                size7 = i15;
                                            }
                                            map4 = map;
                                            map5 = map3;
                                            arrayMap4 = arrayMap;
                                        }
                                    }
                                }
                                it11 = it11;
                                map5 = map3;
                                arrayList6 = arrayList6;
                                it10 = it10;
                                arrayMap3 = arrayMap3;
                            }
                        }
                    }
                    it = it10;
                    arrayMap2 = arrayMap3;
                    arrayList6 = arrayList6;
                    map4 = map;
                    map5 = map3;
                    wb1 wb1Var2 = new wb1(this.a, listCreateHighSpeedRequestList.get(0), map4, map2, map5, arrayMap5, z, us9Var3, jIncrementAndGet);
                    arrayList2.add(listCreateHighSpeedRequestList.get(0));
                    arrayList6.add(wb1Var2);
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            } else {
                arrayMap = arrayMap4;
                it = it10;
                arrayMap2 = arrayMap3;
                map4 = map;
                map5 = map3;
                wb1 wb1Var3 = new wb1(sc1Var3, captureRequestBuild, map4, map2, map5, arrayMap5, z, us9Var3, jIncrementAndGet);
                arrayList2.add(captureRequestBuild);
                arrayList6.add(wb1Var3);
            }
            it10 = it;
            arrayMap4 = arrayMap;
            arrayMap3 = arrayMap2;
        }
        return new db1(this.a.O().p(), z, arrayList2, arrayList6, list2, vz9Var, arrayMap3, arrayMap4, this.e, this.f);
    }

    public final void c() {
        db1 db1Var;
        try {
            Trace.beginSection(this + "#disconnect");
            synchronized (this.i) {
                try {
                    if (this.j) {
                        db1Var = null;
                    } else {
                        this.j = true;
                        in inVar = this.l;
                        if (inVar != null) {
                            ch0.w(inVar);
                        }
                        Surface inputSurface = this.a.getInputSurface();
                        if (inputSurface != null) {
                            inputSurface.release();
                        }
                        db1Var = this.k;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.g && db1Var != null) {
                a(db1Var);
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005e A[Catch: all -> 0x0028, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:12:0x002a, B:14:0x0033, B:16:0x0039, B:18:0x003e, B:20:0x0042, B:21:0x0044, B:22:0x0051, B:23:0x005e, B:26:0x0066, B:27:0x006b), top: B:32:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0066 A[Catch: all -> 0x0028, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:12:0x002a, B:14:0x0033, B:16:0x0039, B:18:0x003e, B:20:0x0042, B:21:0x0044, B:22:0x0051, B:23:0x005e, B:26:0x0066, B:27:0x006b), top: B:32:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006b A[Catch: all -> 0x0028, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:12:0x002a, B:14:0x0033, B:16:0x0039, B:18:0x003e, B:20:0x0042, B:21:0x0044, B:22:0x0051, B:23:0x005e, B:26:0x0066, B:27:0x006b), top: B:32:0x0003 }] */
    public final Integer d(db1 db1Var) {
        boolean z;
        sc1 sc1Var;
        ArrayList arrayList;
        Integer numO0;
        synchronized (this.i) {
            if (this.j) {
                Log.w("CXCP", this + " disconnected. " + db1Var + " won't be submitted");
                return null;
            }
            if (db1Var.c.size() == 1) {
                sc1 sc1Var2 = this.a;
                if (sc1Var2 instanceof vj) {
                    z = db1Var.b;
                    sc1Var = this.a;
                    arrayList = db1Var.c;
                    if (z) {
                        numO0 = sc1Var.h0(arrayList, db1Var);
                    } else {
                        numO0 = sc1Var.o0(arrayList, db1Var);
                    }
                } else if (db1Var.b) {
                    if (this.g) {
                        this.k = db1Var;
                    }
                    numO0 = sc1Var2.k0((CaptureRequest) db1Var.c.get(0), db1Var);
                } else {
                    numO0 = sc1Var2.r((CaptureRequest) db1Var.c.get(0), db1Var);
                }
            } else {
                z = db1Var.b;
                sc1Var = this.a;
                arrayList = db1Var.c;
                if (z) {
                    numO0 = sc1Var.h0(arrayList, db1Var);
                } else {
                    numO0 = sc1Var.o0(arrayList, db1Var);
                }
            }
            return numO0;
        }
    }

    public final String toString() {
        return "Camera2CaptureSequenceProcessor-" + this.h;
    }
}
