package defpackage;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cnb {
    public final ko8 a;
    public final LinkedHashMap b;
    public final o26 c;

    public cnb(StreamConfigurationMap streamConfigurationMap, ko8 ko8Var) {
        ko8Var.getClass();
        this.a = ko8Var;
        this.b = new LinkedHashMap();
        new LinkedHashMap();
        new LinkedHashMap();
        this.c = Build.VERSION.SDK_INT >= 34 ? new dnb(streamConfigurationMap, 24) : new o26(streamConfigurationMap, 24);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0081  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    /* JADX WARN: Code duplicated, block: B:28:0x009c  */
    public final Size[] a(int i) {
        Size[] sizeArr;
        Integer numValueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = this.b;
        Size[] sizeArrV = null;
        if (linkedHashMap.containsKey(numValueOf)) {
            Size[] sizeArr2 = (Size[]) linkedHashMap.get(Integer.valueOf(i));
            if (sizeArr2 != null) {
                return (Size[]) sizeArr2.clone();
            }
            return null;
        }
        try {
            sizeArrV = this.c.v(i);
        } catch (Throwable th) {
            s9f.s("StreamConfigurationMapCompat", "Failed to get output sizes for " + i, th);
        }
        if (sizeArrV == null || sizeArrV.length == 0) {
            s9f.r("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for format " + i);
            return sizeArrV;
        }
        ko8 ko8Var = this.a;
        ko8Var.getClass();
        sizeArrV.getClass();
        ArrayList arrayList = new ArrayList(new b40(sizeArrV, false));
        if (ko8Var.c != null) {
            if (i == 34) {
                String str = Build.MANUFACTURER;
                str.getClass();
                if (!str.equalsIgnoreCase("Motorola")) {
                    String str2 = Build.BRAND;
                    str2.getClass();
                    if (!str2.equalsIgnoreCase("Motorola")) {
                        sizeArr = new Size[0];
                    } else if ("moto e5 play".equalsIgnoreCase(Build.MODEL)) {
                        sizeArr = new Size[]{new Size(1440, 1080), new Size(960, 720)};
                    } else {
                        sizeArr = new Size[0];
                    }
                } else if ("moto e5 play".equalsIgnoreCase(Build.MODEL)) {
                    sizeArr = new Size[]{new Size(1440, 1080), new Size(960, 720)};
                } else {
                    sizeArr = new Size[0];
                }
            } else {
                sizeArr = new Size[0];
            }
            if (sizeArr.length != 0) {
                ov2.z(arrayList, sizeArr);
            }
        }
        gf1 gf1Var = ko8Var.a;
        if (gf1Var != null && ko8Var.b != null) {
            String str3 = ((ya1) gf1Var).a;
            str3.getClass();
            boolean zF = arf.f();
            Collection<?> collectionN = bn4.a;
            if (zF) {
                if (str3.equals("0") && i == 256) {
                    collectionN = kv2.n(new Size(4160, 3120), new Size(4000, 3000));
                }
            } else if (arf.g()) {
                if (str3.equals("0") && i == 256) {
                    collectionN = kv2.n(new Size(4160, 3120), new Size(4000, 3000));
                }
            } else if (arf.d()) {
                if (str3.equals("0") && (i == 34 || i == 35)) {
                    collectionN = kv2.n(new Size(720, 720), new Size(400, 400));
                }
            } else if (arf.k()) {
                if (str3.equals("0")) {
                    if (i == 34) {
                        collectionN = kv2.n(new Size(4128, 3096), new Size(4128, 2322), new Size(3088, 3088), new Size(3264, 2448), new Size(3264, 1836), new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                    } else if (i == 35) {
                        collectionN = kv2.n(new Size(4128, 2322), new Size(3088, 3088), new Size(3264, 2448), new Size(3264, 1836), new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                    }
                } else if (str3.equals("1") && (i == 34 || i == 35)) {
                    collectionN = kv2.n(new Size(3264, 2448), new Size(3264, 1836), new Size(2448, 2448), new Size(1920, 1920), new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                }
            } else if (arf.j()) {
                if (str3.equals("0")) {
                    if (i == 34) {
                        collectionN = kv2.n(new Size(4128, 3096), new Size(4128, 2322), new Size(3088, 3088), new Size(3264, 2448), new Size(3264, 1836), new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                    } else if (i == 35) {
                        collectionN = kv2.n(new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                    }
                } else if (str3.equals("1") && (i == 34 || i == 35)) {
                    collectionN = kv2.n(new Size(2576, 1932), new Size(2560, 1440), new Size(1920, 1920), new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                }
            } else if (arf.h()) {
                if (str3.equals("0") && i == 256) {
                    collectionN = kv2.m(new Size(9280, 6944));
                }
            } else if (arf.i()) {
                if (i == 35) {
                    collectionN = kv2.n(new Size(3840, 2160), new Size(3264, 2448), new Size(3200, 2400), new Size(2688, 1512), new Size(2592, 1944), new Size(2592, 1940), new Size(1920, 1440));
                }
            } else if (arf.e()) {
                if (i == 35) {
                    collectionN = kv2.n(new Size(4032, 3024), new Size(4000, 3000), new Size(3264, 2448), new Size(3200, 2400), new Size(3024, 3024), new Size(2976, 2976), new Size(2448, 2448));
                }
            } else if (!arf.l()) {
                s9f.r("ExcludedSupportedSizesQuirk", "Cannot retrieve list of supported sizes to exclude on this device.");
            } else if (str3.equals("1") && i == 35) {
                collectionN = kv2.n(new Size(1280, 720), new Size(1920, 1080), new Size(2304, 1296), new Size(640, 360), new Size(177, 144), new Size(2336, 1080), new Size(2400, 1080), new Size(1920, 824), new Size(1088, 1088), new Size(1728, 1728), new Size(2736, 2736), new Size(1824, 712));
            }
            Collection<?> collection = collectionN;
            if (!collection.isEmpty()) {
                arrayList.removeAll(collection);
            }
        }
        if (arrayList.isEmpty()) {
            s9f.r("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
        }
        Size[] sizeArr3 = (Size[]) arrayList.toArray(new Size[0]);
        linkedHashMap.put(Integer.valueOf(i), sizeArr3);
        return (Size[]) sizeArr3.clone();
    }
}
