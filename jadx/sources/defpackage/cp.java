package defpackage;

import android.media.MediaCodec;
import androidx.media3.common.b;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cp implements Comparator {
    public final /* synthetic */ int a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.a;
        sx2 sx2Var = ux2.a;
        int i2 = 1;
        switch (i) {
            case 0:
                return rg6.e(((fa9) obj2).a, ((fa9) obj).a);
            case 1:
                return Integer.bitCount(((Integer) obj2).intValue()) - Integer.bitCount(((Integer) obj).intValue());
            case 2:
                return Integer.compare(((b) obj2).k, ((b) obj).k);
            case 3:
                return Integer.compare(((pn1) obj2).b, ((pn1) obj).b);
            case 4:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 5:
                return Integer.compare(((lw3) ((List) obj).get(0)).f, ((lw3) ((List) obj2).get(0)).f);
            case 6:
                List list = (List) obj;
                List list2 = (List) obj2;
                int i3 = 9;
                int i4 = 10;
                return sx2.h(sw3.c((sw3) Collections.max(list, new cp(i3)), (sw3) Collections.max(list2, new cp(i3)))).a(list.size(), list2.size()).d((sw3) Collections.max(list, new cp(i4)), (sw3) Collections.max(list2, new cp(i4)), new cp(i4)).g();
            case 7:
                return ((kw3) Collections.max((List) obj)).compareTo((kw3) Collections.max((List) obj2));
            case 8:
                return ((pw3) ((List) obj).get(0)).compareTo((pw3) ((List) obj2).get(0));
            case 9:
                return sw3.c((sw3) obj, (sw3) obj2);
            case 10:
                sw3 sw3Var = (sw3) obj;
                sw3 sw3Var2 = (sw3) obj2;
                boolean z = sw3Var.e;
                int i5 = sw3Var.Z;
                zm8 zm8VarA = (z && sw3Var.X) ? tw3.k : tw3.k.a();
                sw3Var.f.getClass();
                ux2 ux2VarD = sx2Var.e(sw3Var.M1, sw3Var2.M1).d(Integer.valueOf(sw3Var.y1), Integer.valueOf(sw3Var2.y1), zm8VarA);
                if (sw3Var.I1 && sw3Var.K1) {
                    ux2VarD = ux2VarD.a(sw3Var.L1, sw3Var2.L1);
                }
                return ux2VarD.e(sw3Var.J1, sw3Var2.J1).d(Integer.valueOf(i5), Integer.valueOf(sw3Var2.Z), zm8VarA).g();
            case 11:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i6 = 0; i6 < bArr.length; i6++) {
                    byte b = bArr[i6];
                    byte b2 = bArr2[i6];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case 12:
                return rg6.e(((ah6) obj).b, ((ah6) obj2).b);
            case 13:
                sa6 sa6Var = (sa6) obj;
                sa6 sa6Var2 = (sa6) obj2;
                return (sa6Var.b - sa6Var.a) - (sa6Var2.b - sa6Var2.a);
            case 14:
                lw6 lw6Var = (lw6) obj;
                lw6 lw6Var2 = (lw6) obj2;
                float f = lw6Var.U1.p.T1;
                float f2 = lw6Var2.U1.p.T1;
                return f == f2 ? rg6.e(lw6Var.x(), lw6Var2.x()) : Float.compare(f, f2);
            case 15:
                return rg6.e(((mz6) obj).getIndex(), ((mz6) obj2).getIndex());
            case 16:
                ((uac) obj).getClass();
                ((uac) obj2).getClass();
                return Integer.compare(1, 1);
            case 17:
                return ((ai0) obj).a.compareTo(((ai0) obj2).a);
            case 18:
                return ((r9b) obj).a - ((r9b) obj2).a;
            case 19:
                return Float.compare(((r9b) obj).c, ((r9b) obj2).c);
            case 20:
                bab babVar = (bab) obj;
                bab babVar2 = (bab) obj2;
                return sx2Var.b(babVar.a, babVar2.a).b(babVar.b, babVar2.b).a(babVar.c, babVar2.c).g();
            case 21:
                nhb nhbVar = (nhb) obj;
                nhb nhbVar2 = (nhb) obj2;
                int iCompare = Integer.compare(nhbVar2.b, nhbVar.b);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompareTo = nhbVar.c.compareTo(nhbVar2.c);
                return iCompareTo != 0 ? iCompareTo : nhbVar.d.compareTo(nhbVar2.d);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                nhb nhbVar3 = (nhb) obj;
                nhb nhbVar4 = (nhb) obj2;
                int iCompare2 = Integer.compare(nhbVar4.a, nhbVar3.a);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompareTo2 = nhbVar4.c.compareTo(nhbVar3.c);
                return iCompareTo2 != 0 ? iCompareTo2 : nhbVar4.d.compareTo(nhbVar3.d);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                tj0 tj0Var = (tj0) obj2;
                Class cls = ((tj0) obj).a.j;
                int i7 = cls == MediaCodec.class ? 2 : (cls == r89.class || cls == unb.class) ? 0 : 1;
                Class cls2 = tj0Var.a.j;
                if (cls2 == MediaCodec.class) {
                    i2 = 2;
                } else if (cls2 == r89.class || cls2 == unb.class) {
                    i2 = 0;
                }
                return i7 - i2;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return Integer.compare(((hxc) obj).a.b, ((hxc) obj2).a.b);
            default:
                return Long.compare(((gxc) obj).b, ((gxc) obj2).b);
        }
    }

    public /* synthetic */ cp(int i) {
        this.a = i;
    }
}
