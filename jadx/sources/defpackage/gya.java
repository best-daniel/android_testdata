package defpackage;

import java.util.Locale;
import livekit.org.webrtc.SessionDescription;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gya {
    public static final cc7 a(SessionDescription sessionDescription, Integer num) {
        ac7 ac7VarW = cc7.w();
        String str = sessionDescription.b;
        ac7VarW.g();
        ((cc7) ac7VarW.b).y(str);
        String lowerCase = sessionDescription.a.name().toLowerCase(Locale.US);
        ac7VarW.g();
        ((cc7) ac7VarW.b).z(lowerCase);
        if (num != null) {
            int iIntValue = num.intValue();
            ac7VarW.g();
            ((cc7) ac7VarW.b).x(iIntValue);
        } else {
            ac7VarW.g();
            ((cc7) ac7VarW.b).r();
        }
        return (cc7) ac7VarW.d();
    }
}
