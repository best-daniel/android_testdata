package defpackage;

import android.content.Context;
import com.stytch.sdk.ui.b2b.screens.recoveryCodesEntry.RecoveryCodesEntryScreenKt;
import com.stytch.sdk.ui.shared.components.PhoneEntryKt;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gq implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ y68 b;

    public /* synthetic */ gq(y68 y68Var, int i) {
        this.a = i;
        this.b = y68Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        Object[] objArr = 0;
        iic iicVar = iic.a;
        y68 y68Var = this.b;
        switch (i) {
            case 0:
                y68Var.setValue((uv6) obj);
                return iicVar;
            case 1:
                y68Var.setValue((xa6) obj);
                return iicVar;
            case 2:
                y68Var.setValue((uv6) obj);
                return iicVar;
            case 3:
                h1c h1cVar = (h1c) obj;
                y68Var.setValue(h1cVar.c ? h1cVar.b : h1cVar.a);
                return iicVar;
            case 4:
                Object obj2 = (List) obj;
                if (y68Var != null) {
                    y68Var.setValue(obj2);
                }
                return iicVar;
            case 5:
                Object obj3 = (wyb) obj;
                obj3.getClass();
                y68Var.setValue(obj3);
                return iicVar;
            case 6:
                Object obj4 = (wyb) obj;
                obj4.getClass();
                y68Var.setValue(obj4);
                return iicVar;
            case 7:
                y68Var.setValue((xa6) obj);
                return iicVar;
            case 8:
                y4b y4bVar = (y4b) obj;
                y4bVar.getClass();
                return Boolean.valueOf((y4bVar == y4b.a && ((Boolean) y68Var.getValue()).booleanValue()) ? false : true);
            case 9:
                Object obj5 = (Integer) obj;
                obj5.getClass();
                y68Var.setValue(obj5);
                return iicVar;
            case 10:
                Object obj6 = (String) obj;
                obj6.getClass();
                y68Var.setValue(obj6);
                return iicVar;
            case 11:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                y68Var.setValue(bool);
                return iicVar;
            case 12:
                Context context = (Context) obj;
                context.getClass();
                u4b u4bVar = new u4b(context);
                gm4 gm4Var = new gm4(context);
                gm4Var.setEmojiGridColumns(7);
                gm4Var.setRecentEmojiProvider(new vz9(context));
                gm4Var.setOnEmojiPickedListener(new k02(y68Var, objArr == true ? 1 : 0));
                u4bVar.addView(gm4Var);
                return u4bVar;
            case 13:
                eua euaVar = (eua) obj;
                euaVar.getClass();
                cua.c((((Boolean) y68Var.getValue()).booleanValue() ? ou6.p : on7.g).a(), euaVar);
                return iicVar;
            case 14:
                h55 h55Var = (h55) obj;
                h55Var.getClass();
                y68Var.setValue(Boolean.valueOf(h55Var.a()));
                return iicVar;
            case 15:
                uv6 uv6Var = (uv6) obj;
                uv6Var.getClass();
                y68Var.setValue(new nh8(j3f.b(uv6Var, true).f()));
                return iicVar;
            case 16:
                String str = (String) obj;
                str.getClass();
                y68Var.setValue(sob.f0(40, str));
                return iicVar;
            case 17:
                ((b94) obj).getClass();
                return new fg5(y68Var, 0);
            case 18:
                ((Long) obj).getClass();
                wf5 wf5Var = (wf5) y68Var.getValue();
                if (wf5Var != null) {
                    wf5Var.b.b();
                }
                return iicVar;
            case 19:
                Set set = (Set) obj;
                set.getClass();
                wf5 wf5Var2 = (wf5) y68Var.getValue();
                if (wf5Var2 != null) {
                    wf5Var2.b.c(set);
                }
                return iicVar;
            case 20:
                ((Double) obj).getClass();
                wf5 wf5Var3 = (wf5) y68Var.getValue();
                if (wf5Var3 != null) {
                    wf5Var3.b.c(pf6.a);
                }
                return iicVar;
            case 21:
                kr5 kr5Var = (kr5) obj;
                kr5Var.getClass();
                ((Function1) y68Var.getValue()).invoke(kr5Var.a);
                return iicVar;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                gq5 gq5Var = (gq5) obj;
                gq5Var.getClass();
                fq5 fq5Var = gq5Var.a;
                long jC = tcf.c(fq5Var.a, fq5Var.b, fq5Var.c, 255);
                fq5 fq5Var2 = gq5Var.b;
                y68Var.setValue(new nha(jC, tcf.c(fq5Var2.a, fq5Var2.b, fq5Var2.c, 255)));
                return iicVar;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                ((b94) obj).getClass();
                return new fg5(y68Var, 1);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                xa6 xa6Var = (xa6) obj;
                long j = xa6Var.a;
                y68Var.setValue(xa6Var);
                return iicVar;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return PhoneEntryKt.PhoneEntry$lambda$10$lambda$9$lambda$4$lambda$3(y68Var, ((Boolean) obj).booleanValue());
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                y68Var.setValue((uv6) obj);
                return iicVar;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return RecoveryCodesEntryScreenKt.RecoveryCodesEntryScreenComposable$lambda$9$lambda$6$lambda$5(y68Var, (String) obj);
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                Float f = (Float) obj;
                f.getClass();
                return Float.valueOf(((Number) ((Function1) y68Var.getValue()).invoke(f)).floatValue());
            default:
                y68Var.setValue((jsa) obj);
                return iicVar;
        }
    }
}
