package defpackage;

import kotlin.UByteArray;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class aa9 {
    public static final go7 a;

    static {
        go7 go7Var = new go7();
        go7Var.put(yo9.a(String.class), lob.a);
        go7Var.put(yo9.a(Character.TYPE), hq1.a);
        go7Var.put(yo9.a(char[].class), vp1.c);
        go7Var.put(yo9.a(Double.TYPE), da4.a);
        go7Var.put(yo9.a(double[].class), x94.c);
        go7Var.put(yo9.a(Float.TYPE), q25.a);
        go7Var.put(yo9.a(float[].class), n25.c);
        go7Var.put(yo9.a(Long.TYPE), gl7.a);
        go7Var.put(yo9.a(long[].class), nk7.c);
        go7Var.put(yo9.a(ngc.class), rgc.a);
        go7Var.put(yo9.a(Integer.TYPE), va6.a);
        go7Var.put(yo9.a(int[].class), ja6.c);
        go7Var.put(yo9.a(igc.class), mgc.a);
        go7Var.put(yo9.a(Short.TYPE), l5b.a);
        go7Var.put(yo9.a(short[].class), k5b.c);
        go7Var.put(yo9.a(ygc.class), chc.a);
        go7Var.put(yo9.a(Byte.TYPE), m41.a);
        go7Var.put(yo9.a(byte[].class), a41.c);
        go7Var.put(yo9.a(egc.class), hgc.a);
        go7Var.put(yo9.a(Boolean.TYPE), cx0.a);
        go7Var.put(yo9.a(boolean[].class), bx0.c);
        go7Var.put(yo9.a(iic.class), kic.b);
        go7Var.put(yo9.a(Void.class), qf8.a);
        try {
            ms2 ms2VarA = yo9.a(ye4.class);
            uue uueVar = ye4.b;
            go7Var.put(ms2VarA, cf4.a);
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        try {
            go7Var.put(yo9.a(ogc.class), qgc.c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused2) {
        }
        try {
            go7Var.put(yo9.a(jgc.class), lgc.c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused3) {
        }
        try {
            go7Var.put(yo9.a(zgc.class), bhc.c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused4) {
        }
        try {
            go7Var.put(yo9.a(UByteArray.class), ggc.c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused5) {
        }
        try {
            go7Var.put(yo9.a(gnc.class), hnc.a);
        } catch (ClassNotFoundException | NoClassDefFoundError unused6) {
        }
        try {
            ms2 ms2VarA2 = yo9.a(ca6.class);
            ca6 ca6Var = ca6.c;
            go7Var.put(ms2VarA2, fa6.a);
        } catch (ClassNotFoundException | NoClassDefFoundError unused7) {
        }
        a = go7Var.b();
    }

    public static final void a(String str) {
        for (KSerializer kSerializer : (io7) a.values()) {
            if (str.equals(kSerializer.getDescriptor().b())) {
                StringBuilder sbR = hh3.r("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name ", str, " there already exists ");
                sbR.append(yo9.a(kSerializer.getClass()).g());
                sbR.append(".\n                Please refer to SerialDescriptor documentation for additional information.\n            ");
                oq3.n(tob.e(sbR.toString()));
                return;
            }
        }
    }
}
