package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cc6 extends hv2 {
    public final /* synthetic */ int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cc6(boolean z, int i) {
        super(z);
        this.q = i;
    }

    @Override // defpackage.wa8
    public final Object a(String str, Bundle bundle) {
        switch (this.q) {
            case 0:
                return (double[]) qq6.d(str, str, bundle);
            default:
                String[] strArr = (String[]) qq6.d(str, str, bundle);
                if (strArr != null) {
                    return x40.M(strArr);
                }
                return null;
        }
    }

    @Override // defpackage.wa8
    public final String b() {
        switch (this.q) {
            case 0:
                return "double[]";
            default:
                return "List<String?>";
        }
    }

    @Override // defpackage.wa8
    public final Object c(Object obj, String str) {
        switch (this.q) {
            case 0:
                double[] dArr = (double[]) obj;
                if (dArr == null) {
                    return new double[]{Double.parseDouble(str)};
                }
                double[] dArr2 = {Double.parseDouble(str)};
                int length = dArr.length;
                double[] dArrCopyOf = Arrays.copyOf(dArr, length + 1);
                System.arraycopy(dArr2, 0, dArrCopyOf, length, 1);
                return dArrCopyOf;
            default:
                List list = (List) obj;
                if (list != null) {
                    if (str.equals("null")) {
                        str = null;
                    }
                    return jv2.e0(list, kv2.m(str));
                }
                if (str.equals("null")) {
                    str = null;
                }
                return kv2.m(str);
        }
    }

    @Override // defpackage.wa8
    public final Object d(String str) {
        switch (this.q) {
            case 0:
                return new double[]{Double.parseDouble(str)};
            default:
                if (str.equals("null")) {
                    str = null;
                }
                return kv2.m(str);
        }
    }

    @Override // defpackage.wa8
    public final void e(Bundle bundle, String str, Object obj) {
        switch (this.q) {
            case 0:
                str.getClass();
                bundle.putDoubleArray(str, (double[]) obj);
                break;
            default:
                List list = (List) obj;
                str.getClass();
                bundle.putStringArray(str, list != null ? (String[]) list.toArray(new String[0]) : null);
                break;
        }
    }

    @Override // defpackage.hv2
    public final Object g() {
        switch (this.q) {
            case 0:
                return new double[0];
            default:
                return bn4.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [bn4] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
    @Override // defpackage.hv2
    public final List h(Object obj) {
        int i = this.q;
        ?? arrayList = bn4.a;
        switch (i) {
            case 0:
                double[] dArr = (double[]) obj;
                if (dArr != null) {
                    List listI = x40.I(dArr);
                    arrayList = new ArrayList(kv2.d(listI, 10));
                    Iterator it = listI.iterator();
                    while (it.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it.next()).doubleValue()));
                    }
                }
                break;
            default:
                List list = (List) obj;
                if (list != null) {
                    arrayList = new ArrayList(kv2.d(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(Uri.encode((String) it2.next()));
                    }
                }
                break;
        }
        return arrayList;
    }
}
