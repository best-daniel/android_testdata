package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gh5 implements Function1 {
    public final /* synthetic */ int a;

    public /* synthetic */ gh5(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        es5 es5VarA;
        int i = this.a;
        boolean z = false;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                ((dq7) obj).getClass();
                return iicVar;
            case 1:
                dq7 dq7Var = (dq7) obj;
                dq7Var.getClass();
                Object tag = dq7Var.getTag();
                tag.getClass();
                vp7 vp7Var = (vp7) tag;
                yp ypVar = vp7Var.a;
                fu3 fu3Var = vp7Var.b;
                dq7Var.getContext().unregisterComponentCallbacks(ypVar);
                if (((h27) fu3Var.c).compareTo(h27.b) > 0) {
                    fu3Var.b(h27.a);
                }
                dq7Var.setTag(null);
                return iicVar;
            case 2:
                l68 l68Var = (l68) obj;
                u69 u69Var = pm5.c;
                long j = 0;
                for (Map.Entry entry : l68Var.a().entrySet()) {
                    if (entry.getValue() instanceof Set) {
                        u69 u69Var2 = (u69) entry.getKey();
                        Set set = (Set) entry.getValue();
                        String strB = pm5.b(System.currentTimeMillis());
                        if (set.contains(strB)) {
                            Object[] objArr = {strB};
                            HashSet hashSet = new HashSet(1);
                            Object obj2 = objArr[0];
                            Objects.requireNonNull(obj2);
                            if (!hashSet.add(obj2)) {
                                oq3.n(ih1.h(obj2, "duplicate element: "));
                                return null;
                            }
                            l68Var.d(u69Var2, Collections.unmodifiableSet(hashSet));
                            j++;
                        } else {
                            l68Var.c(u69Var2);
                        }
                    }
                }
                if (j == 0) {
                    l68Var.c(u69Var);
                } else {
                    l68Var.d(u69Var, Long.valueOf(j));
                }
                return null;
            case 3:
                Byte b = (Byte) obj;
                b.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b}, 1));
            case 4:
                Context context = (Context) obj;
                context.getClass();
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setBackgroundColor(-16777216);
                frameLayout.setClickable(true);
                fs5.b = frameLayout;
                return frameLayout;
            case 5:
                FrameLayout frameLayout2 = (FrameLayout) obj;
                frameLayout2.getClass();
                es5 es5VarA2 = fs5.a();
                if ((es5VarA2 != null ? es5VarA2.d : null) == frameLayout2 && (es5VarA = fs5.a()) != null) {
                    es5VarA.c.invoke();
                }
                if (fs5.b == frameLayout2) {
                    fs5.b = null;
                }
                return iicVar;
            case 6:
                eua euaVar = (eua) obj;
                euaVar.getClass();
                cua.c(on7.e.a(), euaVar);
                return iicVar;
            case 7:
                ((fu5) obj).getClass();
                return iicVar;
            case 8:
                ((Integer) obj).getClass();
                return iicVar;
            case 9:
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                return Boolean.valueOf(((long) bArr.length) <= 20971520);
            case 10:
                lr8 lr8Var = (lr8) obj;
                lr8Var.getClass();
                String str = (String) lr8Var.a;
                String str2 = (String) lr8Var.b;
                zt5 zt5Var = zt5.a;
                return oe9.m(zt5.e(str), "=", zt5.e(str2));
            case 11:
                eua euaVar2 = (eua) obj;
                euaVar2.getClass();
                cua.k(euaVar2);
                cua.l(euaVar2, 1.0f);
                return iicVar;
            case 12:
                Context context2 = (Context) obj;
                context2.getClass();
                return new tr5(context2);
            case 13:
                ((b94) obj).getClass();
                return new wo(null, 2);
            case 14:
                fw9 fw9Var = (fw9) obj;
                fw9Var.getClass();
                fw9Var.j(1);
                return iicVar;
            case 15:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b2}, 1));
            case 16:
                return iicVar;
            case 17:
                obj.getClass();
                return Boolean.FALSE;
            case 18:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                return Boolean.valueOf(((y46) entry2.getValue()).a.get() == null);
            case 19:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            case 20:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            case 21:
                char cCharValue = ((Character) obj).charValue();
                return Boolean.valueOf(cCharValue == 'T' || cCharValue == 't');
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                char cCharValue2 = ((Character) obj).charValue();
                if ('0' <= cCharValue2 && cCharValue2 < ':') {
                    z = true;
                }
                return Boolean.valueOf(z);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                ((String) obj).getClass();
                return iicVar;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                ((String) obj).getClass();
                return iicVar;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return iicVar;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return iicVar;
            default:
                ((iz2) obj).getClass();
                return r08.b;
        }
    }

    public /* synthetic */ gh5(Object obj, int i) {
        this.a = i;
    }
}
