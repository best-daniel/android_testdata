package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import android.util.Log;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ha1 {
    public final f7c a;
    public final nb1 b;
    public final ub1 c;
    public final uf9 d;
    public final h9d e;
    public final Object f;
    public final LinkedHashSet g;

    public ha1(f7c f7cVar, nb1 nb1Var, ub1 ub1Var, uf9 uf9Var, h9d h9dVar, Context context) {
        f7cVar.getClass();
        nb1Var.getClass();
        ub1Var.getClass();
        uf9Var.getClass();
        this.a = f7cVar;
        this.b = nb1Var;
        this.c = ub1Var;
        this.d = uf9Var;
        this.e = h9dVar;
        this.f = new Object();
        this.g = new LinkedHashSet();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:101:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:106:0x0202  */
    /* JADX WARN: Code duplicated, block: B:107:0x020e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0211  */
    /* JADX WARN: Code duplicated, block: B:111:0x021b  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x01d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x012e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d7  */
    public final Object a(ge1 ge1Var, kf3 kf3Var) throws Exception {
        ga1 ga1Var;
        SessionConfiguration sessionConfigurationF;
        ge1 ge1Var2;
        gh ghVar;
        OutputConfiguration outputConfiguration;
        pb1 pb1Var;
        CaptureRequest.Builder builderCreateCaptureRequest;
        Integer num;
        Object key;
        Object value;
        CaptureRequest.Key key2;
        int i;
        ge1 ge1Var3 = ge1Var;
        if (kf3Var instanceof ga1) {
            ga1Var = (ga1) kf3Var;
            int i2 = ga1Var.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ga1Var.f = i2 - Integer.MIN_VALUE;
            } else {
                ga1Var = new ga1(this, kf3Var);
            }
        } else {
            ga1Var = new ga1(this, kf3Var);
        }
        Object objA = ga1Var.d;
        int i3 = ga1Var.f;
        nb1 nb1Var = this.b;
        zh3 zh3Var = zh3.a;
        if (i3 == 0) {
            mwc.g(objA);
            if (Build.VERSION.SDK_INT < 35) {
                return new t63(0);
            }
            String str = ge1Var3.a;
            ga1Var.a = ge1Var3;
            ga1Var.f = 1;
            objA = nb1Var.a(str, ga1Var);
            if (objA != zh3Var) {
            }
            return zh3Var;
        }
        if (i3 == 1) {
            ge1Var3 = ga1Var.a;
            mwc.g(objA);
        } else {
            if (i3 != 2) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            SessionConfiguration sessionConfiguration = ga1Var.c;
            ghVar = ga1Var.b;
            ge1Var2 = ga1Var.a;
            mwc.g(objA);
            sessionConfigurationF = sessionConfiguration;
        }
        pb1Var = (pb1) objA;
        if (pb1Var != null) {
            int i4 = ge1Var2.f;
            String str2 = pb1Var.b;
            rb1 rb1Var = pb1Var.c;
            try {
                builderCreateCaptureRequest = pb1Var.a.createCaptureRequest(i4);
            } catch (Exception e) {
                if (e instanceof CameraAccessException) {
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                    CameraAccessException cameraAccessException = (CameraAccessException) e;
                    int reason = cameraAccessException.getReason();
                    boolean z = true;
                    if (reason != 1) {
                        if (reason == 2) {
                            i = 6;
                        } else if (reason == 3) {
                            i = 0;
                        } else if (reason == 4) {
                            i = 1;
                        } else if (reason != 5) {
                            Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                            i = 11;
                        } else {
                            i = 2;
                        }
                        z = true;
                    } else {
                        i = 3;
                    }
                    rb1Var.a(str2, i, z);
                } else if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                    Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                    rb1Var.a(str2, 9, false);
                } else {
                    if (!(e instanceof IllegalStateException)) {
                        throw e;
                    }
                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                }
                builderCreateCaptureRequest = null;
            }
        } else {
            builderCreateCaptureRequest = null;
        }
        if (builderCreateCaptureRequest != null) {
            for (Map.Entry entry : ge1Var2.g.entrySet()) {
                key = entry.getKey();
                value = entry.getValue();
                if (key instanceof CaptureRequest.Key) {
                    key2 = (CaptureRequest.Key) key;
                } else {
                    key2 = null;
                }
                if (key2 != null) {
                    builderCreateCaptureRequest.set(key2, value);
                }
            }
            CaptureRequest captureRequestBuild = builderCreateCaptureRequest.build();
            captureRequestBuild.getClass();
            sessionConfigurationF.getClass();
            sessionConfigurationF.setSessionParameters(captureRequestBuild);
        }
        if (ghVar != null) {
            num = new Integer(ghVar.a(sessionConfigurationF).b);
        } else {
            num = null;
        }
        return num != null ? new t63(num.intValue()) : new t63(0);
        gh ghVar2 = (gh) objA;
        int i5 = ge1Var3.h;
        String str3 = ge1Var3.a;
        if (i5 == 0) {
            i5 = 0;
        } else if (i5 == 1) {
            i5 = 1;
        } else if (i5 == 2) {
            Log.i("CXCP", "Unsupported session mode: " + ((Object) g1f.d(ge1Var3.h)));
            return new t63(0);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = ge1Var3.b.iterator();
        while (it.hasNext()) {
            for (oo8 oo8Var : ((jh1) it.next()).a) {
                int i6 = oo8Var.b;
                String str4 = oo8Var.c;
                zn znVarI = gj4.i(null, Integer.valueOf(i6), gj4.C1, oo8Var.d, oo8Var.e, oo8Var.f, oo8Var.h, oo8Var.a, false, 0, !(str4 == null ? false : str4.equals(str3)) ? str4 : null, 1536);
                if (znVarI != null && (outputConfiguration = (OutputConfiguration) znVarI.l(yo9.a(OutputConfiguration.class))) != null) {
                    linkedHashSet.add(outputConfiguration);
                }
            }
        }
        sessionConfigurationF = hl.f(i5, jv2.v0(linkedHashSet));
        ga1Var.a = ge1Var3;
        ga1Var.b = ghVar2;
        ga1Var.c = sessionConfigurationF;
        ga1Var.f = 2;
        Object objB = nb1Var.b(str3, ga1Var);
        if (objB != zh3Var) {
            ge1Var2 = ge1Var3;
            ghVar = ghVar2;
            objA = objB;
            pb1Var = (pb1) objA;
            if (pb1Var != null) {
                int i7 = ge1Var2.f;
                String str5 = pb1Var.b;
                rb1 rb1Var2 = pb1Var.c;
                builderCreateCaptureRequest = pb1Var.a.createCaptureRequest(i7);
            } else {
                builderCreateCaptureRequest = null;
            }
            if (builderCreateCaptureRequest != null) {
                while (r2.hasNext()) {
                    key = entry.getKey();
                    value = entry.getValue();
                    if (key instanceof CaptureRequest.Key) {
                        key2 = (CaptureRequest.Key) key;
                    } else {
                        key2 = null;
                    }
                    if (key2 != null) {
                        builderCreateCaptureRequest.set(key2, value);
                    }
                }
                CaptureRequest captureRequestBuild2 = builderCreateCaptureRequest.build();
                captureRequestBuild2.getClass();
                sessionConfigurationF.getClass();
                sessionConfigurationF.setSessionParameters(captureRequestBuild2);
            }
            if (ghVar != null) {
                num = new Integer(ghVar.a(sessionConfigurationF).b);
            } else {
                num = null;
            }
            if (num != null) {
            }
        }
        return zh3Var;
    }
}
