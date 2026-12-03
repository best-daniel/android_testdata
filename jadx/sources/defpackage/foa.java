package defpackage;

import com.pickle.client.protocol.session.SessionBootstrapError;
import java.io.IOException;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.KSerializer;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class foa implements Function1 {
    public final /* synthetic */ int a;

    public /* synthetic */ foa(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws SessionBootstrapError.HttpStatus, IOException {
        jp6 jp6VarH;
        Boolean boolF;
        int i = this.a;
        boolean zBooleanValue = true;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                Byte b = (Byte) obj;
                b.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b}, 1));
            case 1:
                ((Boolean) obj).getClass();
                return iicVar;
            case 2:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b2}, 1));
            case 3:
                Byte b3 = (Byte) obj;
                b3.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b3}, 1));
            case 4:
                cua.g((eua) obj, 3);
                return iicVar;
            case 5:
                fq6[] fq6VarArr = cua.a;
                ((eua) obj).a(aua.e, iicVar);
                return iicVar;
            case 6:
                nh8 nh8Var = (nh8) obj;
                long j = nh8Var.a;
                return (9223372034707292159L & j) != 9205357640488583168L ? new ju(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (4294967295L & nh8Var.a))) : gta.a;
            case 7:
                ju juVar = (ju) obj;
                return new nh8((((long) Float.floatToRawIntBits(juVar.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(juVar.a)) << 32));
            case 8:
                return new mta(((Long) obj).longValue());
            case 9:
                return Boolean.valueOf(obj == null);
            case 10:
                vp6 vp6Var = (vp6) obj;
                vp6Var.getClass();
                KSerializer kSerializerM = bxe.m(vp6Var);
                if (kSerializerM != null) {
                    return kSerializerM;
                }
                if (r0f.b(vp6Var).isInterface()) {
                    return new o59(vp6Var);
                }
                return null;
            case 11:
                vp6 vp6Var2 = (vp6) obj;
                vp6Var2.getClass();
                KSerializer kSerializerM2 = bxe.m(vp6Var2);
                if (kSerializerM2 == null) {
                    kSerializerM2 = r0f.b(vp6Var2).isInterface() ? new o59(vp6Var2) : null;
                }
                if (kSerializerM2 != null) {
                    return zye.g(kSerializerM2);
                }
                return null;
            case 12:
                ((byte[]) obj).getClass();
                return null;
            case 13:
                ((String) obj).getClass();
                return "?";
            case 14:
                Response response = (Response) obj;
                response.getClass();
                int i2 = response.d;
                if (i2 == 200) {
                    return iicVar;
                }
                throw new SessionBootstrapError.HttpStatus(i2, 0.0d);
            case 15:
                Response response2 = (Response) obj;
                response2.getClass();
                int i3 = response2.d;
                if (i3 != 404) {
                    if (i3 != 200) {
                        throw new SessionBootstrapError.HttpStatus(i3, 0.0d);
                    }
                    ep6 ep6Var = jp6.Companion;
                    byte[] bArrA = response2.g.a();
                    ep6Var.getClass();
                    jp6 jp6VarC = ep6.c(bArrA);
                    if (jp6VarC == null || (jp6VarH = jp6VarC.h("superseded")) == null || (boolF = jp6VarH.f()) == null) {
                        throw new SessionBootstrapError.HttpStatus(502, 0.0d);
                    }
                    zBooleanValue = boolF.booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            case 16:
                Response response3 = (Response) obj;
                response3.getClass();
                return new jec(Integer.valueOf(response3.d), Response.a("Retry-After", response3), response3.g.a());
            case 17:
                Response response4 = (Response) obj;
                response4.getClass();
                return new jec(Integer.valueOf(response4.d), Response.a("Retry-After", response4), response4.g.a());
            case 18:
                d2b d2bVar = (d2b) obj;
                d2bVar.getClass();
                return d2bVar.m;
            case 19:
                d2b d2bVar2 = (d2b) obj;
                d2bVar2.getClass();
                b19 b19Var = d2bVar2.a;
                bm6 bm6Var = d2bVar2.h;
                if (b19Var == null || bm6Var == null) {
                    return null;
                }
                return new zjc(b19Var, bm6Var);
            case 20:
                d2b d2bVar3 = (d2b) obj;
                d2bVar3.getClass();
                return d2bVar3.b;
            case 21:
                d2b d2bVar4 = (d2b) obj;
                d2bVar4.getClass();
                return d2bVar4.c;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                d2b d2bVar5 = (d2b) obj;
                d2bVar5.getClass();
                bk3 bk3Var = d2bVar5.d;
                tj3 tj3Var = d2bVar5.e;
                if (bk3Var == null || tj3Var == null) {
                    return null;
                }
                return new vj3(bk3Var, tj3Var);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                d2b d2bVar6 = (d2b) obj;
                d2bVar6.getClass();
                vq1 vq1Var = d2bVar6.i;
                cp4 cp4Var = d2bVar6.f;
                ml6 ml6Var = d2bVar6.g;
                bm6 bm6Var2 = d2bVar6.h;
                if (vq1Var == null || cp4Var == null || ml6Var == null || bm6Var2 == null) {
                    return null;
                }
                return new emb(vq1Var, cp4Var, ml6Var, bm6Var2);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                d2b d2bVar7 = (d2b) obj;
                d2bVar7.getClass();
                return d2bVar7.j;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                d2b d2bVar8 = (d2b) obj;
                d2bVar8.getClass();
                vq1 vq1Var2 = d2bVar8.i;
                yq1 yq1Var = d2bVar8.k;
                if (vq1Var2 == null || yq1Var == null) {
                    return null;
                }
                return new nq1(vq1Var2, yq1Var);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                d2b d2bVar9 = (d2b) obj;
                d2bVar9.getClass();
                return d2bVar9.l;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                ((Long) obj).getClass();
                return iicVar;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                ((Long) obj).getClass();
                return iicVar;
            default:
                fw9 fw9Var = (fw9) obj;
                fw9Var.getClass();
                fw9Var.j(1);
                return iicVar;
        }
    }
}
