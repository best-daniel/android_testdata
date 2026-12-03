package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.util.Base64;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ik implements gt2 {
    public final Context a;
    public ClipboardManager b;

    public ik(Context context) {
        this.a = context;
    }

    public final ClipboardManager a() {
        ClipboardManager clipboardManager = this.b;
        if (clipboardManager != null) {
            return clipboardManager;
        }
        Object systemService = this.a.getSystemService("clipboard");
        systemService.getClass();
        ClipboardManager clipboardManager2 = (ClipboardManager) systemService;
        this.b = clipboardManager2;
        return clipboardManager2;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c0  */
    public final void b(su suVar) {
        ClipboardManager clipboardManagerA = a();
        List list = suVar.c;
        bn4 bn4Var = bn4.a;
        List list2 = list == null ? bn4Var : list;
        CharSequence charSequence = suVar.b;
        if (!list2.isEmpty()) {
            SpannableString spannableString = new SpannableString(charSequence);
            vz9 vz9Var = new vz9(22, false);
            vz9Var.b = Parcel.obtain();
            if (list == null) {
                list = bn4Var;
            }
            int size = list.size();
            int i = 0;
            while (i < size) {
                ru ruVar = (ru) list.get(i);
                jhb jhbVar = (jhb) ruVar.a;
                int i2 = ruVar.b;
                int i3 = ruVar.c;
                ((Parcel) vz9Var.b).recycle();
                vz9Var.b = Parcel.obtain();
                v3c v3cVar = jhbVar.a;
                long j = jhbVar.l;
                long j2 = jhbVar.h;
                long j3 = jhbVar.b;
                List list3 = list;
                int i4 = size;
                long jA = v3cVar.a();
                SpannableString spannableString2 = spannableString;
                int i5 = i;
                long j4 = qv2.j;
                if (!ngc.a(jA, j4)) {
                    vz9Var.o((byte) 1);
                    vz9Var.s(jhbVar.a.a());
                }
                long j5 = k6c.c;
                byte b = 2;
                if (!k6c.a(j3, j5)) {
                    vz9Var.o((byte) 2);
                    vz9Var.q(j3);
                }
                w65 w65Var = jhbVar.c;
                if (w65Var != null) {
                    vz9Var.o((byte) 3);
                    ((Parcel) vz9Var.b).writeInt(w65Var.a);
                }
                s65 s65Var = jhbVar.d;
                if (s65Var != null) {
                    int i6 = s65Var.a;
                    vz9Var.o((byte) 4);
                    vz9Var.o((i6 != 0 && i6 == 1) ? (byte) 1 : (byte) 0);
                }
                t65 t65Var = jhbVar.e;
                if (t65Var != null) {
                    int i7 = t65Var.a;
                    vz9Var.o((byte) 5);
                    if (i7 == 0) {
                        b = 0;
                    } else if (i7 == 65535) {
                        b = 1;
                    } else if (i7 != 1) {
                        if (i7 == 2) {
                            b = 3;
                        } else {
                            b = 0;
                        }
                    }
                    vz9Var.o(b);
                }
                String str = jhbVar.g;
                if (str != null) {
                    vz9Var.o((byte) 6);
                    ((Parcel) vz9Var.b).writeString(str);
                }
                if (!k6c.a(j2, j5)) {
                    vz9Var.o((byte) 7);
                    vz9Var.q(j2);
                }
                mq0 mq0Var = jhbVar.i;
                if (mq0Var != null) {
                    float f = mq0Var.a;
                    vz9Var.o((byte) 8);
                    vz9Var.p(f);
                }
                w3c w3cVar = jhbVar.j;
                if (w3cVar != null) {
                    vz9Var.o((byte) 9);
                    vz9Var.p(w3cVar.a);
                    vz9Var.p(w3cVar.b);
                }
                if (!ngc.a(j, j4)) {
                    vz9Var.o((byte) 10);
                    vz9Var.s(j);
                }
                g2c g2cVar = jhbVar.m;
                if (g2cVar != null) {
                    vz9Var.o((byte) 11);
                    ((Parcel) vz9Var.b).writeInt(g2cVar.a);
                }
                b3b b3bVar = jhbVar.n;
                if (b3bVar != null) {
                    vz9Var.o((byte) 12);
                    vz9Var.s(b3bVar.a);
                    long j6 = b3bVar.b;
                    vz9Var.p(Float.intBitsToFloat((int) (j6 >> 32)));
                    vz9Var.p(Float.intBitsToFloat((int) (j6 & 4294967295L)));
                    vz9Var.p(b3bVar.c);
                }
                spannableString2.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(((Parcel) vz9Var.b).marshall(), 0)), i2, i3, 33);
                i = i5 + 1;
                spannableString = spannableString2;
                list = list3;
                size = i4;
            }
            charSequence = spannableString;
        }
        clipboardManagerA.setPrimaryClip(ClipData.newPlainText("plain text", charSequence));
    }
}
