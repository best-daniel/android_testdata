package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a93 extends utb implements bb5 {
    public final /* synthetic */ String X;
    public final /* synthetic */ double Y;
    public final /* synthetic */ j32 Z;
    public int a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ tb2 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a93(tb2 tb2Var, String str, String str2, int i, String str3, double d, j32 j32Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.d = tb2Var;
        this.e = str;
        this.f = str2;
        this.g = i;
        this.X = str3;
        this.Y = d;
        this.Z = j32Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        a93 a93Var = new a93(this.d, this.e, this.f, this.g, this.X, this.Y, this.Z, jf3Var);
        a93Var.c = obj;
        return a93Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((a93) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098  */
    /* JADX WARN: Code duplicated, block: B:63:0x00de A[DONT_INVERT, PHI: r1 r3 r6 r7
      0x00de: PHI (r1v11 ??) = (r1v19 ??), (r1v20 ??) binds: [B:44:0x0096, B:62:0x00d8] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r3v12 java.lang.String) = (r3v5 java.lang.String), (r3v13 java.lang.String) binds: [B:44:0x0096, B:62:0x00d8] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r6v12 a93) = (r6v7 a93), (r6v13 a93) binds: [B:44:0x0096, B:62:0x00d8] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r7v11 tb2) = (r7v6 tb2), (r7v12 tb2) binds: [B:44:0x0096, B:62:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x00e0  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b4, code lost:
    
        if (r0 == r15) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00ed, code lost:
    
        if (r7.h(r10, r3, r0, r6) == r15) goto L67;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
