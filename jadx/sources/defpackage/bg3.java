package defpackage;

import android.util.Log;
import com.stytch.sdk.b2b.network.models.DiscoveredOrganization;
import com.stytch.sdk.ui.b2b.screens.discovery.DiscoveryScreenActions;
import com.stytch.sdk.ui.b2b.screens.discovery.DiscoveryScreenKt;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bg3 implements Function1 {
    public final /* synthetic */ int a;

    public /* synthetic */ bg3(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IOException {
        jp6 jp6VarH;
        int i = 25;
        int i2 = 4;
        int i3 = 6;
        int i4 = 3;
        char c = 1;
        int i5 = 0;
        switch (this.a) {
            case 0:
                eua euaVar = (eua) obj;
                euaVar.getClass();
                fq6[] fq6VarArr = cua.a;
                dua duaVar = aua.k;
                fq6 fq6Var = cua.a[3];
                euaVar.a(duaVar, new j77(0));
                return iic.a;
            case 1:
                return iic.a;
            case 2:
                jh3 jh3Var = (jh3) obj;
                if (jh3Var instanceof oh3) {
                    return (oh3) jh3Var;
                }
                return null;
            case 3:
                Map map = (Map) obj;
                map.getClass();
                map.put("credits.allowance", new mh3(13));
                map.put("credits.remaining", new mh3(5));
                map.put("credits.bonus", new mh3(17));
                map.put("credits.exhausted", new mh3(18));
                map.put("credits.ticket_credits", new mh3(19));
                map.put("credits.tickets", new mh3(20));
                map.put("credits.tickets_by_kind", new mh3(21));
                map.put("credits.reset_at_epoch_ms", new mh3(22));
                map.put("credits.ticket_auto_use", new mh3(23));
                map.put("credits.period", new mh3(i));
                map.put("credits.balance", new mh3(24));
                map.put("credits.credit_auto_use", new mh3(26));
                map.put("credits.auto_use_order", new mh3(27));
                map.put("credits.ticket_order", new mh3(28));
                map.put("credits.credit_spending", new mh3(29));
                map.put("credits.invite_reward", new uj3(i5));
                map.put("credits.friends_reward", new uj3(c == true ? 1 : 0));
                map.put("credits.invite_code_claimable", new uj3(2));
                map.put("credits.friends_reward_claimable", new mh3(i4));
                map.put("credits.allowance_free", new mh3(i2));
                map.put("credits.allowance_plus", new mh3(i3));
                map.put("credits.reset_label", new mh3(7));
                map.put("credits.allowance_text", new mh3(8));
                map.put("credits.remaining_text", new mh3(9));
                map.put("credits.bonus_text", new mh3(10));
                map.put("credits.ticket_credits_text", new mh3(11));
                map.put("credits.friends_reward_text", new mh3(12));
                map.put("credits.allowance_free_text", new mh3(14));
                map.put("credits.allowance_plus_text", new mh3(15));
                map.put("credits.balance_text", new mh3(16));
                return iic.a;
            case 4:
                return obj instanceof Object[] ? x40.D((Object[]) obj, "[", "]", new bg3(i2), 25) : String.valueOf(obj);
            case 5:
                List list = (List) obj;
                Object obj2 = list.get(0);
                obj2.getClass();
                int iIntValue = ((Integer) obj2).intValue();
                Object obj3 = list.get(1);
                obj3.getClass();
                return new xu3(iIntValue, ((Float) obj3).floatValue(), new wu3(list, 0));
            case 6:
                wz3 wz3Var = (wz3) obj;
                wz3Var.getClass();
                return Integer.valueOf(wz3Var.d);
            case 7:
                wz3 wz3Var2 = (wz3) obj;
                wz3Var2.getClass();
                return wz3Var2.a;
            case 8:
                String str = (String) obj;
                str.getClass();
                return "\"" + str + "\"";
            case 9:
                Byte b = (Byte) obj;
                b.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b}, 1));
            case 10:
                File file = (File) obj;
                file.getClass();
                return Boolean.valueOf(file.isFile());
            case 11:
                return iic.a;
            case 12:
                ((h54) obj).getClass();
                return iic.a;
            case 13:
                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$13$lambda$12((DiscoveryScreenActions) obj);
            case 14:
                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$11$lambda$10((DiscoveredOrganization) obj);
            case 15:
                return Boolean.TRUE;
            case 16:
                ((eua) obj).getClass();
                return iic.a;
            case 17:
                ((eua) obj).getClass();
                return iic.a;
            case 18:
                ((eua) obj).getClass();
                return iic.a;
            case 19:
                pc6 pc6Var = (pc6) obj;
                pc6Var.getClass();
                return pc6.a(pc6Var, null, null, null, false, false, false, null, null, null, true, null, null, null, false, false, false, 0.0d, null, null, null, null, 0.0d, 0.0d, null, 0.0d, 0.0d, null, false, null, null, -2049);
            case 20:
                return iic.a;
            case 21:
                p71 p71Var = (p71) obj;
                p71Var.getClass();
                return Boolean.valueOf(p71Var.b == 1);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                fw9 fw9Var = (fw9) obj;
                fw9Var.getClass();
                if (fw9Var.I1 != 6) {
                    fw9Var.a |= 524288;
                    fw9Var.I1 = 6;
                }
                return iic.a;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                Response response = (Response) obj;
                response.getClass();
                if (response.d != 200) {
                    return null;
                }
                ep6 ep6Var = jp6.Companion;
                byte[] bArrA = response.g.a();
                ep6Var.getClass();
                jp6 jp6VarC = ep6.c(bArrA);
                if (jp6VarC == null || (jp6VarH = jp6VarC.h("expires_in")) == null) {
                    return null;
                }
                return jp6VarH.c();
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                File file2 = (File) obj;
                file2.getClass();
                String absolutePath = file2.getCanonicalFile().getAbsolutePath();
                absolutePath.getClass();
                return new k7b(absolutePath);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "setTorchIfRequired: torch control completed");
                }
                return iic.a;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "setExternalFlashAeModeAsync: state3AControl.updateSignal completed");
                }
                return iic.a;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                fw9 fw9Var2 = (fw9) obj;
                fw9Var2.getClass();
                fw9Var2.b(0.0f);
                return iic.a;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                eua euaVar2 = (eua) obj;
                euaVar2.getClass();
                cua.g(euaVar2, 0);
                cua.c(on7.e.a(), euaVar2);
                return iic.a;
            default:
                synchronized (hbb.c) {
                    List list2 = hbb.i;
                    int size = list2.size();
                    while (i5 < size) {
                        ((Function1) list2.get(i5)).invoke(obj);
                        i5++;
                    }
                }
                return iic.a;
        }
    }
}
