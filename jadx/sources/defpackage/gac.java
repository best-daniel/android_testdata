package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.util.Log;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gac implements jkc {
    public final xkb a;
    public okc b;
    public final boolean c;
    public fac d;
    public final t58 e;
    public final boolean f;
    public final int g;
    public final t58 h;
    public i13 i;
    public i13 j;

    public gac(qf1 qf1Var, xkb xkbVar, plc plcVar) {
        qf1Var.getClass();
        xkbVar.getClass();
        plcVar.getClass();
        this.a = xkbVar;
        this.c = tg5.i(qf1Var);
        boolean z = false;
        this.e = new t58(0);
        ff1 ff1Var = gf1.o;
        gf1 gf1Var = qf1Var.b;
        ff1Var.getClass();
        gf1Var.getClass();
        int i = Build.VERSION.SDK_INT;
        int iIntValue = 1;
        if (i >= 35) {
            CameraCharacteristics.Key key = CameraCharacteristics.FLASH_TORCH_STRENGTH_MAX_LEVEL;
            key.getClass();
            Integer num = (Integer) ((ya1) gf1Var).d(key);
            if (num != null && num.intValue() > 1) {
                z = true;
            }
        }
        this.f = z;
        if (i >= 35) {
            CameraCharacteristics.Key key2 = CameraCharacteristics.FLASH_TORCH_STRENGTH_DEFAULT_LEVEL;
            key2.getClass();
            Integer num2 = (Integer) ((ya1) gf1Var).d(key2);
            if (num2 != null) {
                iIntValue = num2.intValue();
            }
        }
        this.g = iIntValue;
        if (i >= 35) {
            CameraCharacteristics.Key key3 = CameraCharacteristics.FLASH_TORCH_STRENGTH_MAX_LEVEL;
            key3.getClass();
        }
        this.h = new t58(Integer.valueOf(iIntValue));
    }

    public final i13 a(int i, boolean z, boolean z2) {
        int i2;
        wx3 wx3VarG;
        xkb xkbVar = this.a;
        if (s9f.n(3, "CXCP")) {
            StringBuilder sb = new StringBuilder("TorchControl#setTorchAsync: torch mode = ");
            sb.append((Object) ("TorchMode(value=" + i + ')'));
            Log.d("CXCP", sb.toString());
        }
        i13 i13VarB = zif.b();
        if (!z2 && !this.c) {
            i13VarB.g0(new IllegalStateException("No flash unit"));
            return i13VarB;
        }
        okc okcVar = this.b;
        if (okcVar == null) {
            ch0.v(i13VarB, "Camera is not active.");
            return i13VarB;
        }
        d(i);
        i13 i13Var = this.i;
        if (z) {
            if (i13Var != null) {
                ch0.v(i13Var, "There is a new enableTorch being set");
            }
            this.i = null;
        } else if (i13Var != null) {
            ikf.x(i13VarB, i13Var);
        }
        this.i = i13VarB;
        Integer num = i == 0 ? null : 1;
        synchronized (xkbVar.d) {
            xkbVar.k = num;
        }
        xkbVar.f();
        List list = pd.b;
        pd pdVarI = lq3.i(xkbVar.e());
        if (pdVarI != null) {
            i2 = pdVarI.a;
        } else {
            if (s9f.n(5, "CXCP")) {
                Log.w("CXCP", "TorchControl#setTorchAsync: Failed to convert ae mode of value " + xkbVar.e() + " with AeMode.fromIntOrNull, fallback to AeMode.ON");
            }
            i2 = 1;
        }
        if (i == 0) {
            wx3VarG = okcVar.g(i2);
        } else {
            if (i == 1) {
                Integer num2 = (Integer) this.h.d();
                if (num2 != null) {
                    e(num2.intValue());
                }
            } else {
                e(this.g);
            }
            wx3VarG = okcVar.b();
        }
        bxb bxbVar = new bxb(27);
        wx3VarG.getClass();
        wx3VarG.invokeOnCompletion(new dz(25, wx3VarG, i13VarB, bxbVar));
        return i13VarB;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    @Override // defpackage.jkc
    public final void b(okc okcVar) {
        int i;
        this.b = okcVar;
        if (this.d != null) {
            Integer num = (Integer) this.e.d();
            if (num != null) {
                i = num.intValue() != 1 ? 0 : 1;
            }
            a(i, false, false);
        }
    }

    public final void d(int i) {
        this.d = new fac(i);
        int i2 = i != 1 ? 0 : 1;
        boolean zE = abf.e();
        t58 t58Var = this.e;
        if (zE) {
            t58Var.j(Integer.valueOf(i2));
        } else {
            t58Var.k(Integer.valueOf(i2));
        }
    }

    public final void e(int i) {
        wx3 wx3VarK;
        i13 i13VarB = zif.b();
        if (Build.VERSION.SDK_INT < 35 || !this.f) {
            i13VarB.g0(new UnsupportedOperationException("Configuring torch strength is not supported on the device."));
            return;
        }
        i13 i13Var = this.j;
        if (i13Var != null) {
            if (i13Var != null) {
                ch0.v(i13Var, "There is a new torch strength being set");
            }
            this.j = null;
        }
        this.j = i13VarB;
        i13VarB.invokeOnCompletion(new e4c(this, 5));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(CaptureRequest.FLASH_STRENGTH_LEVEL, Integer.valueOf(i));
        okc okcVar = this.b;
        if (okcVar == null || (wx3VarK = okcVar.k(linkedHashMap, mkc.b)) == null) {
            ch0.v(i13VarB, "Camera is not active.");
        } else {
            ikf.x(wx3VarK, i13VarB);
        }
    }

    @Override // defpackage.jkc
    public final void reset() {
        i13 i13Var = this.i;
        if (i13Var != null) {
            ch0.v(i13Var, "There is a new enableTorch being set");
        }
        this.i = null;
        i13 i13Var2 = this.j;
        if (i13Var2 != null) {
            ch0.v(i13Var2, "There is a new torch strength being set");
        }
        this.j = null;
        if (this.d != null) {
            d(0);
            a(0, true, false);
            this.d = null;
        }
    }
}
