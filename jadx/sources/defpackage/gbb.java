package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.common.InitializationStatus;
import com.stytch.sdk.common.smsRetriever.StytchSMSRetrieverImpl;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.ui.shared.components.StytchInputKt;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gbb implements Function1 {
    public final /* synthetic */ int a;

    public /* synthetic */ gbb(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        int i2 = 5;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                return iicVar;
            case 1:
                return iicVar;
            case 2:
                ((eua) obj).getClass();
                return iicVar;
            case 3:
                ((Long) obj).getClass();
                return iicVar;
            case 4:
                Map map = (Map) obj;
                map.getClass();
                byte b = 0;
                map.put("status.level", new baa(29, b));
                map.put("status.xp", new dmb(4));
                map.put("status.xp_next", new dmb(i2));
                map.put("status.satiety", new dmb(6));
                map.put("status.energy_pct", new dmb(7));
                map.put("status.energy_exhausted", new baa(24, b));
                map.put("status.jelly_count", new baa(25, b));
                map.put("status.jelly_checkin_available", new baa(26, b));
                map.put("status.jelly_checkin_amount", new baa(27, b));
                map.put("status.jelly_notice_kind", new baa(28, b));
                map.put("status.jelly_notice_amount", new dmb(b));
                map.put("status.level_milestones", new dmb(1));
                map.put("status.next_level_reward_level", new dmb(2));
                map.put("status.next_level_reward_amount", new dmb(3));
                for (Map.Entry entry : emb.e.entrySet()) {
                    map.put((String) entry.getKey(), jq7.e((String) entry.getValue(), map));
                }
                return iicVar;
            case 5:
                return StytchB2BClient.configure$lambda$3((InitializationStatus) obj);
            case 6:
                return StytchB2BClient.configure$lambda$7((InitializationStatus) obj);
            case 7:
                return StytchB2BClient.configure$lambda$2((InitializationStatus) obj);
            case 8:
                return StytchB2BClient.configure$lambda$0((InitializationStatus) obj);
            case 9:
                return StytchB2BClient.configure$lambda$5((InitializationStatus) obj);
            case 10:
                return StytchB2BClient.configure$lambda$4((InitializationStatus) obj);
            case 11:
                return StytchB2BClient.configure$lambda$6((InitializationStatus) obj);
            case 12:
                return StytchB2BClient.configure$lambda$1((InitializationStatus) obj);
            case 13:
                return StytchClient.configure$lambda$6((InitializationStatus) obj);
            case 14:
                return StytchClient.configure$lambda$3((InitializationStatus) obj);
            case 15:
                return StytchClient.configure$lambda$0((InitializationStatus) obj);
            case 16:
                return StytchClient.configure$lambda$7((InitializationStatus) obj);
            case 17:
                return StytchClient.configure$lambda$4((InitializationStatus) obj);
            case 18:
                return StytchClient.configure$lambda$5((InitializationStatus) obj);
            case 19:
                return StytchClient.configure$lambda$2((InitializationStatus) obj);
            case 20:
                return StytchClient.configure$lambda$1((InitializationStatus) obj);
            case 21:
                return StytchInputKt.StytchInput_sg9s6nI$lambda$1$lambda$0((String) obj);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return StytchSMSRetrieverImpl.start$lambda$1((Void) obj);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                fq6[] fq6VarArr = cua.a;
                dua duaVar = aua.m;
                fq6 fq6Var = cua.a[5];
                ((eua) obj).a(duaVar, Boolean.TRUE);
                return iicVar;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return iicVar;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return Float.valueOf(1.0f);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return Float.valueOf(((Context) obj).getResources().getDisplayMetrics().density);
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                ((String) obj).getClass();
                return iicVar;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                ((Resources) obj).getClass();
                return Boolean.FALSE;
            default:
                ((Resources) obj).getClass();
                return Boolean.TRUE;
        }
    }
}
