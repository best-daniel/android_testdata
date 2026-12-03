package defpackage;

import androidx.concurrent.futures.b;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fd1 extends utb implements bb5 {
    public Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public Object e;
    public Object f;
    public /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd1(er9 er9Var, String str, int i, pq9 pq9Var, String str2, int i2, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 5;
        this.f = er9Var;
        this.g = str;
        this.c = i;
        this.X = pq9Var;
        this.Y = str2;
        this.d = i2;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.Y;
        switch (i) {
            case 0:
                return new fd1((b) this.f, jf3Var, (lkc) this.g, this.c, (hd1) obj2);
            case 1:
                return new fd1((g23) this.g, (List) this.X, (g9c) obj2, jf3Var, 1);
            case 2:
                fd1 fd1Var = new fd1((lo2) this.X, (jq2) obj2, this.d, jf3Var);
                fd1Var.g = obj;
                return fd1Var;
            case 3:
                return new fd1((eq2) this.g, (jq2) this.X, (oo9) obj2, jf3Var, 3);
            case 4:
                fd1 fd1Var2 = new fd1((kl5) this.X, (ol5) obj2, jf3Var);
                fd1Var2.g = obj;
                return fd1Var2;
            default:
                return new fd1((er9) this.f, (String) this.g, this.c, (pq9) this.X, (String) obj2, this.d, jf3Var);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        xh3 xh3Var = (xh3) obj;
        jf3 jf3Var = (jf3) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((fd1) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:184|185|263|186|(1:188)(1:189)|195|298) */
    /* JADX WARN: Code duplicated, block: B:121:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:123:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:131:0x020d  */
    /* JADX WARN: Code duplicated, block: B:133:0x0211  */
    /* JADX WARN: Code duplicated, block: B:136:0x0217  */
    /* JADX WARN: Code duplicated, block: B:137:0x021b  */
    /* JADX WARN: Code duplicated, block: B:138:0x021d  */
    /* JADX WARN: Code duplicated, block: B:142:0x0225  */
    /* JADX WARN: Code duplicated, block: B:184:0x02c5 A[Catch: Exception -> 0x027b, CancellationException -> 0x0355, TRY_LEAVE, TryCatch #3 {Exception -> 0x027b, blocks: (B:178:0x02a2, B:181:0x02be, B:184:0x02c5, B:162:0x0274, B:167:0x0286, B:170:0x028e), top: B:267:0x024b }] */
    /* JADX WARN: Code duplicated, block: B:188:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:189:0x02dd A[Catch: Exception -> 0x027d, CancellationException -> 0x0355, PHI: r4 r7 r11 r12 r14 r19
      0x02dd: PHI (r4v23 int) = (r4v25 int), (r4v30 int) binds: [B:187:0x02da, B:168:0x0289] A[DONT_GENERATE, DONT_INLINE]
      0x02dd: PHI (r7v7 l92) = (r7v9 l92), (r7v17 l92) binds: [B:187:0x02da, B:168:0x0289] A[DONT_GENERATE, DONT_INLINE]
      0x02dd: PHI (r11v7 ??) = (r11v18 ??), (r11v15 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) binds: [B:187:0x02da, B:168:0x0289] A[DONT_GENERATE, DONT_INLINE]
      0x02dd: PHI (r12v5 java.lang.String) = (r12v6 java.lang.String), (r12v0 java.lang.String) binds: [B:187:0x02da, B:168:0x0289] A[DONT_GENERATE, DONT_INLINE]
      0x02dd: PHI (r14v12 xh3) = (r14v13 xh3), (r14v1 xh3) binds: [B:187:0x02da, B:168:0x0289] A[DONT_GENERATE, DONT_INLINE]
      0x02dd: PHI (r19v4 int) = (r19v5 int), (r19v7 int) binds: [B:187:0x02da, B:168:0x0289] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {Exception -> 0x027d, blocks: (B:186:0x02ca, B:189:0x02dd), top: B:263:0x02ca }] */
    /* JADX WARN: Code duplicated, block: B:205:0x035e  */
    /* JADX WARN: Code duplicated, block: B:207:0x0364  */
    /* JADX WARN: Code duplicated, block: B:283:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff A[LOOP:0: B:42:0x00d4->B:53:0x00ff, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x0109  */
    /* JADX WARN: Code duplicated, block: B:57:0x010c  */
    /* JADX WARN: Code duplicated, block: B:94:0x018e A[Catch: all -> 0x0145, CancellationException -> 0x014d, Exception -> 0x01e9, TryCatch #5 {CancellationException -> 0x014d, blocks: (B:68:0x013b, B:107:0x01d4, B:109:0x01dc, B:80:0x015e, B:104:0x01b5, B:83:0x016b, B:92:0x018a, B:94:0x018e, B:98:0x0195, B:100:0x0199, B:88:0x017b), top: B:269:0x012b, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0192  */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01d0, code lost:
    
        if (r0 == r8) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x02e9, code lost:
    
        if (r1.a(r12, r7, r23) == r8) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0344, code lost:
    
        if (r15.join(r23) == r8) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0486, code lost:
    
        if (r0 == r8) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0119, code lost:
    
        if (defpackage.zmf.d(r14, r23) == r8) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r14v10, types: [bi3, java.lang.Object, lh3] */
    /* JADX WARN: Type inference failed for: r14v15, types: [ekb] */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v3, types: [ekb] */
    /* JADX WARN: Type inference failed for: r16v4, types: [jf3] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:194:0x0344 -> B:196:0x0348). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0119 -> B:39:0x00c5). Please report as a decompilation issue!!! */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1180
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd1(kl5 kl5Var, ol5 ol5Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 4;
        this.X = kl5Var;
        this.Y = ol5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd1(lo2 lo2Var, jq2 jq2Var, int i, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 2;
        this.X = lo2Var;
        this.Y = jq2Var;
        this.d = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd1(b bVar, jf3 jf3Var, lkc lkcVar, int i, hd1 hd1Var) {
        super(2, jf3Var);
        this.a = 0;
        this.f = bVar;
        this.g = lkcVar;
        this.c = i;
        this.Y = hd1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fd1(Object obj, Object obj2, Object obj3, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.g = obj;
        this.X = obj2;
        this.Y = obj3;
    }
}
