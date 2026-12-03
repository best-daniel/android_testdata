package defpackage;

import com.pickle.client.protocol.account.AccountApiRequestError;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class aaa implements Function1 {
    public final /* synthetic */ int a;

    public /* synthetic */ aaa(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws UnsupportedEncodingException {
        ru ruVar;
        int i = this.a;
        iic iicVar = iic.a;
        z = false;
        boolean z = false;
        z = false;
        boolean z2 = false;
        switch (i) {
            case 0:
                if (rg6.d(obj, Boolean.FALSE)) {
                    return new nh8(9205357640488583168L);
                }
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                Float f = obj2 != null ? (Float) obj2 : null;
                f.getClass();
                float fFloatValue = f.floatValue();
                Object obj3 = list.get(1);
                Float f2 = obj3 != null ? (Float) obj3 : null;
                f2.getClass();
                return new nh8((((long) Float.floatToRawIntBits(fFloatValue)) << 32) | (((long) Float.floatToRawIntBits(f2.floatValue())) & 4294967295L));
            case 1:
                obj.getClass();
                List list2 = (List) obj;
                ArrayList arrayList = new ArrayList(list2.size());
                int size = list2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Object obj4 = list2.get(i2);
                    pg7 pg7Var = (rg6.d(obj4, Boolean.FALSE) || obj4 == null) ? null : (pg7) daa.z.b.invoke(obj4);
                    pg7Var.getClass();
                    arrayList.add(pg7Var);
                }
                return new qg7(arrayList);
            case 2:
                obj.getClass();
                return new pg7((String) obj);
            case 3:
                obj.getClass();
                List list3 = (List) obj;
                Object obj5 = list3.get(0);
                String str = obj5 != null ? (String) obj5 : null;
                str.getClass();
                Object obj6 = list3.get(1);
                return new v47(str, (rg6.d(obj6, Boolean.FALSE) || obj6 == null) ? null : (k5c) daa.i.b.invoke(obj6), null);
            case 4:
                obj.getClass();
                List list4 = (List) obj;
                Object obj7 = list4.get(0);
                float f3 = f47.b;
                caa caaVar = daa.B;
                Boolean bool = Boolean.FALSE;
                rg6.d(obj7, bool);
                f47 f47Var = obj7 != null ? (f47) caaVar.b.invoke(obj7) : null;
                f47Var.getClass();
                float f4 = f47Var.a;
                Object obj8 = list4.get(1);
                caa caaVar2 = daa.C;
                rg6.d(obj8, bool);
                h47 h47Var = obj8 != null ? (h47) caaVar2.b.invoke(obj8) : null;
                h47Var.getClass();
                int i3 = h47Var.a;
                Object obj9 = list4.get(2);
                caa caaVar3 = daa.D;
                rg6.d(obj9, bool);
                g47 g47Var = obj9 != null ? (g47) caaVar3.b.invoke(obj9) : null;
                g47Var.getClass();
                return new i47(i3, f4, g47Var.a);
            case 5:
                obj.getClass();
                float fFloatValue2 = ((Float) obj).floatValue();
                f47.a(fFloatValue2);
                return new f47(fFloatValue2);
            case 6:
                obj.getClass();
                return new h47(((Integer) obj).intValue());
            case 7:
                obj.getClass();
                List list5 = (List) obj;
                Object obj10 = list5.get(0);
                wu wuVar = obj10 != null ? (wu) obj10 : null;
                wuVar.getClass();
                Object obj11 = list5.get(2);
                Integer num = obj11 != null ? (Integer) obj11 : null;
                num.getClass();
                int iIntValue = num.intValue();
                Object obj12 = list5.get(3);
                Integer num2 = obj12 != null ? (Integer) obj12 : null;
                num2.getClass();
                int iIntValue2 = num2.intValue();
                Object obj13 = list5.get(4);
                String str2 = obj13 != null ? (String) obj13 : null;
                str2.getClass();
                switch (wuVar.ordinal()) {
                    case 0:
                        Object obj14 = list5.get(1);
                        tr8 tr8Var = (rg6.d(obj14, Boolean.FALSE) || obj14 == null) ? null : (tr8) daa.g.b.invoke(obj14);
                        tr8Var.getClass();
                        ruVar = new ru(iIntValue, iIntValue2, tr8Var, str2);
                        break;
                    case 1:
                        Object obj15 = list5.get(1);
                        jhb jhbVar = (rg6.d(obj15, Boolean.FALSE) || obj15 == null) ? null : (jhb) daa.h.b.invoke(obj15);
                        jhbVar.getClass();
                        ruVar = new ru(iIntValue, iIntValue2, jhbVar, str2);
                        break;
                    case 2:
                        Object obj16 = list5.get(1);
                        zoc zocVar = (rg6.d(obj16, Boolean.FALSE) || obj16 == null) ? null : (zoc) daa.c.b.invoke(obj16);
                        zocVar.getClass();
                        ruVar = new ru(iIntValue, iIntValue2, zocVar, str2);
                        break;
                    case 3:
                        Object obj17 = list5.get(1);
                        wjc wjcVar = (rg6.d(obj17, Boolean.FALSE) || obj17 == null) ? null : (wjc) daa.d.b.invoke(obj17);
                        wjcVar.getClass();
                        ruVar = new ru(iIntValue, iIntValue2, wjcVar, str2);
                        break;
                    case 4:
                        Object obj18 = list5.get(1);
                        w47 w47Var = (rg6.d(obj18, Boolean.FALSE) || obj18 == null) ? null : (w47) daa.e.b.invoke(obj18);
                        w47Var.getClass();
                        ruVar = new ru(iIntValue, iIntValue2, w47Var, str2);
                        break;
                    case 5:
                        Object obj19 = list5.get(1);
                        v47 v47Var = (rg6.d(obj19, Boolean.FALSE) || obj19 == null) ? null : (v47) daa.f.b.invoke(obj19);
                        v47Var.getClass();
                        ruVar = new ru(iIntValue, iIntValue2, v47Var, str2);
                        break;
                    case 6:
                        Object obj20 = list5.get(1);
                        String str3 = obj20 != null ? (String) obj20 : null;
                        str3.getClass();
                        ruVar = new ru(iIntValue, iIntValue2, new iob(str3), str2);
                        break;
                    default:
                        x21.d();
                        return null;
                }
                return ruVar;
            case 8:
                obj.getClass();
                return new g47(((Integer) obj).intValue());
            case 9:
                String str4 = obj != null ? (String) obj : null;
                str4.getClass();
                return new zoc(str4);
            case 10:
                String str5 = obj != null ? (String) obj : null;
                str5.getClass();
                return new wjc(str5);
            case 11:
                obj.getClass();
                List list6 = (List) obj;
                Object obj21 = list6.get(0);
                caa caaVar4 = daa.q;
                Boolean bool2 = Boolean.FALSE;
                rg6.d(obj21, bool2);
                c1c c1cVar = obj21 != null ? (c1c) caaVar4.b.invoke(obj21) : null;
                c1cVar.getClass();
                int i4 = c1cVar.a;
                Object obj22 = list6.get(1);
                caa caaVar5 = daa.r;
                rg6.d(obj22, bool2);
                i2c i2cVar = obj22 != null ? (i2c) caaVar5.b.invoke(obj22) : null;
                i2cVar.getClass();
                int i5 = i2cVar.a;
                Object obj23 = list6.get(2);
                l6c[] l6cVarArr = k6c.b;
                caa caaVar6 = daa.v;
                rg6.d(obj23, bool2);
                k6c k6cVar = obj23 != null ? (k6c) caaVar6.b.invoke(obj23) : null;
                k6cVar.getClass();
                long j = k6cVar.a;
                Object obj24 = list6.get(3);
                x3c x3cVar = x3c.c;
                x3c x3cVar2 = (rg6.d(obj24, bool2) || obj24 == null) ? null : (x3c) daa.l.b.invoke(obj24);
                Object obj25 = list6.get(4);
                j19 j19Var = (rg6.d(obj25, bool2) || obj25 == null) ? null : (j19) kjf.a.b.invoke(obj25);
                Object obj26 = list6.get(5);
                i47 i47Var = i47.d;
                i47 i47Var2 = (rg6.d(obj26, bool2) || obj26 == null) ? null : (i47) daa.A.b.invoke(obj26);
                Object obj27 = list6.get(6);
                b47 b47Var = (rg6.d(obj27, bool2) || obj27 == null) ? null : (b47) kjf.c.b.invoke(obj27);
                b47Var.getClass();
                int i6 = b47Var.a;
                Object obj28 = list6.get(7);
                caa caaVar7 = daa.s;
                rg6.d(obj28, bool2);
                w06 w06Var = obj28 != null ? (w06) caaVar7.b.invoke(obj28) : null;
                w06Var.getClass();
                int i7 = w06Var.a;
                Object obj29 = list6.get(8);
                return new tr8(i4, i5, j, x3cVar2, j19Var, i47Var2, i6, i7, (rg6.d(obj29, bool2) || obj29 == null) ? null : (n5c) kjf.d.b.invoke(obj29));
            case 12:
                obj.getClass();
                List list7 = (List) obj;
                Object obj30 = list7.get(0);
                int i8 = qv2.k;
                Boolean bool3 = Boolean.FALSE;
                rg6.d(obj30, bool3);
                qv2 qv2Var = obj30 != null ? rg6.d(obj30, Boolean.FALSE) ? new qv2(qv2.j) : new qv2(tcf.b(((Integer) obj30).intValue())) : null;
                qv2Var.getClass();
                long j2 = qv2Var.a;
                Object obj31 = list7.get(1);
                l6c[] l6cVarArr2 = k6c.b;
                Function1 function1 = daa.v.b;
                rg6.d(obj31, bool3);
                k6c k6cVar2 = obj31 != null ? (k6c) function1.invoke(obj31) : null;
                k6cVar2.getClass();
                long j3 = k6cVar2.a;
                Object obj32 = list7.get(2);
                w65 w65Var = w65.b;
                w65 w65Var2 = (rg6.d(obj32, bool3) || obj32 == null) ? null : (w65) daa.m.b.invoke(obj32);
                Object obj33 = list7.get(3);
                s65 s65Var = (rg6.d(obj33, bool3) || obj33 == null) ? null : (s65) daa.t.b.invoke(obj33);
                Object obj34 = list7.get(4);
                t65 t65Var = (rg6.d(obj34, bool3) || obj34 == null) ? null : (t65) daa.u.b.invoke(obj34);
                Object obj35 = list7.get(6);
                String str6 = obj35 != null ? (String) obj35 : null;
                Object obj36 = list7.get(7);
                rg6.d(obj36, bool3);
                k6c k6cVar3 = obj36 != null ? (k6c) function1.invoke(obj36) : null;
                k6cVar3.getClass();
                long j4 = k6cVar3.a;
                Object obj37 = list7.get(8);
                mq0 mq0Var = (rg6.d(obj37, bool3) || obj37 == null) ? null : (mq0) daa.n.b.invoke(obj37);
                Object obj38 = list7.get(9);
                w3c w3cVar = (rg6.d(obj38, bool3) || obj38 == null) ? null : (w3c) daa.k.b.invoke(obj38);
                Object obj39 = list7.get(10);
                qg7 qg7Var = qg7.c;
                qg7 qg7Var2 = (rg6.d(obj39, bool3) || obj39 == null) ? null : (qg7) daa.y.b.invoke(obj39);
                Object obj40 = list7.get(11);
                rg6.d(obj40, bool3);
                qv2 qv2Var2 = obj40 != null ? rg6.d(obj40, Boolean.FALSE) ? new qv2(qv2.j) : new qv2(tcf.b(((Integer) obj40).intValue())) : null;
                qv2Var2.getClass();
                long j5 = qv2Var2.a;
                Object obj41 = list7.get(12);
                g2c g2cVar = (rg6.d(obj41, bool3) || obj41 == null) ? null : (g2c) daa.j.b.invoke(obj41);
                Object obj42 = list7.get(13);
                b3b b3bVar = b3b.d;
                return new jhb(j2, j3, w65Var2, s65Var, t65Var, (w55) null, str6, j4, mq0Var, w3cVar, qg7Var2, j5, g2cVar, (rg6.d(obj42, bool3) || obj42 == null) ? null : (b3b) daa.o.b.invoke(obj42), 49184);
            case 13:
                obj.getClass();
                List list8 = (List) obj;
                Object obj43 = list8.get(0);
                Boolean bool4 = obj43 != null ? (Boolean) obj43 : null;
                bool4.getClass();
                boolean zBooleanValue = bool4.booleanValue();
                Object obj44 = list8.get(1);
                km4 km4Var = (rg6.d(obj44, Boolean.FALSE) || obj44 == null) ? null : (km4) kjf.b.b.invoke(obj44);
                km4Var.getClass();
                return new j19(km4Var.a, zBooleanValue);
            case 14:
                obj.getClass();
                return new km4(((Integer) obj).intValue());
            case 15:
                obj.getClass();
                return new b47(((Integer) obj).intValue());
            case 16:
                obj.getClass();
                List list9 = (List) obj;
                Object obj45 = list9.get(0);
                m5c m5cVar = (rg6.d(obj45, Boolean.FALSE) || obj45 == null) ? null : (m5c) kjf.e.b.invoke(obj45);
                m5cVar.getClass();
                int i9 = m5cVar.a;
                Object obj46 = list9.get(1);
                Boolean bool5 = obj46 != null ? (Boolean) obj46 : null;
                bool5.getClass();
                return new n5c(i9, bool5.booleanValue());
            case 17:
                obj.getClass();
                return new m5c(((Integer) obj).intValue());
            case 18:
                ((wba) obj).getClass();
                return true;
            case 19:
                lr8 lr8Var = (lr8) obj;
                lr8Var.getClass();
                return (Comparable) lr8Var.a;
            case 20:
                lr8 lr8Var2 = (lr8) obj;
                lr8Var2.getClass();
                return (Comparable) lr8Var2.b;
            case 21:
                lr8 lr8Var3 = (lr8) obj;
                lr8Var3.getClass();
                String str7 = (String) lr8Var3.a;
                String str8 = (String) lr8Var3.b;
                str7.getClass();
                String strEncode = URLEncoder.encode(str7, "UTF-8");
                strEncode.getClass();
                str8.getClass();
                String strEncode2 = URLEncoder.encode(str8, "UTF-8");
                strEncode2.getClass();
                return strEncode + "=" + strEncode2;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                ((ph6) obj).getClass();
                return iicVar;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                ((ega) obj).getClass();
                return Boolean.TRUE;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                Throwable th = (Throwable) obj;
                th.getClass();
                AccountApiRequestError accountApiRequestError = th instanceof AccountApiRequestError ? (AccountApiRequestError) th : null;
                if (accountApiRequestError != null && jv2.I(eb3.c, accountApiRequestError.b)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                ((p24) obj).getClass();
                return 0;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                fw9 fw9Var = (fw9) obj;
                fw9Var.getClass();
                fw9Var.j(1);
                return iicVar;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                pc6 pc6Var = (pc6) obj;
                pc6Var.getClass();
                return pc6.a(pc6Var, null, null, null, false, false, false, null, null, null, false, null, null, null, false, false, false, 0.0d, null, null, null, null, 0.0d, 0.0d, null, 0.0d, 0.0d, null, false, null, null, -524289);
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return new gja(((Integer) obj).intValue());
            default:
                k59 k59Var = (k59) obj;
                if (k59Var != null && k59Var.a == 2) {
                    z = true;
                }
                return Boolean.valueOf(!z);
        }
    }
}
