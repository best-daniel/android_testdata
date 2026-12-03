package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.kakao.sdk.user.AppLifecycleObserver;
import io.livekit.android.room.types.AgentInputSerializer;
import io.livekit.android.room.types.AgentOutputSerializer;
import io.livekit.android.room.types.AgentSdkStateSerializer;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h1 extends mv6 implements ma5 {
    public static final h1 A1;
    public static final h1 B1;
    public static final h1 C1;
    public static final h1 D1;
    public static final h1 E1;
    public static final h1 F1;
    public static final h1 G1;
    public static final h1 H1;
    public static final h1 I1;
    public static final h1 J1;
    public static final h1 K1;
    public static final h1 L1;
    public static final h1 M1;
    public static final h1 N1;
    public static final h1 O1;
    public static final h1 P1;
    public static final h1 Q1;
    public static final h1 R1;
    public static final h1 S1;
    public static final h1 X;
    public static final h1 Y;
    public static final h1 Z;
    public static final h1 b;
    public static final h1 c;
    public static final h1 d;
    public static final h1 e;
    public static final h1 f;
    public static final h1 g;
    public static final h1 y1;
    public static final h1 z1;
    public final /* synthetic */ int a;

    static {
        int i = 0;
        b = new h1(i, 0);
        c = new h1(i, 1);
        d = new h1(i, 2);
        e = new h1(i, 3);
        f = new h1(i, 4);
        g = new h1(i, 5);
        X = new h1(i, 6);
        Y = new h1(i, 7);
        Z = new h1(i, 8);
        y1 = new h1(i, 9);
        z1 = new h1(i, 10);
        A1 = new h1(i, 11);
        B1 = new h1(i, 12);
        C1 = new h1(i, 13);
        D1 = new h1(i, 14);
        E1 = new h1(i, 15);
        F1 = new h1(i, 16);
        G1 = new h1(i, 17);
        H1 = new h1(i, 18);
        I1 = new h1(i, 19);
        J1 = new h1(i, 20);
        K1 = new h1(i, 21);
        L1 = new h1(i, 22);
        M1 = new h1(i, 23);
        N1 = new h1(i, 24);
        O1 = new h1(i, 25);
        P1 = new h1(i, 26);
        Q1 = new h1(i, 27);
        R1 = new h1(i, 28);
        S1 = new h1(i, 29);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h1(int i, int i2) {
        super(i);
        this.a = i2;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        Choreographer choreographer;
        int i = this.a;
        int i2 = 2;
        iic iicVar = iic.a;
        jf3 jf3Var = null;
        switch (i) {
            case 0:
                return kv2.n(ld0.class, od0.class, md0.class, nd0.class);
            case 1:
                return AgentInputSerializer.INSTANCE;
            case 2:
                return AgentOutputSerializer.INSTANCE;
            case 3:
                return AgentSdkStateSerializer.INSTANCE;
            case 4:
                AndroidCompositionLocals_androidKt.a("LocalConfiguration");
                throw null;
            case 5:
                AndroidCompositionLocals_androidKt.a("LocalContext");
                throw null;
            case 6:
                AndroidCompositionLocals_androidKt.a("LocalImageVectorCache");
                throw null;
            case 7:
                AndroidCompositionLocals_androidKt.a("LocalResourceIdCache");
                throw null;
            case 8:
                AndroidCompositionLocals_androidKt.a("LocalView");
                throw null;
            case 9:
                return UUID.randomUUID();
            case 10:
                return Boolean.FALSE;
            case 11:
                return "DEFAULT_TEST_TAG";
            case 12:
                return UUID.randomUUID();
            case 13:
                return new Bundle();
            case 14:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    fv3 fv3Var = q84.a;
                    choreographer = (Choreographer) xye.g(in7.a, new qq(i2, jf3Var, 0));
                }
                sq sqVar = new sq(choreographer, Handler.createAsync(Looper.getMainLooper()));
                return jkf.u(sqVar, sqVar.z1);
            case 15:
            case 16:
            case 17:
                return iicVar;
            case 18:
                return new e20();
            case 19:
                return new kq6();
            case 20:
                return new s4();
            case 21:
                return new tt9();
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new AppLifecycleObserver();
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return kv2.n(ld0.class, od0.class, nd0.class, md0.class);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return new gg0();
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return new ig0();
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return new kg0();
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return new da1();
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return new lw6(2);
            default:
                return null;
        }
    }
}
