package defpackage;

import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hzb {
    public static final v91 a = new v91(3, null, 14);

    /* JADX WARN: Code duplicated, block: B:17:0x0049 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0047 -> B:18:0x004a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(defpackage.ztb r5, boolean r6, defpackage.u49 r7, defpackage.jf3 r8) {
        /*
            boolean r0 = r8 instanceof defpackage.xyb
            if (r0 == 0) goto L13
            r0 = r8
            xyb r0 = (defpackage.xyb) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            xyb r0 = new xyb
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.d
            int r1 = r0.e
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2f
            boolean r5 = r0.c
            u49 r6 = r0.b
            ztb r7 = r0.a
            defpackage.mwc.g(r8)
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
            goto L4a
        L2f:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r5)
            r5 = 0
            return r5
        L36:
            defpackage.mwc.g(r8)
        L39:
            r0.a = r5
            r0.b = r7
            r0.c = r6
            r0.e = r2
            java.lang.Object r8 = r5.a(r7, r0)
            zh3 r1 = defpackage.zh3.a
            if (r8 != r1) goto L4a
            return r1
        L4a:
            t49 r8 = (defpackage.t49) r8
            r1 = 0
            boolean r3 = f(r8, r6, r1)
            if (r3 == 0) goto L39
            java.util.List r5 = r8.a
            java.lang.Object r5 = r5.get(r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hzb.a(ztb, boolean, u49, jf3):java.lang.Object");
    }

    public static /* synthetic */ Object b(ztb ztbVar, jf3 jf3Var, int i) {
        return a(ztbVar, (i & 1) != 0, (i & 2) != 0 ? u49.b : u49.a, jf3Var);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(defpackage.ztb r5, defpackage.u49 r6, defpackage.rp0 r7) {
        /*
            boolean r0 = r7 instanceof defpackage.yyb
            if (r0 == 0) goto L13
            r0 = r7
            yyb r0 = (defpackage.yyb) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            yyb r0 = new yyb
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.c
            int r1 = r0.d
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2c
            u49 r5 = r0.b
            ztb r6 = r0.a
            defpackage.mwc.g(r7)
            r4 = r6
            r6 = r5
            r5 = r4
            goto L45
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r5)
            r5 = 0
            return r5
        L33:
            defpackage.mwc.g(r7)
        L36:
            r0.a = r5
            r0.b = r6
            r0.d = r2
            java.lang.Object r7 = r5.a(r6, r0)
            zh3 r1 = defpackage.zh3.a
            if (r7 != r1) goto L45
            return r1
        L45:
            t49 r7 = (defpackage.t49) r7
            r1 = 0
            boolean r3 = f(r7, r1, r2)
            if (r3 == 0) goto L36
            java.util.List r5 = r7.a
            java.lang.Object r5 = r5.get(r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hzb.c(ztb, u49, rp0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004c A[LOOP:0: B:19:0x004a->B:20:0x004c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x006b A[LOOP:1: B:22:0x005e->B:26:0x006b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003d -> B:18:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0060
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object d(defpackage.ztb r7, defpackage.kf3 r8) {
        /*
            boolean r0 = r8 instanceof defpackage.zyb
            if (r0 == 0) goto L13
            r0 = r8
            zyb r0 = (defpackage.zyb) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            zyb r0 = new zyb
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.b
            int r1 = r0.c
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            ztb r7 = r0.a
            defpackage.mwc.g(r8)
            goto L40
        L27:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r7)
            r7 = 0
            return r7
        L2e:
            defpackage.mwc.g(r8)
        L31:
            r0.a = r7
            r0.c = r2
            u49 r8 = defpackage.u49.b
            java.lang.Object r8 = r7.a(r8, r0)
            zh3 r1 = defpackage.zh3.a
            if (r8 != r1) goto L40
            return r1
        L40:
            t49 r8 = (defpackage.t49) r8
            java.util.List r1 = r8.a
            int r3 = r1.size()
            r4 = 0
            r5 = r4
        L4a:
            if (r5 >= r3) goto L58
            java.lang.Object r6 = r1.get(r5)
            b59 r6 = (defpackage.b59) r6
            r6.a()
            int r5 = r5 + 1
            goto L4a
        L58:
            java.util.List r8 = r8.a
            int r1 = r8.size()
        L5e:
            if (r4 >= r1) goto L6e
            java.lang.Object r3 = r8.get(r4)
            b59 r3 = (defpackage.b59) r3
            boolean r3 = r3.d
            if (r3 == 0) goto L6b
            goto L31
        L6b:
            int r4 = r4 + 1
            goto L5e
        L6e:
            iic r7 = defpackage.iic.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hzb.d(ztb, kf3):java.lang.Object");
    }

    public static Object e(f59 f59Var, Function1 function1, jf3 jf3Var) {
        Object objD = qkf.d(new zr(f59Var, null, null, a, function1, null, 12), jf3Var);
        return objD == zh3.a ? objD : iic.a;
    }

    public static final boolean f(t49 t49Var, boolean z, boolean z2) {
        if (z2) {
            List list = t49Var.a;
            int size = list.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    if ((t49Var.d & 33) != 0) {
                        break;
                    }
                    return false;
                }
                if (((b59) list.get(i)).i != 2) {
                    break;
                }
                i++;
            }
        }
        List list2 = t49Var.a;
        int size2 = list2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            b59 b59Var = (b59) list2.get(i2);
            if (!(z ? cqf.b(b59Var) : cqf.c(b59Var))) {
                return false;
            }
        }
        return true;
    }

    public static ekb g(xh3 xh3Var, dm6 dm6Var, bb5 bb5Var) {
        return wye.e(xh3Var, null, bi3.d, new iw8(dm6Var, bb5Var, (jf3) null, 26), 1);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:102:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:104:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:106:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:109:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:26:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:27:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:29:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:32:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:34:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:37:0x0216  */
    /* JADX WARN: Code duplicated, block: B:40:0x0228  */
    /* JADX WARN: Code duplicated, block: B:43:0x0250  */
    /* JADX WARN: Code duplicated, block: B:46:0x025d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0261  */
    /* JADX WARN: Code duplicated, block: B:49:0x0266  */
    /* JADX WARN: Code duplicated, block: B:51:0x026a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0277  */
    /* JADX WARN: Code duplicated, block: B:55:0x0287  */
    /* JADX WARN: Code duplicated, block: B:57:0x029b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x029d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x029f  */
    /* JADX WARN: Code duplicated, block: B:61:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x02e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:70:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:72:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:73:0x0317  */
    /* JADX WARN: Code duplicated, block: B:75:0x031c  */
    /* JADX WARN: Code duplicated, block: B:78:0x033b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x0346  */
    /* JADX WARN: Code duplicated, block: B:83:0x0364  */
    /* JADX WARN: Code duplicated, block: B:86:0x0377  */
    /* JADX WARN: Code duplicated, block: B:89:0x039e  */
    /* JADX WARN: Code duplicated, block: B:92:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:94:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:96:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:98:0x03bf  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v20, types: [jf3] */
    /* JADX WARN: Type inference failed for: r15v23, types: [jf3] */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v28 */
    /* JADX WARN: Type inference failed for: r4v23, types: [b59] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    public static final Object h(ztb ztbVar, xh3 xh3Var, b89 b89Var, Function1 function1, Function1 function2, Function3 function3, Function1 function4, rp0 rp0Var) {
        dzb dzbVar;
        b89 b89Var2;
        Function1 function5;
        Function1 function6;
        Function3 function7;
        ztb ztbVar2;
        Function1 function8;
        xh3 xh3Var2;
        b59 b59Var;
        iic iicVar;
        jf3 jf3Var;
        dm6 dm6VarE;
        b89 b89Var3;
        Object objI;
        Function1 function9;
        ztb ztbVar3;
        Function1 function10;
        Function3 function11;
        b89 b89Var4;
        Function1 function12;
        Object objJ;
        Function1 function13;
        dm6 dm6Var;
        ztb ztbVar4;
        xh3 xh3Var3;
        b89 b89Var5;
        Function1 function14;
        Function3 function15;
        b59 b59Var2;
        Function3 function16;
        b89 b89Var6;
        ekb ekbVarG;
        ekb ekbVar;
        Object objL;
        ztb ztbVar5;
        Function3 function17;
        Function1 function18;
        b59 b59Var3;
        dm6 dm6Var2;
        dl7 dl7Var;
        jf3 jf3Var2;
        b89 b89Var7;
        xh3 xh3Var4;
        dm6 dm6Var3;
        b59 b59Var4;
        jf3 jf3Var3;
        ekb ekbVarE;
        Function1 function19;
        Object objI2;
        dm6 dm6Var4;
        b59 b59Var5;
        Function1 function20;
        b59 b59Var6;
        b89 b89Var8;
        ztb ztbVar6;
        dm6 dm6Var5;
        b59 b59Var7;
        b89 b89Var9;
        Function1 function21;
        ?? r15;
        ?? r4;
        Function1 function22;
        dl7 dl7Var2;
        Object obj;
        dm6 dm6Var6;
        xh3 xh3Var5;
        ?? r16;
        if (rp0Var instanceof dzb) {
            dzbVar = (dzb) rp0Var;
            int i = dzbVar.y1;
            if ((i & Integer.MIN_VALUE) != 0) {
                dzbVar.y1 = i - Integer.MIN_VALUE;
            } else {
                dzbVar = new dzb(rp0Var);
            }
        } else {
            dzbVar = new dzb(rp0Var);
        }
        Object objJ2 = dzbVar.Z;
        int i2 = dzbVar.y1;
        bi3 bi3Var = bi3.d;
        u49 u49Var = u49.b;
        cl7 cl7Var = cl7.a;
        v91 v91Var = a;
        iic iicVar2 = iic.a;
        zh3 zh3Var = zh3.a;
        switch (i2) {
            case 0:
                mwc.g(objJ2);
                dzbVar.a = ztbVar;
                dzbVar.b = xh3Var;
                b89Var2 = b89Var;
                dzbVar.c = b89Var2;
                function5 = function1;
                dzbVar.d = function5;
                function6 = function2;
                dzbVar.e = function6;
                function7 = function3;
                dzbVar.f = function7;
                dzbVar.g = function4;
                dzbVar.y1 = 1;
                Object objB = b(ztbVar, dzbVar, 3);
                if (objB != zh3Var) {
                    ztbVar2 = ztbVar;
                    function8 = function4;
                    xh3Var2 = xh3Var;
                    objJ2 = objB;
                    b59 b59Var8 = (b59) objJ2;
                    b59Var8.a();
                    b59Var = b59Var8;
                    iicVar = iicVar2;
                    jf3Var = null;
                    dm6VarE = wye.e(xh3Var2, null, bi3Var, new bzb(b89Var2, jf3Var, 1), 1);
                    if (function7 != v91Var) {
                        b89 b89Var10 = b89Var2;
                        b89Var3 = b89Var10;
                        g(xh3Var2, dm6VarE, new ezb(function7, b89Var10, b59Var, jf3Var, 0));
                    } else {
                        b89Var3 = b89Var2;
                    }
                    if (function6 == null) {
                        dzbVar.a = ztbVar2;
                        dzbVar.b = xh3Var2;
                        dzbVar.c = b89Var3;
                        dzbVar.d = function5;
                        dzbVar.e = function6;
                        dzbVar.f = function7;
                        dzbVar.g = function8;
                        dzbVar.X = dm6VarE;
                        dzbVar.y1 = 2;
                        objJ = j(ztbVar2, u49Var, dzbVar);
                        if (objJ != zh3Var) {
                            function13 = function8;
                            dm6Var = dm6VarE;
                            ztbVar4 = ztbVar2;
                            xh3Var3 = xh3Var2;
                            b89Var5 = b89Var3;
                            objJ2 = objJ;
                            Function3 function23 = function7;
                            function14 = function5;
                            function15 = function23;
                            b59Var2 = (b59) objJ2;
                            b89 b89Var11 = b89Var5;
                            function16 = function15;
                            b89Var6 = b89Var11;
                            if (b59Var2 == null) {
                                ekbVarG = g(xh3Var3, dm6Var, new azb(b89Var6, null, 3));
                            } else {
                                b59Var2.a();
                                ekbVarG = g(xh3Var3, dm6Var, new azb(b89Var6, null, 4));
                            }
                            if (b59Var2 != null) {
                                if (function14 == null) {
                                    dzbVar.a = ztbVar4;
                                    dzbVar.b = xh3Var3;
                                    dzbVar.c = b89Var6;
                                    dzbVar.d = function14;
                                    dzbVar.e = function6;
                                    dzbVar.f = function16;
                                    dzbVar.g = function13;
                                    dzbVar.X = b59Var2;
                                    dzbVar.Y = ekbVarG;
                                    dzbVar.y1 = 5;
                                    ekbVar = ekbVarG;
                                    objL = ztbVar4.l(ztbVar4.d().a(), new zsa(b59Var2, null), dzbVar);
                                    if (objL != zh3Var) {
                                        ztbVar5 = ztbVar4;
                                        function17 = function16;
                                        function18 = function13;
                                        b59Var3 = b59Var2;
                                        objJ2 = objL;
                                        dm6Var2 = ekbVar;
                                        b59Var4 = (b59) objJ2;
                                        if (b59Var4 != null) {
                                            jf3Var3 = null;
                                            ekbVarE = wye.e(xh3Var3, null, bi3Var, new s6b(dm6Var2, b89Var6, jf3Var3, 4), 1);
                                            if (function17 != v91Var) {
                                                function19 = null;
                                                g(xh3Var3, ekbVarE, new ezb(function17, b89Var6, b59Var4, jf3Var3, 1));
                                            } else {
                                                function19 = null;
                                            }
                                            if (function6 == null) {
                                                dzbVar.a = xh3Var3;
                                                dzbVar.b = b89Var6;
                                                dzbVar.c = function14;
                                                dzbVar.d = function18;
                                                dzbVar.e = ekbVarE;
                                                dzbVar.f = b59Var3;
                                                dzbVar.g = function19;
                                                dzbVar.X = function19;
                                                dzbVar.Y = function19;
                                                dzbVar.y1 = 6;
                                                objJ2 = j(ztbVar5, u49Var, dzbVar);
                                                if (objJ2 != zh3Var) {
                                                    b59 b59Var9 = b59Var3;
                                                    dm6Var5 = ekbVarE;
                                                    b59Var7 = b59Var9;
                                                    function18 = function18;
                                                    xh3Var3 = xh3Var3;
                                                    b89Var9 = b89Var6;
                                                    function21 = function19;
                                                    r4 = (b59) objJ2;
                                                    r15 = function21;
                                                    if (r4 != 0) {
                                                        r4.a();
                                                        g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 5));
                                                        function14.invoke(new nh8(r4.c));
                                                        return iicVar;
                                                    }
                                                    g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 6));
                                                    if (function18 != null) {
                                                        function18.invoke(new nh8(b59Var7.c));
                                                        return iicVar;
                                                    }
                                                }
                                            } else {
                                                dzbVar.a = ztbVar5;
                                                dzbVar.b = xh3Var3;
                                                dzbVar.c = b89Var6;
                                                dzbVar.d = function14;
                                                dzbVar.e = function6;
                                                dzbVar.f = function18;
                                                dzbVar.g = ekbVarE;
                                                dzbVar.X = b59Var3;
                                                dzbVar.Y = r24;
                                                dzbVar.y1 = 7;
                                                objI2 = i(ztbVar5, u49Var, dzbVar);
                                                if (objI2 != zh3Var) {
                                                    Function1 function24 = function14;
                                                    dm6Var4 = ekbVarE;
                                                    b59Var5 = b59Var4;
                                                    objJ2 = objI2;
                                                    function20 = function24;
                                                    b89 b89Var12 = b89Var6;
                                                    b59Var6 = b59Var3;
                                                    b89Var8 = b89Var12;
                                                    ztbVar6 = ztbVar5;
                                                    function22 = function19;
                                                    dl7Var2 = (dl7) objJ2;
                                                    if (rg6.d(dl7Var2, cl7Var)) {
                                                        function6.invoke(new nh8(b59Var5.c));
                                                        dzbVar.a = xh3Var3;
                                                        dzbVar.b = b89Var8;
                                                        dzbVar.c = dm6Var4;
                                                        dzbVar.d = function22;
                                                        dzbVar.e = function22;
                                                        dzbVar.f = function22;
                                                        dzbVar.g = function22;
                                                        dzbVar.X = function22;
                                                        dzbVar.Y = function22;
                                                        dzbVar.y1 = 8;
                                                        if (d(ztbVar6, dzbVar) != zh3Var) {
                                                            dm6Var6 = dm6Var4;
                                                            xh3Var5 = xh3Var3;
                                                            r16 = function22;
                                                            g(xh3Var5, dm6Var6, new azb(b89Var8, r16, 7));
                                                            return iicVar;
                                                        }
                                                    } else {
                                                        if (dl7Var2 instanceof bl7) {
                                                            b59 b59Var10 = b59Var6;
                                                            obj = ((bl7) dl7Var2).a;
                                                            b59Var7 = b59Var10;
                                                        } else {
                                                            if (dl7Var2 instanceof al7) {
                                                                x21.d();
                                                                return null;
                                                            }
                                                            b59Var7 = b59Var6;
                                                            obj = function22;
                                                        }
                                                        b89Var9 = b89Var8;
                                                        dm6Var5 = dm6Var4;
                                                        function14 = function20;
                                                        r4 = obj;
                                                        r15 = function22;
                                                        if (r4 != 0) {
                                                            r4.a();
                                                            g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 5));
                                                            function14.invoke(new nh8(r4.c));
                                                            return iicVar;
                                                        }
                                                        g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 6));
                                                        if (function18 != null) {
                                                            function18.invoke(new nh8(b59Var7.c));
                                                            return iicVar;
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (function18 != null) {
                                            function18.invoke(new nh8(b59Var3.c));
                                            return iicVar;
                                        }
                                    }
                                } else if (function13 != null) {
                                    function13.invoke(new nh8(b59Var2.c));
                                    return iicVar;
                                }
                            }
                            return iicVar;
                        }
                    } else {
                        dzbVar.a = ztbVar2;
                        dzbVar.b = xh3Var2;
                        dzbVar.c = b89Var3;
                        dzbVar.d = function5;
                        dzbVar.e = function6;
                        dzbVar.f = function7;
                        dzbVar.g = function8;
                        dzbVar.X = b59Var;
                        dzbVar.Y = dm6VarE;
                        dzbVar.y1 = 3;
                        objI = i(ztbVar2, u49Var, dzbVar);
                        if (objI != zh3Var) {
                            Function1 function25 = function5;
                            function9 = function8;
                            ztbVar3 = ztbVar2;
                            function10 = function6;
                            function11 = function7;
                            b89Var4 = b89Var3;
                            objJ2 = objI;
                            function12 = function25;
                            dl7Var = (dl7) objJ2;
                            if (!rg6.d(dl7Var, cl7Var)) {
                                if (dl7Var instanceof bl7) {
                                    b59Var2 = ((bl7) dl7Var).a;
                                } else {
                                    if (!(dl7Var instanceof al7)) {
                                        x21.d();
                                        return null;
                                    }
                                    b59Var2 = null;
                                }
                                dm6 dm6Var7 = dm6VarE;
                                ztbVar4 = ztbVar3;
                                dm6Var = dm6Var7;
                                xh3 xh3Var6 = xh3Var2;
                                function16 = function11;
                                function6 = function10;
                                xh3Var3 = xh3Var6;
                                function13 = function9;
                                b89Var6 = b89Var4;
                                function14 = function12;
                                if (b59Var2 == null) {
                                    ekbVarG = g(xh3Var3, dm6Var, new azb(b89Var6, null, 3));
                                } else {
                                    b59Var2.a();
                                    ekbVarG = g(xh3Var3, dm6Var, new azb(b89Var6, null, 4));
                                }
                                if (b59Var2 != null) {
                                    if (function14 == null) {
                                        dzbVar.a = ztbVar4;
                                        dzbVar.b = xh3Var3;
                                        dzbVar.c = b89Var6;
                                        dzbVar.d = function14;
                                        dzbVar.e = function6;
                                        dzbVar.f = function16;
                                        dzbVar.g = function13;
                                        dzbVar.X = b59Var2;
                                        dzbVar.Y = ekbVarG;
                                        dzbVar.y1 = 5;
                                        ekbVar = ekbVarG;
                                        objL = ztbVar4.l(ztbVar4.d().a(), new zsa(b59Var2, null), dzbVar);
                                        if (objL != zh3Var) {
                                            ztbVar5 = ztbVar4;
                                            function17 = function16;
                                            function18 = function13;
                                            b59Var3 = b59Var2;
                                            objJ2 = objL;
                                            dm6Var2 = ekbVar;
                                            b59Var4 = (b59) objJ2;
                                            if (b59Var4 != null) {
                                                jf3Var3 = null;
                                                ekbVarE = wye.e(xh3Var3, null, bi3Var, new s6b(dm6Var2, b89Var6, jf3Var3, 4), 1);
                                                if (function17 != v91Var) {
                                                    function19 = null;
                                                    g(xh3Var3, ekbVarE, new ezb(function17, b89Var6, b59Var4, jf3Var3, 1));
                                                } else {
                                                    function19 = null;
                                                }
                                                if (function6 == null) {
                                                    dzbVar.a = xh3Var3;
                                                    dzbVar.b = b89Var6;
                                                    dzbVar.c = function14;
                                                    dzbVar.d = function18;
                                                    dzbVar.e = ekbVarE;
                                                    dzbVar.f = b59Var3;
                                                    dzbVar.g = function19;
                                                    dzbVar.X = function19;
                                                    dzbVar.Y = function19;
                                                    dzbVar.y1 = 6;
                                                    objJ2 = j(ztbVar5, u49Var, dzbVar);
                                                    if (objJ2 != zh3Var) {
                                                        b59 b59Var11 = b59Var3;
                                                        dm6Var5 = ekbVarE;
                                                        b59Var7 = b59Var11;
                                                        function18 = function18;
                                                        xh3Var3 = xh3Var3;
                                                        b89Var9 = b89Var6;
                                                        function21 = function19;
                                                        r4 = (b59) objJ2;
                                                        r15 = function21;
                                                        if (r4 != 0) {
                                                            r4.a();
                                                            g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 5));
                                                            function14.invoke(new nh8(r4.c));
                                                            return iicVar;
                                                        }
                                                        g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 6));
                                                        if (function18 != null) {
                                                            function18.invoke(new nh8(b59Var7.c));
                                                            return iicVar;
                                                        }
                                                    }
                                                } else {
                                                    dzbVar.a = ztbVar5;
                                                    dzbVar.b = xh3Var3;
                                                    dzbVar.c = b89Var6;
                                                    dzbVar.d = function14;
                                                    dzbVar.e = function6;
                                                    dzbVar.f = function18;
                                                    dzbVar.g = ekbVarE;
                                                    dzbVar.X = b59Var3;
                                                    dzbVar.Y = r24;
                                                    dzbVar.y1 = 7;
                                                    objI2 = i(ztbVar5, u49Var, dzbVar);
                                                    if (objI2 != zh3Var) {
                                                        Function1 function26 = function14;
                                                        dm6Var4 = ekbVarE;
                                                        b59Var5 = b59Var4;
                                                        objJ2 = objI2;
                                                        function20 = function26;
                                                        b89 b89Var13 = b89Var6;
                                                        b59Var6 = b59Var3;
                                                        b89Var8 = b89Var13;
                                                        ztbVar6 = ztbVar5;
                                                        function22 = function19;
                                                        dl7Var2 = (dl7) objJ2;
                                                        if (rg6.d(dl7Var2, cl7Var)) {
                                                            function6.invoke(new nh8(b59Var5.c));
                                                            dzbVar.a = xh3Var3;
                                                            dzbVar.b = b89Var8;
                                                            dzbVar.c = dm6Var4;
                                                            dzbVar.d = function22;
                                                            dzbVar.e = function22;
                                                            dzbVar.f = function22;
                                                            dzbVar.g = function22;
                                                            dzbVar.X = function22;
                                                            dzbVar.Y = function22;
                                                            dzbVar.y1 = 8;
                                                            if (d(ztbVar6, dzbVar) != zh3Var) {
                                                                dm6Var6 = dm6Var4;
                                                                xh3Var5 = xh3Var3;
                                                                r16 = function22;
                                                                g(xh3Var5, dm6Var6, new azb(b89Var8, r16, 7));
                                                                return iicVar;
                                                            }
                                                        } else {
                                                            if (dl7Var2 instanceof bl7) {
                                                                b59 b59Var12 = b59Var6;
                                                                obj = ((bl7) dl7Var2).a;
                                                                b59Var7 = b59Var12;
                                                            } else {
                                                                if (dl7Var2 instanceof al7) {
                                                                    x21.d();
                                                                    return null;
                                                                }
                                                                b59Var7 = b59Var6;
                                                                obj = function22;
                                                            }
                                                            b89Var9 = b89Var8;
                                                            dm6Var5 = dm6Var4;
                                                            function14 = function20;
                                                            r4 = obj;
                                                            r15 = function22;
                                                            if (r4 != 0) {
                                                                r4.a();
                                                                g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 5));
                                                                function14.invoke(new nh8(r4.c));
                                                                return iicVar;
                                                            }
                                                            g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 6));
                                                            if (function18 != null) {
                                                                function18.invoke(new nh8(b59Var7.c));
                                                                return iicVar;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (function18 != null) {
                                                function18.invoke(new nh8(b59Var3.c));
                                                return iicVar;
                                            }
                                        }
                                    } else if (function13 != null) {
                                        function13.invoke(new nh8(b59Var2.c));
                                        return iicVar;
                                    }
                                }
                                return iicVar;
                            }
                            function10.invoke(new nh8(b59Var.c));
                            dzbVar.a = xh3Var2;
                            dzbVar.b = b89Var4;
                            dzbVar.c = dm6VarE;
                            jf3Var2 = null;
                            dzbVar.d = null;
                            dzbVar.e = null;
                            dzbVar.f = null;
                            dzbVar.g = null;
                            dzbVar.X = null;
                            dzbVar.Y = null;
                            dzbVar.y1 = 4;
                            if (d(ztbVar3, dzbVar) != zh3Var) {
                                b89Var7 = b89Var4;
                                xh3Var4 = xh3Var2;
                                dm6Var3 = dm6VarE;
                                g(xh3Var4, dm6Var3, new azb(b89Var7, jf3Var2, 2));
                                return iicVar;
                            }
                        }
                    }
                }
                return zh3Var;
            case 1:
                function8 = (Function1) dzbVar.g;
                Function3 function27 = (Function3) dzbVar.f;
                Function1 function28 = (Function1) dzbVar.e;
                Function1 function29 = dzbVar.d;
                b89 b89Var14 = (b89) dzbVar.c;
                xh3Var2 = (xh3) dzbVar.b;
                ztbVar2 = (ztb) dzbVar.a;
                mwc.g(objJ2);
                function7 = function27;
                b89Var2 = b89Var14;
                function6 = function28;
                function5 = function29;
                b59 b59Var13 = (b59) objJ2;
                b59Var13.a();
                b59Var = b59Var13;
                iicVar = iicVar2;
                jf3Var = null;
                dm6VarE = wye.e(xh3Var2, null, bi3Var, new bzb(b89Var2, jf3Var, 1), 1);
                if (function7 != v91Var) {
                    b89 b89Var15 = b89Var2;
                    b89Var3 = b89Var15;
                    g(xh3Var2, dm6VarE, new ezb(function7, b89Var15, b59Var, jf3Var, 0));
                } else {
                    b89Var3 = b89Var2;
                }
                if (function6 == null) {
                    dzbVar.a = ztbVar2;
                    dzbVar.b = xh3Var2;
                    dzbVar.c = b89Var3;
                    dzbVar.d = function5;
                    dzbVar.e = function6;
                    dzbVar.f = function7;
                    dzbVar.g = function8;
                    dzbVar.X = dm6VarE;
                    dzbVar.y1 = 2;
                    objJ = j(ztbVar2, u49Var, dzbVar);
                    if (objJ != zh3Var) {
                        function13 = function8;
                        dm6Var = dm6VarE;
                        ztbVar4 = ztbVar2;
                        xh3Var3 = xh3Var2;
                        b89Var5 = b89Var3;
                        objJ2 = objJ;
                        Function3 function210 = function7;
                        function14 = function5;
                        function15 = function210;
                        b59Var2 = (b59) objJ2;
                        b89 b89Var16 = b89Var5;
                        function16 = function15;
                        b89Var6 = b89Var16;
                        if (b59Var2 == null) {
                            ekbVarG = g(xh3Var3, dm6Var, new azb(b89Var6, null, 3));
                        } else {
                            b59Var2.a();
                            ekbVarG = g(xh3Var3, dm6Var, new azb(b89Var6, null, 4));
                        }
                        if (b59Var2 != null) {
                            if (function14 == null) {
                                dzbVar.a = ztbVar4;
                                dzbVar.b = xh3Var3;
                                dzbVar.c = b89Var6;
                                dzbVar.d = function14;
                                dzbVar.e = function6;
                                dzbVar.f = function16;
                                dzbVar.g = function13;
                                dzbVar.X = b59Var2;
                                dzbVar.Y = ekbVarG;
                                dzbVar.y1 = 5;
                                ekbVar = ekbVarG;
                                objL = ztbVar4.l(ztbVar4.d().a(), new zsa(b59Var2, null), dzbVar);
                                if (objL != zh3Var) {
                                    ztbVar5 = ztbVar4;
                                    function17 = function16;
                                    function18 = function13;
                                    b59Var3 = b59Var2;
                                    objJ2 = objL;
                                    dm6Var2 = ekbVar;
                                    b59Var4 = (b59) objJ2;
                                    if (b59Var4 != null) {
                                        jf3Var3 = null;
                                        ekbVarE = wye.e(xh3Var3, null, bi3Var, new s6b(dm6Var2, b89Var6, jf3Var3, 4), 1);
                                        if (function17 != v91Var) {
                                            function19 = null;
                                            g(xh3Var3, ekbVarE, new ezb(function17, b89Var6, b59Var4, jf3Var3, 1));
                                        } else {
                                            function19 = null;
                                        }
                                        if (function6 == null) {
                                            dzbVar.a = xh3Var3;
                                            dzbVar.b = b89Var6;
                                            dzbVar.c = function14;
                                            dzbVar.d = function18;
                                            dzbVar.e = ekbVarE;
                                            dzbVar.f = b59Var3;
                                            dzbVar.g = function19;
                                            dzbVar.X = function19;
                                            dzbVar.Y = function19;
                                            dzbVar.y1 = 6;
                                            objJ2 = j(ztbVar5, u49Var, dzbVar);
                                            if (objJ2 != zh3Var) {
                                                b59 b59Var14 = b59Var3;
                                                dm6Var5 = ekbVarE;
                                                b59Var7 = b59Var14;
                                                function18 = function18;
                                                xh3Var3 = xh3Var3;
                                                b89Var9 = b89Var6;
                                                function21 = function19;
                                                r4 = (b59) objJ2;
                                                r15 = function21;
                                                if (r4 != 0) {
                                                    r4.a();
                                                    g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 5));
                                                    function14.invoke(new nh8(r4.c));
                                                    return iicVar;
                                                }
                                                g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 6));
                                                if (function18 != null) {
                                                    function18.invoke(new nh8(b59Var7.c));
                                                    return iicVar;
                                                }
                                            }
                                        } else {
                                            dzbVar.a = ztbVar5;
                                            dzbVar.b = xh3Var3;
                                            dzbVar.c = b89Var6;
                                            dzbVar.d = function14;
                                            dzbVar.e = function6;
                                            dzbVar.f = function18;
                                            dzbVar.g = ekbVarE;
                                            dzbVar.X = b59Var3;
                                            dzbVar.Y = r24;
                                            dzbVar.y1 = 7;
                                            objI2 = i(ztbVar5, u49Var, dzbVar);
                                            if (objI2 != zh3Var) {
                                                Function1 function211 = function14;
                                                dm6Var4 = ekbVarE;
                                                b59Var5 = b59Var4;
                                                objJ2 = objI2;
                                                function20 = function211;
                                                b89 b89Var17 = b89Var6;
                                                b59Var6 = b59Var3;
                                                b89Var8 = b89Var17;
                                                ztbVar6 = ztbVar5;
                                                function22 = function19;
                                                dl7Var2 = (dl7) objJ2;
                                                if (rg6.d(dl7Var2, cl7Var)) {
                                                    function6.invoke(new nh8(b59Var5.c));
                                                    dzbVar.a = xh3Var3;
                                                    dzbVar.b = b89Var8;
                                                    dzbVar.c = dm6Var4;
                                                    dzbVar.d = function22;
                                                    dzbVar.e = function22;
                                                    dzbVar.f = function22;
                                                    dzbVar.g = function22;
                                                    dzbVar.X = function22;
                                                    dzbVar.Y = function22;
                                                    dzbVar.y1 = 8;
                                                    if (d(ztbVar6, dzbVar) != zh3Var) {
                                                        dm6Var6 = dm6Var4;
                                                        xh3Var5 = xh3Var3;
                                                        r16 = function22;
                                                        g(xh3Var5, dm6Var6, new azb(b89Var8, r16, 7));
                                                        return iicVar;
                                                    }
                                                } else {
                                                    if (dl7Var2 instanceof bl7) {
                                                        b59 b59Var15 = b59Var6;
                                                        obj = ((bl7) dl7Var2).a;
                                                        b59Var7 = b59Var15;
                                                    } else {
                                                        if (dl7Var2 instanceof al7) {
                                                            x21.d();
                                                            return null;
                                                        }
                                                        b59Var7 = b59Var6;
                                                        obj = function22;
                                                    }
                                                    b89Var9 = b89Var8;
                                                    dm6Var5 = dm6Var4;
                                                    function14 = function20;
                                                    r4 = obj;
                                                    r15 = function22;
                                                    if (r4 != 0) {
                                                        r4.a();
                                                        g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 5));
                                                        function14.invoke(new nh8(r4.c));
                                                        return iicVar;
                                                    }
                                                    g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 6));
                                                    if (function18 != null) {
                                                        function18.invoke(new nh8(b59Var7.c));
                                                        return iicVar;
                                                    }
                                                }
                                            }
                                        }
                                    } else if (function18 != null) {
                                        function18.invoke(new nh8(b59Var3.c));
                                        return iicVar;
                                    }
                                }
                            } else if (function13 != null) {
                                function13.invoke(new nh8(b59Var2.c));
                                return iicVar;
                            }
                        }
                        return iicVar;
                    }
                } else {
                    dzbVar.a = ztbVar2;
                    dzbVar.b = xh3Var2;
                    dzbVar.c = b89Var3;
                    dzbVar.d = function5;
                    dzbVar.e = function6;
                    dzbVar.f = function7;
                    dzbVar.g = function8;
                    dzbVar.X = b59Var;
                    dzbVar.Y = dm6VarE;
                    dzbVar.y1 = 3;
                    objI = i(ztbVar2, u49Var, dzbVar);
                    if (objI != zh3Var) {
                        Function1 function212 = function5;
                        function9 = function8;
                        ztbVar3 = ztbVar2;
                        function10 = function6;
                        function11 = function7;
                        b89Var4 = b89Var3;
                        objJ2 = objI;
                        function12 = function212;
                        dl7Var = (dl7) objJ2;
                        if (!rg6.d(dl7Var, cl7Var)) {
                            if (dl7Var instanceof bl7) {
                                b59Var2 = ((bl7) dl7Var).a;
                            } else {
                                if (!(dl7Var instanceof al7)) {
                                    x21.d();
                                    return null;
                                }
                                b59Var2 = null;
                            }
                            dm6 dm6Var8 = dm6VarE;
                            ztbVar4 = ztbVar3;
                            dm6Var = dm6Var8;
                            xh3 xh3Var7 = xh3Var2;
                            function16 = function11;
                            function6 = function10;
                            xh3Var3 = xh3Var7;
                            function13 = function9;
                            b89Var6 = b89Var4;
                            function14 = function12;
                            if (b59Var2 == null) {
                                ekbVarG = g(xh3Var3, dm6Var, new azb(b89Var6, null, 3));
                            } else {
                                b59Var2.a();
                                ekbVarG = g(xh3Var3, dm6Var, new azb(b89Var6, null, 4));
                            }
                            if (b59Var2 != null) {
                                if (function14 == null) {
                                    dzbVar.a = ztbVar4;
                                    dzbVar.b = xh3Var3;
                                    dzbVar.c = b89Var6;
                                    dzbVar.d = function14;
                                    dzbVar.e = function6;
                                    dzbVar.f = function16;
                                    dzbVar.g = function13;
                                    dzbVar.X = b59Var2;
                                    dzbVar.Y = ekbVarG;
                                    dzbVar.y1 = 5;
                                    ekbVar = ekbVarG;
                                    objL = ztbVar4.l(ztbVar4.d().a(), new zsa(b59Var2, null), dzbVar);
                                    if (objL != zh3Var) {
                                        ztbVar5 = ztbVar4;
                                        function17 = function16;
                                        function18 = function13;
                                        b59Var3 = b59Var2;
                                        objJ2 = objL;
                                        dm6Var2 = ekbVar;
                                        b59Var4 = (b59) objJ2;
                                        if (b59Var4 != null) {
                                            jf3Var3 = null;
                                            ekbVarE = wye.e(xh3Var3, null, bi3Var, new s6b(dm6Var2, b89Var6, jf3Var3, 4), 1);
                                            if (function17 != v91Var) {
                                                function19 = null;
                                                g(xh3Var3, ekbVarE, new ezb(function17, b89Var6, b59Var4, jf3Var3, 1));
                                            } else {
                                                function19 = null;
                                            }
                                            if (function6 == null) {
                                                dzbVar.a = xh3Var3;
                                                dzbVar.b = b89Var6;
                                                dzbVar.c = function14;
                                                dzbVar.d = function18;
                                                dzbVar.e = ekbVarE;
                                                dzbVar.f = b59Var3;
                                                dzbVar.g = function19;
                                                dzbVar.X = function19;
                                                dzbVar.Y = function19;
                                                dzbVar.y1 = 6;
                                                objJ2 = j(ztbVar5, u49Var, dzbVar);
                                                if (objJ2 != zh3Var) {
                                                    b59 b59Var16 = b59Var3;
                                                    dm6Var5 = ekbVarE;
                                                    b59Var7 = b59Var16;
                                                    function18 = function18;
                                                    xh3Var3 = xh3Var3;
                                                    b89Var9 = b89Var6;
                                                    function21 = function19;
                                                    r4 = (b59) objJ2;
                                                    r15 = function21;
                                                    if (r4 != 0) {
                                                        r4.a();
                                                        g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 5));
                                                        function14.invoke(new nh8(r4.c));
                                                        return iicVar;
                                                    }
                                                    g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 6));
                                                    if (function18 != null) {
                                                        function18.invoke(new nh8(b59Var7.c));
                                                        return iicVar;
                                                    }
                                                }
                                            } else {
                                                dzbVar.a = ztbVar5;
                                                dzbVar.b = xh3Var3;
                                                dzbVar.c = b89Var6;
                                                dzbVar.d = function14;
                                                dzbVar.e = function6;
                                                dzbVar.f = function18;
                                                dzbVar.g = ekbVarE;
                                                dzbVar.X = b59Var3;
                                                dzbVar.Y = r24;
                                                dzbVar.y1 = 7;
                                                objI2 = i(ztbVar5, u49Var, dzbVar);
                                                if (objI2 != zh3Var) {
                                                    Function1 function213 = function14;
                                                    dm6Var4 = ekbVarE;
                                                    b59Var5 = b59Var4;
                                                    objJ2 = objI2;
                                                    function20 = function213;
                                                    b89 b89Var18 = b89Var6;
                                                    b59Var6 = b59Var3;
                                                    b89Var8 = b89Var18;
                                                    ztbVar6 = ztbVar5;
                                                    function22 = function19;
                                                    dl7Var2 = (dl7) objJ2;
                                                    if (rg6.d(dl7Var2, cl7Var)) {
                                                        function6.invoke(new nh8(b59Var5.c));
                                                        dzbVar.a = xh3Var3;
                                                        dzbVar.b = b89Var8;
                                                        dzbVar.c = dm6Var4;
                                                        dzbVar.d = function22;
                                                        dzbVar.e = function22;
                                                        dzbVar.f = function22;
                                                        dzbVar.g = function22;
                                                        dzbVar.X = function22;
                                                        dzbVar.Y = function22;
                                                        dzbVar.y1 = 8;
                                                        if (d(ztbVar6, dzbVar) != zh3Var) {
                                                            dm6Var6 = dm6Var4;
                                                            xh3Var5 = xh3Var3;
                                                            r16 = function22;
                                                            g(xh3Var5, dm6Var6, new azb(b89Var8, r16, 7));
                                                            return iicVar;
                                                        }
                                                    } else {
                                                        if (dl7Var2 instanceof bl7) {
                                                            b59 b59Var17 = b59Var6;
                                                            obj = ((bl7) dl7Var2).a;
                                                            b59Var7 = b59Var17;
                                                        } else {
                                                            if (dl7Var2 instanceof al7) {
                                                                x21.d();
                                                                return null;
                                                            }
                                                            b59Var7 = b59Var6;
                                                            obj = function22;
                                                        }
                                                        b89Var9 = b89Var8;
                                                        dm6Var5 = dm6Var4;
                                                        function14 = function20;
                                                        r4 = obj;
                                                        r15 = function22;
                                                        if (r4 != 0) {
                                                            r4.a();
                                                            g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 5));
                                                            function14.invoke(new nh8(r4.c));
                                                            return iicVar;
                                                        }
                                                        g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 6));
                                                        if (function18 != null) {
                                                            function18.invoke(new nh8(b59Var7.c));
                                                            return iicVar;
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (function18 != null) {
                                            function18.invoke(new nh8(b59Var3.c));
                                            return iicVar;
                                        }
                                    }
                                } else if (function13 != null) {
                                    function13.invoke(new nh8(b59Var2.c));
                                    return iicVar;
                                }
                            }
                            return iicVar;
                        }
                        function10.invoke(new nh8(b59Var.c));
                        dzbVar.a = xh3Var2;
                        dzbVar.b = b89Var4;
                        dzbVar.c = dm6VarE;
                        jf3Var2 = null;
                        dzbVar.d = null;
                        dzbVar.e = null;
                        dzbVar.f = null;
                        dzbVar.g = null;
                        dzbVar.X = null;
                        dzbVar.Y = null;
                        dzbVar.y1 = 4;
                        if (d(ztbVar3, dzbVar) != zh3Var) {
                            b89Var7 = b89Var4;
                            xh3Var4 = xh3Var2;
                            dm6Var3 = dm6VarE;
                            g(xh3Var4, dm6Var3, new azb(b89Var7, jf3Var2, 2));
                            return iicVar;
                        }
                    }
                }
                return zh3Var;
            case 2:
                dm6Var = (dm6) dzbVar.X;
                function13 = (Function1) dzbVar.g;
                function15 = (Function3) dzbVar.f;
                function6 = (Function1) dzbVar.e;
                function14 = dzbVar.d;
                b89Var5 = (b89) dzbVar.c;
                xh3Var3 = (xh3) dzbVar.b;
                ztbVar4 = (ztb) dzbVar.a;
                mwc.g(objJ2);
                iicVar = iicVar2;
                b59Var2 = (b59) objJ2;
                b89 b89Var19 = b89Var5;
                function16 = function15;
                b89Var6 = b89Var19;
                if (b59Var2 == null) {
                    ekbVarG = g(xh3Var3, dm6Var, new azb(b89Var6, null, 3));
                } else {
                    b59Var2.a();
                    ekbVarG = g(xh3Var3, dm6Var, new azb(b89Var6, null, 4));
                }
                if (b59Var2 != null) {
                    if (function14 == null) {
                        dzbVar.a = ztbVar4;
                        dzbVar.b = xh3Var3;
                        dzbVar.c = b89Var6;
                        dzbVar.d = function14;
                        dzbVar.e = function6;
                        dzbVar.f = function16;
                        dzbVar.g = function13;
                        dzbVar.X = b59Var2;
                        dzbVar.Y = ekbVarG;
                        dzbVar.y1 = 5;
                        ekbVar = ekbVarG;
                        objL = ztbVar4.l(ztbVar4.d().a(), new zsa(b59Var2, null), dzbVar);
                        if (objL != zh3Var) {
                            ztbVar5 = ztbVar4;
                            function17 = function16;
                            function18 = function13;
                            b59Var3 = b59Var2;
                            objJ2 = objL;
                            dm6Var2 = ekbVar;
                            b59Var4 = (b59) objJ2;
                            if (b59Var4 != null) {
                                jf3Var3 = null;
                                ekbVarE = wye.e(xh3Var3, null, bi3Var, new s6b(dm6Var2, b89Var6, jf3Var3, 4), 1);
                                if (function17 != v91Var) {
                                    function19 = null;
                                    g(xh3Var3, ekbVarE, new ezb(function17, b89Var6, b59Var4, jf3Var3, 1));
                                } else {
                                    function19 = null;
                                }
                                if (function6 == null) {
                                    dzbVar.a = xh3Var3;
                                    dzbVar.b = b89Var6;
                                    dzbVar.c = function14;
                                    dzbVar.d = function18;
                                    dzbVar.e = ekbVarE;
                                    dzbVar.f = b59Var3;
                                    dzbVar.g = function19;
                                    dzbVar.X = function19;
                                    dzbVar.Y = function19;
                                    dzbVar.y1 = 6;
                                    objJ2 = j(ztbVar5, u49Var, dzbVar);
                                    if (objJ2 != zh3Var) {
                                        b59 b59Var18 = b59Var3;
                                        dm6Var5 = ekbVarE;
                                        b59Var7 = b59Var18;
                                        function18 = function18;
                                        xh3Var3 = xh3Var3;
                                        b89Var9 = b89Var6;
                                        function21 = function19;
                                        r4 = (b59) objJ2;
                                        r15 = function21;
                                        if (r4 != 0) {
                                            r4.a();
                                            g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 5));
                                            function14.invoke(new nh8(r4.c));
                                            return iicVar;
                                        }
                                        g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 6));
                                        if (function18 != null) {
                                            function18.invoke(new nh8(b59Var7.c));
                                            return iicVar;
                                        }
                                    }
                                } else {
                                    dzbVar.a = ztbVar5;
                                    dzbVar.b = xh3Var3;
                                    dzbVar.c = b89Var6;
                                    dzbVar.d = function14;
                                    dzbVar.e = function6;
                                    dzbVar.f = function18;
                                    dzbVar.g = ekbVarE;
                                    dzbVar.X = b59Var3;
                                    dzbVar.Y = r24;
                                    dzbVar.y1 = 7;
                                    objI2 = i(ztbVar5, u49Var, dzbVar);
                                    if (objI2 != zh3Var) {
                                        Function1 function214 = function14;
                                        dm6Var4 = ekbVarE;
                                        b59Var5 = b59Var4;
                                        objJ2 = objI2;
                                        function20 = function214;
                                        b89 b89Var110 = b89Var6;
                                        b59Var6 = b59Var3;
                                        b89Var8 = b89Var110;
                                        ztbVar6 = ztbVar5;
                                        function22 = function19;
                                        dl7Var2 = (dl7) objJ2;
                                        if (rg6.d(dl7Var2, cl7Var)) {
                                            function6.invoke(new nh8(b59Var5.c));
                                            dzbVar.a = xh3Var3;
                                            dzbVar.b = b89Var8;
                                            dzbVar.c = dm6Var4;
                                            dzbVar.d = function22;
                                            dzbVar.e = function22;
                                            dzbVar.f = function22;
                                            dzbVar.g = function22;
                                            dzbVar.X = function22;
                                            dzbVar.Y = function22;
                                            dzbVar.y1 = 8;
                                            if (d(ztbVar6, dzbVar) != zh3Var) {
                                                dm6Var6 = dm6Var4;
                                                xh3Var5 = xh3Var3;
                                                r16 = function22;
                                                g(xh3Var5, dm6Var6, new azb(b89Var8, r16, 7));
                                                return iicVar;
                                            }
                                        } else {
                                            if (dl7Var2 instanceof bl7) {
                                                b59 b59Var19 = b59Var6;
                                                obj = ((bl7) dl7Var2).a;
                                                b59Var7 = b59Var19;
                                            } else {
                                                if (dl7Var2 instanceof al7) {
                                                    x21.d();
                                                    return null;
                                                }
                                                b59Var7 = b59Var6;
                                                obj = function22;
                                            }
                                            b89Var9 = b89Var8;
                                            dm6Var5 = dm6Var4;
                                            function14 = function20;
                                            r4 = obj;
                                            r15 = function22;
                                            if (r4 != 0) {
                                                r4.a();
                                                g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 5));
                                                function14.invoke(new nh8(r4.c));
                                                return iicVar;
                                            }
                                            g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 6));
                                            if (function18 != null) {
                                                function18.invoke(new nh8(b59Var7.c));
                                                return iicVar;
                                            }
                                        }
                                    }
                                }
                            } else if (function18 != null) {
                                function18.invoke(new nh8(b59Var3.c));
                                return iicVar;
                            }
                        }
                        return zh3Var;
                    }
                    if (function13 != null) {
                        function13.invoke(new nh8(b59Var2.c));
                        return iicVar;
                    }
                }
                return iicVar;
            case 3:
                dm6 dm6Var9 = (dm6) dzbVar.Y;
                b59Var = (b59) dzbVar.X;
                function9 = (Function1) dzbVar.g;
                function11 = (Function3) dzbVar.f;
                Function1 function30 = (Function1) dzbVar.e;
                Function1 function31 = dzbVar.d;
                b89Var4 = (b89) dzbVar.c;
                xh3 xh3Var8 = (xh3) dzbVar.b;
                ztbVar3 = (ztb) dzbVar.a;
                mwc.g(objJ2);
                iicVar = iicVar2;
                function12 = function31;
                function10 = function30;
                xh3Var2 = xh3Var8;
                dm6VarE = dm6Var9;
                dl7Var = (dl7) objJ2;
                if (!rg6.d(dl7Var, cl7Var)) {
                    if (dl7Var instanceof bl7) {
                        b59Var2 = ((bl7) dl7Var).a;
                    } else {
                        if (!(dl7Var instanceof al7)) {
                            x21.d();
                            return null;
                        }
                        b59Var2 = null;
                    }
                    dm6 dm6Var10 = dm6VarE;
                    ztbVar4 = ztbVar3;
                    dm6Var = dm6Var10;
                    xh3 xh3Var9 = xh3Var2;
                    function16 = function11;
                    function6 = function10;
                    xh3Var3 = xh3Var9;
                    function13 = function9;
                    b89Var6 = b89Var4;
                    function14 = function12;
                    if (b59Var2 == null) {
                        ekbVarG = g(xh3Var3, dm6Var, new azb(b89Var6, null, 3));
                    } else {
                        b59Var2.a();
                        ekbVarG = g(xh3Var3, dm6Var, new azb(b89Var6, null, 4));
                    }
                    if (b59Var2 != null) {
                        if (function14 == null) {
                            dzbVar.a = ztbVar4;
                            dzbVar.b = xh3Var3;
                            dzbVar.c = b89Var6;
                            dzbVar.d = function14;
                            dzbVar.e = function6;
                            dzbVar.f = function16;
                            dzbVar.g = function13;
                            dzbVar.X = b59Var2;
                            dzbVar.Y = ekbVarG;
                            dzbVar.y1 = 5;
                            ekbVar = ekbVarG;
                            objL = ztbVar4.l(ztbVar4.d().a(), new zsa(b59Var2, null), dzbVar);
                            if (objL != zh3Var) {
                                ztbVar5 = ztbVar4;
                                function17 = function16;
                                function18 = function13;
                                b59Var3 = b59Var2;
                                objJ2 = objL;
                                dm6Var2 = ekbVar;
                                b59Var4 = (b59) objJ2;
                                if (b59Var4 != null) {
                                    jf3Var3 = null;
                                    ekbVarE = wye.e(xh3Var3, null, bi3Var, new s6b(dm6Var2, b89Var6, jf3Var3, 4), 1);
                                    if (function17 != v91Var) {
                                        function19 = null;
                                        g(xh3Var3, ekbVarE, new ezb(function17, b89Var6, b59Var4, jf3Var3, 1));
                                    } else {
                                        function19 = null;
                                    }
                                    if (function6 == null) {
                                        dzbVar.a = xh3Var3;
                                        dzbVar.b = b89Var6;
                                        dzbVar.c = function14;
                                        dzbVar.d = function18;
                                        dzbVar.e = ekbVarE;
                                        dzbVar.f = b59Var3;
                                        dzbVar.g = function19;
                                        dzbVar.X = function19;
                                        dzbVar.Y = function19;
                                        dzbVar.y1 = 6;
                                        objJ2 = j(ztbVar5, u49Var, dzbVar);
                                        if (objJ2 != zh3Var) {
                                            b59 b59Var110 = b59Var3;
                                            dm6Var5 = ekbVarE;
                                            b59Var7 = b59Var110;
                                            function18 = function18;
                                            xh3Var3 = xh3Var3;
                                            b89Var9 = b89Var6;
                                            function21 = function19;
                                            r4 = (b59) objJ2;
                                            r15 = function21;
                                            if (r4 != 0) {
                                                r4.a();
                                                g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 5));
                                                function14.invoke(new nh8(r4.c));
                                                return iicVar;
                                            }
                                            g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 6));
                                            if (function18 != null) {
                                                function18.invoke(new nh8(b59Var7.c));
                                                return iicVar;
                                            }
                                        }
                                    } else {
                                        dzbVar.a = ztbVar5;
                                        dzbVar.b = xh3Var3;
                                        dzbVar.c = b89Var6;
                                        dzbVar.d = function14;
                                        dzbVar.e = function6;
                                        dzbVar.f = function18;
                                        dzbVar.g = ekbVarE;
                                        dzbVar.X = b59Var3;
                                        dzbVar.Y = r24;
                                        dzbVar.y1 = 7;
                                        objI2 = i(ztbVar5, u49Var, dzbVar);
                                        if (objI2 != zh3Var) {
                                            Function1 function215 = function14;
                                            dm6Var4 = ekbVarE;
                                            b59Var5 = b59Var4;
                                            objJ2 = objI2;
                                            function20 = function215;
                                            b89 b89Var111 = b89Var6;
                                            b59Var6 = b59Var3;
                                            b89Var8 = b89Var111;
                                            ztbVar6 = ztbVar5;
                                            function22 = function19;
                                            dl7Var2 = (dl7) objJ2;
                                            if (rg6.d(dl7Var2, cl7Var)) {
                                                function6.invoke(new nh8(b59Var5.c));
                                                dzbVar.a = xh3Var3;
                                                dzbVar.b = b89Var8;
                                                dzbVar.c = dm6Var4;
                                                dzbVar.d = function22;
                                                dzbVar.e = function22;
                                                dzbVar.f = function22;
                                                dzbVar.g = function22;
                                                dzbVar.X = function22;
                                                dzbVar.Y = function22;
                                                dzbVar.y1 = 8;
                                                if (d(ztbVar6, dzbVar) != zh3Var) {
                                                    dm6Var6 = dm6Var4;
                                                    xh3Var5 = xh3Var3;
                                                    r16 = function22;
                                                    g(xh3Var5, dm6Var6, new azb(b89Var8, r16, 7));
                                                    return iicVar;
                                                }
                                            } else {
                                                if (dl7Var2 instanceof bl7) {
                                                    b59 b59Var111 = b59Var6;
                                                    obj = ((bl7) dl7Var2).a;
                                                    b59Var7 = b59Var111;
                                                } else {
                                                    if (dl7Var2 instanceof al7) {
                                                        x21.d();
                                                        return null;
                                                    }
                                                    b59Var7 = b59Var6;
                                                    obj = function22;
                                                }
                                                b89Var9 = b89Var8;
                                                dm6Var5 = dm6Var4;
                                                function14 = function20;
                                                r4 = obj;
                                                r15 = function22;
                                                if (r4 != 0) {
                                                    r4.a();
                                                    g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 5));
                                                    function14.invoke(new nh8(r4.c));
                                                    return iicVar;
                                                }
                                                g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 6));
                                                if (function18 != null) {
                                                    function18.invoke(new nh8(b59Var7.c));
                                                    return iicVar;
                                                }
                                            }
                                        }
                                    }
                                } else if (function18 != null) {
                                    function18.invoke(new nh8(b59Var3.c));
                                    return iicVar;
                                }
                            }
                        } else if (function13 != null) {
                            function13.invoke(new nh8(b59Var2.c));
                            return iicVar;
                        }
                    }
                    return iicVar;
                }
                function10.invoke(new nh8(b59Var.c));
                dzbVar.a = xh3Var2;
                dzbVar.b = b89Var4;
                dzbVar.c = dm6VarE;
                jf3Var2 = null;
                dzbVar.d = null;
                dzbVar.e = null;
                dzbVar.f = null;
                dzbVar.g = null;
                dzbVar.X = null;
                dzbVar.Y = null;
                dzbVar.y1 = 4;
                if (d(ztbVar3, dzbVar) != zh3Var) {
                    b89Var7 = b89Var4;
                    xh3Var4 = xh3Var2;
                    dm6Var3 = dm6VarE;
                    g(xh3Var4, dm6Var3, new azb(b89Var7, jf3Var2, 2));
                    return iicVar;
                }
                return zh3Var;
            case 4:
                dm6Var3 = (dm6) dzbVar.c;
                b89Var7 = (b89) dzbVar.b;
                xh3Var4 = (xh3) dzbVar.a;
                mwc.g(objJ2);
                iicVar = iicVar2;
                jf3Var2 = null;
                g(xh3Var4, dm6Var3, new azb(b89Var7, jf3Var2, 2));
                return iicVar;
            case 5:
                dm6 dm6Var11 = (dm6) dzbVar.Y;
                b59Var3 = (b59) dzbVar.X;
                Function1 function32 = (Function1) dzbVar.g;
                function17 = (Function3) dzbVar.f;
                function6 = (Function1) dzbVar.e;
                Function1 function33 = dzbVar.d;
                b89Var6 = (b89) dzbVar.c;
                xh3Var3 = (xh3) dzbVar.b;
                ztb ztbVar7 = (ztb) dzbVar.a;
                mwc.g(objJ2);
                function18 = function32;
                function14 = function33;
                u49Var = u49Var;
                cl7Var = cl7Var;
                iicVar = iicVar2;
                ztbVar5 = ztbVar7;
                dm6Var2 = dm6Var11;
                b59Var4 = (b59) objJ2;
                if (b59Var4 != null) {
                    jf3Var3 = null;
                    ekbVarE = wye.e(xh3Var3, null, bi3Var, new s6b(dm6Var2, b89Var6, jf3Var3, 4), 1);
                    if (function17 != v91Var) {
                        function19 = null;
                        g(xh3Var3, ekbVarE, new ezb(function17, b89Var6, b59Var4, jf3Var3, 1));
                    } else {
                        function19 = null;
                    }
                    if (function6 == null) {
                        dzbVar.a = xh3Var3;
                        dzbVar.b = b89Var6;
                        dzbVar.c = function14;
                        dzbVar.d = function18;
                        dzbVar.e = ekbVarE;
                        dzbVar.f = b59Var3;
                        dzbVar.g = function19;
                        dzbVar.X = function19;
                        dzbVar.Y = function19;
                        dzbVar.y1 = 6;
                        objJ2 = j(ztbVar5, u49Var, dzbVar);
                        if (objJ2 != zh3Var) {
                            b59 b59Var112 = b59Var3;
                            dm6Var5 = ekbVarE;
                            b59Var7 = b59Var112;
                            function18 = function18;
                            xh3Var3 = xh3Var3;
                            b89Var9 = b89Var6;
                            function21 = function19;
                            r4 = (b59) objJ2;
                            r15 = function21;
                            if (r4 != 0) {
                                r4.a();
                                g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 5));
                                function14.invoke(new nh8(r4.c));
                                return iicVar;
                            }
                            g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 6));
                            if (function18 != null) {
                                function18.invoke(new nh8(b59Var7.c));
                                return iicVar;
                            }
                        }
                    } else {
                        dzbVar.a = ztbVar5;
                        dzbVar.b = xh3Var3;
                        dzbVar.c = b89Var6;
                        dzbVar.d = function14;
                        dzbVar.e = function6;
                        dzbVar.f = function18;
                        dzbVar.g = ekbVarE;
                        dzbVar.X = b59Var3;
                        dzbVar.Y = r24;
                        dzbVar.y1 = 7;
                        objI2 = i(ztbVar5, u49Var, dzbVar);
                        if (objI2 != zh3Var) {
                            Function1 function216 = function14;
                            dm6Var4 = ekbVarE;
                            b59Var5 = b59Var4;
                            objJ2 = objI2;
                            function20 = function216;
                            b89 b89Var112 = b89Var6;
                            b59Var6 = b59Var3;
                            b89Var8 = b89Var112;
                            ztbVar6 = ztbVar5;
                            function22 = function19;
                            dl7Var2 = (dl7) objJ2;
                            if (rg6.d(dl7Var2, cl7Var)) {
                                function6.invoke(new nh8(b59Var5.c));
                                dzbVar.a = xh3Var3;
                                dzbVar.b = b89Var8;
                                dzbVar.c = dm6Var4;
                                dzbVar.d = function22;
                                dzbVar.e = function22;
                                dzbVar.f = function22;
                                dzbVar.g = function22;
                                dzbVar.X = function22;
                                dzbVar.Y = function22;
                                dzbVar.y1 = 8;
                                if (d(ztbVar6, dzbVar) != zh3Var) {
                                    dm6Var6 = dm6Var4;
                                    xh3Var5 = xh3Var3;
                                    r16 = function22;
                                    g(xh3Var5, dm6Var6, new azb(b89Var8, r16, 7));
                                    return iicVar;
                                }
                            } else {
                                if (dl7Var2 instanceof bl7) {
                                    b59 b59Var113 = b59Var6;
                                    obj = ((bl7) dl7Var2).a;
                                    b59Var7 = b59Var113;
                                } else {
                                    if (dl7Var2 instanceof al7) {
                                        x21.d();
                                        return null;
                                    }
                                    b59Var7 = b59Var6;
                                    obj = function22;
                                }
                                b89Var9 = b89Var8;
                                dm6Var5 = dm6Var4;
                                function14 = function20;
                                r4 = obj;
                                r15 = function22;
                                if (r4 != 0) {
                                    r4.a();
                                    g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 5));
                                    function14.invoke(new nh8(r4.c));
                                    return iicVar;
                                }
                                g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 6));
                                if (function18 != null) {
                                    function18.invoke(new nh8(b59Var7.c));
                                    return iicVar;
                                }
                            }
                        }
                    }
                    return zh3Var;
                }
                if (function18 != null) {
                    function18.invoke(new nh8(b59Var3.c));
                    return iicVar;
                }
                return iicVar;
            case 6:
                b59Var7 = (b59) dzbVar.f;
                dm6Var5 = (dm6) dzbVar.e;
                function18 = dzbVar.d;
                function14 = (Function1) dzbVar.c;
                b89Var9 = (b89) dzbVar.b;
                xh3Var3 = (xh3) dzbVar.a;
                mwc.g(objJ2);
                iicVar = iicVar2;
                function21 = null;
                r4 = (b59) objJ2;
                r15 = function21;
                if (r4 != 0) {
                    r4.a();
                    g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 5));
                    function14.invoke(new nh8(r4.c));
                    return iicVar;
                }
                g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 6));
                if (function18 != null) {
                    function18.invoke(new nh8(b59Var7.c));
                    return iicVar;
                }
                return iicVar;
            case 7:
                b59Var5 = (b59) dzbVar.Y;
                b59 b59Var20 = (b59) dzbVar.X;
                dm6Var4 = (dm6) dzbVar.g;
                function18 = (Function1) dzbVar.f;
                Function1 function34 = (Function1) dzbVar.e;
                function20 = dzbVar.d;
                b89 b89Var20 = (b89) dzbVar.c;
                xh3 xh3Var10 = (xh3) dzbVar.b;
                ztbVar6 = (ztb) dzbVar.a;
                mwc.g(objJ2);
                b59Var6 = b59Var20;
                function6 = function34;
                b89Var8 = b89Var20;
                xh3Var3 = xh3Var10;
                cl7Var = cl7Var;
                iicVar = iicVar2;
                function22 = null;
                dl7Var2 = (dl7) objJ2;
                if (rg6.d(dl7Var2, cl7Var)) {
                    function6.invoke(new nh8(b59Var5.c));
                    dzbVar.a = xh3Var3;
                    dzbVar.b = b89Var8;
                    dzbVar.c = dm6Var4;
                    dzbVar.d = function22;
                    dzbVar.e = function22;
                    dzbVar.f = function22;
                    dzbVar.g = function22;
                    dzbVar.X = function22;
                    dzbVar.Y = function22;
                    dzbVar.y1 = 8;
                    if (d(ztbVar6, dzbVar) != zh3Var) {
                        dm6Var6 = dm6Var4;
                        xh3Var5 = xh3Var3;
                        r16 = function22;
                        g(xh3Var5, dm6Var6, new azb(b89Var8, r16, 7));
                        return iicVar;
                    }
                    return zh3Var;
                }
                if (dl7Var2 instanceof bl7) {
                    b59 b59Var114 = b59Var6;
                    obj = ((bl7) dl7Var2).a;
                    b59Var7 = b59Var114;
                } else {
                    if (dl7Var2 instanceof al7) {
                        x21.d();
                        return null;
                    }
                    b59Var7 = b59Var6;
                    obj = function22;
                }
                b89Var9 = b89Var8;
                dm6Var5 = dm6Var4;
                function14 = function20;
                r4 = obj;
                r15 = function22;
                if (r4 != 0) {
                    r4.a();
                    g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 5));
                    function14.invoke(new nh8(r4.c));
                    return iicVar;
                }
                g(xh3Var3, dm6Var5, new azb(b89Var9, r15, 6));
                if (function18 != null) {
                    function18.invoke(new nh8(b59Var7.c));
                    return iicVar;
                }
                return iicVar;
            case 8:
                dm6Var6 = (dm6) dzbVar.c;
                b89Var8 = (b89) dzbVar.b;
                xh3Var5 = (xh3) dzbVar.a;
                mwc.g(objJ2);
                iicVar = iicVar2;
                r16 = 0;
                g(xh3Var5, dm6Var6, new azb(b89Var8, r16, 7));
                return iicVar;
            default:
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object i(ztb ztbVar, u49 u49Var, kf3 kf3Var) {
        fzb fzbVar;
        oo9 oo9Var;
        if (kf3Var instanceof fzb) {
            fzbVar = (fzb) kf3Var;
            int i = fzbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fzbVar.c = i - Integer.MIN_VALUE;
            } else {
                fzbVar = new fzb(kf3Var);
            }
        } else {
            fzbVar = new fzb(kf3Var);
        }
        Object obj = fzbVar.b;
        int i2 = fzbVar.c;
        jf3 jf3Var = null;
        try {
            if (i2 == 0) {
                oo9 oo9VarL = ksb.l(obj);
                oo9VarL.a = al7.a;
                long jB = ztbVar.d().b();
                bb5 b75Var = new b75(u49Var, oo9VarL, jf3Var, 4);
                fzbVar.a = oo9VarL;
                fzbVar.c = 1;
                Object objJ = ztbVar.j(jB, b75Var, fzbVar);
                Object obj2 = zh3.a;
                if (objJ == obj2) {
                    return obj2;
                }
                oo9Var = oo9VarL;
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oo9Var = fzbVar.a;
                mwc.g(obj);
            }
            return oo9Var.a;
        } catch (PointerEventTimeoutCancellationException unused) {
            return cl7.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    /* JADX WARN: Code duplicated, block: B:30:0x008f  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cd A[LOOP:1: B:23:0x006e->B:44:0x00cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x007c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00ad -> B:13:0x0031). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object j(defpackage.ztb r17, defpackage.u49 r18, defpackage.rp0 r19) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hzb.j(ztb, u49, rp0):java.lang.Object");
    }
}
