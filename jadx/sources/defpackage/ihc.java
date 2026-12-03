package defpackage;

import android.webkit.WebView;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ihc implements Function1 {
    public final /* synthetic */ int a;

    public /* synthetic */ ihc(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        int i2 = 0;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                Byte b = (Byte) obj;
                b.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b}, 1));
            case 1:
                return ohc.b((byte[]) obj);
            case 2:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b2}, 1));
            case 3:
                Map map = (Map) obj;
                map.getClass();
                map.put("usage.plan", new dmb(12));
                map.put("usage.plan_rank", new dmb(13));
                map.put("usage.talk_seconds_today", new dmb(14));
                map.put("usage.talk_minutes_today", new dmb(15));
                map.put("usage.talk_claimable", new dmb(16));
                map.put("usage.talk_milestones", new dmb(17));
                map.put("usage.jelly_friends_reward_today", new dmb(18));
                map.put("usage.jelly_friend_reward_active", new dmb(19));
                map.put("usage.jelly_purchase_granted", new dmb(20));
                return iicVar;
            case 4:
                gkc gkcVar = (gkc) obj;
                gkcVar.getClass();
                return gkcVar.i;
            case 5:
                return iicVar;
            case 6:
                ((snc) obj).getClass();
                return iicVar;
            case 7:
                return new iu(((Float) obj).floatValue());
            case 8:
                return new iu(((Integer) obj).intValue());
            case 9:
                return Integer.valueOf((int) ((iu) obj).a);
            case 10:
                return new iu(((ja4) obj).a);
            case 11:
                return new ja4(((iu) obj).a);
            case 12:
                la4 la4Var = (la4) obj;
                return new ju(Float.intBitsToFloat((int) (la4Var.a >> 32)), Float.intBitsToFloat((int) (la4Var.a & 4294967295L)));
            case 13:
                ju juVar = (ju) obj;
                return new la4((((long) Float.floatToRawIntBits(juVar.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(juVar.a)) << 32));
            case 14:
                d8b d8bVar = (d8b) obj;
                return new ju(Float.intBitsToFloat((int) (d8bVar.a >> 32)), Float.intBitsToFloat((int) (d8bVar.a & 4294967295L)));
            case 15:
                ju juVar2 = (ju) obj;
                return new d8b((((long) Float.floatToRawIntBits(juVar2.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(juVar2.a)) << 32));
            case 16:
                nh8 nh8Var = (nh8) obj;
                return new ju(Float.intBitsToFloat((int) (nh8Var.a >> 32)), Float.intBitsToFloat((int) (nh8Var.a & 4294967295L)));
            case 17:
                ju juVar3 = (ju) obj;
                return new nh8((((long) Float.floatToRawIntBits(juVar3.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(juVar3.a)) << 32));
            case 18:
                long j = ((pa6) obj).a;
                return new ju((int) (j >> 32), (int) (j & 4294967295L));
            case 19:
                ju juVar4 = (ju) obj;
                return new pa6((((long) Math.round(juVar4.b)) & 4294967295L) | (((long) Math.round(juVar4.a)) << 32));
            case 20:
                long j2 = ((xa6) obj).a;
                return new ju((int) (j2 >> 32), (int) (j2 & 4294967295L));
            case 21:
                ju juVar5 = (ju) obj;
                int iRound = Math.round(juVar5.a);
                if (iRound < 0) {
                    iRound = 0;
                }
                int iRound2 = Math.round(juVar5.b);
                return new xa6((((long) iRound) << 32) | (((long) (iRound2 >= 0 ? iRound2 : 0)) & 4294967295L));
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                fn9 fn9Var = (fn9) obj;
                return new lu(fn9Var.a, fn9Var.b, fn9Var.c, fn9Var.d);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                lu luVar = (lu) obj;
                return new fn9(luVar.a, luVar.b, luVar.c, luVar.d);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return Float.valueOf(((iu) obj).a);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                ((b94) obj).getClass();
                return new wo(null, 6);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                ((eua) obj).getClass();
                return iicVar;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                WebView webView = (WebView) obj;
                webView.getClass();
                kp9 kp9Var = tyc.a;
                webView.stopLoading();
                webView.removeJavascriptInterface("pickleWidget");
                webView.destroy();
                return iicVar;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                String str = (String) obj;
                str.getClass();
                return "      ".concat(str);
            default:
                String str2 = (String) obj;
                str2.getClass();
                return oe9.m("<script>", tyc.i.g(str2, new syc(i2)), "</script>");
        }
    }

    public /* synthetic */ ihc(Object obj, int i) {
        this.a = i;
    }
}
