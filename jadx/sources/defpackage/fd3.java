package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fd3 implements o8b, bw6 {
    public long b;
    public ArrayList c;

    @Override // defpackage.bw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        h(j);
        p09 p09VarZ = fs7Var.z(j);
        return ls7Var.w(p09VarZ.a, p09VarZ.b, cn4.a, new e2(p09VarZ, 13));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.o8b
    public final Object f(jf3 jf3Var) throws Throwable {
        ed3 ed3Var;
        oo9 oo9Var;
        Throwable th;
        k74 i74Var;
        if (jf3Var instanceof ed3) {
            ed3Var = (ed3) jf3Var;
            int i = ed3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ed3Var.d = i - Integer.MIN_VALUE;
            } else {
                ed3Var = new ed3(this, (kf3) jf3Var);
            }
        } else {
            ed3Var = new ed3(this, (kf3) jf3Var);
        }
        Object obj = ed3Var.b;
        int i2 = ed3Var.d;
        if (i2 == 0) {
            mwc.g(obj);
            if (bd3.k(this.b)) {
                oo9 oo9Var2 = new oo9();
                try {
                    ed3Var.a = oo9Var2;
                    ed3Var.d = 1;
                    ji1 ji1Var = new ji1(1, kxe.j(ed3Var));
                    ji1Var.u();
                    oo9Var2.a = ji1Var;
                    this.c.add(ji1Var);
                    Object objS = ji1Var.s();
                    zh3 zh3Var = zh3.a;
                    if (objS == zh3Var) {
                        return zh3Var;
                    }
                    oo9Var = oo9Var2;
                    ArrayList arrayList = this.c;
                    gfc.b(arrayList).remove(oo9Var.a);
                } catch (Throwable th2) {
                    oo9Var = oo9Var2;
                    th = th2;
                    ArrayList arrayList2 = this.c;
                    gfc.b(arrayList2).remove(oo9Var.a);
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oo9Var = ed3Var.a;
            try {
                mwc.g(obj);
                ArrayList arrayList3 = this.c;
                gfc.b(arrayList3).remove(oo9Var.a);
            } catch (Throwable th3) {
                th = th3;
                ArrayList arrayList4 = this.c;
                gfc.b(arrayList4).remove(oo9Var.a);
                throw th;
            }
        }
        long j = this.b;
        int iH = bd3.h(j);
        k74 i74Var2 = j74.a;
        if (iH != Integer.MAX_VALUE) {
            i74.a(iH);
            i74Var = new i74(iH);
        } else {
            i74Var = i74Var2;
        }
        int iG = bd3.g(j);
        if (iG != Integer.MAX_VALUE) {
            i74.a(iG);
            i74Var2 = new i74(iG);
        }
        return new b8b(i74Var, i74Var2);
    }

    public final void h(long j) {
        this.b = j;
        if (bd3.k(j)) {
            return;
        }
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return;
        }
        this.c = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jf3) obj).resumeWith(iic.a);
        }
    }
}
