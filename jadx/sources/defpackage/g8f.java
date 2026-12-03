package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g8f {
    public static final zv2 a;
    public static final float b;
    public static final zv2 c;
    public static final float d;
    public static final zv2 e;
    public static final float f;
    public static final zv2 g;
    public static final zv2 h;
    public static final zv2 i;

    static {
        zv2 zv2Var = zv2.g;
        a = zv2Var;
        b = 0.38f;
        c = zv2Var;
        d = 0.38f;
        e = zv2Var;
        f = 0.38f;
        g = zv2Var;
        zv2 zv2Var2 = zv2.X;
        h = zv2Var2;
        i = zv2Var2;
    }

    public static p67 a(wg7 wg7Var, String str) {
        brf.i(wg7Var, "Listener must not be null");
        brf.f(str, "Listener type must not be empty");
        return new p67(wg7Var, str);
    }

    public static final long b(float f2, long j) {
        return (Float.isNaN(f2) || f2 >= 1.0f) ? j : qv2.c(qv2.d(j) * f2, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        if (r2 == 26) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        if (r1.a == defpackage.ub2.a) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.za2 c(java.io.File r5, defpackage.yk5 r6) throws com.pickle.client.mirror.ChatMirrorStoreError {
        /*
            r6.getClass()
            r0 = 1
            za2 r1 = new za2     // Catch: java.lang.Throwable -> L14
            tb2 r2 = new tb2     // Catch: java.lang.Throwable -> L14
            zp r3 = d(r5)     // Catch: java.lang.Throwable -> L14
            r2.<init>(r3, r0, r6)     // Catch: java.lang.Throwable -> L14
            r3 = 0
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L14
            return r1
        L14:
            r1 = move-exception
            xub r2 = defpackage.p92.a
            boolean r2 = r1 instanceof com.pickle.client.mirror.ChatMirrorStoreError
            if (r2 == 0) goto L25
            r2 = r1
            com.pickle.client.mirror.ChatMirrorStoreError r2 = (com.pickle.client.mirror.ChatMirrorStoreError) r2
            ub2 r2 = r2.a
            ub2 r3 = defpackage.ub2.a
            if (r2 != r3) goto L74
            goto L5b
        L25:
            boolean r2 = r1 instanceof java.lang.RuntimeException
            r3 = 0
            if (r2 != 0) goto L2b
            goto L4b
        L2b:
            java.lang.String r2 = r1.getMessage()
            if (r2 != 0) goto L32
            goto L4b
        L32:
            kp9 r4 = defpackage.p92.b
            wq7 r2 = defpackage.kp9.a(r4, r2)
            if (r2 != 0) goto L3b
            goto L4b
        L3b:
            java.util.List r2 = r2.a()
            uq7 r2 = (defpackage.uq7) r2
            java.lang.Object r2 = r2.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Integer r3 = defpackage.zob.w(r2)
        L4b:
            if (r3 == 0) goto L74
            int r2 = r3.intValue()
            r2 = r2 & 255(0xff, float:3.57E-43)
            r3 = 11
            if (r2 == r3) goto L5b
            r3 = 26
            if (r2 != r3) goto L74
        L5b:
            boolean r1 = r5.exists()
            if (r1 != 0) goto L62
            goto L65
        L62:
            defpackage.sz4.h(r5)
        L65:
            za2 r1 = new za2
            tb2 r2 = new tb2
            zp r5 = d(r5)
            r2.<init>(r5, r0, r6)
            r1.<init>(r2, r0)
            return r1
        L74:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g8f.c(java.io.File, yk5):za2");
    }

    public static zp d(File file) {
        file.mkdirs();
        xub xubVar = p92.a;
        String absolutePath = sz4.m(file, "db.sqlite").getAbsolutePath();
        absolutePath.getClass();
        zp zpVar = new zp(absolutePath, true);
        try {
            p92.a((vlb) zpVar.c);
            return zpVar;
        } catch (Throwable th) {
            zpVar.b();
            throw th;
        }
    }
}
