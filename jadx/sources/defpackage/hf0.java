package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hf0 {
    public static final Set p;
    public static final LinkedHashSet q;
    public final AudioManager a;
    public final x81 b;
    public boolean c;
    public ff0 d;
    public a81 e;
    public ef0 f;
    public AudioFocusRequest g;
    public boolean h;
    public boolean i;
    public final am9 j;
    public final clb k;
    public final am9 l;
    public final am9 m;
    public final h9d n;
    public final gd0 o;

    static {
        Set setO = x40.O(new Integer[]{3, 4, 22});
        p = setO;
        q = q2b.g(setO, x40.O(new Integer[]{7, 26}));
    }

    public hf0(Context context, cf3 cf3Var) {
        Object systemService = context.getSystemService((Class<Object>) AudioManager.class);
        systemService.getClass();
        this.a = (AudioManager) systemService;
        x81 x81Var = new x81(cf3Var);
        this.b = x81Var;
        this.d = ff0.a;
        this.f = ef0.a;
        this.j = (am9) x81Var.l;
        Boolean bool = Boolean.FALSE;
        clb clbVarA = anf.a(bool);
        this.k = clbVarA;
        this.l = qj1.c(clbVarA);
        this.m = qj1.h(new p93(clbVarA, (am9) x81Var.m, new gf0(3, null, 0), 1), cf3Var, n4b.a, bool);
        this.n = new h9d(this, 8);
        this.o = new gd0(this, 1);
    }

    public final void a() {
        AudioFocusRequest audioFocusRequest;
        boolean z = this.c;
        ef0 ef0Var = ef0.b;
        ef0 ef0Var2 = ef0.c;
        ef0 ef0Var3 = ef0.a;
        ef0 ef0Var4 = ef0.d;
        if (z) {
            ff0 ff0Var = this.d;
            if (ff0Var == ff0.c) {
                ef0Var3 = ef0Var2;
            } else if (ff0Var == ff0.b) {
                ef0Var3 = ef0Var;
            } else if (ff0Var != ff0.e) {
                ef0Var3 = ef0Var4;
            }
        }
        if (ef0Var3 == this.f) {
            return;
        }
        this.f = ef0Var3;
        boolean z2 = true;
        boolean z3 = ef0Var3 == ef0Var || ef0Var3 == ef0Var4;
        AudioManager audioManager = this.a;
        if (z3 && this.g == null) {
            audioManager.setMode(3);
            AudioFocusRequest audioFocusRequestBuild = new AudioFocusRequest.Builder(2).setAudioAttributes(new AudioAttributes.Builder().setUsage(2).setContentType(1).build()).setAcceptsDelayedFocusGain(false).setOnAudioFocusChangeListener(new df0()).build();
            this.g = audioFocusRequestBuild;
            audioManager.requestAudioFocus(audioFocusRequestBuild);
        }
        gd0 gd0Var = this.o;
        if (ef0Var3 != ef0Var4 && this.h) {
            this.h = false;
            audioManager.unregisterAudioDeviceCallback(gd0Var);
            if (Build.VERSION.SDK_INT >= 31) {
                audioManager.clearCommunicationDevice();
            } else {
                audioManager.setSpeakerphoneOn(false);
            }
        }
        if (!z3 && (audioFocusRequest = this.g) != null) {
            audioManager.abandonAudioFocusRequest(audioFocusRequest);
            this.g = null;
            audioManager.setMode(0);
        }
        int iOrdinal = ef0Var3.ordinal();
        x81 x81Var = this.b;
        if (iOrdinal == 0 || iOrdinal == 1) {
            x81Var.a();
            x81Var.e = null;
            x81Var.d();
        } else if (iOrdinal == 2) {
            a81 a81Var = this.e;
            if (a81Var != null) {
                x81Var.getClass();
                x81Var.a();
                if (((Boolean) x81Var.f) == null) {
                    x81Var.f = (Boolean) ((clb) x81Var.j).getValue();
                }
                x81Var.e = a81Var;
                x81Var.f();
            }
        } else {
            if (iOrdinal != 3) {
                x21.d();
                return;
            }
            boolean z4 = this.h;
            h9d h9dVar = this.n;
            if (!z4) {
                this.h = true;
                this.i = h9dVar.n();
                audioManager.registerAudioDeviceCallback(gd0Var, null);
            }
            x81Var.getClass();
            h9dVar.getClass();
            x81Var.a();
            if (((Boolean) x81Var.f) == null) {
                x81Var.f = (Boolean) ((clb) x81Var.j).getValue();
            }
            x81Var.e = h9dVar;
            x81Var.f();
        }
        if (ef0Var3 != ef0Var4 && (ef0Var3 != ef0Var2 || this.e == null)) {
            z2 = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z2);
        clb clbVar = this.k;
        clbVar.getClass();
        clbVar.k(null, boolValueOf);
    }

    public final void b() {
        x81 x81Var = this.b;
        h9d h9dVar = this.n;
        x81Var.g(h9dVar, true);
        boolean zN = h9dVar.n();
        if (this.f == ef0.d && zN && !this.i) {
            x81Var.f = Boolean.FALSE;
            x81Var.b = false;
            x81Var.f();
        }
        this.i = zN;
    }

    public final AudioDeviceInfo c(boolean z) {
        Object next;
        Object next2;
        Object obj = null;
        if (Build.VERSION.SDK_INT < 31) {
            return null;
        }
        List availableCommunicationDevices = this.a.getAvailableCommunicationDevices();
        availableCommunicationDevices.getClass();
        if (z) {
            for (Object obj2 : availableCommunicationDevices) {
                if (((AudioDeviceInfo) obj2).getType() == 2) {
                    obj = obj2;
                    break;
                }
            }
            return (AudioDeviceInfo) obj;
        }
        Iterator it = availableCommunicationDevices.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!p.contains(Integer.valueOf(((AudioDeviceInfo) next).getType())));
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) next;
        if (audioDeviceInfo == null) {
            Iterator it2 = availableCommunicationDevices.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!q.contains(Integer.valueOf(((AudioDeviceInfo) next2).getType())));
            audioDeviceInfo = (AudioDeviceInfo) next2;
            if (audioDeviceInfo == null) {
                for (Object obj3 : availableCommunicationDevices) {
                    if (((AudioDeviceInfo) obj3).getType() == 1) {
                        obj = obj3;
                        break;
                    }
                }
                return (AudioDeviceInfo) obj;
            }
        }
        return audioDeviceInfo;
    }

    public final void d() {
        if (this.c) {
            this.c = false;
            a();
            this.d = ff0.a;
            this.e = null;
            x81 x81Var = this.b;
            x81Var.a();
            x81Var.f = Boolean.TRUE;
            x81Var.b = true;
            x81Var.f();
        }
    }
}
