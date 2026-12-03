package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class aq5 {
    public final yx5 a;
    public final long b;
    public final q1 c;
    public final cf3 d;
    public final f40 e;
    public long f;
    public final ArrayList g;
    public final HashSet h;
    public final HashMap i;
    public long j;
    public boolean k;
    public long l;
    public long m;
    public ekb n;
    public boolean o;

    public aq5(yx5 yx5Var, long j, q1 q1Var) {
        yx5Var.getClass();
        this.a = yx5Var;
        this.b = j;
        this.c = q1Var;
        xrb xrbVarB = f6f.b();
        fv3 fv3Var = q84.a;
        this.d = qkf.a(jkf.u(xrbVarB, in7.a));
        this.e = new f40();
        this.g = new ArrayList();
        this.h = new HashSet();
        this.i = new HashMap();
        this.k = true;
    }

    public final vp5 a(String str, String str2, List list, byte[] bArr) {
        String str3;
        Object obj;
        boolean z = str.equals("GET") && bArr == null;
        f40 f40Var = this.e;
        if (z) {
            ArrayList arrayListE0 = jv2.e0(this.g, f40Var);
            int size = arrayListE0.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    str3 = str2;
                    obj = null;
                    break;
                }
                obj = arrayListE0.get(i);
                i++;
                vp5 vp5Var = (vp5) obj;
                if (vp5Var.b) {
                    str3 = str2;
                    if (((String) vp5Var.a.d).equals(str3)) {
                        break;
                    }
                }
            }
            vp5 vp5Var2 = (vp5) obj;
            if (vp5Var2 != null) {
                if (vp5Var2.d.size() <= 256) {
                    return vp5Var2;
                }
                return null;
            }
        } else {
            str3 = str2;
        }
        long length = ((long) (bArr != null ? bArr.length : 0)) + ((long) str3.length());
        Iterator it = list.iterator();
        long j = 0;
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            long length2 = 0;
            while (it2.hasNext()) {
                length2 += (long) ((String) it2.next()).length();
            }
            j += length2;
        }
        long j2 = j + length;
        if (f40Var.c >= 256) {
            return null;
        }
        long j3 = this.f + j2;
        if (j3 > 33554432) {
            return null;
        }
        this.f = j3;
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        vp5 vp5Var3 = new vp5(new t85(uuidRandomUUID, str, str3, list, bArr, this.b), z, j2);
        f40Var.addLast(vp5Var3);
        return vp5Var3;
    }

    public final void b() {
        ekb ekbVar = this.n;
        jf3 jf3Var = null;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.n = null;
        while (!this.o && this.k) {
            ArrayList arrayList = this.g;
            if (this.h.size() + arrayList.size() >= 4) {
                return;
            }
            f40 f40Var = this.e;
            if (f40Var.isEmpty()) {
                return;
            }
            long j = this.m;
            long jUptimeMillis = j == 0 ? 0L : j - SystemClock.uptimeMillis();
            cf3 cf3Var = this.d;
            if (jUptimeMillis > 0) {
                aq5 aq5Var = this;
                aq5Var.n = wye.e(cf3Var, null, null, new ir(jUptimeMillis, aq5Var, jf3Var, 7), 3);
                return;
            }
            aq5 aq5Var2 = this;
            vp5 vp5Var = (vp5) f40Var.removeFirst();
            aq5Var2.f -= vp5Var.c;
            arrayList.add(vp5Var);
            ekb ekbVarE = wye.e(cf3Var, null, null, new zp5(aq5Var2, vp5Var, jf3Var, 1), 3);
            vp5Var.e = ekbVarE;
            ekbVarE.invokeOnCompletion(new l83(24, aq5Var2, vp5Var));
            this = aq5Var2;
        }
    }
}
