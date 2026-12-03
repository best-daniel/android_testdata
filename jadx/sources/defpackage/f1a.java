package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f1a extends utb implements bb5 {
    public final /* synthetic */ y68 A1;
    public final /* synthetic */ y68 B1;
    public final /* synthetic */ yr X;
    public final /* synthetic */ y68 Y;
    public final /* synthetic */ y68 Z;
    public fha a;
    public int b;
    public int c;
    public final /* synthetic */ SnapshotStateList d;
    public final /* synthetic */ List e;
    public final /* synthetic */ yr f;
    public final /* synthetic */ lha g;
    public final /* synthetic */ y68 y1;
    public final /* synthetic */ y68 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1a(SnapshotStateList snapshotStateList, List list, yr yrVar, lha lhaVar, yr yrVar2, y68 y68Var, y68 y68Var2, y68 y68Var3, y68 y68Var4, y68 y68Var5, y68 y68Var6, jf3 jf3Var) {
        super(2, jf3Var);
        this.d = snapshotStateList;
        this.e = list;
        this.f = yrVar;
        this.g = lhaVar;
        this.X = yrVar2;
        this.Y = y68Var;
        this.Z = y68Var2;
        this.y1 = y68Var3;
        this.z1 = y68Var4;
        this.A1 = y68Var5;
        this.B1 = y68Var6;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new f1a(this.d, this.e, this.f, this.g, this.X, this.Y, this.Z, this.y1, this.z1, this.A1, this.B1, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((f1a) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code duplicated, block: B:129:0x02dc A[Catch: all -> 0x043e, TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x043e, blocks: (B:100:0x0235, B:129:0x02dc, B:132:0x02e4, B:148:0x034f, B:153:0x0369), top: B:252:0x0235 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x02e4 A[Catch: all -> 0x043e, TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x043e, blocks: (B:100:0x0235, B:129:0x02dc, B:132:0x02e4, B:148:0x034f, B:153:0x0369), top: B:252:0x0235 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0301 A[Catch: all -> 0x0290, TRY_ENTER, TryCatch #0 {all -> 0x0290, blocks: (B:102:0x023b, B:104:0x0241, B:106:0x0256, B:118:0x0298, B:109:0x0268, B:110:0x026c, B:112:0x0276, B:119:0x029c, B:121:0x02a9, B:123:0x02af, B:135:0x0301, B:145:0x0347, B:138:0x0317, B:139:0x031b, B:141:0x0325, B:150:0x0365), top: B:234:0x023b }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0312 A[PHI: r4 r6
      0x0312: PHI (r4v19 zh3) = (r4v6 zh3), (r4v12 zh3) binds: [B:136:0x0310, B:287:0x0312] A[DONT_GENERATE, DONT_INLINE]
      0x0312: PHI (r6v17 java.util.List) = (r6v11 java.util.List), (r6v13 java.util.List) binds: [B:136:0x0310, B:287:0x0312] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:138:0x0317 A[Catch: all -> 0x0290, TryCatch #0 {all -> 0x0290, blocks: (B:102:0x023b, B:104:0x0241, B:106:0x0256, B:118:0x0298, B:109:0x0268, B:110:0x026c, B:112:0x0276, B:119:0x029c, B:121:0x02a9, B:123:0x02af, B:135:0x0301, B:145:0x0347, B:138:0x0317, B:139:0x031b, B:141:0x0325, B:150:0x0365), top: B:234:0x023b }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0325 A[Catch: all -> 0x0290, TryCatch #0 {all -> 0x0290, blocks: (B:102:0x023b, B:104:0x0241, B:106:0x0256, B:118:0x0298, B:109:0x0268, B:110:0x026c, B:112:0x0276, B:119:0x029c, B:121:0x02a9, B:123:0x02af, B:135:0x0301, B:145:0x0347, B:138:0x0317, B:139:0x031b, B:141:0x0325, B:150:0x0365), top: B:234:0x023b }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0342 A[LOOP:12: B:139:0x031b->B:144:0x0342, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:150:0x0365 A[Catch: all -> 0x0290, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0290, blocks: (B:102:0x023b, B:104:0x0241, B:106:0x0256, B:118:0x0298, B:109:0x0268, B:110:0x026c, B:112:0x0276, B:119:0x029c, B:121:0x02a9, B:123:0x02af, B:135:0x0301, B:145:0x0347, B:138:0x0317, B:139:0x031b, B:141:0x0325, B:150:0x0365), top: B:234:0x023b }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0368  */
    /* JADX WARN: Code duplicated, block: B:162:0x039f A[Catch: all -> 0x03c6, TryCatch #3 {all -> 0x03c6, blocks: (B:160:0x038f, B:162:0x039f, B:167:0x03ca, B:166:0x03c8), top: B:239:0x038f }] */
    /* JADX WARN: Code duplicated, block: B:166:0x03c8 A[Catch: all -> 0x03c6, TryCatch #3 {all -> 0x03c6, blocks: (B:160:0x038f, B:162:0x039f, B:167:0x03ca, B:166:0x03c8), top: B:239:0x038f }] */
    /* JADX WARN: Code duplicated, block: B:170:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:173:0x0408 A[Catch: all -> 0x040c, TryCatch #9 {all -> 0x040c, blocks: (B:212:0x04ab, B:171:0x03f1, B:173:0x0408, B:176:0x040f), top: B:241:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x0445  */
    /* JADX WARN: Code duplicated, block: B:195:0x0451 A[Catch: all -> 0x045c, TryCatch #8 {all -> 0x045c, blocks: (B:193:0x044b, B:195:0x0451, B:197:0x0459, B:201:0x045f, B:204:0x046f, B:206:0x0476, B:208:0x0486), top: B:248:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:197:0x0459 A[Catch: all -> 0x045c, TryCatch #8 {all -> 0x045c, blocks: (B:193:0x044b, B:195:0x0451, B:197:0x0459, B:201:0x045f, B:204:0x046f, B:206:0x0476, B:208:0x0486), top: B:248:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:200:0x045e  */
    /* JADX WARN: Code duplicated, block: B:203:0x046d  */
    /* JADX WARN: Code duplicated, block: B:204:0x046f A[Catch: all -> 0x045c, TryCatch #8 {all -> 0x045c, blocks: (B:193:0x044b, B:195:0x0451, B:197:0x0459, B:201:0x045f, B:204:0x046f, B:206:0x0476, B:208:0x0486), top: B:248:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:206:0x0476 A[Catch: all -> 0x045c, TryCatch #8 {all -> 0x045c, blocks: (B:193:0x044b, B:195:0x0451, B:197:0x0459, B:201:0x045f, B:204:0x046f, B:206:0x0476, B:208:0x0486), top: B:248:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:218:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:223:0x04ea A[LOOP:13: B:205:0x0474->B:223:0x04ea, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:227:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:232:0x0514  */
    /* JADX WARN: Code duplicated, block: B:285:0x033b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x0312 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x04ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x0486 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r17v17 java.lang.Object, still in use, count: 2, list:
          (r17v17 java.lang.Object) from 0x0098: PHI (r17 I:??) = (r17v15 java.lang.Object), (r17v17 java.lang.Object) binds: [B:40:0x0096, B:261:0x0098] A[DONT_GENERATE, DONT_INLINE]
          (r17v17 java.lang.Object) from 0x007f: CHECK_CAST (fha) (r17v17 java.lang.Object)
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
    @Override // defpackage.rp0
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instruction units count: 1322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f1a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
