package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fn5 {
    public static final Range f = new Range(120, 120);
    public final gf1 a;
    public final xub b;
    public final xub c;
    public final xub d;
    public final xub e;

    public fn5(gf1 gf1Var) {
        gf1Var.getClass();
        this.a = gf1Var;
        final int i = 0;
        this.b = new xub(new ma5(this) { // from class: en5
            public final /* synthetic */ fn5 b;

            {
                this.b = this;
            }

            @Override // defpackage.ma5
            public final Object invoke() {
                int i2 = i;
                fn5 fn5Var = this.b;
                switch (i2) {
                    case 0:
                        gf1 gf1Var2 = fn5Var.a;
                        CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
                        key.getClass();
                        int[] iArr = (int[]) ((ya1) gf1Var2).d(key);
                        boolean z = false;
                        if (iArr != null) {
                            for (int i3 : iArr) {
                                if (i3 == 9) {
                                    z = true;
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        List list = (List) fn5Var.e.getValue();
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            return null;
                        }
                        Iterator it = list.iterator();
                        if (!it.hasNext()) {
                            g8a.t();
                            return null;
                        }
                        Object next = it.next();
                        if (it.hasNext()) {
                            int iA = q8b.a((Size) next);
                            do {
                                Object next2 = it.next();
                                int iA2 = q8b.a((Size) next2);
                                if (iA < iA2) {
                                    next = next2;
                                    iA = iA2;
                                }
                            } while (it.hasNext());
                        }
                        return (Size) next;
                    case 2:
                        gf1 gf1Var3 = fn5Var.a;
                        CameraCharacteristics.Key key2 = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                        key2.getClass();
                        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) ((ya1) gf1Var3).d(key2);
                        if (streamConfigurationMap != null) {
                            return new cnb(streamConfigurationMap, new ko8(gf1Var3));
                        }
                        oq3.n("Cannot retrieve SCALER_STREAM_CONFIGURATION_MAP");
                        return null;
                    default:
                        StreamConfigurationMap streamConfigurationMap2 = (StreamConfigurationMap) ((cnb) fn5Var.d.getValue()).c.b;
                        Size[] highSpeedVideoSizes = streamConfigurationMap2 != null ? streamConfigurationMap2.getHighSpeedVideoSizes() : null;
                        return highSpeedVideoSizes != null ? x40.M(highSpeedVideoSizes) : bn4.a;
                }
            }
        });
        final int i2 = 1;
        this.c = new xub(new ma5(this) { // from class: en5
            public final /* synthetic */ fn5 b;

            {
                this.b = this;
            }

            @Override // defpackage.ma5
            public final Object invoke() {
                int i3 = i2;
                fn5 fn5Var = this.b;
                switch (i3) {
                    case 0:
                        gf1 gf1Var2 = fn5Var.a;
                        CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
                        key.getClass();
                        int[] iArr = (int[]) ((ya1) gf1Var2).d(key);
                        boolean z = false;
                        if (iArr != null) {
                            for (int i4 : iArr) {
                                if (i4 == 9) {
                                    z = true;
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        List list = (List) fn5Var.e.getValue();
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            return null;
                        }
                        Iterator it = list.iterator();
                        if (!it.hasNext()) {
                            g8a.t();
                            return null;
                        }
                        Object next = it.next();
                        if (it.hasNext()) {
                            int iA = q8b.a((Size) next);
                            do {
                                Object next2 = it.next();
                                int iA2 = q8b.a((Size) next2);
                                if (iA < iA2) {
                                    next = next2;
                                    iA = iA2;
                                }
                            } while (it.hasNext());
                        }
                        return (Size) next;
                    case 2:
                        gf1 gf1Var3 = fn5Var.a;
                        CameraCharacteristics.Key key2 = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                        key2.getClass();
                        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) ((ya1) gf1Var3).d(key2);
                        if (streamConfigurationMap != null) {
                            return new cnb(streamConfigurationMap, new ko8(gf1Var3));
                        }
                        oq3.n("Cannot retrieve SCALER_STREAM_CONFIGURATION_MAP");
                        return null;
                    default:
                        StreamConfigurationMap streamConfigurationMap2 = (StreamConfigurationMap) ((cnb) fn5Var.d.getValue()).c.b;
                        Size[] highSpeedVideoSizes = streamConfigurationMap2 != null ? streamConfigurationMap2.getHighSpeedVideoSizes() : null;
                        return highSpeedVideoSizes != null ? x40.M(highSpeedVideoSizes) : bn4.a;
                }
            }
        });
        final int i3 = 2;
        this.d = new xub(new ma5(this) { // from class: en5
            public final /* synthetic */ fn5 b;

            {
                this.b = this;
            }

            @Override // defpackage.ma5
            public final Object invoke() {
                int i4 = i3;
                fn5 fn5Var = this.b;
                switch (i4) {
                    case 0:
                        gf1 gf1Var2 = fn5Var.a;
                        CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
                        key.getClass();
                        int[] iArr = (int[]) ((ya1) gf1Var2).d(key);
                        boolean z = false;
                        if (iArr != null) {
                            for (int i5 : iArr) {
                                if (i5 == 9) {
                                    z = true;
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        List list = (List) fn5Var.e.getValue();
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            return null;
                        }
                        Iterator it = list.iterator();
                        if (!it.hasNext()) {
                            g8a.t();
                            return null;
                        }
                        Object next = it.next();
                        if (it.hasNext()) {
                            int iA = q8b.a((Size) next);
                            do {
                                Object next2 = it.next();
                                int iA2 = q8b.a((Size) next2);
                                if (iA < iA2) {
                                    next = next2;
                                    iA = iA2;
                                }
                            } while (it.hasNext());
                        }
                        return (Size) next;
                    case 2:
                        gf1 gf1Var3 = fn5Var.a;
                        CameraCharacteristics.Key key2 = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                        key2.getClass();
                        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) ((ya1) gf1Var3).d(key2);
                        if (streamConfigurationMap != null) {
                            return new cnb(streamConfigurationMap, new ko8(gf1Var3));
                        }
                        oq3.n("Cannot retrieve SCALER_STREAM_CONFIGURATION_MAP");
                        return null;
                    default:
                        StreamConfigurationMap streamConfigurationMap2 = (StreamConfigurationMap) ((cnb) fn5Var.d.getValue()).c.b;
                        Size[] highSpeedVideoSizes = streamConfigurationMap2 != null ? streamConfigurationMap2.getHighSpeedVideoSizes() : null;
                        return highSpeedVideoSizes != null ? x40.M(highSpeedVideoSizes) : bn4.a;
                }
            }
        });
        final int i4 = 3;
        this.e = new xub(new ma5(this) { // from class: en5
            public final /* synthetic */ fn5 b;

            {
                this.b = this;
            }

            @Override // defpackage.ma5
            public final Object invoke() {
                int i5 = i4;
                fn5 fn5Var = this.b;
                switch (i5) {
                    case 0:
                        gf1 gf1Var2 = fn5Var.a;
                        CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
                        key.getClass();
                        int[] iArr = (int[]) ((ya1) gf1Var2).d(key);
                        boolean z = false;
                        if (iArr != null) {
                            for (int i6 : iArr) {
                                if (i6 == 9) {
                                    z = true;
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        List list = (List) fn5Var.e.getValue();
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            return null;
                        }
                        Iterator it = list.iterator();
                        if (!it.hasNext()) {
                            g8a.t();
                            return null;
                        }
                        Object next = it.next();
                        if (it.hasNext()) {
                            int iA = q8b.a((Size) next);
                            do {
                                Object next2 = it.next();
                                int iA2 = q8b.a((Size) next2);
                                if (iA < iA2) {
                                    next = next2;
                                    iA = iA2;
                                }
                            } while (it.hasNext());
                        }
                        return (Size) next;
                    case 2:
                        gf1 gf1Var3 = fn5Var.a;
                        CameraCharacteristics.Key key2 = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                        key2.getClass();
                        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) ((ya1) gf1Var3).d(key2);
                        if (streamConfigurationMap != null) {
                            return new cnb(streamConfigurationMap, new ko8(gf1Var3));
                        }
                        oq3.n("Cannot retrieve SCALER_STREAM_CONFIGURATION_MAP");
                        return null;
                    default:
                        StreamConfigurationMap streamConfigurationMap2 = (StreamConfigurationMap) ((cnb) fn5Var.d.getValue()).c.b;
                        Size[] highSpeedVideoSizes = streamConfigurationMap2 != null ? streamConfigurationMap2.getHighSpeedVideoSizes() : null;
                        return highSpeedVideoSizes != null ? x40.M(highSpeedVideoSizes) : bn4.a;
                }
            }
        });
    }

    public static List a(List list) {
        if (list.isEmpty()) {
            return bn4.a;
        }
        ArrayList arrayListX0 = jv2.x0((Collection) jv2.N(list));
        Iterator it = jv2.J(list, 1).iterator();
        while (it.hasNext()) {
            arrayListX0.retainAll((List) it.next());
        }
        return arrayListX0;
    }

    public final Range[] b(List list) {
        int size = list.size();
        if (1 <= size && size < 3 && jv2.v0(jv2.z0(list)).size() == 1) {
            List listC = c((Size) list.get(0));
            if (listC.isEmpty()) {
                listC = null;
            }
            if (listC != null) {
                if (list.size() == 2) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listC) {
                        Range range = (Range) obj;
                        if (rg6.d(range.getLower(), range.getUpper())) {
                            arrayList.add(obj);
                        }
                    }
                    listC = arrayList;
                }
                return (Range[]) listC.toArray(new Range[0]);
            }
        }
        return null;
    }

    public final List c(Size size) {
        Object ev9Var;
        try {
            cnb cnbVar = (cnb) this.d.getValue();
            cnbVar.getClass();
            size.getClass();
            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cnbVar.c.b;
            ev9Var = streamConfigurationMap != null ? streamConfigurationMap.getHighSpeedVideoFpsRangesFor(size) : null;
        } catch (Throwable th) {
            ev9Var = new ev9(th);
        }
        Range[] rangeArr = (Range[]) (ev9Var instanceof ev9 ? null : ev9Var);
        return rangeArr != null ? jv2.v0(x40.v(rangeArr)) : bn4.a;
    }
}
