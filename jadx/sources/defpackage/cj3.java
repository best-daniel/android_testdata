package defpackage;

import android.util.Log;
import io.livekit.android.room.a;
import io.livekit.android.room.c;
import java.util.List;
import java.util.concurrent.Executor;
import livekit.org.webrtc.MediaStream;
import livekit.org.webrtc.MediaStreamTrack;
import livekit.org.webrtc.RtpReceiver;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cj3 extends mv6 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj3(Exception exc, Executor executor, vi3 vi3Var) {
        super(0);
        this.a = 1;
        this.d = exc;
        this.b = executor;
        this.c = vi3Var;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        iic iicVar = iic.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                ((Executor) obj3).execute(new ql(25, (vi3) obj2, obj));
                break;
            case 1:
                StringBuilder sb = new StringBuilder("During clear credential sign out failed with ");
                Exception exc = (Exception) obj;
                sb.append(exc);
                Log.w("PlayServicesImpl", sb.toString());
                ((Executor) obj3).execute(new ql(27, (vi3) obj2, exc));
                break;
            case 2:
                MediaStream[] mediaStreamArr = (MediaStream[]) obj;
                RtpReceiver rtpReceiver = (RtpReceiver) obj3;
                MediaStreamTrack mediaStreamTrack = rtpReceiver.b;
                if (mediaStreamTrack != null) {
                    fi7 fi7Var = fi7.a;
                    fi7 fi7Var2 = g7f.a;
                    if (fi7Var.compareTo(fi7Var2) >= 0) {
                        StringBuilder sb2 = new StringBuilder("onAddTrack: ");
                        sb2.append(mediaStreamTrack.f());
                        sb2.append(", ");
                        sb2.append(mediaStreamTrack.e());
                        sb2.append(", ");
                        String str = "";
                        for (MediaStream mediaStream : mediaStreamArr) {
                            str = str + ", " + mediaStream;
                        }
                        sb2.append(str);
                        ou6.d(fi7Var, null, sb2.toString());
                    }
                    c cVar = ((jrb) obj2).a.e;
                    if (cVar != null) {
                        if (mediaStreamArr.length == 0) {
                            fi7 fi7Var3 = fi7.c;
                            if (fi7Var3.compareTo(fi7Var2) >= 0) {
                                ou6.d(fi7Var3, null, "add track with empty streams?");
                            }
                        } else {
                            String strB = ((MediaStream) x40.w(mediaStreamArr)).b();
                            strB.getClass();
                            List listX = sob.X(strB, new char[]{'|'}, 6);
                            lr8 lr8Var = listX.size() != 2 ? new lr8(strB, null) : new lr8(listX.get(0), listX.get(1));
                            String str2 = (String) lr8Var.b;
                            String strE = (str2 == null || !zob.t(str2, "TR", false)) ? mediaStreamTrack.e() : str2;
                            String str3 = (String) lr8Var.a;
                            str3.getClass();
                            kt8 kt8VarJ = cVar.j(str3);
                            ir9 ir9Var = kt8VarJ instanceof ir9 ? (ir9) kt8VarJ : null;
                            if (ir9Var == null) {
                                fi7 fi7Var4 = fi7.e;
                                if (fi7Var4.compareTo(fi7Var2) >= 0) {
                                    ou6.d(fi7Var4, null, "Tried to add a track for a participant that is not present. sid: ".concat(str3));
                                }
                            } else {
                                a aVar = cVar.a;
                                aVar.getClass();
                                ro roVar = new ro(18, aVar.u, rtpReceiver);
                                strE.getClass();
                                boolean z = cVar.z;
                                int i2 = ir9.D;
                                ir9Var.m(mediaStreamTrack, strE, roVar, rtpReceiver, z, 20);
                            }
                        }
                    }
                }
                break;
            default:
                d2 d2Var = (d2) obj3;
                d2Var.removeOnAttachStateChangeListener((cn) obj2);
                lqf.b(d2Var).a.remove((ssc) obj);
                break;
        }
        return iicVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cj3(int i, Object obj, Object obj2, Object obj3) {
        super(0);
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
