package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ap5 {
    public int a;
    public float b;
    public final Object c;

    public ap5(d5c d5cVar) {
        this.c = d5cVar;
        this.a = -1;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public float a(int i, boolean z, boolean z2, boolean z3) {
        boolean z4;
        d5c d5cVar = (d5c) this.c;
        int i2 = 1;
        if (z) {
            int iC = f3f.c(d5cVar.f, i, z);
            int lineStart = d5cVar.f.getLineStart(iC);
            int iF = d5cVar.f(iC);
            if (i == lineStart || i == iF) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        int i3 = i * 4;
        if (!z3) {
            i2 = z4 ? 2 : 3;
        } else if (z4) {
            i2 = 0;
        }
        int i4 = i3 + i2;
        if (this.a == i4) {
            return this.b;
        }
        float fI = z3 ? d5cVar.i(i, z) : d5cVar.j(i, z);
        if (z2) {
            this.a = i4;
            this.b = fI;
        }
        return fI;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(float f, kf3 kf3Var) {
        iq9 iq9Var;
        if (kf3Var instanceof iq9) {
            iq9Var = (iq9) kf3Var;
            int i = iq9Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                iq9Var.c = i - Integer.MIN_VALUE;
            } else {
                iq9Var = new iq9(this, kf3Var);
            }
        } else {
            iq9Var = new iq9(this, kf3Var);
        }
        Object objInvoke = iq9Var.a;
        int i2 = iq9Var.c;
        if (i2 == 0) {
            mwc.g(objInvoke);
            f43 f43Var = (f43) this.c;
            Float f2 = new Float(f);
            iq9Var.c = 1;
            objInvoke = f43Var.invoke(f2, iq9Var);
            zh3 zh3Var = zh3.a;
            if (objInvoke == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objInvoke);
        }
        this.b += ((Number) objInvoke).floatValue();
        return iic.a;
    }

    public ap5(int i, f43 f43Var) {
        this.a = i;
        this.c = f43Var;
    }
}
