package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ej {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;

    public ej() {
        bn4 bn4Var = bn4.a;
        this.a = bn4Var;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        clb clbVarA = anf.a(bn4Var);
        this.e = clbVarA;
        this.f = clbVarA;
        clb clbVarA2 = anf.a(0);
        this.g = clbVarA2;
        this.h = clbVarA2;
        clb clbVarA3 = anf.a(Boolean.FALSE);
        this.i = clbVarA3;
        this.j = clbVarA3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public Object a(f78 f78Var, cj cjVar, kf3 kf3Var) {
        zi ziVar;
        Function1 function1 = (Function1) this.d;
        mbb mbbVar = (mbb) this.k;
        if (kf3Var instanceof zi) {
            ziVar = (zi) kf3Var;
            int i = ziVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ziVar.c = i - Integer.MIN_VALUE;
            } else {
                ziVar = new zi(this, kf3Var);
            }
        } else {
            ziVar = new zi(this, kf3Var);
        }
        Object obj = ziVar.a;
        int i2 = ziVar.c;
        try {
            if (i2 == 0) {
                mwc.g(obj);
                bc6 bc6Var = (bc6) this.e;
                jf3 jf3Var = null;
                ea eaVar = new ea(this, cjVar, jf3Var, 3);
                ziVar.c = 1;
                bc6Var.getClass();
                Object objD = qkf.d(new aw(f78Var, bc6Var, eaVar, jf3Var, 10), ziVar);
                zh3 zh3Var = zh3.a;
                if (objD == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            Object objA = e().a(mbbVar.k());
            if (objA != null && Math.abs(mbbVar.k() - e().d(objA)) <= 0.5f && ((Boolean) function1.invoke(objA)).booleanValue()) {
                i(objA);
            }
            return iic.a;
        } catch (Throwable th) {
            Object objA2 = e().a(mbbVar.k());
            if (objA2 == null || Math.abs(mbbVar.k() - e().d(objA2)) > 0.5f || !((Boolean) function1.invoke(objA2)).booleanValue()) {
                throw th;
            }
            i(objA2);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    public Object b(Object obj, f78 f78Var, db5 db5Var, kf3 kf3Var) throws Throwable {
        aj ajVar;
        Function1 function1 = (Function1) this.d;
        mbb mbbVar = (mbb) this.k;
        if (kf3Var instanceof aj) {
            ajVar = (aj) kf3Var;
            int i = ajVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ajVar.c = i - Integer.MIN_VALUE;
            } else {
                ajVar = new aj(this, kf3Var);
            }
        } else {
            ajVar = new aj(this, kf3Var);
        }
        aj ajVar2 = ajVar;
        Object obj2 = ajVar2.a;
        int i2 = ajVar2.c;
        jf3 jf3Var = null;
        try {
            if (i2 == 0) {
                mwc.g(obj2);
                if (e().a.containsKey(obj)) {
                    bc6 bc6Var = (bc6) this.e;
                    try {
                        z9 z9Var = new z9(this, obj, db5Var, jf3Var, 4);
                        ajVar2.c = 1;
                        bc6Var.getClass();
                        Object objD = qkf.d(new aw(f78Var, bc6Var, z9Var, jf3Var, 10), ajVar2);
                        zh3 zh3Var = zh3.a;
                        if (objD == zh3Var) {
                            return zh3Var;
                        }
                    } catch (Throwable th) {
                        th = th;
                        jf3Var = null;
                        j(jf3Var);
                        Object objA = e().a(mbbVar.k());
                        if (objA != null && Math.abs(mbbVar.k() - e().d(objA)) <= 0.5f && ((Boolean) function1.invoke(objA)).booleanValue()) {
                            i(objA);
                        }
                        throw th;
                    }
                } else {
                    i(obj);
                }
                return iic.a;
            }
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj2);
            j(null);
            Object objA2 = e().a(mbbVar.k());
            if (objA2 != null && Math.abs(mbbVar.k() - e().d(objA2)) <= 0.5f && ((Boolean) function1.invoke(objA2)).booleanValue()) {
                i(objA2);
            }
            return iic.a;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Object c(float f, float f2, Object obj) {
        qv0 qv0Var = (qv0) this.a;
        zo7 zo7VarE = e();
        float fD = zo7VarE.d(obj);
        float fFloatValue = ((Number) ((ma5) this.b).invoke()).floatValue();
        if (fD != f && !Float.isNaN(fD)) {
            if (fD < f) {
                if (f2 >= fFloatValue) {
                    Object objB = zo7VarE.b(f, true);
                    objB.getClass();
                    return objB;
                }
                Object objB2 = zo7VarE.b(f, true);
                objB2.getClass();
                if (f >= Math.abs(Math.abs(((Number) qv0Var.invoke(Float.valueOf(Math.abs(zo7VarE.d(objB2) - fD)))).floatValue()) + fD)) {
                    return objB2;
                }
            } else {
                if (f2 <= (-fFloatValue)) {
                    Object objB3 = zo7VarE.b(f, false);
                    objB3.getClass();
                    return objB3;
                }
                Object objB4 = zo7VarE.b(f, false);
                objB4.getClass();
                float fAbs = Math.abs(fD - Math.abs(((Number) qv0Var.invoke(Float.valueOf(Math.abs(fD - zo7VarE.d(objB4))))).floatValue()));
                if (f >= 0.0f ? f <= fAbs : Math.abs(f) >= fAbs) {
                    return objB4;
                }
            }
        }
        return obj;
    }

    public dl2 d(String str) {
        Object next;
        str.getClass();
        Iterator it = p9f.j((List) this.a, (HashMap) this.b, (HashMap) this.c, fn4.a).iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((dl2) next).a.a.equals(str)) {
                return (dl2) next;
            }
        }
        next = null;
        return (dl2) next;
    }

    public zo7 e() {
        return (zo7) ((tbb) ((y68) this.i)).getValue();
    }

    public float f(float f) {
        Float fValueOf;
        mbb mbbVar = (mbb) this.k;
        float fK = (Float.isNaN(mbbVar.k()) ? 0.0f : mbbVar.k()) + f;
        float fC = e().c();
        Collection collectionValues = e().a.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        if (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.max(fFloatValue, ((Number) it.next()).floatValue());
            }
            fValueOf = Float.valueOf(fFloatValue);
        } else {
            fValueOf = null;
        }
        return pj1.c(fK, fC, fValueOf != null ? fValueOf.floatValue() : Float.NaN);
    }

    public void g() {
        List listJ = p9f.j((List) this.a, (HashMap) this.b, (HashMap) this.c, (HashSet) this.d);
        ((clb) this.e).k(null, listJ);
        yy yyVar = (yy) this.l;
        if (yyVar != null) {
            yyVar.invoke(listJ);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listJ) {
            m92 m92Var = ((dl2) obj).a;
            if (f92.a.contains(m92Var.b) && !m92Var.j) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            i += ((dl2) obj2).c;
        }
        clb clbVar = (clb) this.g;
        if (((Number) clbVar.getValue()).intValue() != i) {
            clbVar.k(null, Integer.valueOf(i));
        }
        if (!listJ.isEmpty()) {
            Iterator it = listJ.iterator();
            while (it.hasNext()) {
                if (((dl2) it.next()).a.o) {
                    z = true;
                    break;
                }
            }
        }
        clb clbVar2 = (clb) this.i;
        if (((Boolean) clbVar2.getValue()).booleanValue() != z) {
            clbVar2.k(null, Boolean.valueOf(z));
        }
    }

    public float h() {
        mbb mbbVar = (mbb) this.k;
        if (!Float.isNaN(mbbVar.k())) {
            return mbbVar.k();
        }
        oq3.j("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        return 0.0f;
    }

    public void i(Object obj) {
        ((tbb) ((y68) this.g)).setValue(obj);
    }

    public void j(Object obj) {
        ((tbb) ((y68) this.h)).setValue(obj);
    }

    public void k() {
        gh3 gh3Var = (gh3) this.m;
        if (gh3Var != null) {
            gh3Var.i();
        }
        this.m = null;
        bn4 bn4Var = bn4.a;
        this.a = bn4Var;
        ((HashMap) this.b).clear();
        ((HashMap) this.c).clear();
        ((HashSet) this.d).clear();
        ((clb) this.e).k(null, bn4Var);
        clb clbVar = (clb) this.g;
        if (((Number) clbVar.getValue()).intValue() != 0) {
            clbVar.k(null, 0);
        }
        clb clbVar2 = (clb) this.i;
        if (((Boolean) clbVar2.getValue()).booleanValue()) {
            clbVar2.k(null, Boolean.FALSE);
        }
    }
}
