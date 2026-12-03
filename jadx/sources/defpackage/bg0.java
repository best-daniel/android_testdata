package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.media.Spatializer;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.media3.common.b;
import androidx.media3.exoplayer.audio.AudioOutputProvider$ConfigurationException;
import androidx.media3.exoplayer.audio.AudioOutputProvider$InitializationException;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bg0 {
    public static final yrb k = i6f.f(new ag0(0));
    public final Context a;
    public final ike b;
    public final pz0 c;
    public final uf5 d;
    public u67 e;
    public dxb f;
    public fd0 g;
    public id0 h;
    public Looper i;
    public Context j;

    public bg0(hxa hxaVar) {
        Context context = (Context) hxaVar.b;
        this.a = context;
        pz0 pz0Var = (pz0) hxaVar.c;
        pz0Var.getClass();
        this.c = pz0Var;
        this.b = (ike) hxaVar.d;
        this.g = (fd0) hxaVar.e;
        this.d = context == null ? null : new uf5(this);
        this.f = dxb.a;
    }

    public final zf0 a(ne0 ne0Var) throws AudioOutputProvider$InitializationException {
        Context context;
        Context context2;
        try {
            int i = ne0Var.h;
            int i2 = ne0Var.i;
            if (i2 == -1 || (context2 = this.a) == null || Build.VERSION.SDK_INT < 34) {
                context = null;
            } else {
                Context context3 = this.j;
                if (context3 == null || context3.getDeviceId() != i2) {
                    this.j = context2.createDeviceContext(i2);
                }
                context = this.j;
                i = 0;
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(ne0Var.d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : ne0Var.g.a()).setAudioFormat(new AudioFormat.Builder().setSampleRate(ne0Var.b).setChannelMask(ne0Var.c).setEncoding(ne0Var.a).build()).setTransferMode(1).setBufferSizeInBytes(ne0Var.f).setSessionId(i);
            sessionId.setOffloadedPlayback(ne0Var.e);
            if (Build.VERSION.SDK_INT >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack audioTrackBuild = sessionId.build();
            if (audioTrackBuild.getState() == 1) {
                return new zf0(audioTrackBuild, ne0Var, this.d, this.f);
            }
            try {
                audioTrackBuild.release();
            } catch (Exception unused) {
            }
            throw new AudioOutputProvider$InitializationException();
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new AudioOutputProvider$InitializationException(e);
        }
    }

    public final le0 b(ke0 ke0Var) {
        e(ke0Var);
        b bVar = ke0Var.a;
        ad0 ad0Var = ke0Var.b;
        je0 je0VarG = this.c.g(bVar, ad0Var);
        le0 le0Var = new le0();
        int i = 0;
        le0Var.d = 0;
        String str = bVar.p;
        int i2 = bVar.M;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(bVar, ad0Var) != null : i2 == 2) {
            i = 2;
        }
        le0Var.d = i;
        boolean z = je0VarG.a;
        le0Var.a = z;
        boolean z2 = je0VarG.b;
        le0Var.b = z2;
        boolean z3 = je0VarG.c;
        le0Var.c = z3;
        if (!z && (z2 || z3)) {
            oq3.j("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        le0 le0Var2 = new le0();
        le0Var2.a = le0Var.a;
        le0Var2.b = le0Var.b;
        le0Var2.c = le0Var.c;
        le0Var2.d = le0Var.d;
        return le0Var2;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00de  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:70:0x0111  */
    /* JADX WARN: Code duplicated, block: B:72:0x0116  */
    /* JADX WARN: Code duplicated, block: B:74:0x011e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0121  */
    /* JADX WARN: Code duplicated, block: B:77:0x0132  */
    /* JADX WARN: Code duplicated, block: B:80:0x016a  */
    /* JADX WARN: Code duplicated, block: B:81:0x016c  */
    public final ne0 c(ke0 ke0Var) throws AudioOutputProvider$ConfigurationException {
        char c;
        int iO;
        boolean z;
        boolean z2;
        int i;
        int minBufferSize;
        boolean z3;
        double d;
        boolean z4;
        int iC;
        boolean z5;
        boolean z6;
        int iE;
        boolean z7;
        int i2;
        int iE2;
        boolean z8;
        int iF;
        b bVar = ke0Var.a;
        boolean z9 = ke0Var.d;
        ad0 ad0Var = ke0Var.b;
        e(ke0Var);
        String str = bVar.p;
        int iIntValue = bVar.K;
        int i3 = bVar.J;
        int i4 = bVar.L;
        int iIntValue2 = bVar.M;
        if (!Objects.equals(str, "audio/raw")) {
            je0 je0VarG = z9 ? this.c.g(bVar, ad0Var) : je0.d;
            if (z9 && je0VarG.a) {
                str.getClass();
                int iB = vy7.b(str, bVar.l);
                if (iIntValue == -1) {
                    iIntValue = mmc.n(i3);
                }
                if ((iB == 11 || iB == 12) && i4 >= 16000 && !((Boolean) k.get()).booleanValue()) {
                    if (iB == 12 && i3 == 2) {
                        iIntValue = 4;
                    }
                    i4 /= 2;
                    iB = 10;
                }
                z = je0VarG.b;
                iIntValue2 = iB;
                iO = -1;
                c = 1;
                z2 = true;
            } else {
                Pair pairC = this.g.c(bVar, ad0Var);
                if (pairC == null) {
                    throw new AudioOutputProvider$ConfigurationException("Unable to configure passthrough for: " + bVar);
                }
                iIntValue2 = ((Integer) pairC.first).intValue();
                iIntValue = ((Integer) pairC.second).intValue();
                c = 2;
                iO = -1;
                z = false;
            }
            i = bVar.k;
            if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i == -1) {
                i = 768000;
            }
            minBufferSize = AudioTrack.getMinBufferSize(i4, iIntValue, iIntValue2);
            if (minBufferSize != -2) {
                z3 = true;
            } else {
                z3 = false;
            }
            crf.q(z3);
            if (iO == -1) {
                iO = 1;
            }
            if (z2) {
                d = 8.0d;
            } else {
                d = 1.0d;
            }
            this.b.getClass();
            if (c != 0) {
                z4 = true;
                iC = oxe.c(((500000 * ((long) i4)) * ((long) iO)) / 1000000);
            } else if (c != 1) {
                z4 = true;
                iE = irf.e(iIntValue2);
                if (iE != -2147483647) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                crf.q(z7);
                iC = oxe.c((50000000 * ((long) iE)) / 1000000);
            } else {
                if (c == 2) {
                    g8a.b();
                    return null;
                }
                if (iIntValue2 == 5) {
                    i2 = 500000;
                } else if (iIntValue2 == 8) {
                    i2 = 1000000;
                } else {
                    i2 = 250000;
                }
                if (i != -1) {
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    iF = zve.f(i, 8);
                } else {
                    iE2 = irf.e(iIntValue2);
                    if (iE2 != -2147483647) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    crf.q(z8);
                    iF = iE2;
                }
                z4 = true;
                iC = oxe.c((((long) i2) * ((long) iF)) / 1000000);
            }
            int iMax = (((Math.max(minBufferSize, (int) (((double) iC) * d)) + iO) - 1) / iO) * iO;
            me0 me0Var = new me0();
            ad0 ad0Var2 = ad0.d;
            me0Var.i = -1;
            me0Var.b = i4;
            me0Var.c = iIntValue;
            me0Var.a = iIntValue2;
            me0Var.f = iMax;
            me0Var.h = ke0Var.e;
            me0Var.g = ad0Var;
            z5 = z4;
            if (c == z5) {
                z6 = z5;
            } else {
                z6 = false;
            }
            me0Var.e = z6;
            me0Var.d = ke0Var.g;
            me0Var.j = z2;
            me0Var.k = z;
            me0Var.i = ke0Var.f;
            return new ne0(me0Var);
        }
        crf.f(mmc.D(iIntValue2));
        if (iIntValue == -1) {
            iIntValue = mmc.n(i3);
        }
        iO = mmc.o(iIntValue2) * i3;
        z = false;
        c = 0;
        z2 = false;
        i = bVar.k;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr")) {
            i = 768000;
        }
        minBufferSize = AudioTrack.getMinBufferSize(i4, iIntValue, iIntValue2);
        if (minBufferSize != -2) {
            z3 = true;
        } else {
            z3 = false;
        }
        crf.q(z3);
        if (iO == -1) {
            iO = 1;
        }
        if (z2) {
            d = 8.0d;
        } else {
            d = 1.0d;
        }
        this.b.getClass();
        if (c != 0) {
            z4 = true;
            iC = oxe.c(((500000 * ((long) i4)) * ((long) iO)) / 1000000);
        } else if (c != 1) {
            z4 = true;
            iE = irf.e(iIntValue2);
            if (iE != -2147483647) {
                z7 = true;
            } else {
                z7 = false;
            }
            crf.q(z7);
            iC = oxe.c((50000000 * ((long) iE)) / 1000000);
        } else {
            if (c == 2) {
                g8a.b();
                return null;
            }
            if (iIntValue2 == 5) {
                i2 = 500000;
            } else if (iIntValue2 == 8) {
                i2 = 1000000;
            } else {
                i2 = 250000;
            }
            if (i != -1) {
                RoundingMode roundingMode2 = RoundingMode.CEILING;
                iF = zve.f(i, 8);
            } else {
                iE2 = irf.e(iIntValue2);
                if (iE2 != -2147483647) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                crf.q(z8);
                iF = iE2;
            }
            z4 = true;
            iC = oxe.c((((long) i2) * ((long) iF)) / 1000000);
        }
        int iMax2 = (((Math.max(minBufferSize, (int) (((double) iC) * d)) + iO) - 1) / iO) * iO;
        me0 me0Var2 = new me0();
        ad0 ad0Var3 = ad0.d;
        me0Var2.i = -1;
        me0Var2.b = i4;
        me0Var2.c = iIntValue;
        me0Var2.a = iIntValue2;
        me0Var2.f = iMax2;
        me0Var2.h = ke0Var.e;
        me0Var2.g = ad0Var;
        z5 = z4;
        if (c == z5) {
            z6 = z5;
        } else {
            z6 = false;
        }
        me0Var2.e = z6;
        me0Var2.d = ke0Var.g;
        me0Var2.j = z2;
        me0Var2.k = z;
        me0Var2.i = ke0Var.f;
        return new ne0(me0Var2);
    }

    public final void d() {
        m30 m30Var;
        shb shbVar;
        u67 u67Var = this.e;
        if (u67Var != null) {
            u67Var.g();
        }
        id0 id0Var = this.h;
        if (id0Var != null) {
            Context context = (Context) id0Var.b;
            if (id0Var.a) {
                id0Var.i = null;
                he0.c(context).unregisterAudioDeviceCallback((gd0) id0Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (m30Var = (m30) id0Var.h) != null) {
                    Handler handler = (Handler) m30Var.d;
                    Spatializer spatializer = (Spatializer) m30Var.c;
                    if (spatializer != null && (shbVar = (shb) m30Var.e) != null && handler != null) {
                        spatializer.removeOnSpatializerStateChangedListener(shbVar);
                        handler.removeCallbacksAndMessages(null);
                    }
                    id0Var.h = null;
                }
                context.unregisterReceiver((dx) id0Var.f);
                hd0 hd0Var = (hd0) id0Var.g;
                if (hd0Var != null) {
                    hd0Var.a.unregisterContentObserver(hd0Var);
                }
                id0Var.a = false;
            }
        }
    }

    public final void e(ke0 ke0Var) {
        Context context;
        fd0 fd0VarB;
        AudioDeviceInfo audioDeviceInfo = ke0Var.c;
        ad0 ad0Var = ke0Var.b;
        f();
        id0 id0Var = this.h;
        if (id0Var == null && (context = this.a) != null) {
            id0 id0Var2 = new id0(context, new gh3(this, 4), ad0Var, audioDeviceInfo);
            this.h = id0Var2;
            Handler handler = (Handler) id0Var2.d;
            Context context2 = (Context) id0Var2.b;
            if (id0Var2.a) {
                fd0VarB = (fd0) id0Var2.i;
                fd0VarB.getClass();
            } else {
                id0Var2.a = true;
                hd0 hd0Var = (hd0) id0Var2.g;
                if (hd0Var != null) {
                    hd0Var.a.registerContentObserver(hd0Var.b, false, hd0Var);
                }
                he0.c(context2).registerAudioDeviceCallback((gd0) id0Var2.e, handler);
                if (Build.VERSION.SDK_INT >= 32 && ((m30) id0Var2.h) == null) {
                    id0Var2.h = new m30(context2, new b2(id0Var2, 7), Boolean.valueOf(mmc.G(context2)));
                }
                fd0VarB = fd0.b(context2, context2.registerReceiver((dx) id0Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (ad0) id0Var2.k, (AudioDeviceInfo) id0Var2.j, id0Var2.f());
                id0Var2.i = fd0VarB;
            }
            this.g = fd0VarB;
        } else if (id0Var != null) {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) id0Var.j)) {
                id0Var.j = audioDeviceInfo;
                Context context3 = (Context) id0Var.b;
                ad0 ad0Var2 = (ad0) id0Var.k;
                List listF = id0Var.f();
                up9 up9Var = fd0.e;
                id0Var.h(fd0.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), ad0Var2, audioDeviceInfo, listF));
            }
            id0 id0Var3 = this.h;
            if (!Objects.equals(ad0Var, (ad0) id0Var3.k)) {
                id0Var3.k = ad0Var;
                Context context4 = (Context) id0Var3.b;
                AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) id0Var3.j;
                List listF2 = id0Var3.f();
                up9 up9Var2 = fd0.e;
                id0Var3.h(fd0.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), ad0Var, audioDeviceInfo2, listF2));
            }
        }
        this.g.getClass();
    }

    public final void f() {
        if (this.a == null) {
            return;
        }
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.i;
        boolean z = looper == null || looper == looperMyLooper;
        String name = looper == null ? "null" : looper.getThread().getName();
        String name2 = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null";
        if (z) {
            this.i = looperMyLooper;
        } else {
            oq3.j(l5f.c("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
    }
}
