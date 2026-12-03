package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Log;
import android.util.Range;
import androidx.camera.camera2.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.camera2.compat.quirk.ControlZoomRatioRangeAssertionErrorQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eo3 {
    public final ye9 A;
    public final ye9 B;
    public final ye9 C;
    public final ye9 D;
    public final ye9 E;
    public final ye9 F;
    public final ye9 G;
    public final ye9 H;
    public final ye9 I;
    public final wf a;
    public final zw9 b;
    public final co3 c;
    public final ye9 d;
    public final ye9 e;
    public final ye9 f;
    public final ye9 g;
    public final ye9 h;
    public final ye9 i;
    public final ye9 j;
    public final ye9 k;
    public final ye9 l;
    public final ye9 m;
    public final ye9 n;
    public final ye9 o;
    public final ye9 p;
    public final ye9 q;
    public final ye9 r;
    public final ye9 s;
    public final ye9 t;
    public final ye9 u;
    public final ye9 v;
    public final ye9 w;
    public final ye9 x;
    public final ye9 y;
    public final t14 z = new t14();

    public eo3(co3 co3Var, wf wfVar, zw9 zw9Var) {
        this.c = co3Var;
        this.a = wfVar;
        this.b = zw9Var;
        this.d = ih1.d(co3Var, this, 4);
        this.e = ih1.d(co3Var, this, 3);
        this.f = ih1.d(co3Var, this, 2);
        this.g = ih1.d(co3Var, this, 9);
        this.h = ih1.d(co3Var, this, 10);
        this.i = ih1.d(co3Var, this, 8);
        this.j = ih1.d(co3Var, this, 7);
        this.k = ih1.d(co3Var, this, 11);
        this.l = ih1.d(co3Var, this, 6);
        this.m = ih1.d(co3Var, this, 12);
        this.n = ih1.d(co3Var, this, 5);
        this.o = ih1.d(co3Var, this, 14);
        this.p = ih1.d(co3Var, this, 13);
        this.q = ih1.d(co3Var, this, 16);
        this.r = ih1.d(co3Var, this, 15);
        this.s = ih1.d(co3Var, this, 17);
        this.t = ih1.d(co3Var, this, 18);
        this.u = ih1.d(co3Var, this, 19);
        this.v = ih1.d(co3Var, this, 20);
        this.w = ih1.d(co3Var, this, 22);
        this.x = ih1.d(co3Var, this, 21);
        this.y = ih1.d(co3Var, this, 23);
        this.A = ih1.d(co3Var, this, 25);
        this.B = ih1.d(co3Var, this, 26);
        this.C = ih1.d(co3Var, this, 28);
        this.D = ih1.d(co3Var, this, 27);
        this.E = ih1.d(co3Var, this, 29);
        this.F = ih1.d(co3Var, this, 24);
        this.G = ih1.d(co3Var, this, 30);
        this.H = ih1.d(co3Var, this, 1);
        this.I = ih1.d(co3Var, this, 31);
        t14 t14Var = this.z;
        ye9 ye9VarD = ih1.d(co3Var, this, 0);
        if (t14Var.b == null) {
            t14Var.b = ye9VarD;
        } else {
            g8a.p();
            throw null;
        }
    }

    public final z0c a() {
        mg1 mg1Var = (mg1) this.j.get();
        mg1Var.getClass();
        ui9 ui9VarA = mg1Var.a();
        ui9VarA.getClass();
        ArrayList arrayListC = ui9VarA.c(CaptureIntentPreviewQuirk.class);
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            if (((CaptureIntentPreviewQuirk) obj).a()) {
                return new dx8(ui9VarA);
            }
        }
        if (!ui9VarA.a(ImageCaptureFailedForVideoSnapshotQuirk.class)) {
            return uue.g;
        }
        return new dx8(ui9VarA);
    }

    public final h5d b() {
        Range range;
        Float f;
        qf1 qf1Var = (qf1) this.e.get();
        qf1Var.getClass();
        gf1 gf1Var = qf1Var.b;
        if ("robolectric".equals(Build.FINGERPRINT)) {
            List<CameraCharacteristics.Key> list = ke8.b;
            if (list == null || !list.isEmpty()) {
                for (CameraCharacteristics.Key key : list) {
                    if (s9f.n(5, "CXCP")) {
                        Log.w("CXCP", "Failed to read " + key + " for zoom features.");
                    }
                    key.getClass();
                    if (((ya1) gf1Var).d(key) == null) {
                        return new ke8(qf1Var);
                    }
                }
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            Float fValueOf = Float.valueOf(1.0f);
            gf1Var.getClass();
            try {
                CameraCharacteristics.Key key2 = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
                key2.getClass();
                Range range2 = (Range) ((ya1) gf1Var).d(key2);
                if (range2 == null) {
                    if (s9f.n(5, "CXCP")) {
                        Log.w("CXCP", "Failed to read CONTROL_ZOOM_RATIO_RANGE for " + ((Object) te1.b(((ya1) gf1Var).a)) + '!');
                    }
                    range = new Range(fValueOf, fValueOf);
                } else {
                    Object lower = range2.getLower();
                    lower.getClass();
                    float fFloatValue = ((Number) lower).floatValue();
                    if (Math.abs(fFloatValue) >= ((double) Math.ulp(Math.abs(fFloatValue))) * 2.0d && ((Number) range2.getLower()).floatValue() >= 0.0f) {
                        f = (Float) range2.getLower();
                    } else {
                        if (s9f.n(5, "CXCP")) {
                            Log.w("CXCP", "Invalid lower zoom range detected: " + range2.getLower());
                        }
                        f = fValueOf;
                    }
                    Object upper = range2.getUpper();
                    upper.getClass();
                    float fFloatValue2 = ((Number) upper).floatValue();
                    if (Math.abs(fFloatValue2) >= ((double) Math.ulp(Math.abs(fFloatValue2))) * 2.0d && ((Number) range2.getUpper()).floatValue() >= 0.0f) {
                        fValueOf = (Float) range2.getUpper();
                    } else if (s9f.n(5, "CXCP")) {
                        Log.w("CXCP", "Invalid upper zoom range detected: " + range2.getUpper());
                    }
                    range = new Range(f, fValueOf);
                }
            } catch (AssertionError e) {
                if (v34.a().b(ControlZoomRatioRangeAssertionErrorQuirk.class) != null) {
                    if (s9f.n(3, "CXCP")) {
                        Log.d("CXCP", "Device is known to throw an exception while retrieving the value for CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE. CONTROL_ZOOM_RATIO_RANGE is not supported. [Manufacturer: " + Build.MANUFACTURER + ", Model: " + Build.MODEL + ", API Level: " + Build.VERSION.SDK_INT + "].");
                    }
                } else if (s9f.n(6, "CXCP")) {
                    Log.e("CXCP", "Exception thrown while retrieving the value for CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE on devices not known to throw exceptions during this operation. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: " + Build.MANUFACTURER + ", Model: " + Build.MODEL + ", API Level: " + Build.VERSION.SDK_INT + "]. CONTROL_ZOOM_RATIO_RANGE is not available.", e);
                }
                if (s9f.n(5, "CXCP")) {
                    Log.w("CXCP", "AssertionError: failed to get CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE", e);
                }
                range = null;
            }
            if (range != null) {
                return new c96(12, qf1Var, range);
            }
        }
        return new zr2(qf1Var);
    }
}
