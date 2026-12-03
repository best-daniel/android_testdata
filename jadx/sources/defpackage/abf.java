package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.pickle.client.interpreter.compile.UiDefinitionCompileError;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class abf {
    public static final boolean[] a = new boolean[3];

    public static int a(wh8 wh8Var, boolean z) {
        int i = wh8Var.b;
        int i2 = wh8Var.c;
        int i3 = z ? i2 : i;
        if (!z) {
            i = i2;
        }
        byte[][] bArr = (byte[][]) wh8Var.d;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            byte b = -1;
            int i6 = 0;
            for (int i7 = 0; i7 < i; i7++) {
                byte b2 = z ? bArr[i5][i7] : bArr[i7][i5];
                if (b2 == b) {
                    i6++;
                } else {
                    if (i6 >= 5) {
                        i4 += i6 - 2;
                    }
                    i6 = 1;
                    b = b2;
                }
            }
            if (i6 >= 5) {
                i4 = (i6 - 2) + i4;
            }
        }
        return i4;
    }

    public static void b() {
        frf.e("Not in application's main thread", e());
    }

    public static void c(ad3 ad3Var, s47 s47Var, zc3 zc3Var) {
        zc3Var.o = -1;
        mc3 mc3Var = zc3Var.L;
        int[] iArr = zc3Var.o0;
        mc3 mc3Var2 = zc3Var.K;
        mc3 mc3Var3 = zc3Var.I;
        mc3 mc3Var4 = zc3Var.J;
        mc3 mc3Var5 = zc3Var.H;
        zc3Var.p = -1;
        int[] iArr2 = ad3Var.o0;
        if (iArr2[0] != 2 && iArr[0] == 4) {
            int i = mc3Var5.g;
            int iO = ad3Var.o() - mc3Var4.g;
            mc3Var5.i = s47Var.k(mc3Var5);
            mc3Var4.i = s47Var.k(mc3Var4);
            s47Var.d(mc3Var5.i, i);
            s47Var.d(mc3Var4.i, iO);
            zc3Var.o = 2;
            zc3Var.X = i;
            int i2 = iO - i;
            zc3Var.T = i2;
            int i3 = zc3Var.a0;
            if (i2 < i3) {
                zc3Var.T = i3;
            }
        }
        if (iArr2[1] == 2 || iArr[1] != 4) {
            return;
        }
        int i4 = mc3Var3.g;
        int i5 = ad3Var.i() - mc3Var2.g;
        mc3Var3.i = s47Var.k(mc3Var3);
        mc3Var2.i = s47Var.k(mc3Var2);
        s47Var.d(mc3Var3.i, i4);
        s47Var.d(mc3Var2.i, i5);
        if (zc3Var.Z > 0 || zc3Var.f0 == 8) {
            sgb sgbVarK = s47Var.k(mc3Var);
            mc3Var.i = sgbVarK;
            s47Var.d(sgbVarK, zc3Var.Z + i4);
        }
        zc3Var.p = 2;
        zc3Var.Y = i4;
        int i6 = i5 - i4;
        zc3Var.U = i6;
        int i7 = zc3Var.b0;
        if (i6 < i7) {
            zc3Var.U = i7;
        }
    }

    public static final boolean d(int i, int i2) {
        return (i & i2) == i2;
    }

    public static boolean e() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static b f(b bVar, b bVar2, String str) throws UiDefinitionCompileError {
        bVar2.getClass();
        str.getClass();
        if (bVar == null) {
            return bVar2;
        }
        c cVarJ = frf.j(bVar);
        c cVarJ2 = frf.j(bVar2);
        if (cVarJ == null || cVarJ2 == null) {
            throw new UiDefinitionCompileError("chunks disagree at ".concat(str));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(cVarJ);
        for (Map.Entry entry : cVarJ2.a.entrySet()) {
            String str2 = (String) entry.getKey();
            b bVar3 = (b) entry.getValue();
            linkedHashMap.put(str2, f((b) linkedHashMap.get(str2), bVar3, str + "." + str2));
        }
        return new c(linkedHashMap);
    }

    public static c g(v04 v04Var, nz3 nz3Var) throws UiDefinitionCompileError {
        v04Var.getClass();
        nz3Var.getClass();
        byte[] bArr = (byte[]) nz3Var.b.get(v04Var.b);
        c cVarJ = null;
        if (bArr != null) {
            try {
                cVarJ = frf.j(ym6.d.e(new String(bArr, zq1.a)));
            } catch (SerializationException unused) {
            }
        }
        if (cVarJ != null) {
            return cVarJ;
        }
        throw new UiDefinitionCompileError(oe9.m("chunk ", v04Var.a, ": not a JSON object"));
    }

    public static void h(Runnable runnable) {
        if (e()) {
            runnable.run();
        } else {
            frf.e("Unable to post to main thread", new Handler(Looper.getMainLooper()).post(runnable));
        }
    }
}
