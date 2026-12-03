package defpackage;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.camera2.compat.quirk.UltraWideFlashCaptureUnderexposureQuirk;
import com.caverock.androidsvg.a;
import com.caverock.androidsvg.b;
import com.pickle.client.R;
import com.pickle.client.app.MainActivity;
import java.math.BigInteger;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eda implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eda(the theVar, wf1 wf1Var) {
        this.a = 23;
        this.b = wf1Var;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0272 A[PHI: r4 r5
      0x0272: PHI (r4v15 int) = (r4v14 int), (r4v14 int), (r4v23 int), (r4v23 int) binds: [B:82:0x020c, B:83:0x020e, B:103:0x025a, B:106:0x0264] A[DONT_GENERATE, DONT_INLINE]
      0x0272: PHI (r5v4 int) = (r5v3 int), (r5v3 int), (r5v8 int), (r5v8 int) binds: [B:82:0x020c, B:83:0x020e, B:103:0x025a, B:106:0x0264] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:110:0x0276  */
    /* JADX WARN: Code duplicated, block: B:112:0x0280  */
    /* JADX WARN: Code duplicated, block: B:114:0x0290  */
    /* JADX WARN: Code duplicated, block: B:116:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:117:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:155:0x0386 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x0388 A[Catch: all -> 0x0397, LOOP:2: B:145:0x0346->B:156:0x0388, LOOP_END, TryCatch #4 {all -> 0x0397, blocks: (B:142:0x0332, B:145:0x0346, B:147:0x0359, B:149:0x0365, B:151:0x036f, B:153:0x037d, B:156:0x0388, B:157:0x038d), top: B:233:0x0332 }] */
    /* JADX WARN: Code duplicated, block: B:242:0x038d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    @Override // defpackage.ma5
    public final Object invoke() throws Throwable {
        boolean z;
        Throwable th;
        c96 c96Var;
        float f;
        float f2;
        q6a q6aVar;
        q6a q6aVar2;
        String str;
        float fMax;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                return ((kda) this.b).g();
            case 1:
                ((jn2) this.b).c.c();
                return iic.a;
            case 2:
                return (String) this.b;
            case 3:
                ija ijaVar = (ija) this.b;
                hp8 hp8Var = (hp8) ijf.d(ijaVar, ip8.a);
                ijaVar.P1 = hp8Var;
                ijaVar.Q1 = hp8Var != null ? hp8Var.a() : null;
                return iic.a;
            case 4:
                i13 i13Var = (i13) this.b;
                iic iicVar = iic.a;
                i13Var.S(iicVar);
                return iicVar;
            case 5:
                tqa tqaVar = (tqa) this.b;
                fdc fdcVar = tqaVar.e;
                tqaVar.f = fdcVar != null ? ((Number) fdcVar.l.getValue()).longValue() : 0L;
                return iic.a;
            case 6:
                return this.b;
            case 7:
                gva gvaVar = (gva) this.b;
                return Integer.valueOf(bqf.f(gvaVar, gvaVar.k));
            case 8:
                vwa vwaVar = (vwa) this.b;
                LinkedHashMap linkedHashMap = vwaVar.i;
                vwaVar.e = null;
                ekb ekbVar = vwaVar.m;
                if (ekbVar != null) {
                    ekbVar.cancel(null);
                }
                vwaVar.j.clear();
                for (lr8 lr8Var : jq7.n(linkedHashMap)) {
                    String str2 = (String) lr8Var.a;
                    fwa fwaVar = (fwa) lr8Var.b;
                    if (fwaVar.h == null) {
                        linkedHashMap.remove(str2);
                    } else {
                        fwaVar.i = false;
                    }
                }
                return iic.a;
            case 9:
                return Boolean.valueOf(((g8) this.b).g().f);
            case 10:
                t2b t2bVar = (t2b) this.b;
                y68 y68Var = t2bVar.c;
                if (((d8b) ((tbb) y68Var).getValue()).a == 9205357640488583168L || d8b.e(((d8b) ((tbb) y68Var).getValue()).a)) {
                    return null;
                }
                return t2bVar.a.b(((d8b) ((tbb) y68Var).getValue()).a);
            case 11:
                bcb bcbVar = (bcb) this.b;
                while (true) {
                    synchronized (bcbVar.g) {
                        try {
                            if (!bcbVar.c) {
                                bcbVar.c = true;
                                try {
                                    d78 d78Var = bcbVar.f;
                                    Object[] objArr = d78Var.a;
                                    int i = d78Var.c;
                                    for (?? r6 = z2; r6 < i; r6++) {
                                        try {
                                            acb acbVar = (acb) objArr[r6];
                                            r68 r68Var = acbVar.g;
                                            Function1 function1 = acbVar.a;
                                            Object[] objArr2 = r68Var.b;
                                            long[] jArr = r68Var.a;
                                            int length = jArr.length - 2;
                                            if (length >= 0) {
                                                ?? r12 = z2;
                                                while (true) {
                                                    long j = jArr[r12];
                                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i2 = 8;
                                                        int i3 = 8 - ((~(r12 - length)) >>> 31);
                                                        int i4 = 0;
                                                        while (i4 < i3) {
                                                            if ((j & 255) < 128) {
                                                                function1.invoke(objArr2[(r12 << 3) + i4]);
                                                            }
                                                            j >>= i2;
                                                            i4++;
                                                            i2 = i2;
                                                        }
                                                        if (i3 == i2) {
                                                            if (r12 != length) {
                                                                r12++;
                                                            }
                                                        }
                                                    } else if (r12 != length) {
                                                        r12++;
                                                    }
                                                }
                                            }
                                            r68Var.b();
                                            z2 = false;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            z = false;
                                            bcbVar.c = z;
                                            throw th;
                                        }
                                    }
                                    bcbVar.c = z2;
                                } catch (Throwable th3) {
                                    th = th3;
                                    z = z2;
                                }
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    if (!bcbVar.c()) {
                        return iic.a;
                    }
                    z2 = false;
                }
                break;
            case 12:
                View viewInflate = View.inflate((MainActivity) ((zw9) this.b).b, R.layout.splash_screen_view, null);
                viewInflate.getClass();
                return (ViewGroup) viewInflate;
            case 13:
                return (ww9) this.b;
            case 14:
                return Boolean.valueOf(((c89) this.b).c());
            case 15:
                double d = ((l77) this.b).read();
                if (d < 0.0d) {
                    d = 0.0d;
                }
                return Double.valueOf(d);
            case 16:
                dub dubVar = (dub) this.b;
                b56 b56Var = dubVar.a;
                vm8 vm8Var = dubVar.b;
                q21 q21VarM0 = b56Var.m0();
                try {
                    c96Var = new c96(new ae0().h(q21VarM0.v0()), 13);
                    try {
                        q21VarM0.close();
                        th = null;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    try {
                        q21VarM0.close();
                    } catch (Throwable th7) {
                        yqf.a(th6, th7);
                    }
                    th = th6;
                    c96Var = null;
                    break;
                }
                if (th != null) {
                    throw th;
                }
                o7a o7aVar = (o7a) c96Var.b;
                RectF rectFB = o7aVar.b();
                bub bubVar = rectFB != null ? new bub(rectFB.left, rectFB.top, rectFB.right, rectFB.bottom) : null;
                if (bubVar == null) {
                    if (o7aVar.a != null) {
                        f = o7aVar.a().d;
                        if (o7aVar.a != null) {
                            f2 = o7aVar.a().e;
                        } else {
                            oq3.n("SVG document is empty");
                        }
                    } else {
                        oq3.n("SVG document is empty");
                    }
                    return null;
                }
                f = bubVar.c - bubVar.a;
                f2 = bubVar.d - bubVar.b;
                b8b b8bVar = vm8Var.b;
                gaa gaaVar = vm8Var.c;
                if (rg6.d(b8bVar, b8b.c)) {
                    float fFloatValue = ((Number) dubVar.c.invoke(vm8Var.a)).floatValue();
                    if (f > 0.0f) {
                        f *= fFloatValue;
                    }
                    if (f2 > 0.0f) {
                        f2 *= fFloatValue;
                    }
                }
                int iO = f > 0.0f ? qr7.o(f) : 512;
                int iO2 = f2 > 0.0f ? qr7.o(f2) : 512;
                b8b b8bVar2 = vm8Var.b;
                pm7 pm7Var = v46.b;
                long jC = gmf.c(iO, iO2, b8bVar2, gaaVar, (b8b) jrf.c(vm8Var, pm7Var));
                int i5 = (int) (jC >> 32);
                int i6 = (int) (jC & 4294967295L);
                if (f <= 0.0f || f2 <= 0.0f) {
                    q6aVar = o7aVar.a;
                    if (q6aVar != null) {
                        q6aVar.r = ae0.v("100%");
                        q6aVar2 = o7aVar.a;
                        if (q6aVar2 != null) {
                            q6aVar2.s = ae0.v("100%");
                            str = (String) jrf.c(vm8Var, j5f.a);
                            if (str != null) {
                                n08 n08Var = new n08(28);
                                b bVar = new b(2);
                                a aVar = new a(str);
                                aVar.a0();
                                n08Var.b = bVar.e(aVar);
                                c96Var.c = n08Var;
                            }
                            return new zq3(new ju0(lue.e(new gub(o7aVar, (n08) c96Var.c, i5, i6))), true);
                        }
                        oq3.n("SVG document is empty");
                    } else {
                        oq3.n("SVG document is empty");
                    }
                } else {
                    b8b b8bVar3 = (b8b) jrf.c(vm8Var, pm7Var);
                    float f3 = i5 / f;
                    float f4 = i6 / f2;
                    int iOrdinal = gaaVar.ordinal();
                    if (iOrdinal == 0) {
                        fMax = Math.max(f3, f4);
                    } else if (iOrdinal == 1) {
                        fMax = Math.min(f3, f4);
                    } else {
                        x21.d();
                    }
                    k74 k74Var = b8bVar3.a;
                    if (k74Var instanceof i74) {
                        float f5 = ((i74) k74Var).a / f;
                        if (fMax > f5) {
                            fMax = f5;
                        }
                    }
                    k74 k74Var2 = b8bVar3.b;
                    if (k74Var2 instanceof i74) {
                        float f6 = ((i74) k74Var2).a / f2;
                        if (fMax > f6) {
                            fMax = f6;
                        }
                    }
                    i5 = (int) (fMax * f);
                    i6 = (int) (fMax * f2);
                    if (bubVar == null) {
                        float f7 = f - 0.0f;
                        float f8 = f2 - 0.0f;
                        q6a q6aVar3 = o7aVar.a;
                        if (q6aVar3 != null) {
                            q6aVar3.o = new p68(0.0f, 0.0f, f7, f8);
                            q6aVar = o7aVar.a;
                            if (q6aVar != null) {
                                q6aVar.r = ae0.v("100%");
                                q6aVar2 = o7aVar.a;
                                if (q6aVar2 != null) {
                                    q6aVar2.s = ae0.v("100%");
                                    str = (String) jrf.c(vm8Var, j5f.a);
                                    if (str != null) {
                                        n08 n08Var2 = new n08(28);
                                        b bVar2 = new b(2);
                                        a aVar2 = new a(str);
                                        aVar2.a0();
                                        n08Var2.b = bVar2.e(aVar2);
                                        c96Var.c = n08Var2;
                                    }
                                    return new zq3(new ju0(lue.e(new gub(o7aVar, (n08) c96Var.c, i5, i6))), true);
                                }
                                oq3.n("SVG document is empty");
                            } else {
                                oq3.n("SVG document is empty");
                            }
                        } else {
                            oq3.n("SVG document is empty");
                        }
                    } else {
                        q6aVar = o7aVar.a;
                        if (q6aVar != null) {
                            q6aVar.r = ae0.v("100%");
                            q6aVar2 = o7aVar.a;
                            if (q6aVar2 != null) {
                                q6aVar2.s = ae0.v("100%");
                                str = (String) jrf.c(vm8Var, j5f.a);
                                if (str != null) {
                                    n08 n08Var3 = new n08(28);
                                    b bVar3 = new b(2);
                                    a aVar3 = new a(str);
                                    aVar3.a0();
                                    n08Var3.b = bVar3.e(aVar3);
                                    c96Var.c = n08Var3;
                                }
                                return new zq3(new ju0(lue.e(new gub(o7aVar, (n08) c96Var.c, i5, i6))), true);
                            }
                            oq3.n("SVG document is empty");
                        } else {
                            oq3.n("SVG document is empty");
                        }
                    }
                }
                return null;
            case 17:
                ((oub) this.b).d();
                return Boolean.TRUE;
            case 18:
                i1c i1cVar = (i1c) this.b;
                i1cVar.S1 = null;
                gwe.d(i1cVar);
                v3f.e(i1cVar);
                pof.b(i1cVar);
                return Boolean.TRUE;
            case 19:
                PendingIntent actionIntent = ((RemoteAction) this.b).getActionIntent();
                if (Build.VERSION.SDK_INT >= 34) {
                    try {
                        actionIntent.send(ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle());
                    } catch (PendingIntent.CanceledException e) {
                        Log.e("TextClassification", "error sending pendingIntent: " + actionIntent + " error: " + e);
                    }
                    break;
                } else {
                    actionIntent.send();
                }
                return iic.a;
            case 20:
                f2c f2cVar = (f2c) this.b;
                return f2cVar.B1 ? z7f.b(f2cVar) : q1c.b;
            case 21:
                return new pa6(((ta6) this.b).c());
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                h6c h6cVar = (h6c) this.b;
                h6cVar.M1 = null;
                gwe.d(h6cVar);
                v3f.e(h6cVar);
                pof.b(h6cVar);
                return Boolean.TRUE;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                wf1 wf1Var = (wf1) this.b;
                HandlerThread handlerThread = new HandlerThread("CXCP-Camera-H", -3);
                handlerThread.start();
                wf1Var.a(uf1.c, new v6c(handlerThread, 0));
                return new Handler(handlerThread.getLooper());
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return (Executor) ((wr9) this.b).invoke();
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                v8c v8cVar = (v8c) this.b;
                v8cVar.c2.invoke(Boolean.valueOf(!v8cVar.b2));
                return iic.a;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return Boolean.valueOf(((mg1) ((ny7) this.b).a).a().a(UltraWideFlashCaptureUnderexposureQuirk.class));
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return Float.valueOf(((mbb) this.b).k());
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                cpc cpcVar = (cpc) this.b;
                return BigInteger.valueOf(cpcVar.a).shiftLeft(32).or(BigInteger.valueOf(cpcVar.b)).shiftLeft(32).or(BigInteger.valueOf(cpcVar.c));
            default:
                return (snc) ((tbb) ((tnc) this.b).c).getValue();
        }
    }

    public /* synthetic */ eda(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}
