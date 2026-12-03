package defpackage;

import android.content.Context;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fd {
    public static final List c = kv2.n("vnd.android.cursor.item/phone_v2", "vnd.android.cursor.item/name", "vnd.android.cursor.item/nickname", "vnd.android.cursor.item/organization", "vnd.android.cursor.item/email_v2", "vnd.android.cursor.item/postal-address_v2", "vnd.android.cursor.item/contact_event", "vnd.android.cursor.item/relation", "vnd.android.cursor.item/im", "vnd.android.cursor.item/website");
    public static final Set d = x40.O(new ey8[]{ey8.a, ey8.d, ey8.e, ey8.f, ey8.Y, ey8.y1, ey8.Z});
    public final Context a;
    public final xub b = new xub(new b1(this, 2));

    public fd(Context context) {
        this.a = context;
    }

    public final lr8 a(String str, String str2, vcb vcbVar) {
        Object ev9Var;
        xub xubVar = this.b;
        try {
            Object value = xubVar.getValue();
            value.getClass();
            fy8 fy8Var = (fy8) value;
            Object value2 = xubVar.getValue();
            value2.getClass();
            fy8 fy8Var2 = (fy8) value2;
            if (str2.length() == 0) {
                str2 = "ZZ";
            }
            ev9Var = fy8Var.j(fy8Var2.t(str, str2));
        } catch (Throwable th) {
            ev9Var = new ev9(th);
        }
        if (ev9Var instanceof ev9) {
            ev9Var = null;
        }
        ey8 ey8Var = (ey8) ev9Var;
        return new lr8(Boolean.valueOf((vcbVar == vcb.e || vcbVar == vcb.f || (ey8Var != null && d.contains(ey8Var))) ? false : true), Boolean.valueOf(ey8Var == ey8.b));
    }
}
