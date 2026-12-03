package defpackage;

import androidx.compose.runtime.Composer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cnc {
    public static final long a = dd3.b(0, 0, 0, 0, 5);
    public static final /* synthetic */ int b = 0;

    public static final o8b a(se3 se3Var, Composer composer) {
        Object obj;
        Object obj2;
        boolean zD = rg6.d(se3Var, re3.d);
        qc5 qc5Var = (qc5) composer;
        boolean zH = qc5Var.h(zD);
        Object objS = qc5Var.S();
        if (zH || objS == s43.a) {
            if (zD) {
                obj = o8b.a;
            } else {
                fd3 fd3Var = new fd3();
                fd3Var.b = a;
                fd3Var.c = new ArrayList();
                obj = fd3Var;
            }
            Object obj3 = obj;
            qc5Var.o0(obj3);
            obj2 = obj3;
        }
        obj2 = objS;
        return (o8b) obj2;
    }

    public static final long b(long j) {
        int iO = qr7.o(Float.intBitsToFloat((int) (j >> 32)));
        return (((long) qr7.o(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L) | (((long) iO) << 32);
    }

    public static void c(String str) {
        throw new IllegalArgumentException(ch0.j("Unsupported type: ", str, ". ", oe9.m("If you wish to display this ", str, ", use androidx.compose.foundation.Image.")));
    }
}
