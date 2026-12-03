package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlinx.coroutines.flow.internal.ChildCancelledException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gp1 implements x25 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gp1(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00de A[Catch: all -> 0x00f9, TryCatch #2 {all -> 0x00f9, blocks: (B:40:0x00d8, B:42:0x00de, B:47:0x00fc), top: B:68:0x00d8 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0113  */
    /* JADX WARN: Code duplicated, block: B:54:0x0123 A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:15:0x003f, B:52:0x011d, B:54:0x0123, B:22:0x0059, B:51:0x0116, B:38:0x00ce), top: B:64:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:? A[LOOP:0: B:52:0x011d->B:73:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:? A[LOOP:1: B:68:0x00d8->B:77:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [oo9] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.lang.Object, oo9] */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.lang.Object, oo9] */
    public Object b(uo1 uo1Var, jf3 jf3Var) throws Throwable {
        z35 z35Var;
        wa9 wa9Var;
        l78 l78Var;
        ?? r14;
        Object obj;
        List list;
        wa9 wa9Var2;
        Iterator it;
        l78 l78Var2;
        Object obj2;
        ?? r15;
        ?? r12;
        l78 l78Var3;
        un7 un7Var;
        ?? r13;
        Iterator it2;
        ?? r0 = (oo9) this.b;
        if (jf3Var instanceof z35) {
            z35Var = (z35) jf3Var;
            int i = z35Var.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                z35Var.Y = i - Integer.MIN_VALUE;
            } else {
                z35Var = new z35(this, jf3Var);
            }
        } else {
            z35Var = new z35(this, jf3Var);
        }
        Object obj3 = z35Var.g;
        int i2 = z35Var.Y;
        iic iicVar = iic.a;
        zh3 zh3Var = zh3.a;
        try {
            if (i2 == 0) {
                mwc.g(obj3);
                Object obj4 = r0.a;
                uo1Var.getClass();
                if (!(uo1Var instanceof bjc)) {
                    x21.d();
                    return null;
                }
                Object objInvoke = ((bjc) uo1Var).a.invoke(obj4);
                if (r0.a == objInvoke) {
                    return iicVar;
                }
                r0.a = objInvoke;
                n78 n78Var = (n78) this.c;
                List list2 = (List) this.d;
                wa9Var = (wa9) this.e;
                z35Var.a = objInvoke;
                z35Var.b = n78Var;
                z35Var.c = list2;
                z35Var.d = wa9Var;
                z35Var.e = r0;
                z35Var.Y = 1;
                if (n78Var.f(z35Var) != zh3Var) {
                    l78Var = n78Var;
                    r14 = r0;
                    obj = objInvoke;
                    list = list2;
                }
                return zh3Var;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    it = z35Var.f;
                    oo9 oo9Var = z35Var.e;
                    wa9Var2 = z35Var.d;
                    List list3 = (List) z35Var.c;
                    l78 l78Var4 = (l78) z35Var.b;
                    obj2 = z35Var.a;
                    try {
                        mwc.g(obj3);
                        r15 = oo9Var;
                        list = list3;
                        l78Var2 = l78Var4;
                        while (it.hasNext()) {
                            try {
                                un7Var = (un7) it.next();
                                z35Var.a = obj2;
                                z35Var.b = l78Var2;
                                z35Var.c = list;
                                z35Var.d = wa9Var2;
                                z35Var.e = r15;
                                z35Var.f = it;
                                z35Var.Y = 2;
                                if (un7Var.a(obj2, z35Var) == zh3Var) {
                                    return zh3Var;
                                }
                            } catch (Throwable th) {
                                th = th;
                                r0 = l78Var2;
                                ((n78) r0).h(null);
                                throw th;
                            }
                        }
                        z35Var.a = l78Var2;
                        z35Var.b = list;
                        z35Var.c = r15;
                        z35Var.d = null;
                        z35Var.e = null;
                        z35Var.f = null;
                        z35Var.Y = 3;
                        if (wa9Var2.e.d(z35Var, obj2) != zh3Var) {
                            r12 = r15;
                            l78Var3 = l78Var2;
                            z35Var = z35Var;
                            Iterator it3 = list.iterator();
                            r13 = r12;
                            it2 = it3;
                            r0 = l78Var3;
                        }
                        return zh3Var;
                    } catch (Throwable th2) {
                        th = th2;
                        r0 = l78Var4;
                        ((n78) r0).h(null);
                        throw th;
                    }
                }
                if (i2 == 3) {
                    oo9 oo9Var2 = (oo9) z35Var.c;
                    list = (List) z35Var.b;
                    l78 l78Var5 = (l78) z35Var.a;
                    mwc.g(obj3);
                    l78Var3 = l78Var5;
                    r12 = oo9Var2;
                    Iterator it4 = list.iterator();
                    r13 = r12;
                    it2 = it4;
                    r0 = l78Var3;
                } else {
                    if (i2 != 4) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it2 = (Iterator) z35Var.c;
                    oo9 oo9Var3 = (oo9) z35Var.b;
                    l78 l78Var6 = (l78) z35Var.a;
                    mwc.g(obj3);
                    r0 = l78Var6;
                    r13 = oo9Var3;
                }
                while (it2.hasNext()) {
                    un7 un7Var2 = (un7) it2.next();
                    Object obj5 = r13.a;
                    z35Var.a = r0;
                    z35Var.b = r13;
                    z35Var.c = it2;
                    z35Var.Y = 4;
                    un7Var2.b(obj5);
                    if (iicVar == zh3Var) {
                        return zh3Var;
                    }
                }
                ((n78) r0).h(null);
                return iicVar;
            }
            oo9 oo9Var4 = z35Var.e;
            wa9Var = z35Var.d;
            list = (List) z35Var.c;
            l78 l78Var7 = (l78) z35Var.b;
            obj = z35Var.a;
            mwc.g(obj3);
            r14 = oo9Var4;
            l78Var = l78Var7;
            l78 l78Var8 = l78Var;
            wa9Var2 = wa9Var;
            it = list.iterator();
            l78Var2 = l78Var8;
            obj2 = obj;
            r15 = r14;
            while (it.hasNext()) {
                un7Var = (un7) it.next();
                z35Var.a = obj2;
                z35Var.b = l78Var2;
                z35Var.c = list;
                z35Var.d = wa9Var2;
                z35Var.e = r15;
                z35Var.f = it;
                z35Var.Y = 2;
                if (un7Var.a(obj2, z35Var) == zh3Var) {
                    return zh3Var;
                }
            }
            z35Var.a = l78Var2;
            z35Var.b = list;
            z35Var.c = r15;
            z35Var.d = null;
            z35Var.e = null;
            z35Var.f = null;
            z35Var.Y = 3;
            if (wa9Var2.e.d(z35Var, obj2) != zh3Var) {
                r12 = r15;
                l78Var3 = l78Var2;
                z35Var = z35Var;
                Iterator it5 = list.iterator();
                r13 = r12;
                it2 = it5;
                r0 = l78Var3;
                while (it2.hasNext()) {
                    un7 un7Var3 = (un7) it2.next();
                    Object obj6 = r13.a;
                    z35Var.a = r0;
                    z35Var.b = r13;
                    z35Var.c = it2;
                    z35Var.Y = 4;
                    un7Var3.b(obj6);
                    if (iicVar == zh3Var) {
                    }
                }
                ((n78) r0).h(null);
                return iicVar;
            }
            return zh3Var;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00ff  */
    @Override // defpackage.x25
    public final Object emit(Object obj, jf3 jf3Var) {
        fp1 fp1Var;
        int i = this.a;
        boolean z = true;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.e;
        iic iicVar = iic.a;
        Object obj5 = this.b;
        switch (i) {
            case 0:
                oo9 oo9Var = (oo9) obj5;
                if (jf3Var instanceof fp1) {
                    fp1Var = (fp1) jf3Var;
                    int i2 = fp1Var.d;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        fp1Var.d = i2 - Integer.MIN_VALUE;
                    } else {
                        fp1Var = new fp1(this, jf3Var);
                    }
                } else {
                    fp1Var = new fp1(this, jf3Var);
                }
                Object obj6 = fp1Var.b;
                int i3 = fp1Var.d;
                if (i3 == 0) {
                    mwc.g(obj6);
                    dm6 dm6Var = (dm6) oo9Var.a;
                    if (dm6Var != null) {
                        dm6Var.cancel(new ChildCancelledException("Child of the scoped flow was cancelled"));
                        fp1Var.a = obj;
                        fp1Var.d = 1;
                        Object objJoin = dm6Var.join(fp1Var);
                        zh3 zh3Var = zh3.a;
                        if (objJoin == zh3Var) {
                            return zh3Var;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = fp1Var.a;
                    mwc.g(obj6);
                }
                oo9Var.a = wye.e((xh3) obj3, null, bi3.d, new ep1((hp1) obj2, (x25) obj4, obj, null), 1);
                return iicVar;
            case 1:
                l3c l3cVar = (l3c) obj2;
                t17 t17Var = (t17) obj5;
                if (((Boolean) obj).booleanValue() && t17Var.b()) {
                    xjf.D((u4c) obj3, t17Var, l3cVar.l(), (l56) obj4, l3cVar.b);
                } else {
                    xjf.l(t17Var);
                }
                return iicVar;
            case 2:
                hb6 hb6Var = (hb6) obj;
                mo9 mo9Var = (mo9) obj2;
                mo9 mo9Var2 = (mo9) obj3;
                mo9 mo9Var3 = (mo9) obj5;
                if (hb6Var instanceof e89) {
                    mo9Var3.a++;
                } else if ((hb6Var instanceof f89) || (hb6Var instanceof d89)) {
                    mo9Var3.a--;
                } else if (hb6Var instanceof np5) {
                    mo9Var2.a++;
                } else if (hb6Var instanceof op5) {
                    mo9Var2.a--;
                } else if (hb6Var instanceof q45) {
                    mo9Var.a++;
                } else if (hb6Var instanceof r45) {
                    mo9Var.a--;
                }
                boolean z2 = false;
                boolean z3 = mo9Var3.a > 0;
                boolean z4 = mo9Var2.a > 0;
                boolean z5 = mo9Var.a > 0;
                os3 os3Var = (os3) obj4;
                if (os3Var.D1 != z3) {
                    os3Var.D1 = z3;
                    z2 = true;
                }
                if (os3Var.E1 != z4) {
                    os3Var.E1 = z4;
                    z2 = true;
                }
                if (os3Var.F1 != z5) {
                    os3Var.F1 = z5;
                } else {
                    z = z2;
                }
                if (z) {
                    pof.b(os3Var);
                }
                return iicVar;
            case 3:
                return b((uo1) obj, jf3Var);
            default:
                co0 co0Var = (co0) obj;
                if (!((Boolean) ((wr9) obj5).invoke()).booleanValue()) {
                    return iicVar;
                }
                String str = ((fha) obj3).a;
                Set set = i1a.a;
                ((y68) obj4).setValue(str);
                return ((yr) obj2).g(jf3Var, new Float(co0Var.c));
        }
    }
}
