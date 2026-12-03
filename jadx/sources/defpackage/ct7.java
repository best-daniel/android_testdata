package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import androidx.media3.common.b;
import androidx.media3.decoder.DecoderInputBuffer$InsufficientCapacityException;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ct7 extends dq0 {
    public static final byte[] U2 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public boolean A2;
    public boolean B2;
    public long C2;
    public long D2;
    public boolean E2;
    public boolean F2;
    public boolean G2;
    public final Context H1;
    public boolean H2;
    public final vs7 I1;
    public ExoPlaybackException I2;
    public final gr3 J1;
    public fr3 J2;
    public final gr3 K1;
    public bt7 K2;
    public final gr3 L1;
    public long L2;
    public final qr0 M1;
    public boolean M2;
    public final MediaCodec.BufferInfo N1;
    public boolean N2;
    public final ArrayDeque O1;
    public boolean O2;
    public final wh8 P1;
    public long P2;
    public final AtomicInteger Q1;
    public long Q2;
    public b R1;
    public zt2 R2;
    public b S1;
    public zt2 S2;
    public vz9 T1;
    public i66 T2;
    public vz9 U1;
    public fu4 V1;
    public MediaCrypto W1;
    public float X1;
    public float Y1;
    public ws7 Z1;
    public b a2;
    public MediaFormat b2;
    public boolean c2;
    public float d2;
    public ArrayDeque e2;
    public MediaCodecRenderer$DecoderInitializationException f2;
    public at7 g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public boolean k2;
    public long l2;
    public boolean m2;
    public long n2;
    public int o2;
    public int p2;
    public ByteBuffer q2;
    public boolean r2;
    public boolean s2;
    public boolean t2;
    public boolean u2;
    public boolean v2;
    public int w2;
    public int x2;
    public int y2;
    public boolean z2;

    public ct7(Context context, int i, vs7 vs7Var) {
        super(i);
        this.H1 = context.getApplicationContext();
        this.I1 = vs7Var;
        this.Q1 = new AtomicInteger();
        this.J1 = new gr3(0);
        this.K1 = new gr3(0);
        this.L1 = new gr3(2);
        qr0 qr0Var = new qr0(2);
        qr0Var.z1 = 32;
        this.M1 = qr0Var;
        this.N1 = new MediaCodec.BufferInfo();
        this.X1 = 1.0f;
        this.Y1 = 1.0f;
        this.O1 = new ArrayDeque();
        this.K2 = bt7.i;
        qr0Var.o(0);
        qr0Var.e.order(ByteOrder.nativeOrder());
        wh8 wh8Var = new wh8(0);
        wh8Var.d = te0.a;
        wh8Var.c = 0;
        wh8Var.b = 2;
        this.P1 = wh8Var;
        this.d2 = -1.0f;
        this.w2 = 0;
        this.o2 = -1;
        this.p2 = -1;
        this.n2 = -9223372036854775807L;
        this.C2 = -9223372036854775807L;
        this.D2 = -9223372036854775807L;
        this.L2 = -9223372036854775807L;
        this.l2 = -9223372036854775807L;
        this.x2 = 0;
        this.y2 = 0;
        this.J2 = new fr3();
        this.O2 = false;
        this.P2 = 0L;
        this.Q2 = -9223372036854775807L;
        int i2 = i66.c;
        this.T2 = bq9.Z;
        zt2 zt2Var = zt2.b;
        this.R2 = zt2Var;
        this.S2 = zt2Var;
    }

    public boolean A0() {
        int i = this.y2;
        if (i == 3 || (this.h2 && !this.B2)) {
            return true;
        }
        if (i != 2) {
            return false;
        }
        try {
            E0();
            return false;
        } catch (ExoPlaybackException e) {
            q8f.C("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    public boolean B0(b bVar) {
        return false;
    }

    @Override // defpackage.dq0
    public void C(float f, float f2) {
        this.X1 = f;
        this.Y1 = f2;
        D0(this.a2);
    }

    public abstract int C0(b bVar);

    @Override // defpackage.dq0
    public final int D(b bVar) throws ExoPlaybackException {
        try {
            return C0(bVar);
        } catch (MediaCodecUtil$DecoderQueryException e) {
            throw b(e, bVar, false, 4002);
        }
    }

    public final void D0(b bVar) {
        if (this.Z1 == null || this.y2 == 3 || this.X == 0) {
            return;
        }
        float f = this.Y1;
        bVar.getClass();
        b[] bVarArr = this.Z;
        bVarArr.getClass();
        float fS = S(f, bVar, bVarArr);
        float f2 = this.d2;
        if (f2 == fS || fS == -1.0f) {
            return;
        }
        if (f2 != -1.0f || fS > 0.0f) {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fS);
            ws7 ws7Var = this.Z1;
            ws7Var.getClass();
            ws7Var.b(bundle);
            this.d2 = fS;
        }
    }

    @Override // defpackage.dq0
    public final int E() {
        return 8;
    }

    public final void E0() {
        vz9 vz9Var = this.U1;
        vz9Var.getClass();
        vz9Var.t();
        v0(this.U1);
        this.x2 = 0;
        this.y2 = 0;
    }

    public final void F0(long j) {
        b bVar = (b) this.K2.d.Q(j);
        if (bVar == null && this.M2 && this.b2 != null) {
            bVar = (b) this.K2.d.P();
        }
        if (bVar != null) {
            this.S1 = bVar;
        } else if (!this.c2 || (bVar = this.S1) == null) {
            return;
        }
        i0(bVar, this.b2);
        this.c2 = false;
        this.M2 = false;
    }

    public final void H(MediaFormat mediaFormat) {
        for (Map.Entry entry : this.R2.a.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                mediaFormat.setString(str, null);
            } else if (value instanceof Integer) {
                mediaFormat.setInteger(str, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                mediaFormat.setLong(str, ((Long) value).longValue());
            } else if (value instanceof Float) {
                mediaFormat.setFloat(str, ((Float) value).floatValue());
            } else if (value instanceof String) {
                mediaFormat.setString(str, (String) value);
            } else if (value instanceof ByteBuffer) {
                mediaFormat.setByteBuffer(str, (ByteBuffer) value);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x02f0  */
    public final boolean I(long j, long j2) throws ExoPlaybackException {
        qr0 qr0Var;
        int length;
        ByteBuffer byteBuffer;
        crf.q(!this.F2);
        qr0 qr0Var2 = this.M1;
        if (qr0Var2.r()) {
            ByteBuffer byteBuffer2 = qr0Var2.e;
            int i = this.p2;
            int i2 = qr0Var2.y1;
            long j3 = qr0Var2.g;
            boolean Z = Z(this.z1, qr0Var2.Z);
            boolean zG = qr0Var2.g(4);
            b bVar = this.S1;
            bVar.getClass();
            qr0Var = qr0Var2;
            if (!o0(j, j2, null, byteBuffer2, i, 0, i2, j3, Z, zG, bVar)) {
                return false;
            }
            k0(qr0Var.Z);
            qr0Var.m();
        } else {
            qr0Var = qr0Var2;
        }
        if (this.E2) {
            this.F2 = true;
            return false;
        }
        boolean z = this.t2;
        gr3 gr3Var = this.L1;
        if (z) {
            crf.q(qr0Var.q(gr3Var));
            this.t2 = false;
        }
        if (this.u2) {
            if (qr0Var.r()) {
                return true;
            }
            this.s2 = false;
            s0();
            this.u2 = false;
            a0();
            if (!this.s2) {
                return false;
            }
        }
        crf.q(!this.E2);
        hs3 hs3Var = this.c;
        hs3Var.t();
        gr3Var.m();
        while (true) {
            gr3Var.m();
            int iY = y(hs3Var, gr3Var, 0);
            if (iY == -5) {
                h0(hs3Var);
                break;
            }
            if (iY != -4) {
                if (iY != -3) {
                    g8a.p();
                    return false;
                }
                if (!i()) {
                    break;
                }
                V().h = this.C2;
                break;
            }
            if (gr3Var.g(4)) {
                this.E2 = true;
                V().h = this.C2;
                break;
            }
            this.C2 = Math.max(this.C2, gr3Var.g);
            if (i() || this.K1.g(536870912)) {
                V().h = this.C2;
            }
            byte[] bArr = null;
            if (this.G2) {
                b bVar2 = this.R1;
                bVar2.getClass();
                this.S1 = bVar2;
                if (Objects.equals(bVar2.p, "audio/opus") && !this.S1.s.isEmpty()) {
                    byte[] bArr2 = (byte[]) this.S1.s.get(0);
                    int i3 = (bArr2[10] & 255) | ((bArr2[11] & 255) << 8);
                    e75 e75VarA = this.S1.a();
                    e75VarA.M = i3;
                    this.S1 = new b(e75VarA);
                }
                i0(this.S1, null);
                this.G2 = false;
            }
            gr3Var.p();
            b bVar3 = this.S1;
            if (bVar3 == null || !Objects.equals(bVar3.p, "audio/opus")) {
                qr0Var = qr0Var;
            } else {
                if (gr3Var.g(268435456)) {
                    gr3Var.c = this.S1;
                    X(gr3Var);
                }
                if (this.z1 - gr3Var.g <= 80000) {
                    List list = this.S1.s;
                    gr3Var.e.getClass();
                    if (gr3Var.e.limit() - gr3Var.e.position() == 0) {
                        qr0Var = qr0Var;
                    } else {
                        wh8 wh8Var = this.P1;
                        if (wh8Var.b == 2 && (list.size() == 1 || list.size() == 3)) {
                            bArr = (byte[]) list.get(0);
                        }
                        ByteBuffer byteBuffer3 = gr3Var.e;
                        int iPosition = byteBuffer3.position();
                        int iLimit = byteBuffer3.limit();
                        int i4 = iLimit - iPosition;
                        int i5 = (i4 + 255) / 255;
                        int i6 = i5 + 27 + i4;
                        if (wh8Var.b == 2) {
                            length = bArr != null ? bArr.length + 28 : 47;
                            i6 = length + 44 + i6;
                        } else {
                            length = 0;
                        }
                        if (((ByteBuffer) wh8Var.d).capacity() < i6) {
                            wh8Var.d = ByteBuffer.allocate(i6).order(ByteOrder.LITTLE_ENDIAN);
                        } else {
                            ((ByteBuffer) wh8Var.d).clear();
                        }
                        ByteBuffer byteBuffer4 = (ByteBuffer) wh8Var.d;
                        if (wh8Var.b == 2) {
                            if (bArr != null) {
                                wh8.w(byteBuffer4, 0L, 0, 1, true);
                                byteBuffer = byteBuffer4;
                                byteBuffer.put(zif.c(bArr.length));
                                byteBuffer.put(bArr);
                                byteBuffer.putInt(22, mmc.j(byteBuffer.arrayOffset(), byteBuffer.array(), bArr.length + 28, 0));
                                byteBuffer.position(bArr.length + 28);
                            } else {
                                byteBuffer = byteBuffer4;
                                byteBuffer.put(wh8.e);
                            }
                            byteBuffer.put(wh8.f);
                        } else {
                            qr0Var = qr0Var;
                            byteBuffer = byteBuffer4;
                        }
                        int iC = wh8Var.c + ((int) ((knf.c(byteBuffer3.get(0), byteBuffer3.limit() > 1 ? byteBuffer3.get(1) : (byte) 0) * 48000) / 1000000));
                        wh8Var.c = iC;
                        wh8.w(byteBuffer, iC, wh8Var.b, i5, false);
                        for (int i7 = 0; i7 < i5; i7++) {
                            if (i4 >= 255) {
                                byteBuffer.put((byte) -1);
                                i4 -= 255;
                            } else {
                                byteBuffer.put((byte) i4);
                                i4 = 0;
                            }
                        }
                        while (iPosition < iLimit) {
                            byteBuffer.put(byteBuffer3.get(iPosition));
                            iPosition++;
                        }
                        byteBuffer3.position(byteBuffer3.limit());
                        byteBuffer.flip();
                        if (wh8Var.b == 2) {
                            byteBuffer.putInt(length + 66, mmc.j(byteBuffer.arrayOffset() + length + 44, byteBuffer.array(), byteBuffer.limit() - byteBuffer.position(), 0));
                        } else {
                            byteBuffer.putInt(22, mmc.j(byteBuffer.arrayOffset(), byteBuffer.array(), byteBuffer.limit() - byteBuffer.position(), 0));
                        }
                        wh8Var.b++;
                        wh8Var.d = byteBuffer;
                        gr3Var.m();
                        gr3Var.o(((ByteBuffer) wh8Var.d).remaining());
                        gr3Var.e.put((ByteBuffer) wh8Var.d);
                        gr3Var.p();
                    }
                } else {
                    qr0Var = qr0Var;
                }
            }
            if (qr0Var.r()) {
                long j4 = this.z1;
                qr0Var = qr0Var;
                if (Z(j4, qr0Var.Z) == Z(j4, gr3Var.g)) {
                }
                this.t2 = true;
                break;
            }
            qr0Var = qr0Var;
            if (!qr0Var.q(gr3Var)) {
                this.t2 = true;
                break;
            }
        }
        if (qr0Var.r()) {
            qr0Var.p();
        }
        return qr0Var.r() || this.E2 || this.u2;
    }

    public abstract jr3 J(at7 at7Var, b bVar, b bVar2, boolean z);

    public MediaCodecDecoderException K(IllegalStateException illegalStateException, at7 at7Var) {
        return new MediaCodecDecoderException(illegalStateException, at7Var);
    }

    public final boolean L() {
        if (!this.z2) {
            E0();
            return true;
        }
        this.x2 = 1;
        if (A0()) {
            this.y2 = 3;
            return false;
        }
        this.y2 = 2;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x015f  */
    public final boolean M(long j, long j2) throws ExoPlaybackException {
        boolean z;
        boolean z2;
        boolean z3;
        ws7 ws7Var = this.Z1;
        ws7Var.getClass();
        int i = this.p2;
        MediaCodec.BufferInfo bufferInfo = this.N1;
        if (i < 0) {
            int iM = ws7Var.m(bufferInfo);
            if (iM < 0) {
                if (iM != -2) {
                    if (this.k2 && (this.E2 || this.x2 == 2)) {
                        n0();
                    }
                    long j3 = this.l2;
                    if (j3 != -9223372036854775807L) {
                        long j4 = j3 + 100;
                        this.g.getClass();
                        if (j4 < System.currentTimeMillis()) {
                            n0();
                            return false;
                        }
                    }
                    return false;
                }
                this.B2 = true;
                ws7 ws7Var2 = this.Z1;
                ws7Var2.getClass();
                MediaFormat mediaFormatH = ws7Var2.h();
                if (!this.T2.isEmpty()) {
                    i66<String> i66Var = this.T2;
                    zt2 zt2Var = zt2.b;
                    HashMap map = new HashMap();
                    for (String str : i66Var) {
                        if (mediaFormatH.containsKey(str)) {
                            int valueTypeForKey = mediaFormatH.getValueTypeForKey(str);
                            if (valueTypeForKey == 1) {
                                map.put(str, Integer.valueOf(mediaFormatH.getInteger(str)));
                            } else if (valueTypeForKey == 2) {
                                map.put(str, Long.valueOf(mediaFormatH.getLong(str)));
                            } else if (valueTypeForKey == 3) {
                                map.put(str, Float.valueOf(mediaFormatH.getFloat(str)));
                            } else if (valueTypeForKey == 4) {
                                map.put(str, mediaFormatH.getString(str));
                            } else if (valueTypeForKey == 5) {
                                ByteBuffer byteBuffer = mediaFormatH.getByteBuffer(str);
                                if (byteBuffer == null) {
                                    map.put(str, null);
                                } else {
                                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
                                    byteBufferAllocate.put(byteBuffer.duplicate());
                                    byteBufferAllocate.flip();
                                    map.put(str, byteBufferAllocate);
                                }
                            }
                        }
                    }
                    zt2 zt2Var2 = new zt2(map);
                    if (!zt2Var2.equals(this.S2)) {
                        this.S2 = zt2Var2;
                        f0(zt2Var2);
                    }
                }
                this.b2 = mediaFormatH;
                this.c2 = true;
                return true;
            }
            long j5 = this.Q2;
            this.r2 = j5 != -9223372036854775807L && bufferInfo.presentationTimeUs <= j5;
            bufferInfo.presentationTimeUs -= this.P2;
            if (this.j2) {
                this.j2 = false;
                ws7Var.g(iM);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                n0();
                return false;
            }
            this.p2 = iM;
            ByteBuffer byteBufferV = ws7Var.v(iM);
            this.q2 = byteBufferV;
            if (byteBufferV != null) {
                byteBufferV.position(bufferInfo.offset);
                this.q2.limit(bufferInfo.offset + bufferInfo.size);
            }
            F0(bufferInfo.presentationTimeUs);
        }
        bt7 bt7Var = this.K2;
        bt7 bt7Var2 = bt7.i;
        if ((bt7Var.f & 1) != 0) {
            long j6 = bt7Var.e;
            if (j6 == -9223372036854775807L || bufferInfo.presentationTimeUs - bt7Var.c < j6) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        boolean z4 = this.r2 || this.O2 || bufferInfo.presentationTimeUs < this.z1 || z;
        long j7 = bt7Var.h;
        if (j7 == -9223372036854775807L || j7 > bufferInfo.presentationTimeUs || z) {
            z2 = true;
            z3 = false;
        } else {
            z2 = true;
            z3 = true;
        }
        ByteBuffer byteBuffer2 = this.q2;
        int i2 = this.p2;
        int i3 = bufferInfo.flags;
        long j8 = bufferInfo.presentationTimeUs;
        b bVar = this.S1;
        bVar.getClass();
        boolean z5 = z2;
        if (!o0(j, j2, ws7Var, byteBuffer2, i2, i3, 1, j8, z4, z3, bVar)) {
            return false;
        }
        k0(bufferInfo.presentationTimeUs);
        boolean z6 = (bufferInfo.flags & 4) != 0 ? z5 : false;
        if (!z6 && this.A2 && z3) {
            this.g.getClass();
            this.l2 = System.currentTimeMillis();
        }
        this.p2 = -1;
        this.q2 = null;
        if (!z6) {
            return z5;
        }
        n0();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:104:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:107:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:111:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:112:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:116:0x0207  */
    /* JADX WARN: Code duplicated, block: B:119:0x0218  */
    /* JADX WARN: Code duplicated, block: B:121:0x0221  */
    /* JADX WARN: Code duplicated, block: B:130:0x00a2 A[EDGE_INSN: B:130:0x00a2->B:33:0x00a2 BREAK  A[LOOP:0: B:30:0x0080->B:32:0x008d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:29:0x007f  */
    /* JADX WARN: Code duplicated, block: B:32:0x008d A[LOOP:0: B:30:0x0080->B:32:0x008d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:42:0x00da  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:57:0x0108  */
    /* JADX WARN: Code duplicated, block: B:58:0x010b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0113  */
    /* JADX WARN: Code duplicated, block: B:64:0x011e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0122  */
    /* JADX WARN: Code duplicated, block: B:69:0x0128  */
    /* JADX WARN: Code duplicated, block: B:71:0x0138  */
    /* JADX WARN: Code duplicated, block: B:79:0x0153  */
    /* JADX WARN: Code duplicated, block: B:82:0x015c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0164 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x016b  */
    /* JADX WARN: Code duplicated, block: B:92:0x017c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0192  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ae  */
    public final boolean N() throws ExoPlaybackException {
        int iPosition;
        hs3 hs3Var;
        int i;
        long j;
        boolean zG;
        long j2;
        bt7 bt7VarV;
        long j3;
        int iR;
        long j4;
        int i2;
        long j5;
        long j6;
        int[] iArr;
        bt7 bt7VarV2;
        long j7;
        bt7 bt7VarV3;
        long j8;
        int i3;
        b bVar;
        gr3 gr3Var = this.K1;
        ik3 ik3Var = gr3Var.d;
        bt7 bt7VarV4 = V();
        y8a y8aVar = this.Y;
        y8aVar.getClass();
        bt7VarV4.f = y8aVar.b();
        ws7 ws7Var = this.Z1;
        if (ws7Var != null && this.x2 != 2 && !this.E2) {
            if (this.o2 < 0) {
                int iL = ws7Var.l();
                this.o2 = iL;
                if (iL >= 0) {
                    gr3Var.e = ws7Var.t(iL);
                    gr3Var.m();
                    if (this.x2 == 1) {
                        if (!this.k2) {
                            this.A2 = true;
                            ws7Var.f(this.o2, 0, 4, 0L);
                            this.o2 = -1;
                            gr3Var.e = null;
                        }
                        this.x2 = 2;
                        return false;
                    }
                    if (this.i2) {
                        this.i2 = false;
                        ByteBuffer byteBuffer = gr3Var.e;
                        byteBuffer.getClass();
                        byteBuffer.put(U2);
                        ws7Var.f(this.o2, 38, 0, 0L);
                        this.o2 = -1;
                        gr3Var.e = null;
                        this.z2 = true;
                        return true;
                    }
                    if (this.w2 == 1) {
                        i3 = 0;
                        while (true) {
                            bVar = this.a2;
                            bVar.getClass();
                            if (i3 < bVar.s.size()) {
                                break;
                            }
                            byte[] bArr = (byte[]) this.a2.s.get(i3);
                            ByteBuffer byteBuffer2 = gr3Var.e;
                            byteBuffer2.getClass();
                            byteBuffer2.put(bArr);
                            i3++;
                        }
                        this.w2 = 2;
                    }
                    ByteBuffer byteBuffer3 = gr3Var.e;
                    byteBuffer3.getClass();
                    iPosition = byteBuffer3.position();
                    hs3Var = this.c;
                    hs3Var.t();
                    try {
                        ws7Var.o(new q00(11, this, hs3Var));
                        i = this.Q1.get();
                        if (i == -3) {
                            if (i()) {
                                bt7 bt7VarV5 = V();
                                bt7VarV3 = V();
                                bt7 bt7Var = bt7.i;
                                if ((bt7VarV3.f & 1) != 0) {
                                    j8 = this.D2;
                                } else {
                                    j8 = this.C2;
                                }
                                bt7VarV5.h = j8;
                                return false;
                            }
                        } else {
                            if (i == -5) {
                                if (this.w2 == 2) {
                                    gr3Var.m();
                                    this.w2 = 1;
                                }
                                h0(hs3Var);
                                return true;
                            }
                            if (gr3Var.g(4)) {
                                if (!this.z2 || gr3Var.g(1)) {
                                    j = gr3Var.g;
                                    if (!x0(gr3Var)) {
                                        zG = gr3Var.g(1073741824);
                                        if (zG && iPosition != 0) {
                                            iArr = ik3Var.d;
                                            if (iArr == null) {
                                                iArr = new int[1];
                                                ik3Var.d = iArr;
                                                ik3Var.i.numBytesOfClearData = iArr;
                                            }
                                            iArr[0] = iArr[0] + iPosition;
                                        }
                                        if (this.G2) {
                                            bt7 bt7VarV6 = V();
                                            w0 w0Var = bt7VarV6.d;
                                            b bVar2 = this.R1;
                                            bVar2.getClass();
                                            w0Var.f(bVar2, j);
                                            bt7VarV6.g = true;
                                            this.G2 = false;
                                        }
                                        if (this.O2) {
                                            j5 = this.C2;
                                            j6 = this.P2;
                                            this.Q2 = j5 + j6;
                                            if (j <= j5) {
                                                this.P2 = (j5 - j) + 1 + j6;
                                            }
                                            this.C2 = j;
                                            this.D2 = j;
                                            this.O2 = false;
                                        }
                                        this.C2 = Math.max(this.C2, j);
                                        j2 = this.F1;
                                        if (j2 != -9223372036854775807L || j - V().c < j2) {
                                            this.D2 = Math.max(this.D2, j);
                                        }
                                        if (i() || gr3Var.g(536870912)) {
                                            bt7 bt7VarV7 = V();
                                            bt7VarV = V();
                                            bt7 bt7Var2 = bt7.i;
                                            if ((bt7VarV.f & 1) != 0) {
                                                j3 = this.D2;
                                            } else {
                                                j3 = this.C2;
                                            }
                                            bt7VarV7.h = j3;
                                        }
                                        gr3Var.p();
                                        if (gr3Var.g(268435456)) {
                                            X(gr3Var);
                                        }
                                        m0(gr3Var);
                                        iR = R(gr3Var);
                                        j4 = this.P2 + j;
                                        i2 = this.o2;
                                        if (zG) {
                                            ws7Var.c(i2, ik3Var, j4, iR);
                                        } else {
                                            ByteBuffer byteBuffer4 = gr3Var.e;
                                            byteBuffer4.getClass();
                                            ws7Var.f(i2, byteBuffer4.limit(), iR, j4);
                                        }
                                        this.o2 = -1;
                                        gr3Var.e = null;
                                        this.z2 = true;
                                        this.w2 = 0;
                                        this.J2.c++;
                                        return true;
                                    }
                                } else {
                                    gr3Var.m();
                                    this.J2.d++;
                                    if (this.w2 == 2) {
                                        this.w2 = 1;
                                        return true;
                                    }
                                }
                                return true;
                            }
                            bt7 bt7VarV8 = V();
                            bt7VarV2 = V();
                            bt7 bt7Var3 = bt7.i;
                            if ((bt7VarV2.f & 1) != 0) {
                                j7 = this.D2;
                            } else {
                                j7 = this.C2;
                            }
                            bt7VarV8.h = j7;
                            if (this.w2 == 2) {
                                gr3Var.m();
                                this.w2 = 1;
                            }
                            this.E2 = true;
                            if (!this.z2) {
                                n0();
                                return false;
                            }
                            if (!this.k2) {
                                this.A2 = true;
                                ws7Var.f(this.o2, 0, 4, 0L);
                                this.o2 = -1;
                                gr3Var.e = null;
                                return false;
                            }
                        }
                    } catch (DecoderInputBuffer$InsufficientCapacityException e) {
                        d0(e);
                        p0(0);
                        O();
                        return true;
                    }
                }
            } else {
                if (this.x2 == 1) {
                    if (!this.k2) {
                        this.A2 = true;
                        ws7Var.f(this.o2, 0, 4, 0L);
                        this.o2 = -1;
                        gr3Var.e = null;
                    }
                    this.x2 = 2;
                    return false;
                }
                if (this.i2) {
                    this.i2 = false;
                    ByteBuffer byteBuffer5 = gr3Var.e;
                    byteBuffer5.getClass();
                    byteBuffer5.put(U2);
                    ws7Var.f(this.o2, 38, 0, 0L);
                    this.o2 = -1;
                    gr3Var.e = null;
                    this.z2 = true;
                    return true;
                }
                if (this.w2 == 1) {
                    i3 = 0;
                    while (true) {
                        bVar = this.a2;
                        bVar.getClass();
                        if (i3 < bVar.s.size()) {
                            break;
                            break;
                        }
                        byte[] bArr2 = (byte[]) this.a2.s.get(i3);
                        ByteBuffer byteBuffer6 = gr3Var.e;
                        byteBuffer6.getClass();
                        byteBuffer6.put(bArr2);
                        i3++;
                    }
                    this.w2 = 2;
                }
                ByteBuffer byteBuffer7 = gr3Var.e;
                byteBuffer7.getClass();
                iPosition = byteBuffer7.position();
                hs3Var = this.c;
                hs3Var.t();
                ws7Var.o(new q00(11, this, hs3Var));
                i = this.Q1.get();
                if (i == -3) {
                    if (i()) {
                        bt7 bt7VarV9 = V();
                        bt7VarV3 = V();
                        bt7 bt7Var4 = bt7.i;
                        if ((bt7VarV3.f & 1) != 0) {
                            j8 = this.D2;
                        } else {
                            j8 = this.C2;
                        }
                        bt7VarV9.h = j8;
                        return false;
                    }
                } else {
                    if (i == -5) {
                        if (this.w2 == 2) {
                            gr3Var.m();
                            this.w2 = 1;
                        }
                        h0(hs3Var);
                        return true;
                    }
                    if (gr3Var.g(4)) {
                        if (this.z2) {
                            j = gr3Var.g;
                            if (!x0(gr3Var)) {
                                zG = gr3Var.g(1073741824);
                                if (zG) {
                                    iArr = ik3Var.d;
                                    if (iArr == null) {
                                        iArr = new int[1];
                                        ik3Var.d = iArr;
                                        ik3Var.i.numBytesOfClearData = iArr;
                                    }
                                    iArr[0] = iArr[0] + iPosition;
                                }
                                if (this.G2) {
                                    bt7 bt7VarV10 = V();
                                    w0 w0Var2 = bt7VarV10.d;
                                    b bVar3 = this.R1;
                                    bVar3.getClass();
                                    w0Var2.f(bVar3, j);
                                    bt7VarV10.g = true;
                                    this.G2 = false;
                                }
                                if (this.O2) {
                                    j5 = this.C2;
                                    j6 = this.P2;
                                    this.Q2 = j5 + j6;
                                    if (j <= j5) {
                                        this.P2 = (j5 - j) + 1 + j6;
                                    }
                                    this.C2 = j;
                                    this.D2 = j;
                                    this.O2 = false;
                                }
                                this.C2 = Math.max(this.C2, j);
                                j2 = this.F1;
                                if (j2 != -9223372036854775807L) {
                                    this.D2 = Math.max(this.D2, j);
                                } else {
                                    this.D2 = Math.max(this.D2, j);
                                }
                                if (i()) {
                                    bt7 bt7VarV11 = V();
                                    bt7VarV = V();
                                    bt7 bt7Var5 = bt7.i;
                                    if ((bt7VarV.f & 1) != 0) {
                                        j3 = this.D2;
                                    } else {
                                        j3 = this.C2;
                                    }
                                    bt7VarV11.h = j3;
                                } else {
                                    bt7 bt7VarV12 = V();
                                    bt7VarV = V();
                                    bt7 bt7Var6 = bt7.i;
                                    if ((bt7VarV.f & 1) != 0) {
                                        j3 = this.D2;
                                    } else {
                                        j3 = this.C2;
                                    }
                                    bt7VarV12.h = j3;
                                }
                                gr3Var.p();
                                if (gr3Var.g(268435456)) {
                                    X(gr3Var);
                                }
                                m0(gr3Var);
                                iR = R(gr3Var);
                                j4 = this.P2 + j;
                                i2 = this.o2;
                                if (zG) {
                                    ws7Var.c(i2, ik3Var, j4, iR);
                                } else {
                                    ByteBuffer byteBuffer8 = gr3Var.e;
                                    byteBuffer8.getClass();
                                    ws7Var.f(i2, byteBuffer8.limit(), iR, j4);
                                }
                                this.o2 = -1;
                                gr3Var.e = null;
                                this.z2 = true;
                                this.w2 = 0;
                                this.J2.c++;
                                return true;
                            }
                        } else {
                            j = gr3Var.g;
                            if (!x0(gr3Var)) {
                                zG = gr3Var.g(1073741824);
                                if (zG) {
                                    iArr = ik3Var.d;
                                    if (iArr == null) {
                                        iArr = new int[1];
                                        ik3Var.d = iArr;
                                        ik3Var.i.numBytesOfClearData = iArr;
                                    }
                                    iArr[0] = iArr[0] + iPosition;
                                }
                                if (this.G2) {
                                    bt7 bt7VarV13 = V();
                                    w0 w0Var3 = bt7VarV13.d;
                                    b bVar4 = this.R1;
                                    bVar4.getClass();
                                    w0Var3.f(bVar4, j);
                                    bt7VarV13.g = true;
                                    this.G2 = false;
                                }
                                if (this.O2) {
                                    j5 = this.C2;
                                    j6 = this.P2;
                                    this.Q2 = j5 + j6;
                                    if (j <= j5) {
                                        this.P2 = (j5 - j) + 1 + j6;
                                    }
                                    this.C2 = j;
                                    this.D2 = j;
                                    this.O2 = false;
                                }
                                this.C2 = Math.max(this.C2, j);
                                j2 = this.F1;
                                if (j2 != -9223372036854775807L) {
                                    this.D2 = Math.max(this.D2, j);
                                } else {
                                    this.D2 = Math.max(this.D2, j);
                                }
                                if (i()) {
                                    bt7 bt7VarV14 = V();
                                    bt7VarV = V();
                                    bt7 bt7Var7 = bt7.i;
                                    if ((bt7VarV.f & 1) != 0) {
                                        j3 = this.D2;
                                    } else {
                                        j3 = this.C2;
                                    }
                                    bt7VarV14.h = j3;
                                } else {
                                    bt7 bt7VarV15 = V();
                                    bt7VarV = V();
                                    bt7 bt7Var8 = bt7.i;
                                    if ((bt7VarV.f & 1) != 0) {
                                        j3 = this.D2;
                                    } else {
                                        j3 = this.C2;
                                    }
                                    bt7VarV15.h = j3;
                                }
                                gr3Var.p();
                                if (gr3Var.g(268435456)) {
                                    X(gr3Var);
                                }
                                m0(gr3Var);
                                iR = R(gr3Var);
                                j4 = this.P2 + j;
                                i2 = this.o2;
                                if (zG) {
                                    ws7Var.c(i2, ik3Var, j4, iR);
                                } else {
                                    ByteBuffer byteBuffer9 = gr3Var.e;
                                    byteBuffer9.getClass();
                                    ws7Var.f(i2, byteBuffer9.limit(), iR, j4);
                                }
                                this.o2 = -1;
                                gr3Var.e = null;
                                this.z2 = true;
                                this.w2 = 0;
                                this.J2.c++;
                                return true;
                            }
                        }
                        return true;
                    }
                    bt7 bt7VarV16 = V();
                    bt7VarV2 = V();
                    bt7 bt7Var9 = bt7.i;
                    if ((bt7VarV2.f & 1) != 0) {
                        j7 = this.D2;
                    } else {
                        j7 = this.C2;
                    }
                    bt7VarV16.h = j7;
                    if (this.w2 == 2) {
                        gr3Var.m();
                        this.w2 = 1;
                    }
                    this.E2 = true;
                    if (!this.z2) {
                        n0();
                        return false;
                    }
                    if (!this.k2) {
                        this.A2 = true;
                        ws7Var.f(this.o2, 0, 4, 0L);
                        this.o2 = -1;
                        gr3Var.e = null;
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public final void O() {
        try {
            ws7 ws7Var = this.Z1;
            ws7Var.getClass();
            ws7Var.flush();
        } finally {
            t0();
        }
    }

    public final boolean P() {
        if (this.Z1 != null) {
            if (A0()) {
                q0();
                return true;
            }
            if (y0()) {
                O();
                return false;
            }
            if (this.z2) {
                this.O2 = true;
            }
        }
        return false;
    }

    public final List Q(boolean z) {
        b bVar = this.R1;
        bVar.getClass();
        ArrayList arrayListT = T(bVar, z);
        if (!arrayListT.isEmpty() || !z) {
            return arrayListT;
        }
        ArrayList arrayListT2 = T(bVar, false);
        if (!arrayListT2.isEmpty()) {
            q8f.B("MediaCodecRenderer", "Drm session requires secure decoder for " + bVar.p + ", but no secure decoder available. Trying to proceed with " + arrayListT2 + ".");
        }
        return arrayListT2;
    }

    public int R(gr3 gr3Var) {
        return 0;
    }

    public abstract float S(float f, b bVar, b[] bVarArr);

    public abstract ArrayList T(b bVar, boolean z);

    public long U(long j, long j2, boolean z) {
        return super.e(j, j2);
    }

    public final bt7 V() {
        ArrayDeque arrayDeque = this.O1;
        return !arrayDeque.isEmpty() ? (bt7) arrayDeque.getLast() : this.K2;
    }

    public abstract x7a W(at7 at7Var, b bVar, MediaCrypto mediaCrypto, float f);

    public abstract void X(gr3 gr3Var);

    public final void Y(at7 at7Var, MediaCrypto mediaCrypto) {
        this.g2 = at7Var;
        b bVar = this.R1;
        bVar.getClass();
        String str = at7Var.a;
        float f = this.Y1;
        b[] bVarArr = this.Z;
        bVarArr.getClass();
        float fS = S(f, bVar, bVarArr);
        if (fS <= 0.0f) {
            fS = -1.0f;
        }
        this.g.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        x7a x7aVarW = W(at7Var, bVar, mediaCrypto, fS);
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            h49 h49Var = this.f;
            h49Var.getClass();
            LogSessionId logSessionIdA = h49Var.a();
            LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
            if (!logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                ((MediaFormat) x7aVarW.b).setString("log-session-id", logSessionIdA.getStringId());
            }
        }
        try {
            Trace.beginSection("createCodec:" + str);
            ws7 ws7VarS = this.I1.s(x7aVarW);
            this.Z1 = ws7VarS;
            this.m2 = ws7VarS.n(new z86(this));
            Trace.endSection();
            this.g.getClass();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!at7Var.e(this.H1, bVar)) {
                String strD = b.d(bVar);
                Locale locale = Locale.US;
                q8f.B("MediaCodecRenderer", px3.j("Format exceeds selected codec's capabilities [", strD, ", ", str, "]"));
            }
            this.d2 = fS;
            this.a2 = bVar;
            HashSet hashSet = yt7.a;
            boolean z = false;
            this.h2 = i == 29 && "c2.android.aac.decoder".equals(str);
            String str2 = at7Var.a;
            if ((i <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str2) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str2) || "OMX.bcm.vdec.avc.tunnel".equals(str2) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str2) || "OMX.bcm.vdec.hevc.tunnel".equals(str2) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str2))) || ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && at7Var.f)) {
                z = true;
            }
            this.k2 = z;
            this.Z1.getClass();
            if (this.X == 2) {
                this.g.getClass();
                this.n2 = SystemClock.elapsedRealtime() + 1000;
            }
            this.J2.a++;
            long j = jElapsedRealtime2 - jElapsedRealtime;
            if (i >= 31 && !this.T2.isEmpty()) {
                ws7 ws7Var = this.Z1;
                ws7Var.getClass();
                ws7Var.w(new ArrayList(this.T2));
            }
            e0(jElapsedRealtime2, str, j);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final boolean Z(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        b bVar = this.S1;
        return bVar == null || !Objects.equals(bVar.p, "audio/opus") || j - j2 > 80000;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void a0() throws ExoPlaybackException {
        b bVar;
        vz9 vz9Var;
        if (this.Z1 != null || this.s2 || (bVar = this.R1) == null) {
            return;
        }
        String str = bVar.p;
        if (this.U1 == null && B0(bVar)) {
            this.s2 = false;
            s0();
            boolean zEquals = "audio/mp4a-latm".equals(str);
            qr0 qr0Var = this.M1;
            if (zEquals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                qr0Var.z1 = 32;
            } else {
                qr0Var.z1 = 1;
            }
            this.s2 = true;
            return;
        }
        v0(this.U1);
        if (this.T1 == null) {
            try {
                vz9Var = this.T1;
                if (vz9Var != null && (vz9Var.y() == 3 || this.T1.y() == 4)) {
                    vz9 vz9Var2 = this.T1;
                    str.getClass();
                    vz9Var2.getClass();
                }
                b0(this.W1, false);
            } catch (MediaCodecRenderer$DecoderInitializationException e) {
                throw b(e, bVar, false, 4001);
            }
        } else {
            crf.q(this.W1 == null);
            vz9 vz9Var3 = this.T1;
            vz9Var3.getClass();
            HashSet hashSet = yt7.a;
            boolean z = v95.a;
            if (vz9Var3.u() != null) {
                vz9Var = this.T1;
                if (vz9Var != null) {
                    vz9 vz9Var4 = this.T1;
                    str.getClass();
                    vz9Var4.getClass();
                }
                b0(this.W1, false);
            }
        }
        MediaCrypto mediaCrypto = this.W1;
        if (mediaCrypto == null || this.Z1 != null) {
            return;
        }
        mediaCrypto.release();
        this.W1 = null;
    }

    public final void b0(MediaCrypto mediaCrypto, boolean z) throws MediaCodecRenderer$DecoderInitializationException {
        b bVar = this.R1;
        bVar.getClass();
        if (this.e2 == null) {
            try {
                List listQ = Q(z);
                this.e2 = new ArrayDeque();
                ArrayList arrayList = (ArrayList) listQ;
                if (!arrayList.isEmpty()) {
                    this.e2.add((at7) arrayList.get(0));
                }
                this.f2 = null;
            } catch (MediaCodecUtil$DecoderQueryException e) {
                throw new MediaCodecRenderer$DecoderInitializationException(bVar, e, z, -49998);
            }
        }
        if (this.e2.isEmpty()) {
            throw new MediaCodecRenderer$DecoderInitializationException(bVar, null, z, -49999);
        }
        ArrayDeque arrayDeque = this.e2;
        arrayDeque.getClass();
        while (this.Z1 == null) {
            at7 at7Var = (at7) arrayDeque.peekFirst();
            at7Var.getClass();
            if (!c0(bVar) || !z0(at7Var)) {
                return;
            }
            try {
                Y(at7Var, mediaCrypto);
            } catch (Exception e2) {
                q8f.C("MediaCodecRenderer", "Failed to initialize decoder: " + at7Var, e2);
                arrayDeque.removeFirst();
                MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException = new MediaCodecRenderer$DecoderInitializationException("Decoder init failed: " + at7Var.a + ", " + bVar, e2, bVar.p, z, at7Var, e2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e2).getDiagnosticInfo() : null);
                d0(mediaCodecRenderer$DecoderInitializationException);
                MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException2 = this.f2;
                if (mediaCodecRenderer$DecoderInitializationException2 == null) {
                    this.f2 = mediaCodecRenderer$DecoderInitializationException;
                } else {
                    this.f2 = new MediaCodecRenderer$DecoderInitializationException(mediaCodecRenderer$DecoderInitializationException2.getMessage(), mediaCodecRenderer$DecoderInitializationException2.getCause(), mediaCodecRenderer$DecoderInitializationException2.a, mediaCodecRenderer$DecoderInitializationException2.b, mediaCodecRenderer$DecoderInitializationException2.c, mediaCodecRenderer$DecoderInitializationException2.d);
                }
                if (arrayDeque.isEmpty()) {
                    throw this.f2;
                }
            }
        }
        this.e2 = null;
    }

    public boolean c0(b bVar) {
        return true;
    }

    @Override // defpackage.dq0, defpackage.i49
    public void d(int i, Object obj) {
        if (i == 11) {
            fu4 fu4Var = (fu4) obj;
            fu4Var.getClass();
            this.V1 = fu4Var;
            return;
        }
        if (i != 21) {
            if (i != 22) {
                return;
            }
            obj.getClass();
            i66 i66Var = (i66) obj;
            if (this.T2.equals(i66Var)) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 31) {
                HashSet hashSet = new HashSet(i66Var);
                HashSet hashSet2 = new HashSet();
                oic it = this.T2.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!hashSet.remove(str)) {
                        hashSet2.add(str);
                    }
                }
                ws7 ws7Var = this.Z1;
                if (ws7Var != null) {
                    if (!hashSet2.isEmpty()) {
                        ws7Var.y(new ArrayList(hashSet2));
                    }
                    if (!hashSet.isEmpty()) {
                        ws7Var.w(new ArrayList(hashSet));
                    }
                }
            }
            this.T2 = i66Var;
            return;
        }
        obj.getClass();
        zt2 zt2Var = (zt2) obj;
        this.R2 = zt2Var;
        ws7 ws7Var2 = this.Z1;
        if (ws7Var2 != null) {
            Bundle bundle = new Bundle();
            for (Map.Entry entry : zt2Var.a.entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    if (value instanceof Integer) {
                        bundle.putInt(str2, ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        bundle.putLong(str2, ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        bundle.putFloat(str2, ((Float) value).floatValue());
                    } else if (value instanceof String) {
                        bundle.putString(str2, (String) value);
                    } else if (value instanceof ByteBuffer) {
                        ByteBuffer byteBuffer = (ByteBuffer) value;
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.duplicate().get(bArr);
                        bundle.putByteArray(str2, bArr);
                    }
                }
            }
            ws7Var2.b(bundle);
        }
    }

    public abstract void d0(Exception exc);

    @Override // defpackage.dq0
    public final long e(long j, long j2) {
        return U(j, j2, this.m2);
    }

    public abstract void e0(long j, String str, long j2);

    public abstract void f0(zt2 zt2Var);

    public abstract void g0(String str);

    /* JADX WARN: Code duplicated, block: B:12:0x0030  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x006b  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d0  */
    public jr3 h0(hs3 hs3Var) throws ExoPlaybackException {
        b bVar;
        int i;
        Pair pairC;
        String str;
        this.G2 = true;
        b bVar2 = (b) hs3Var.c;
        bVar2.getClass();
        String str2 = bVar2.p;
        if (str2 == null) {
            throw b(new IllegalArgumentException("Sample MIME type is null."), bVar2, false, 4005);
        }
        if (!str2.equals("video/av01") && !str2.equals("video/x-vnd.on2.vp9")) {
            if (str2.equals("video/dolby-vision")) {
                byte[] bArr = bu2.a;
                if (str2.equals("video/dolby-vision") && (pairC = bu2.c(bVar2)) != null) {
                    int iIntValue = ((Integer) pairC.first).intValue();
                    if (iIntValue == 16 || iIntValue == 32 || iIntValue == 256) {
                        str = "video/hevc";
                    } else if (iIntValue == 512) {
                        str = "video/avc";
                    } else if (iIntValue != 1024) {
                        str = null;
                    } else {
                        str = "video/av01";
                    }
                } else {
                    str = null;
                }
                if (Objects.equals(str, "video/av01")) {
                    if (bVar2.s.isEmpty()) {
                        e75 e75VarA = bVar2.a();
                        e75VarA.r = null;
                        bVar = new b(e75VarA);
                    }
                }
            }
            bVar = bVar2;
        } else if (bVar2.s.isEmpty()) {
            bVar = bVar2;
        } else {
            e75 e75VarA2 = bVar2.a();
            e75VarA2.r = null;
            bVar = new b(e75VarA2);
        }
        vz9 vz9Var = (vz9) hs3Var.b;
        vz9 vz9Var2 = this.U1;
        this.U1 = vz9Var;
        this.R1 = bVar;
        if (this.s2) {
            this.u2 = true;
            return null;
        }
        ws7 ws7Var = this.Z1;
        if (ws7Var == null) {
            this.e2 = null;
            a0();
            return null;
        }
        at7 at7Var = this.g2;
        at7Var.getClass();
        b bVar3 = this.a2;
        bVar3.getClass();
        if (this.T1 != this.U1) {
            if (this.z2) {
                this.x2 = 1;
                this.y2 = 3;
            } else {
                q0();
                a0();
            }
            return new jr3(at7Var.a, bVar3, bVar, 0, 128);
        }
        boolean z = this.U1 != this.T1;
        jr3 jr3VarJ = J(at7Var, bVar3, bVar, V().g);
        int i2 = jr3VarJ.d;
        if (i2 != 0) {
            if (i2 == 1) {
                D0(bVar);
                this.a2 = bVar;
                if (z) {
                    if (!L()) {
                        i = 2;
                    }
                } else if (this.z2) {
                    this.x2 = 1;
                    if (A0()) {
                        this.y2 = 3;
                        i = 2;
                    } else {
                        this.y2 = 1;
                    }
                }
            } else if (i2 == 2) {
                D0(bVar);
                this.v2 = true;
                this.w2 = 1;
                this.i2 = false;
                this.a2 = bVar;
                if (z && !L()) {
                    i = 2;
                }
            } else {
                if (i2 != 3) {
                    g8a.p();
                    return null;
                }
                D0(bVar);
                this.a2 = bVar;
                if (z && !L()) {
                    i = 2;
                }
            }
            return (i2 != 0 || (this.Z1 == ws7Var && this.y2 != 3)) ? jr3VarJ : new jr3(at7Var.a, bVar3, bVar, 0, i);
        }
        if (this.z2) {
            this.x2 = 1;
            this.y2 = 3;
        } else {
            q0();
            a0();
        }
        i = 0;
        if (i2 != 0) {
        }
    }

    public abstract void i0(b bVar, MediaFormat mediaFormat);

    public void k0(long j) {
        this.L2 = Math.max(j, this.L2);
        while (true) {
            ArrayDeque arrayDeque = this.O1;
            if (arrayDeque.isEmpty() || j < ((bt7) arrayDeque.peek()).a) {
                return;
            }
            bt7 bt7Var = (bt7) arrayDeque.poll();
            bt7Var.getClass();
            w0(bt7Var);
            l0();
        }
    }

    public abstract void l0();

    @Override // defpackage.dq0
    public void n() {
        this.R1 = null;
        w0(bt7.i);
        this.O1.clear();
        if (!this.s2) {
            P();
        } else {
            this.s2 = false;
            s0();
        }
    }

    public final void n0() throws ExoPlaybackException {
        int i = this.y2;
        if (i == 1) {
            O();
            return;
        }
        if (i == 2) {
            O();
            E0();
        } else if (i != 3) {
            this.F2 = true;
            r0();
        } else {
            q0();
            a0();
        }
    }

    public abstract boolean o0(long j, long j2, ws7 ws7Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, b bVar);

    public final boolean p0(int i) throws ExoPlaybackException {
        hs3 hs3Var = this.c;
        hs3Var.t();
        gr3 gr3Var = this.J1;
        gr3Var.m();
        int iY = y(hs3Var, gr3Var, i | 4);
        if (iY == -5) {
            h0(hs3Var);
            return true;
        }
        if (iY != -4 || !gr3Var.g(4)) {
            return false;
        }
        this.E2 = true;
        n0();
        return false;
    }

    @Override // defpackage.dq0
    public void q(long j, boolean z, boolean z2) throws ExoPlaybackException {
        ArrayDeque arrayDeque = this.O1;
        if (!arrayDeque.isEmpty()) {
            this.K2 = (bt7) arrayDeque.getLast();
        }
        arrayDeque.clear();
        if (z2) {
            this.E2 = false;
            this.F2 = false;
            this.H2 = false;
            if (this.s2) {
                s0();
            } else if (P()) {
                a0();
            }
            if (this.K2.d.Y() > 0) {
                this.G2 = true;
            }
            this.K2.d.n();
            this.K2.g = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q0() {
        try {
            ws7 ws7Var = this.Z1;
            if (ws7Var != null) {
                ws7Var.release();
                this.J2.b++;
                at7 at7Var = this.g2;
                at7Var.getClass();
                g0(at7Var.a);
            }
            this.Z1 = null;
            try {
                MediaCrypto mediaCrypto = this.W1;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.W1 = null;
                v0(null);
                u0();
            }
        } catch (Throwable th) {
            this.Z1 = null;
            try {
                MediaCrypto mediaCrypto2 = this.W1;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.W1 = null;
                v0(null);
                u0();
            }
        }
    }

    public abstract void r0();

    public final void s0() {
        this.C2 = -9223372036854775807L;
        this.D2 = -9223372036854775807L;
        V().h = -9223372036854775807L;
        this.L2 = -9223372036854775807L;
        this.u2 = false;
        this.M1.m();
        this.L1.m();
        this.t2 = false;
        ByteBuffer byteBuffer = te0.a;
        wh8 wh8Var = this.P1;
        wh8Var.d = byteBuffer;
        wh8Var.c = 0;
        wh8Var.b = 2;
    }

    public void t0() {
        this.o2 = -1;
        this.K1.e = null;
        this.p2 = -1;
        this.q2 = null;
        this.C2 = -9223372036854775807L;
        this.D2 = -9223372036854775807L;
        V().h = -9223372036854775807L;
        this.L2 = -9223372036854775807L;
        this.n2 = -9223372036854775807L;
        this.A2 = false;
        this.l2 = -9223372036854775807L;
        this.z2 = false;
        this.i2 = false;
        this.j2 = false;
        this.r2 = false;
        this.x2 = 0;
        this.y2 = 0;
        this.w2 = this.v2 ? 1 : 0;
        this.O2 = false;
        this.P2 = 0L;
        this.Q2 = -9223372036854775807L;
    }

    public final void u0() {
        t0();
        this.I2 = null;
        this.e2 = null;
        this.g2 = null;
        this.a2 = null;
        this.b2 = null;
        this.c2 = false;
        this.B2 = false;
        this.d2 = -1.0f;
        this.h2 = false;
        this.k2 = false;
        this.m2 = false;
        this.v2 = false;
        this.w2 = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        if (r2 >= r0) goto L16;
     */
    @Override // defpackage.dq0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void v(androidx.media3.common.b[] r13, long r14, long r16, defpackage.mu7 r18) {
        /*
            r12 = this;
            long r7 = r12.F1
            y8a r13 = r12.Y
            r13.getClass()
            int r9 = r13.b()
            bt7 r13 = r12.K2
            long r0 = r13.c
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r13 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r13 != 0) goto L30
            bt7 r0 = new bt7
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3 = r14
            r5 = r16
            r0.<init>(r1, r3, r5, r7, r9)
            r12.w0(r0)
            boolean r13 = r12.N2
            if (r13 == 0) goto L63
            r12.l0()
            return
        L30:
            java.util.ArrayDeque r13 = r12.O1
            boolean r0 = r13.isEmpty()
            if (r0 == 0) goto L64
            long r0 = r12.C2
            int r2 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r2 == 0) goto L48
            long r2 = r12.L2
            int r4 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r4 == 0) goto L64
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto L64
        L48:
            bt7 r0 = new bt7
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3 = r14
            r5 = r16
            r0.<init>(r1, r3, r5, r7, r9)
            r12.w0(r0)
            bt7 r13 = r12.K2
            long r0 = r13.c
            int r13 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r13 == 0) goto L63
            r12.l0()
        L63:
            return
        L64:
            bt7 r0 = new bt7
            long r1 = r12.C2
            r3 = r14
            r5 = r16
            r0.<init>(r1, r3, r5, r7, r9)
            r13.add(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct7.v(androidx.media3.common.b[], long, long, mu7):void");
    }

    public final void v0(vz9 vz9Var) {
        vz9 vz9Var2 = this.T1;
        this.T1 = vz9Var;
    }

    public final void w0(bt7 bt7Var) {
        this.K2 = bt7Var;
        long j = bt7Var.c;
        if (j != -9223372036854775807L) {
            this.M2 = true;
            j0(j);
        }
    }

    @Override // defpackage.dq0
    public final void x() {
        V().e = this.F1;
    }

    public boolean x0(gr3 gr3Var) {
        return false;
    }

    public boolean y0() {
        return this.z2;
    }

    @Override // defpackage.dq0
    public void z(long j, long j2) throws ExoPlaybackException {
        boolean z = false;
        if (this.H2) {
            this.H2 = false;
            n0();
        }
        ExoPlaybackException exoPlaybackException = this.I2;
        if (exoPlaybackException != null) {
            this.I2 = null;
            throw exoPlaybackException;
        }
        try {
            if (this.F2) {
                r0();
                return;
            }
            if (this.R1 != null || p0(2)) {
                a0();
                if (this.s2) {
                    Trace.beginSection("bypassRender");
                    while (I(j, j2)) {
                    }
                    Trace.endSection();
                } else if (this.Z1 != null) {
                    this.g.getClass();
                    SystemClock.elapsedRealtime();
                    Trace.beginSection("drainAndFeed");
                    while (M(j, j2)) {
                    }
                    while (N()) {
                    }
                    Trace.endSection();
                } else {
                    fr3 fr3Var = this.J2;
                    int i = fr3Var.d;
                    y8a y8aVar = this.Y;
                    y8aVar.getClass();
                    fr3Var.d = i + y8aVar.j(j - this.y1);
                    p0(1);
                }
                synchronized (this.J2) {
                }
            }
        } catch (MediaCodec.CryptoException e) {
            throw b(e, this.R1, false, mmc.q(e.getErrorCode()));
        } catch (IllegalStateException e2) {
            boolean z2 = e2 instanceof MediaCodec.CodecException;
            if (!z2) {
                StackTraceElement[] stackTrace = e2.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e2;
                }
            }
            d0(e2);
            if (z2 && ((MediaCodec.CodecException) e2).isRecoverable()) {
                z = true;
            }
            if (z) {
                q0();
            }
            MediaCodecDecoderException mediaCodecDecoderExceptionK = K(e2, this.g2);
            throw b(mediaCodecDecoderExceptionK, this.R1, z, mediaCodecDecoderExceptionK.a == 1101 ? 4006 : 4003);
        }
    }

    public boolean z0(at7 at7Var) {
        return true;
    }

    public void j0(long j) {
    }

    public void m0(gr3 gr3Var) {
    }
}
