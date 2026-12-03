package defpackage;

import com.stytch.sdk.ui.b2b.navigation.Routes;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gd8 implements ma5 {
    public final /* synthetic */ int a;

    public /* synthetic */ gd8(int i) {
        this.a = i;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        int i2 = 1;
        int i3 = 0;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                return gs3.a;
            case 1:
                return new u71(new OkHttpClient());
            case 2:
                return new k40(w88.a, 0);
            case 3:
            case 4:
            case 5:
            case 6:
                return iicVar;
            case 7:
                return new dp8();
            case 8:
                String[] iSOCountries = Locale.getISOCountries();
                iSOCountries.getClass();
                ArrayList arrayList = new ArrayList(iSOCountries.length);
                for (String str : iSOCountries) {
                    arrayList.add(new Locale("", str).getDisplayCountry(Locale.getDefault()));
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    String str2 = (String) obj;
                    str2.getClass();
                    if (str2.length() > 0) {
                        arrayList2.add(obj);
                    }
                }
                return jv2.A0(arrayList2);
            case 9:
                return new wl5(lob.a, np6.a, 1);
            case 10:
                fv3 fv3Var = q84.a;
                return ut3.c;
            case 11:
                return null;
            case 12:
                return new k40(fb9.a, 0);
            case 13:
                return new eh9(new yr(Float.valueOf(0.0f), mof.a, null, 12));
            case 14:
                List listM0 = jv2.m0((List) fxa.a.getValue(), new qx7(4));
                ArrayList arrayList3 = new ArrayList();
                int size2 = listM0.size();
                while (i3 < size2) {
                    ((ei8) listM0.get(i3)).getClass();
                    arrayList3.add(new lr8(new id8(new gd8(i2)), yo9.a(sjc.class)));
                    i3++;
                }
                return arrayList3;
            case 15:
                List listM1 = jv2.m0((List) fxa.b.getValue(), new qx7(5));
                ArrayList arrayList4 = new ArrayList();
                int size3 = listM1.size();
                while (i3 < size3) {
                    arrayList4.add(((kr3) listM1.get(i3)).a());
                    i3++;
                }
                return arrayList4;
            case 16:
                return new k40(lob.a, 0);
            case 17:
                return new k40(lob.a, 0);
            case 18:
                return bn4.a;
            case 19:
                return new xw9();
            case 20:
            case 21:
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return iicVar;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return Routes.DeeplinkParser._init_$_anonymous_();
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return Routes.Discovery._init_$_anonymous_();
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return Routes.EmailConfirmation._init_$_anonymous_();
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return Routes.EmailMethodSelection._init_$_anonymous_();
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return Routes.EmailOTPEntry._init_$_anonymous_();
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return Routes.Error._init_$_anonymous_();
            default:
                return Routes.Loading._init_$_anonymous_();
        }
    }
}
