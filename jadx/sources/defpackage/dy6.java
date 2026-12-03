package defpackage;

import android.content.Context;
import android.location.Location;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.internal.location.zzed;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;
import livekit.org.webrtc.PeerConnectionFactory;
import livekit.org.webrtc.VideoTrack;
import livekit.org.webrtc.b;
import livekit.org.webrtc.h;
import livekit.org.webrtc.p;
import livekit.org.webrtc.v;
import livekit.org.webrtc.w;
import livekit.org.webrtc.x;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dy6 implements co7, eb9, pw4, o4b, qpc, oq9, tcc, q23 {
    public static final /* synthetic */ dy6 b = new dy6(18);
    public static final /* synthetic */ dy6 c = new dy6(23);
    public final /* synthetic */ int a;

    public /* synthetic */ dy6(zx4 zx4Var) {
        this.a = 24;
    }

    public static n98 b(Context context, ba8 ba8Var, Bundle bundle, h27 h27Var, u98 u98Var) {
        String string = UUID.randomUUID().toString();
        string.getClass();
        ba8Var.getClass();
        h27Var.getClass();
        return new n98(context, ba8Var, bundle, h27Var, u98Var, string, null);
    }

    public static lg7 d(PeerConnectionFactory peerConnectionFactory, Context context, String str, npc npcVar, mg7 mg7Var, h hVar, ng7 ng7Var) {
        jaa jaaVar;
        peerConnectionFactory.getClass();
        context.getClass();
        npcVar.getClass();
        mg7Var.getClass();
        hVar.getClass();
        ng7Var.getClass();
        x xVarG = peerConnectionFactory.g(mg7Var.a);
        mpc mpcVar = mg7Var.d;
        if (mpcVar.d) {
            int i = mpcVar.a;
            int i2 = mpcVar.b;
            jaaVar = new jaa();
            jaaVar.b = i;
            jaaVar.c = i2;
        } else {
            jaaVar = null;
        }
        synchronized (xVarG.d) {
            try {
                v vVar = xVarG.e;
                if (vVar != null) {
                    ((mo1) vVar).a = null;
                }
                xVarG.e = jaaVar;
                if (jaaVar != null) {
                    jaaVar.a = new b(xVarG, 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        p pVarA = p.a("VideoCaptureThread", hVar.d());
        aj1 aj1Var = new aj1();
        w wVar = xVarG.f;
        synchronized (aj1Var) {
            aj1Var.a.add(wVar);
        }
        npcVar.b(pVarA, context, aj1Var);
        VideoTrack videoTrackH = peerConnectionFactory.h(UUID.randomUUID().toString(), xVarG);
        x7a x7aVar = ng7Var.a;
        lg7 lg7Var = new lg7(npcVar, xVarG, str, mg7Var, videoTrackH, (PeerConnectionFactory) ((ye9) x7aVar.a).get(), (Context) ((ge0) x7aVar.b).b, (h) ((ye9) x7aVar.c).get(), (sx3) ((ye9) x7aVar.d).get(), (ng7) ((t14) x7aVar.e).get(), aj1Var, (al9) ((ze9) x7aVar.f).get());
        tt2 tt2Var = lg7Var.r;
        ntb ntbVar = new ntb(pVarA);
        synchronized (tt2Var) {
            if (tt2Var.a) {
                ntbVar.close();
                return lg7Var;
            }
            tt2Var.b.put(videoTrackH, ntbVar);
            return lg7Var;
        }
    }

    public static nk8 g(String str) {
        Object next;
        str.getClass();
        qq4 qq4Var = nk8.C1;
        x2 x2VarK = ksb.k(qq4Var, qq4Var);
        while (x2VarK.hasNext()) {
            next = x2VarK.next();
            if (((nk8) next).a.equals(str)) {
                return (nk8) next;
            }
        }
        next = null;
        return (nk8) next;
    }

    @Override // defpackage.co7
    public Object a(zy8 zy8Var) {
        return Integer.valueOf(zy8Var.X1);
    }

    @Override // defpackage.oq9
    public void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 18:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                toe toeVar = (toe) obj;
                LastLocationRequest lastLocationRequest = new LastLocationRequest(Long.MAX_VALUE, 0, false, null);
                if (toeVar.s(brf.c)) {
                    xnf xnfVar = (xnf) toeVar.h();
                    zzed zzedVar = new zzed(4, null, new qme(taskCompletionSource), null, null);
                    Parcel parcelI = xnfVar.i();
                    v3e.b(parcelI, lastLocationRequest);
                    v3e.b(parcelI, zzedVar);
                    xnfVar.k(parcelI, 90);
                    return;
                }
                if (!toeVar.s(brf.b)) {
                    xnf xnfVar2 = (xnf) toeVar.h();
                    Parcel parcelJ = xnfVar2.j(xnfVar2.i(), 7);
                    Location location = (Location) v3e.a(parcelJ, Location.CREATOR);
                    parcelJ.recycle();
                    taskCompletionSource.setResult(location);
                    return;
                }
                xnf xnfVar3 = (xnf) toeVar.h();
                qme qmeVar = new qme(taskCompletionSource);
                Parcel parcelI2 = xnfVar3.i();
                v3e.b(parcelI2, lastLocationRequest);
                parcelI2.writeStrongBinder(qmeVar);
                xnfVar3.k(parcelI2, 82);
                return;
            default:
                mye myeVar = (mye) ((wrf) obj).h();
                mre mreVar = new mre(2, (TaskCompletionSource) obj2);
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
                int i = q3e.a;
                parcelObtain.writeStrongBinder(mreVar);
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    myeVar.a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return;
                } finally {
                    parcelObtain.recycle();
                    parcelObtain2.recycle();
                }
        }
    }

    @Override // defpackage.tcc
    public Object apply(Object obj) {
        switch (this.a) {
            case 19:
                return ((yaf) obj).b();
            default:
                return ((oxd) obj).a();
        }
    }

    @Override // defpackage.eb9
    public void c() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // defpackage.o4b
    public u25 e(zkb zkbVar) {
        return new oo3(zkbVar, 6);
    }

    @Override // defpackage.eb9
    public void f(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // defpackage.qpc
    public void h(MediaExtractor mediaExtractor, Object obj) throws IOException {
        mediaExtractor.setDataSource(new ppc((ByteBuffer) obj));
    }

    @Override // defpackage.qpc
    public void i(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(new ppc((ByteBuffer) obj));
    }

    @Override // defpackage.pw4
    public Object k() {
        try {
            return new q8a(MessageDigest.getInstance("SHA-256"));
        } catch (NoSuchAlgorithmException e) {
            ms4.l(e);
            return null;
        }
    }

    @Override // defpackage.q23
    public Object n(v7 v7Var) {
        return new fr9(v7Var.d(uue.class));
    }

    public String toString() {
        switch (this.a) {
            case 10:
                return "SharingStarted.Lazily";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ dy6(int i) {
        this.a = i;
    }

    public dy6(int i, int i2) {
        this.a = 0;
    }
}
