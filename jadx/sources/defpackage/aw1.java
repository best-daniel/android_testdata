package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class aw1 implements Function1 {
    public final /* synthetic */ int a;

    public /* synthetic */ aw1(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        Integer numValueOf;
        int i2;
        int i3 = this.a;
        iic iicVar = iic.a;
        switch (i3) {
            case 0:
                eua euaVar = (eua) obj;
                euaVar.getClass();
                cua.c(ou6.C.a(), euaVar);
                return iicVar;
            case 1:
                eua euaVar2 = (eua) obj;
                euaVar2.getClass();
                cua.c(ou6.a.a(), euaVar2);
                return iicVar;
            case 2:
                ega egaVar = (ega) obj;
                egaVar.getClass();
                return Boolean.valueOf(egaVar == qea.b);
            case 3:
                ega egaVar2 = (ega) obj;
                egaVar2.getClass();
                return Boolean.valueOf(egaVar2 == qea.b);
            case 4:
                return Boolean.valueOf(((ega) obj) == qea.b);
            case 5:
                ((eua) obj).getClass();
                return iicVar;
            case 6:
                ((eua) obj).getClass();
                return iicVar;
            case 7:
                ((eua) obj).getClass();
                return iicVar;
            case 8:
                return iicVar;
            case 9:
                String str = (String) obj;
                str.getClass();
                g5f.b(16);
                char[] chars = Character.toChars(Integer.parseInt(str, 16));
                chars.getClass();
                return new String(chars);
            case 10:
                eua euaVar3 = (eua) obj;
                euaVar3.getClass();
                cua.c(pn7.u.a(), euaVar3);
                return iicVar;
            case 11:
                eua euaVar4 = (eua) obj;
                euaVar4.getClass();
                fq6[] fq6VarArr = cua.a;
                euaVar4.a(aua.q, iicVar);
                return iicVar;
            case 12:
                eua euaVar5 = (eua) obj;
                euaVar5.getClass();
                cua.c(pn7.h.a(), euaVar5);
                return iicVar;
            case 13:
                eua euaVar6 = (eua) obj;
                euaVar6.getClass();
                fq6[] fq6VarArr2 = cua.a;
                euaVar6.a(aua.q, iicVar);
                return iicVar;
            case 14:
                eua euaVar7 = (eua) obj;
                euaVar7.getClass();
                cua.c(on7.B.a(), euaVar7);
                return iicVar;
            case 15:
                eua euaVar8 = (eua) obj;
                euaVar8.getClass();
                fq6[] fq6VarArr3 = cua.a;
                euaVar8.a(aua.p, iicVar);
                return iicVar;
            case 16:
                Response response = (Response) obj;
                response.getClass();
                return new jec(Integer.valueOf(response.d), Response.a("Retry-After", response), response.g.a());
            case 17:
                Response response2 = (Response) obj;
                response2.getClass();
                return new lr8(Integer.valueOf(response2.d), response2.g.a());
            case 18:
                eua euaVar9 = (eua) obj;
                euaVar9.getClass();
                cua.c(ou6.c.a(), euaVar9);
                return iicVar;
            case 19:
                g72 g72Var = (g72) obj;
                g72Var.getClass();
                kp9 kp9Var = g62.d;
                String strG = x7f.g(g72Var.d);
                Integer num = g72Var.b;
                if (num == null) {
                    return strG;
                }
                return num.intValue() + ". " + strG;
            case 20:
                List list = (List) obj;
                list.getClass();
                return jv2.V(list, " | ", null, null, new aw1(26), 30);
            case 21:
                o52 o52Var = (o52) obj;
                o52Var.getClass();
                return o52Var.b;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                o52 o52Var2 = (o52) obj;
                o52Var2.getClass();
                return o52Var2.b;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                z52 z52Var = (z52) obj;
                z52Var.getClass();
                String str2 = z52Var.a;
                return str2.length() == 0 ? on7.u.a() : str2;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                n52 n52Var = (n52) obj;
                n52Var.getClass();
                return n52Var.a();
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                w42 w42Var = (w42) obj;
                w42Var.getClass();
                return w42Var.a();
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                String str3 = (String) obj;
                str3.getClass();
                kp9 kp9Var2 = g62.d;
                return x7f.f(str3).a;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                n52 n52Var2 = (n52) obj;
                n52Var2.getClass();
                return n52Var2.a();
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                String str4 = (String) obj;
                str4.getClass();
                kp9 kp9Var3 = v52.d;
                if (!sob.z(str4, "](", false)) {
                    return v7f.b(str4);
                }
                char[] charArray = str4.toCharArray();
                charArray.getClass();
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                int iIntValue = 0;
                while (iIntValue < charArray.length) {
                    char c = charArray[iIntValue];
                    if (c != '\\' || (i2 = iIntValue + 1) >= charArray.length) {
                        if (c == ']' && (i = iIntValue + 1) < charArray.length && charArray[i] == '(') {
                            int i4 = iIntValue + 2;
                            int i5 = 1;
                            while (true) {
                                if (i4 < charArray.length) {
                                    char c2 = charArray[i4];
                                    if (c2 != '\\' || i4 + 1 >= charArray.length) {
                                        if (c2 != '(') {
                                            numValueOf = (c2 == ')' && (i5 = i5 + (-1)) == 0) ? Integer.valueOf(i4) : null;
                                        } else {
                                            i5++;
                                        }
                                        i4++;
                                    } else {
                                        i4 += 2;
                                    }
                                }
                            }
                            if (numValueOf != null) {
                                sb2.append(']');
                                kp9 kp9Var4 = v52.d;
                                sb.append(v7f.b(sb2.toString()));
                                sb2.setLength(0);
                                sb.append(charArray, i, numValueOf.intValue() - iIntValue);
                                iIntValue = numValueOf.intValue() + 1;
                            }
                        }
                        sb2.append(charArray[iIntValue]);
                        iIntValue++;
                    } else {
                        sb2.append(c);
                        sb2.append(charArray[i2]);
                        iIntValue += 2;
                    }
                }
                kp9 kp9Var5 = v52.d;
                sb.append(v7f.b(sb2.toString()));
                sb2.setLength(0);
                return sb.toString();
            default:
                z52 z52Var2 = (z52) obj;
                z52Var2.getClass();
                return z52Var2.a;
        }
    }
}
