package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dyc {
    public static int f;
    public ArrayList a;
    public int b;
    public int c;
    public ArrayList d;
    public int e;

    public final void a(ArrayList arrayList) {
        int size = this.a.size();
        if (this.e != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                dyc dycVar = (dyc) arrayList.get(i);
                if (this.e == dycVar.b) {
                    c(this.c, dycVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(s47 s47Var, int i) {
        int iN;
        int iN2;
        ArrayList arrayList = this.a;
        if (arrayList.size() == 0) {
            return 0;
        }
        ad3 ad3Var = ((zc3) arrayList.get(0)).S;
        s47Var.t();
        ad3Var.b(s47Var, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((zc3) arrayList.get(i2)).b(s47Var, false);
        }
        if (i == 0 && ad3Var.y0 > 0) {
            l3f.b(ad3Var, s47Var, arrayList, 0);
        }
        if (i == 1 && ad3Var.z0 > 0) {
            l3f.b(ad3Var, s47Var, arrayList, 1);
        }
        try {
            s47Var.p();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.d = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            zc3 zc3Var = (zc3) arrayList.get(i3);
            dy6 dy6Var = new dy6(15);
            new WeakReference(zc3Var);
            s47.n(zc3Var.H);
            s47.n(zc3Var.I);
            s47.n(zc3Var.J);
            s47.n(zc3Var.K);
            s47.n(zc3Var.L);
            this.d.add(dy6Var);
        }
        if (i == 0) {
            iN = s47.n(ad3Var.H);
            iN2 = s47.n(ad3Var.J);
            s47Var.t();
        } else {
            iN = s47.n(ad3Var.I);
            iN2 = s47.n(ad3Var.K);
            s47Var.t();
        }
        return iN2 - iN;
    }

    public final void c(int i, dyc dycVar) {
        int i2 = dycVar.b;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            zc3 zc3Var = (zc3) obj;
            ArrayList arrayList2 = dycVar.a;
            if (!arrayList2.contains(zc3Var)) {
                arrayList2.add(zc3Var);
            }
            if (i == 0) {
                zc3Var.m0 = i2;
            } else {
                zc3Var.n0 = i2;
            }
        }
        this.e = i2;
    }

    public final String toString() {
        String str;
        int i = this.c;
        if (i == 0) {
            str = "Horizontal";
        } else if (i == 1) {
            str = "Vertical";
        } else {
            str = i == 2 ? "Both" : "Unknown";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(" [");
        String strH = ch0.h(this.b, "] <", sb);
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            StringBuilder sbL = ih1.l(strH, " ");
            sbL.append(((zc3) obj).g0);
            strH = sbL.toString();
        }
        return strH.concat(" >");
    }
}
