package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.SystemClock;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import livekit.org.webrtc.Logging;
import livekit.org.webrtc.p;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hb1 extends zc1 {
    public final gb1 a;
    public final CameraManager b;
    public final String c;

    public hb1(gb1 gb1Var, CameraManager cameraManager, String str, be1 be1Var) {
        this.a = gb1Var;
        this.b = cameraManager;
        this.c = str;
    }

    @Override // defpackage.npc
    public final void a() {
        this.a.a();
    }

    @Override // defpackage.npc
    public final void b(p pVar, Context context, wk1 wk1Var) {
        this.a.b(pVar, context, wk1Var);
    }

    @Override // defpackage.npc
    public final void c() {
        this.a.c();
    }

    @Override // defpackage.npc
    public final void d(int i, int i2, int i3) {
        this.a.d(i, i2, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v8, types: [bn4] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.List] */
    @Override // defpackage.zc1
    public final c8b e(int i, int i2) {
        Iterable<wd1> arrayList;
        long j;
        long outputMinFrameDuration;
        ?? arrayList2;
        CameraManager cameraManager = this.b;
        String str = this.c;
        HashMap map = qb1.c;
        synchronized (map) {
            try {
                if (map.containsKey(str)) {
                    arrayList = (List) map.get(str);
                } else {
                    Logging.b(2, "Camera2Enumerator", "Get supported formats for camera index " + str + ".");
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                        Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                        int i3 = 1000;
                        ArrayList arrayListD = qb1.d(rangeArr, (rangeArr.length != 0 && ((Integer) rangeArr[0].getUpper()).intValue() >= 1000) ? 1 : 1000);
                        List<c8b> listE = qb1.e(cameraCharacteristics);
                        int size = arrayListD.size();
                        int iMax = 0;
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayListD.get(i4);
                            i4++;
                            iMax = Math.max(iMax, ((vd1) obj).b);
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (c8b c8bVar : listE) {
                            try {
                                j = 0;
                                try {
                                    outputMinFrameDuration = streamConfigurationMap.getOutputMinFrameDuration(SurfaceTexture.class, new Size(c8bVar.a, c8bVar.b));
                                } catch (Exception unused) {
                                    outputMinFrameDuration = j;
                                }
                            } catch (Exception unused2) {
                                j = 0;
                            }
                            int iRound = outputMinFrameDuration == j ? iMax : ((int) Math.round(1.0E9d / outputMinFrameDuration)) * i3;
                            arrayList3.add(new wd1(c8bVar.a, c8bVar.b, 0, iRound));
                            Logging.b(2, "Camera2Enumerator", "Format: " + c8bVar.a + "x" + c8bVar.b + "@" + iRound);
                            i3 = 1000;
                        }
                        qb1.c.put(str, arrayList3);
                        Logging.b(2, "Camera2Enumerator", "Get supported formats for camera index " + str + " done. Time spent: " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms.");
                        arrayList = arrayList3;
                    } catch (Exception e) {
                        Logging.a("Camera2Enumerator", "getCameraCharacteristics()", e);
                        arrayList = new ArrayList();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList != null) {
            arrayList2 = new ArrayList(kv2.d(arrayList, 10));
            for (wd1 wd1Var : arrayList) {
                arrayList2.add(new c8b(wd1Var.a, wd1Var.b));
            }
        } else {
            arrayList2 = bn4.a;
        }
        c8b c8bVarA = yd1.a(i, i2, arrayList2);
        c8bVarA.getClass();
        return c8bVarA;
    }
}
