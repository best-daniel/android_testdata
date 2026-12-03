package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.common.ParserException;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bpf {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};
    public static ykb d;

    public static kbb a(boolean z, Composer composer) {
        qc5 qc5Var = (qc5) composer;
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        if (objS == j48Var) {
            objS = j.a(System.nanoTime() / 1.0E9d);
            qc5Var.o0(objS);
        }
        kbb kbbVar = (kbb) objS;
        Boolean boolValueOf = Boolean.valueOf(z);
        boolean zH = qc5Var.h(z);
        Object objS2 = qc5Var.S();
        if (zH || objS2 == j48Var) {
            objS2 = new lj1(z, kbbVar, null, 11);
            qc5Var.o0(objS2);
        }
        xze.f((bb5) objS2, qc5Var, boolValueOf);
        return kbbVar;
    }

    public static d3d b(m0 m0Var) {
        f3d f3dVar = (f3d) y2d.b.get(m0Var);
        d3d d3dVarD = f3dVar == null ? null : f3dVar.d();
        if (d3dVarD == null) {
            f3d f3dVar2 = (f3d) c4a.b.get(m0Var);
            d3dVarD = f3dVar2 == null ? null : f3dVar2.d();
        }
        if (d3dVarD == null) {
            f3d f3dVar3 = (f3d) j0c.b.get(m0Var);
            d3dVarD = f3dVar3 == null ? null : f3dVar3.d();
        }
        if (d3dVarD == null) {
            f3d f3dVar4 = (f3d) s.a.get(m0Var);
            d3dVarD = f3dVar4 == null ? null : f3dVar4.d();
        }
        if (d3dVarD == null) {
            d3dVarD = xg4.d(m0Var);
        }
        if (d3dVarD != null) {
            return d3dVarD;
        }
        f3d f3dVar5 = (f3d) ic5.b.get(m0Var);
        if (f3dVar5 == null) {
            return null;
        }
        return f3dVar5.d();
    }

    public static zq c(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!omf.f(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw ParserException.a(null, "Couldn't find xmp metadata");
        }
        f45 f45Var = b66.b;
        up9 up9VarD = up9.e;
        long j = -9223372036854775807L;
        loop0: do {
            xmlPullParserNewPullParser.next();
            if (omf.f(xmlPullParserNewPullParser, "rdf:Description")) {
                int i = 0;
                for (int i2 = 0; i2 < 4; i2++) {
                    String strB = omf.b(xmlPullParserNewPullParser, a[i2]);
                    if (strB != null) {
                        if (Integer.parseInt(strB) != 1) {
                            break loop0;
                        }
                        int i3 = 0;
                        while (true) {
                            if (i3 < 4) {
                                String strB2 = omf.b(xmlPullParserNewPullParser, b[i3]);
                                if (strB2 != null) {
                                    j = Long.parseLong(strB2);
                                    if (j != -1) {
                                        break;
                                    }
                                    break;
                                }
                                i3++;
                            }
                            j = -9223372036854775807L;
                            break;
                        }
                        while (true) {
                            if (i >= 2) {
                                f45 f45Var2 = b66.b;
                                up9VarD = up9.e;
                                break;
                            }
                            String strB3 = omf.b(xmlPullParserNewPullParser, c[i]);
                            if (strB3 != null) {
                                up9VarD = b66.v(new k28(0L, "image/jpeg", 0L), new k28(Long.parseLong(strB3), "video/mp4", 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
                return null;
            }
            if (omf.f(xmlPullParserNewPullParser, "Container:Directory")) {
                up9VarD = d(xmlPullParserNewPullParser, "Container", "Item");
            } else if (omf.f(xmlPullParserNewPullParser, "GContainer:Directory")) {
                up9VarD = d(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!omf.e(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (up9VarD.isEmpty()) {
            break loop0;
        }
        return new zq(j, up9VarD, 3);
        return null;
    }

    public static up9 d(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        x56 x56VarO = b66.o();
        String strConcat = str.concat(":Item");
        String strConcat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (omf.f(xmlPullParser, strConcat)) {
                String strConcat3 = str2.concat(":Mime");
                String strConcat4 = str2.concat(":Semantic");
                String strConcat5 = str2.concat(":Length");
                String strConcat6 = str2.concat(":Padding");
                String strB = omf.b(xmlPullParser, strConcat3);
                String strB2 = omf.b(xmlPullParser, strConcat4);
                String strB3 = omf.b(xmlPullParser, strConcat5);
                String strB4 = omf.b(xmlPullParser, strConcat6);
                if (strB == null || strB2 == null) {
                    return up9.e;
                }
                x56VarO.b(new k28(strB3 != null ? Long.parseLong(strB3) : 0L, strB, strB4 != null ? Long.parseLong(strB4) : 0L));
            }
        } while (!omf.e(xmlPullParser, strConcat2));
        return x56VarO.g();
    }

    public static boolean e(Composer composer) {
        Object obj;
        qc5 qc5Var = (qc5) composer;
        Context applicationContext = ((Context) qc5Var.k(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
        boolean zG = qc5Var.g(applicationContext);
        Object objS = qc5Var.S();
        if (zG || objS == s43.a) {
            obj = objS;
            applicationContext.getClass();
            ykb ykbVar = d;
            Object obj2 = ykbVar;
            if (ykbVar == null) {
                ContentResolver contentResolver = applicationContext.getContentResolver();
                contentResolver.getClass();
                y68 y68VarF = j.f(Boolean.valueOf(Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) == 0.0f));
                contentResolver.registerContentObserver(Settings.Global.getUriFor("animator_duration_scale"), false, new cx8(y68VarF, contentResolver, new Handler(Looper.getMainLooper())));
                d = y68VarF;
                obj2 = y68VarF;
            }
            Object obj3 = obj2;
            qc5Var.o0(obj3);
            obj = obj3;
        }
        obj = objS;
        return ((Boolean) ((ykb) obj).getValue()).booleanValue();
    }

    public static dx8 f(r28 r28Var, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        pc6 pc6Var = (pc6) qc5Var.k(sd6.a);
        return new dx8(pc6Var.d, e(qc5Var), r28Var != null ? r28Var.b() : true);
    }

    public static int g(Object obj) {
        return (int) (((long) Integer.rotateLeft((int) (((long) (obj == null ? 0 : obj.hashCode())) * (-862048943)), 15)) * 461845907);
    }
}
