package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.RectF;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cub {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final Object b = new Object();

    /* JADX WARN: Code duplicated, block: B:47:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e8  */
    public static fub a(Context context, String str) {
        Object ev9Var;
        long j;
        long j2;
        long jFloatToRawIntBits;
        long jFloatToRawIntBits2;
        q6a q6aVar;
        q6a q6aVar2;
        q6a q6aVar3;
        context.getClass();
        str.getClass();
        ConcurrentHashMap concurrentHashMap = a;
        Object obj = concurrentHashMap.get(str);
        fub fubVar = null;
        if (obj != null) {
            if (obj instanceof fub) {
                return (fub) obj;
            }
            return null;
        }
        try {
            AssetManager assets = context.getApplicationContext().getAssets();
            ae0 ae0Var = new ae0();
            InputStream inputStreamOpen = assets.open(str);
            try {
                ev9Var = ae0Var.h(inputStreamOpen);
                try {
                    inputStreamOpen.close();
                } catch (IOException unused) {
                }
            } catch (Throwable th) {
                try {
                    inputStreamOpen.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        } catch (Throwable th2) {
            ev9Var = new ev9(th2);
        }
        if (ev9Var instanceof ev9) {
            ev9Var = null;
        }
        o7a o7aVar = (o7a) ev9Var;
        if (o7aVar != null) {
            if (o7aVar.a == null) {
                oq3.n("SVG document is empty");
                return null;
            }
            float f = o7aVar.a().d;
            if (o7aVar.a == null) {
                oq3.n("SVG document is empty");
                return null;
            }
            float f2 = o7aVar.a().e;
            RectF rectFB = o7aVar.b();
            if (f <= 0.0f || f2 <= 0.0f) {
                j = 4294967295L;
                if (rectFB == null || rectFB.width() <= 0.0f || rectFB.height() <= 0.0f) {
                    j2 = 9205357640488583168L;
                } else {
                    float fWidth = rectFB.width();
                    float fHeight = rectFB.height();
                    jFloatToRawIntBits = Float.floatToRawIntBits(fWidth);
                    jFloatToRawIntBits2 = Float.floatToRawIntBits(fHeight);
                }
                if (rectFB == null && f > 0.0f && f2 > 0.0f) {
                    q6aVar3 = o7aVar.a;
                    if (q6aVar3 != null) {
                        oq3.n("SVG document is empty");
                        return null;
                    }
                    q6aVar3.o = new p68(0.0f, 0.0f, f, f2);
                }
                q6aVar = o7aVar.a;
                if (q6aVar != null) {
                    oq3.n("SVG document is empty");
                    return null;
                }
                q6aVar.r = ae0.v("100%");
                q6aVar2 = o7aVar.a;
                if (q6aVar2 != null) {
                    oq3.n("SVG document is empty");
                    return null;
                }
                q6aVar2.s = ae0.v("100%");
                fubVar = new fub(o7aVar, j2);
            } else {
                jFloatToRawIntBits = Float.floatToRawIntBits(f);
                j = 4294967295L;
                jFloatToRawIntBits2 = Float.floatToRawIntBits(f2);
            }
            j2 = (jFloatToRawIntBits2 & j) | (jFloatToRawIntBits << 32);
            if (rectFB == null) {
                q6aVar3 = o7aVar.a;
                if (q6aVar3 != null) {
                    oq3.n("SVG document is empty");
                    return null;
                }
                q6aVar3.o = new p68(0.0f, 0.0f, f, f2);
            }
            q6aVar = o7aVar.a;
            if (q6aVar != null) {
                oq3.n("SVG document is empty");
                return null;
            }
            q6aVar.r = ae0.v("100%");
            q6aVar2 = o7aVar.a;
            if (q6aVar2 != null) {
                oq3.n("SVG document is empty");
                return null;
            }
            q6aVar2.s = ae0.v("100%");
            fubVar = new fub(o7aVar, j2);
        }
        concurrentHashMap.put(str, fubVar == null ? b : fubVar);
        return fubVar;
    }
}
