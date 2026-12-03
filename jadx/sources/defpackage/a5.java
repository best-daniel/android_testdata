package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.Uri;
import android.util.SparseIntArray;
import android.view.MenuItem;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashSet;
import javax.crypto.AEADBadTagException;
import livekit.org.webrtc.VideoCodecInfo;
import livekit.org.webrtc.VideoDecoder;
import livekit.org.webrtc.VideoDecoderFactory;
import livekit.org.webrtc.a;
import livekit.org.webrtc.m;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a5 implements VideoDecoderFactory, l08 {
    public Object a;
    public Object b;

    public a5(int i) {
        switch (i) {
            case 6:
                this.a = xud.c(1);
                this.b = zif.b();
                break;
            case 7:
                this.a = new SparseIntArray();
                this.b = new SparseIntArray();
                break;
            default:
                this.b = new int[2];
                break;
        }
    }

    public static byte[] v(byte[] bArr, ByteBuffer byteBuffer) {
        int length = bArr.length % 16 == 0 ? bArr.length : (bArr.length + 16) - (bArr.length % 16);
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining % 16;
        int i2 = (i == 0 ? iRemaining : (iRemaining + 16) - i) + length;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i2 + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArr);
        byteBufferOrder.position(length);
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.position(i2);
        byteBufferOrder.putLong(bArr.length);
        byteBufferOrder.putLong(iRemaining);
        return byteBufferOrder.array();
    }

    public abstract void B();

    public abstract int[] C(int i);

    public abstract void D();

    public void E() {
        d();
        IntentFilter intentFilterF = f();
        if (intentFilterF.countActions() == 0) {
            return;
        }
        dx dxVar = (dx) this.a;
        if (dxVar == null) {
            dxVar = new dx(this, 0);
            this.a = dxVar;
        }
        ((gx) this.b).y1.registerReceiver(dxVar, intentFilterF);
    }

    @Override // livekit.org.webrtc.VideoDecoderFactory
    public VideoDecoder createDecoder(VideoCodecInfo videoCodecInfo) {
        int iZ = ksb.z(videoCodecInfo.getName());
        MediaCodecInfo mediaCodecInfoJ = j(iZ);
        if (mediaCodecInfoJ == null) {
            return null;
        }
        return new a(new yk6(), mediaCodecInfoJ.getName(), iZ, m.b(m.a, mediaCodecInfoJ.getCapabilitiesForType(ksb.d(iZ))).intValue(), (rj4) this.a);
    }

    public void d() {
        dx dxVar = (dx) this.a;
        if (dxVar != null) {
            try {
                ((gx) this.b).y1.unregisterReceiver(dxVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public void e() {
        uhb uhbVar = (uhb) this.a;
        mi1 mi1Var = (mi1) this.b;
        HashSet hashSet = uhbVar.e;
        if (hashSet.remove(mi1Var) && hashSet.isEmpty()) {
            uhbVar.b();
        }
    }

    public abstract IntentFilter f();

    public void g() {
        if (f90.b.decrementAndGet((f90) this.a) == 0) {
            ((i13) this.b).S(new jo8(new lo8(2)));
            D();
        }
    }

    @Override // livekit.org.webrtc.VideoDecoderFactory
    public VideoCodecInfo[] getSupportedCodecs() {
        ArrayList arrayList = new ArrayList();
        int[] iArr = {1, 2, 3, 4, 5};
        for (int i = 0; i < 5; i++) {
            int i2 = iArr[i];
            MediaCodecInfo mediaCodecInfoJ = j(i2);
            if (mediaCodecInfoJ != null) {
                String strV = ksb.v(i2);
                if (i2 == 3) {
                    String name = mediaCodecInfoJ.getName();
                    if (name.startsWith("OMX.qcom.") || name.startsWith("OMX.Exynos.")) {
                        arrayList.add(new VideoCodecInfo(strV, m.a(i2, true), new ArrayList()));
                    }
                }
                arrayList.add(new VideoCodecInfo(strV, m.a(i2, false), new ArrayList()));
            }
        }
        return (VideoCodecInfo[]) arrayList.toArray(new VideoCodecInfo[arrayList.size()]);
    }

    public byte[] h(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() < 16) {
            s16.m("ciphertext too short");
            return null;
        }
        int iPosition = byteBuffer.position();
        byte[] bArr3 = new byte[16];
        byteBuffer.position(byteBuffer.limit() - 16);
        byteBuffer.get(bArr3);
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        try {
            byte[] bArr4 = new byte[32];
            ((cu2) this.b).a(bArr, 0).get(bArr4);
            if (!MessageDigest.isEqual(iqf.a(bArr4, v(bArr2, byteBuffer)), bArr3)) {
                throw new GeneralSecurityException("invalid MAC");
            }
            byteBuffer.position(iPosition);
            cu2 cu2Var = (cu2) this.a;
            cu2Var.getClass();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
            cu2Var.s(bArr, byteBufferAllocate, byteBuffer);
            return byteBufferAllocate.array();
        } catch (GeneralSecurityException e) {
            throw new AEADBadTagException(e.toString());
        }
    }

    public void i(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (byteBuffer.remaining() < bArr2.length + 16) {
            oq3.n("Given ByteBuffer output is too small");
            return;
        }
        int iPosition = byteBuffer.position();
        cu2 cu2Var = (cu2) this.a;
        cu2Var.getClass();
        if (byteBuffer.remaining() < bArr2.length) {
            oq3.n("Given ByteBuffer output is too small");
            return;
        }
        cu2Var.s(bArr, byteBuffer, ByteBuffer.wrap(bArr2));
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr3 == null) {
            bArr3 = new byte[0];
        }
        ByteBuffer byteBufferA = ((cu2) this.b).a(bArr, 0);
        byte[] bArr4 = new byte[32];
        byteBufferA.get(bArr4);
        byte[] bArrA = iqf.a(bArr4, v(bArr3, byteBuffer));
        byteBuffer.limit(byteBuffer.limit() + 16);
        byteBuffer.put(bArrA);
    }

    public MediaCodecInfo j(int i) {
        boolean zL;
        for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
            if (mediaCodecInfo != null && !mediaCodecInfo.isEncoder()) {
                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                int length = supportedTypes.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        if (ksb.d(i).equals(supportedTypes[i2])) {
                            if (m.b(m.a, mediaCodecInfo.getCapabilitiesForType(ksb.d(i))) != null) {
                                zL = ((k69) this.b).l(mediaCodecInfo);
                                break;
                            }
                            break;
                        }
                        i2++;
                    }
                    zL = false;
                    break;
                }
                if (zL) {
                    return mediaCodecInfo;
                }
            }
        }
        return null;
    }

    public abstract int[] k(int i);

    public abstract int l();

    public MenuItem m(MenuItem menuItem) {
        if (!(menuItem instanceof gsb)) {
            return menuItem;
        }
        gsb gsbVar = (gsb) menuItem;
        t6b t6bVar = (t6b) this.b;
        if (t6bVar == null) {
            t6bVar = new t6b(0);
            this.b = t6bVar;
        }
        MenuItem menuItem2 = (MenuItem) t6bVar.get(gsbVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        dw7 dw7Var = new dw7((Context) this.a, gsbVar);
        ((t6b) this.b).put(gsbVar, dw7Var);
        return dw7Var;
    }

    public int[] n(int i, int i2) {
        if (i < 0 || i2 < 0 || i == i2) {
            return null;
        }
        int[] iArr = (int[]) this.b;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    public int o(int i, int i2) {
        int iR = r(i);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            int iR2 = r(i5);
            i3 += iR2;
            if (i3 == i2) {
                i4++;
                i3 = 0;
            } else if (i3 > i2) {
                i4++;
                i3 = iR2;
            }
        }
        return i3 + iR > i2 ? i4 + 1 : i4;
    }

    @Override // defpackage.l08
    public k08 p(b20 b20Var) {
        Context context = (Context) this.a;
        Class cls = (Class) this.b;
        return new uh9(context, b20Var.q(File.class, cls), b20Var.q(Uri.class, cls), cls);
    }

    public int q(int i, int i2) {
        int iR = r(i);
        if (iR == i2) {
            return 0;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            int iR2 = r(i4);
            i3 += iR2;
            if (i3 == i2) {
                i3 = 0;
            } else if (i3 > i2) {
                i3 = iR2;
            }
        }
        if (iR + i3 <= i2) {
            return i3;
        }
        return 0;
    }

    public abstract int r(int i);

    public String s() {
        String str = (String) this.a;
        if (str != null) {
            return str;
        }
        rg6.l("text");
        throw null;
    }

    public void t() {
        ((SparseIntArray) this.a).clear();
    }

    public boolean u() {
        return ((eo0) this.a).b && ((do0) this.b).b;
    }

    public abstract cu2 w(byte[] bArr, int i);

    public abstract void y();

    public void A() {
    }

    public void x() {
    }

    public void z(co0 co0Var) {
    }

    public a5(v1e v1eVar, u1e u1eVar) {
        crf.l(v1eVar, "channel");
        this.a = v1eVar;
        this.b = u1eVar;
    }

    public a5(Context context) {
        this.a = context;
    }

    public a5(plf plfVar) {
        this.a = new eo0(this, 0);
        this.b = new do0(this, plfVar);
    }

    public /* synthetic */ a5(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public a5(gx gxVar) {
        this.b = gxVar;
    }
}
