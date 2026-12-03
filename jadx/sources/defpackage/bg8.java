package defpackage;

import android.app.Notification;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import com.stytch.sdk.common.sso.SSOManagerActivity;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bg8 extends aq0 {
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final wx8 d;
    public String e;
    public Boolean f;

    public bg8(wx8 wx8Var) {
        if (TextUtils.isEmpty(wx8Var.a)) {
            oq3.n("User's name must not be empty.");
            throw null;
        }
        this.d = wx8Var;
    }

    @Override // defpackage.aq0
    public final void a(Bundle bundle) {
        Bundle bundle2;
        super.a(bundle);
        wx8 wx8Var = this.d;
        String str = wx8Var.a;
        bundle.putCharSequence("android.selfDisplayName", str);
        Bundle bundle3 = new Bundle();
        bundle3.putCharSequence("name", str);
        IconCompat iconCompat = wx8Var.b;
        if (iconCompat != null) {
            bundle2 = new Bundle();
            switch (iconCompat.a) {
                case -1:
                    bundle2.putParcelable("obj", (Parcelable) iconCompat.b);
                    break;
                case 0:
                default:
                    oq3.n("Invalid icon");
                    return;
                case 1:
                case 5:
                    bundle2.putParcelable("obj", (Bitmap) iconCompat.b);
                    break;
                case 2:
                case 4:
                case 6:
                    bundle2.putString("obj", (String) iconCompat.b);
                    break;
                case 3:
                    bundle2.putByteArray("obj", (byte[]) iconCompat.b);
                    break;
            }
            bundle2.putInt("type", iconCompat.a);
            bundle2.putInt("int1", iconCompat.e);
            bundle2.putInt("int2", iconCompat.f);
            bundle2.putString("string1", iconCompat.j);
            ColorStateList colorStateList = iconCompat.g;
            if (colorStateList != null) {
                bundle2.putParcelable("tint_list", colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.h;
            if (mode != IconCompat.k) {
                bundle2.putString("tint_mode", mode.name());
            }
        } else {
            bundle2 = null;
        }
        bundle3.putBundle("icon", bundle2);
        bundle3.putString(SSOManagerActivity.URI_KEY, null);
        bundle3.putString("key", wx8Var.c);
        bundle3.putBoolean("isBot", false);
        bundle3.putBoolean("isImportant", false);
        bundle.putBundle("android.messagingStyleUser", bundle3);
        bundle.putCharSequence("android.hiddenConversationTitle", this.e);
        if (this.e != null && this.f.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.e);
        }
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", ag8.a(arrayList));
        }
        ArrayList arrayList2 = this.c;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", ag8.a(arrayList2));
        }
        Boolean bool = this.f;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    @Override // defpackage.aq0
    public final void g(ny7 ny7Var) {
        boolean zBooleanValue;
        vf8 vf8Var = (vf8) this.a;
        int i = 0;
        if (vf8Var == null || vf8Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.f != null) {
            Boolean bool = this.f;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
        } else if (this.e != null) {
            zBooleanValue = true;
        } else {
            zBooleanValue = false;
        }
        this.f = Boolean.valueOf(zBooleanValue);
        Notification.MessagingStyle messagingStyleA = yf8.a(dpf.c(this.d));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ag8 ag8Var = (ag8) obj;
            wf8.a(messagingStyleA, zf8.b(ag8Var.a, ag8Var.b, dpf.c(ag8Var.c)));
        }
        ArrayList arrayList2 = this.c;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            ag8 ag8Var2 = (ag8) obj2;
            xf8.a(messagingStyleA, zf8.b(ag8Var2.a, ag8Var2.b, dpf.c(ag8Var2.c)));
        }
        this.f.getClass();
        wf8.b(messagingStyleA, this.e);
        yf8.b(messagingStyleA, this.f.booleanValue());
        messagingStyleA.setBuilder((Notification.Builder) ny7Var.b);
    }

    @Override // defpackage.aq0
    public final String r() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }
}
