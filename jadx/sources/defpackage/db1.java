package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class db1 extends CameraCaptureSession.CaptureCallback {
    public final String a;
    public final boolean b;
    public final ArrayList c;
    public final ArrayList d;
    public final List e;
    public final vz9 f;
    public final ArrayMap g;
    public final ArrayMap h;
    public final knb i;
    public final hob j;
    public final long k;
    public final i13 l;
    public volatile Integer m;

    public db1(String str, boolean z, ArrayList arrayList, ArrayList arrayList2, List list, vz9 vz9Var, ArrayMap arrayMap, ArrayMap arrayMap2, knb knbVar, hob hobVar) {
        str.getClass();
        list.getClass();
        hobVar.getClass();
        this.a = str;
        this.b = z;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = list;
        this.f = vz9Var;
        this.g = arrayMap;
        this.h = arrayMap2;
        this.i = knbVar;
        this.j = hobVar;
        h90 h90Var = fb1.b;
        h90Var.getClass();
        this.k = h90.b.incrementAndGet(h90Var);
        this.l = zif.b();
        if (arrayList.size() == arrayList2.size()) {
            return;
        }
        oq3.j("CaptureRequestList and CaptureMetadataList must have a 1:1 mapping.");
        throw null;
    }

    public final int a() {
        int iIntValue;
        if (this.m != null) {
            Integer num = this.m;
            if (num != null) {
                return num.intValue();
            }
            throw new IllegalStateException(("SequenceNumber has not been set for " + this + '!').toString());
        }
        synchronized (this) {
            Integer num2 = this.m;
            if (num2 == null) {
                throw new IllegalStateException(("SequenceNumber has not been set for " + this + '!').toString());
            }
            iIntValue = num2.intValue();
        }
        return iIntValue;
    }

    public final void b(mt9 mt9Var, long j, gt9 gt9Var) {
        this.f.B(this);
        Trace.beginSection("InvokeInternalListeners");
        List list = this.e;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((ss9) list.get(i)).B(mt9Var, j, gt9Var);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = mt9Var.a().d.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((ss9) mt9Var.a().d.get(i2)).B(mt9Var, j, gt9Var);
        }
        Trace.endSection();
    }

    public final void c(CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult, long j) {
        Trace.beginSection("onCaptureCompleted");
        Trace.beginSection("onCaptureSequenceComplete");
        this.f.B(this);
        Trace.endSection();
        mt9 mt9VarI = i(captureRequest);
        zm zmVar = new zm(totalCaptureResult, this.a, mt9VarI);
        Trace.beginSection("onTotalCaptureResult");
        Trace.beginSection("InvokeInternalListeners");
        List list = this.e;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((ss9) list.get(i)).t(mt9VarI, j, zmVar);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = mt9VarI.a().d.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((ss9) mt9VarI.a().d.get(i2)).t(mt9VarI, j, zmVar);
        }
        Trace.endSection();
        Trace.endSection();
        Trace.beginSection("onComplete");
        Trace.beginSection("InvokeInternalListeners");
        int size3 = list.size();
        for (int i3 = 0; i3 < size3; i3++) {
            ((ss9) list.get(i3)).C(mt9VarI, j, zmVar);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size4 = mt9VarI.a().d.size();
        for (int i4 = 0; i4 < size4; i4++) {
            ((ss9) mt9VarI.a().d.get(i4)).C(mt9VarI, j, zmVar);
        }
        Trace.endSection();
        Trace.endSection();
        Trace.endSection();
    }

    public final void d(CaptureRequest captureRequest, long j) {
        Trace.beginSection("onCaptureFailed");
        this.l.S(iic.a);
        mt9 mt9VarI = i(captureRequest);
        b(mt9VarI, j, new mv4(mt9VarI, j));
        Trace.endSection();
    }

    public final void e(CaptureRequest captureRequest, int i) {
        Trace.beginSection("onCaptureProcessProgressed");
        mt9 mt9VarI = i(captureRequest);
        Trace.beginSection("InvokeInternalListeners");
        List list = this.e;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((ss9) list.get(i2)).s(mt9VarI, i);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = mt9VarI.a().d.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((ss9) mt9VarI.a().d.get(i3)).s(mt9VarI, i);
        }
        Trace.endSection();
        Trace.endSection();
    }

    public final void f(int i) {
        Trace.beginSection("onCaptureSequenceAborted");
        this.l.S(iic.a);
        this.f.B(this);
        if (a() != i) {
            String str = "onCaptureSequenceAborted was invoked on " + a() + ", but expected " + i + '!';
            this.j.getClass();
            Log.w("CXCP", str);
        }
        Trace.beginSection("InvokeInternalListeners");
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            mt9 mt9Var = (mt9) arrayList.get(i2);
            List list = this.e;
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ((ss9) list.get(i3)).l(mt9Var);
            }
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size3 = arrayList.size();
        for (int i4 = 0; i4 < size3; i4++) {
            mt9 mt9Var2 = (mt9) arrayList.get(i4);
            int size4 = mt9Var2.a().d.size();
            for (int i5 = 0; i5 < size4; i5++) {
                ((ss9) mt9Var2.a().d.get(i5)).l(mt9Var2);
            }
        }
        Trace.endSection();
        Trace.endSection();
    }

    public final void g(int i, long j) {
        Trace.beginSection("onCaptureSequenceCompleted");
        this.l.S(iic.a);
        this.f.B(this);
        if (a() != i) {
            String str = "onCaptureSequenceCompleted was invoked on " + a() + ", but expected " + i + '!';
            this.j.getClass();
            Log.w("CXCP", str);
        }
        Trace.beginSection("InvokeInternalListeners");
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            mt9 mt9Var = (mt9) arrayList.get(i2);
            List list = this.e;
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ((ss9) list.get(i3)).i(mt9Var, j);
            }
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size3 = arrayList.size();
        for (int i4 = 0; i4 < size3; i4++) {
            mt9 mt9Var2 = (mt9) arrayList.get(i4);
            int size4 = mt9Var2.a().d.size();
            for (int i5 = 0; i5 < size4; i5++) {
                ((ss9) mt9Var2.a().d.get(i5)).i(mt9Var2, j);
            }
        }
        Trace.endSection();
        Trace.endSection();
    }

    public final void h(CaptureRequest captureRequest, long j, long j2) {
        Trace.beginSection("onCaptureStarted");
        this.l.S(iic.a);
        mt9 mt9VarI = i(captureRequest);
        Trace.beginSection("InvokeInternalListeners");
        List list = this.e;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((ss9) list.get(i)).p(mt9VarI, j, j2);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = mt9VarI.a().d.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((ss9) mt9VarI.a().d.get(i2)).p(mt9VarI, j, j2);
        }
        Trace.endSection();
        Trace.endSection();
    }

    public final mt9 i(CaptureRequest captureRequest) {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (arrayList.get(i) == captureRequest) {
                return (mt9) this.d.get(i);
            }
        }
        omc.j("Failed to find CaptureRequest ", captureRequest, " in ", arrayList);
        return null;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j) {
        jnb jnbVar;
        Object obj;
        cameraCaptureSession.getClass();
        captureRequest.getClass();
        surface.getClass();
        Trace.beginSection("onCaptureBufferLost");
        lnb lnbVar = (lnb) this.g.get(surface);
        ArrayMap arrayMap = this.h;
        if (lnbVar == null) {
            fo8 fo8Var = (fo8) arrayMap.get(surface);
            lnb lnbVar2 = null;
            if (fo8Var != null) {
                int i = fo8Var.a;
                ArrayList arrayList = this.i.X;
                int size = arrayList.size();
                int i2 = 0;
                do {
                    if (i2 >= size) {
                        obj = null;
                        break;
                    } else {
                        obj = arrayList.get(i2);
                        i2++;
                    }
                } while (((jnb) obj).a != i);
                jnbVar = (jnb) obj;
            } else {
                jnbVar = null;
            }
            if (jnbVar != null) {
                kh1 kh1Var = jnbVar.j;
                if (kh1Var == null) {
                    rg6.l("stream");
                    throw null;
                }
                lnbVar2 = new lnb(kh1Var.a);
            }
            lnbVar = lnbVar2;
        }
        fo8 fo8Var2 = (fo8) arrayMap.get(surface);
        if (lnbVar == null) {
            StringBuilder sb = new StringBuilder("Unable to find the streamId for ");
            sb.append(surface);
            x21.o(sb, " on ", p95.a(j));
            return;
        }
        if (fo8Var2 == null) {
            StringBuilder sb2 = new StringBuilder("Unable to find the outputId for ");
            sb2.append(surface);
            x21.o(sb2, " on ", p95.a(j));
            return;
        }
        mt9 mt9VarI = i(captureRequest);
        Trace.beginSection("InvokeInternalListeners");
        List list = this.e;
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((ss9) list.get(i3)).getClass();
            mt9VarI.getClass();
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size3 = mt9VarI.a().d.size();
        for (int i4 = 0; i4 < size3; i4++) {
            ((ss9) mt9VarI.a().d.get(i4)).getClass();
        }
        Trace.endSection();
        Trace.beginSection("InvokeInternalListeners");
        int size4 = list.size();
        for (int i5 = 0; i5 < size4; i5++) {
            ((ss9) list.get(i5)).c(mt9VarI, j, lnbVar.a, fo8Var2.a);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size5 = mt9VarI.a().d.size();
        for (int i6 = 0; i6 < size5; i6++) {
            ((ss9) mt9VarI.a().d.get(i6)).c(mt9VarI, j, lnbVar.a, fo8Var2.a);
        }
        Trace.endSection();
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        cameraCaptureSession.getClass();
        captureRequest.getClass();
        totalCaptureResult.getClass();
        c(captureRequest, totalCaptureResult, totalCaptureResult.getFrameNumber());
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        cameraCaptureSession.getClass();
        captureRequest.getClass();
        captureFailure.getClass();
        Trace.beginSection("onCaptureFailed");
        this.l.S(iic.a);
        mt9 mt9VarI = i(captureRequest);
        b(mt9VarI, captureFailure.getFrameNumber(), new ek(mt9VarI, captureFailure));
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
        cameraCaptureSession.getClass();
        captureRequest.getClass();
        captureResult.getClass();
        Trace.beginSection("onCaptureProgressed");
        long frameNumber = captureResult.getFrameNumber();
        an anVar = new an(captureResult, this.a);
        mt9 mt9VarI = i(captureRequest);
        Trace.beginSection("InvokeInternalListeners");
        List list = this.e;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((ss9) list.get(i)).z(mt9VarI, frameNumber, anVar);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = mt9VarI.a().d.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((ss9) mt9VarI.a().d.get(i2)).z(mt9VarI, frameNumber, anVar);
        }
        Trace.endSection();
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i) {
        cameraCaptureSession.getClass();
        f(i);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i, long j) {
        cameraCaptureSession.getClass();
        g(i, j);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
        cameraCaptureSession.getClass();
        captureRequest.getClass();
        h(captureRequest, j2, j);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onReadoutStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
        cameraCaptureSession.getClass();
        captureRequest.getClass();
        Trace.beginSection("onReadoutStarted");
        mt9 mt9VarI = i(captureRequest);
        Trace.beginSection("InvokeInternalListeners");
        List list = this.e;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((ss9) list.get(i)).f(mt9VarI, j2, j);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = mt9VarI.a().d.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((ss9) mt9VarI.a().d.get(i2)).f(mt9VarI, j2, j);
        }
        Trace.endSection();
        Trace.endSection();
    }

    public final String toString() {
        return "Camera2CaptureSequence-" + this.k;
    }
}
