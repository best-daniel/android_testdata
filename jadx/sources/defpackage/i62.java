package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i62 implements Function1 {
    public final /* synthetic */ int a;

    public /* synthetic */ i62(int i) {
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:174:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:177:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:180:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:183:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:186:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:189:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:192:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:195:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:196:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:199:0x0416  */
    /* JADX WARN: Code duplicated, block: B:202:0x0420  */
    /* JADX WARN: Code duplicated, block: B:299:0x039e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x0365 A[SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v7 java.lang.Object, still in use, count: 2, list:
          (r5v7 java.lang.Object) from 0x0399: PHI (r5 I:??) = (r5v3 java.lang.Object), (r5v7 java.lang.Object) binds: [B:168:0x0398, B:305:0x0399] A[DONT_GENERATE, DONT_INLINE]
          (r5v7 java.lang.Object) from 0x038d: CHECK_CAST (zo2) (r5v7 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r31) {
        /*
            Method dump skipped, instruction units count: 1496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i62.invoke(java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ i62(tb2 tb2Var, int i) {
        this.a = i;
    }
}
