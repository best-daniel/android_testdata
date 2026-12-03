package defpackage;

import android.content.res.Resources;
import java.io.File;
import java.util.List;
import kotlin.jvm.functions.Function1;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bxb implements Function1 {
    public final /* synthetic */ int a;

    public /* synthetic */ bxb(hfc hfcVar) {
        this.a = 29;
    }

    /* JADX WARN: Code duplicated, block: B:94:0x01eb  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iOffsetByCodePoints;
        k5c k5cVarB;
        jhb jhbVar;
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                Resources resources = (Resources) obj;
                resources.getClass();
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            case 1:
                ((Float) obj).getClass();
                return iicVar;
            case 2:
                Response response = (Response) obj;
                response.getClass();
                return Integer.valueOf(response.d);
            case 3:
                return Long.valueOf(((File) obj).lastModified());
            case 4:
                return ((File) obj).getName();
            case 5:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 6:
                pu4 pu4Var = (pu4) obj;
                pu4Var.getClass();
                return bv4.d(bv4.b(pu4Var.a.c, pu4Var.b));
            case 7:
                return Integer.valueOf((-((Integer) obj).intValue()) / 2);
            case 8:
                ((Integer) obj).getClass();
                return iicVar;
            case 9:
                z2c z2cVar = (z2c) obj;
                String str = z2cVar.g.b;
                long j = z2cVar.f;
                int i2 = p5c.c;
                int i3 = (int) (j & 4294967295L);
                if (i3 > 0) {
                    fl4 fl4VarD = e4f.d();
                    if (fl4VarD != null) {
                        int iB = fl4VarD.b(i3 - 1, str);
                        if (iB >= 0) {
                            iOffsetByCodePoints = iB;
                        } else if (i3 <= 0) {
                            iOffsetByCodePoints = -1;
                        } else {
                            iOffsetByCodePoints = Character.offsetByCodePoints(str, i3, -1);
                        }
                    } else if (i3 <= 0) {
                        iOffsetByCodePoints = -1;
                    } else {
                        iOffsetByCodePoints = Character.offsetByCodePoints(str, i3, -1);
                    }
                } else {
                    iOffsetByCodePoints = -1;
                }
                if (iOffsetByCodePoints == -1) {
                    return null;
                }
                return new j24(((int) (z2cVar.f & 4294967295L)) - iOffsetByCodePoints, 0);
            case 10:
                z2c z2cVar2 = (z2c) obj;
                String str2 = z2cVar2.g.b;
                long j2 = z2cVar2.f;
                int i4 = p5c.c;
                int iB2 = e4f.b((int) (j2 & 4294967295L), str2);
                if (iB2 != -1) {
                    return new j24(0, iB2 - ((int) (z2cVar2.f & 4294967295L)));
                }
                return null;
            case 11:
                z2c z2cVar3 = (z2c) obj;
                Integer numE = z2cVar3.e();
                if (numE == null) {
                    return null;
                }
                int iIntValue = numE.intValue();
                long j3 = z2cVar3.f;
                int i5 = p5c.c;
                return new j24(((int) (4294967295L & j3)) - iIntValue, 0);
            case 12:
                z2c z2cVar4 = (z2c) obj;
                Integer numD = z2cVar4.d();
                if (numD == null) {
                    return null;
                }
                int iIntValue2 = numD.intValue();
                long j4 = z2cVar4.f;
                int i6 = p5c.c;
                return new j24(0, iIntValue2 - ((int) (4294967295L & j4)));
            case 13:
                z2c z2cVar5 = (z2c) obj;
                Integer numC = z2cVar5.c();
                if (numC == null) {
                    return null;
                }
                int iIntValue3 = numC.intValue();
                long j5 = z2cVar5.f;
                int i7 = p5c.c;
                return new j24(((int) (4294967295L & j5)) - iIntValue3, 0);
            case 14:
                z2c z2cVar6 = (z2c) obj;
                Integer numB = z2cVar6.b();
                if (numB == null) {
                    return null;
                }
                int iIntValue4 = numB.intValue();
                long j6 = z2cVar6.f;
                int i8 = p5c.c;
                return new j24(0, iIntValue4 - ((int) (4294967295L & j6)));
            case 15:
                List list = (List) obj;
                Object obj2 = list.get(1);
                obj2.getClass();
                an8 an8Var = ((Boolean) obj2).booleanValue() ? an8.a : an8.b;
                Object obj3 = list.get(0);
                obj3.getClass();
                return new f3c(an8Var, ((Float) obj3).floatValue());
            case 16:
                return iicVar;
            case 17:
                ((f5c) obj).getClass();
                return iicVar;
            case 18:
                ((eua) obj).getClass();
                return iicVar;
            case 19:
                ((Long) obj).getClass();
                return iicVar;
            case 20:
                ((Long) obj).getClass();
                return iicVar;
            case 21:
                ((Long) obj).getClass();
                return iicVar;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                ((Long) obj).getClass();
                return iicVar;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return iicVar;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return iicVar;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                ru ruVar = (ru) obj;
                Object obj4 = ruVar.a;
                if (!(obj4 instanceof x47) || (k5cVarB = ((x47) obj4).b()) == null || (k5cVarB.a == null && k5cVarB.b == null && k5cVarB.c == null && k5cVarB.d == null)) {
                    return kv2.a(ruVar);
                }
                Object obj5 = ruVar.a;
                obj5.getClass();
                k5c k5cVarB2 = ((x47) obj5).b();
                if (k5cVarB2 == null || (jhbVar = k5cVarB2.a) == null) {
                    jhbVar = new jhb(0L, 0L, (w65) null, (s65) null, (t65) null, (w55) null, (String) null, 0L, (mq0) null, (w3c) null, (qg7) null, 0L, (g2c) null, (b3b) null, 65535);
                }
                return kv2.a(ruVar, new ru(jhbVar, ruVar.b, ruVar.c));
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                ((eua) obj).a(aua.B, iicVar);
                return iicVar;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                ((hv9) obj).getClass();
                return iicVar;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                tqa tqaVar = (tqa) obj;
                long j7 = tqaVar.f;
                bcb bcbVar = tqaVar.X;
                if (bcbVar != null) {
                    bcbVar.d(tqaVar, iof.a, tqaVar.g);
                }
                long j8 = tqaVar.f;
                if (j7 != j8) {
                    nqa nqaVar = tqaVar.C1;
                    if (nqaVar != null) {
                        if (nqaVar.a > j8) {
                            tqaVar.B0();
                        } else {
                            nqaVar.g = j8;
                            if (nqaVar.b == null) {
                                nqaVar.h = qr7.p((1.0d - ((double) nqaVar.e.a(0))) * tqaVar.f);
                            }
                        }
                    } else if (j8 != 0) {
                        tqaVar.G0();
                    }
                }
                return iicVar;
            default:
                ((hq6) obj).getClass();
                return "*";
        }
    }

    public /* synthetic */ bxb(int i) {
        this.a = i;
    }
}
