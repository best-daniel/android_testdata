package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioDescriptor;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fd0 {
    public static final up9 e;
    public static final fd0 f;
    public static final up9 g;
    public static final e66 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final b66 c;
    public final b66 d;

    static {
        up9 up9VarU = b66.u(12);
        e = up9VarU;
        f = new fd0(b66.u(ed0.d), up9VarU, up9.e);
        g = b66.w(2, 5, 6);
        jn jnVar = new jn(4);
        jnVar.B(5, 6);
        jnVar.B(17, 6);
        jnVar.B(7, 6);
        jnVar.B(30, 10);
        jnVar.B(18, 6);
        jnVar.B(6, 8);
        jnVar.B(8, 8);
        jnVar.B(14, 8);
        h = jnVar.g(true);
    }

    public fd0(up9 up9Var, b66 b66Var, List list) {
        for (int i = 0; i < up9Var.d; i++) {
            ed0 ed0Var = (ed0) up9Var.get(i);
            this.a.put(ed0Var.a, ed0Var);
        }
        int iMax = 0;
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            iMax = Math.max(iMax, ((ed0) this.a.valueAt(i2)).b);
        }
        this.b = iMax;
        this.c = b66.q(b66Var);
        this.d = b66.q(list);
    }

    public static up9 a(int[] iArr, int i) {
        x56 x56VarO = b66.o();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            x56VarO.b(new ed0(i2, i));
        }
        return x56VarO.g();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0030  */
    /* JADX WARN: Code duplicated, block: B:130:0x01d8 A[PHI: r2 r17 r18
      0x01d8: PHI (r2v23 b66) = (r2v22 b66), (r2v24 b66), (r2v27 b66) binds: [B:145:0x0208, B:133:0x01e6, B:129:0x01d6] A[DONT_GENERATE, DONT_INLINE]
      0x01d8: PHI (r17v3 int) = (r17v2 int), (r17v5 int), (r17v7 int) binds: [B:145:0x0208, B:133:0x01e6, B:129:0x01d6] A[DONT_GENERATE, DONT_INLINE]
      0x01d8: PHI (r18v3 int) = (r18v2 int), (r18v5 int), (r18v7 int) binds: [B:145:0x0208, B:133:0x01e6, B:129:0x01d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:135:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:202:0x0359  */
    /* JADX WARN: Code duplicated, block: B:204:0x0362  */
    public static fd0 b(Context context, Intent intent, ad0 ad0Var, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioDeviceInfo audioDeviceInfo2;
        int i;
        int i2;
        b66 b66VarU;
        AudioDeviceInfo[] devices;
        int i3;
        int type;
        b66 b66VarA;
        int i4;
        int i5;
        int speakerLayoutChannelMask;
        int i6 = 2;
        AudioManager audioManagerC = he0.c(context);
        int i7 = 0;
        if (audioDeviceInfo != null) {
            audioDeviceInfo2 = audioDeviceInfo;
        } else if (Build.VERSION.SDK_INT >= 33) {
            List audioDevicesForAttributes = audioManagerC.getAudioDevicesForAttributes(ad0Var.a());
            if (audioDevicesForAttributes.isEmpty()) {
                audioDeviceInfo2 = null;
            } else {
                audioDeviceInfo2 = (AudioDeviceInfo) audioDevicesForAttributes.get(0);
            }
        } else {
            audioDeviceInfo2 = null;
        }
        if (audioDeviceInfo2 != null) {
            b66VarU = thb.a;
            if (knf.d(audioDeviceInfo2.getType())) {
                i = 2;
                i2 = 0;
            } else {
                if (audioDeviceInfo2.getType() == 1) {
                    b66VarU = b66.u(4);
                } else if (audioDeviceInfo2.getType() != 2) {
                    int i8 = Build.VERSION.SDK_INT;
                    if (i8 >= 31 && audioDeviceInfo2.getType() == 10) {
                        b66 b66VarA2 = thb.a(audioDeviceInfo2);
                        if (b66VarA2.isEmpty()) {
                            b66VarA2 = svd.c(audioDeviceInfo2.getAudioDescriptors());
                            if (!b66VarA2.isEmpty()) {
                            }
                        }
                        i = 2;
                        i2 = 0;
                        b66VarU = b66VarA2;
                    } else if (i8 >= 31) {
                        int type2 = audioDeviceInfo2.getType();
                        if (i8 < 31 || type2 != 29) {
                            i = 2;
                            i2 = 0;
                            if (i8 >= 31 && ((type = audioDeviceInfo2.getType()) == 11 || type == 12 || (i8 >= 31 && type == 22))) {
                                b66VarA = thb.a(audioDeviceInfo2);
                                if (!b66VarA.isEmpty()) {
                                    b66VarU = b66VarA;
                                }
                            }
                        } else {
                            b66 b66VarA3 = thb.a(audioDeviceInfo2);
                            if (b66VarA3.isEmpty()) {
                                List audioDescriptors = audioDeviceInfo2.getAudioDescriptors();
                                if (i8 >= 34) {
                                    if (i8 < 34 || audioDescriptors == null) {
                                        i = 2;
                                        i2 = 0;
                                        f45 f45Var = b66.b;
                                        b66VarA = up9.e;
                                    } else {
                                        ArrayList arrayList = new ArrayList();
                                        Iterator it = audioDescriptors.iterator();
                                        while (it.hasNext()) {
                                            AudioDescriptor audioDescriptorI = xj.i(it.next());
                                            int i9 = i7;
                                            if (audioDescriptorI.getStandard() == i6) {
                                                byte[] descriptor = audioDescriptorI.getDescriptor();
                                                i4 = i6;
                                                if (descriptor.length != 3) {
                                                    q8f.B("AudioDescriptorUtil", "Invalid SADB length: " + descriptor.length);
                                                } else {
                                                    if (Build.VERSION.SDK_INT < 34 || descriptor.length != 3) {
                                                        i5 = i9;
                                                    } else {
                                                        byte b = descriptor[i9];
                                                        int i10 = (b & 1) != 0 ? 12 : i9;
                                                        if ((b & 2) != 0) {
                                                            i10 |= 32;
                                                        }
                                                        if ((b & 4) != 0) {
                                                            i10 |= 16;
                                                        }
                                                        if ((b & 8) != 0) {
                                                            i10 |= 192;
                                                        }
                                                        if ((b & 16) != 0) {
                                                            i10 |= 1024;
                                                        }
                                                        if ((b & 32) != 0) {
                                                            i10 |= 768;
                                                        }
                                                        if ((b & 128) != 0) {
                                                            i10 |= 201326592;
                                                        }
                                                        byte b2 = descriptor[1];
                                                        if ((b2 & 1) != 0) {
                                                            i10 |= 81920;
                                                        }
                                                        if ((b2 & 2) != 0) {
                                                            i10 |= 8192;
                                                        }
                                                        if ((b2 & 4) != 0) {
                                                            i10 |= 32768;
                                                        }
                                                        if ((b2 & 8) != 0) {
                                                            i10 |= 6144;
                                                        }
                                                        if ((b2 & 16) != 0) {
                                                            i10 |= 33554432;
                                                        }
                                                        if ((b2 & 32) != 0) {
                                                            i10 |= 262144;
                                                        }
                                                        if ((b2 & 64) != 0) {
                                                            i10 |= 6144;
                                                        }
                                                        if ((b2 & 128) != 0) {
                                                            i10 |= 3145728;
                                                        }
                                                        byte b3 = descriptor[i4];
                                                        if ((b3 & 1) != 0) {
                                                            i10 |= 655360;
                                                        }
                                                        int i11 = (b3 & 2) != 0 ? 8388608 | i10 : i10;
                                                        i5 = (b3 & 4) != 0 ? 20971520 | i11 : i11;
                                                    }
                                                    arrayList.add(Integer.valueOf(i5));
                                                }
                                            } else {
                                                i4 = i6;
                                            }
                                            i7 = i9;
                                            i6 = i4;
                                        }
                                        i = i6;
                                        i2 = i7;
                                        arrayList.sort(new cp(1));
                                        b66VarA = b66.q(arrayList);
                                    }
                                    if (!b66VarA.isEmpty()) {
                                        b66VarU = b66VarA;
                                    }
                                } else {
                                    i = 2;
                                    i2 = 0;
                                }
                                b66VarA = svd.c(audioDescriptors);
                                if (!b66VarA.isEmpty()) {
                                    b66VarU = b66VarA;
                                }
                            } else {
                                i = 2;
                                i2 = 0;
                                b66VarU = b66VarA3;
                            }
                        }
                    } else {
                        i = 2;
                        i2 = 0;
                        if (i8 >= 31) {
                            b66VarA = thb.a(audioDeviceInfo2);
                            if (!b66VarA.isEmpty()) {
                                b66VarU = b66VarA;
                            }
                        }
                    }
                } else if (Build.VERSION.SDK_INT < 36 || (speakerLayoutChannelMask = audioDeviceInfo2.getSpeakerLayoutChannelMask()) == 0 || speakerLayoutChannelMask == 1) {
                    q8f.B("SpeakerLayoutUtil", "Built-in speaker's getSpeakerLayoutChannelMask not usable, defaulting to stereo.");
                } else {
                    b66VarU = b66.u(Integer.valueOf(speakerLayoutChannelMask));
                }
                i = 2;
                i2 = 0;
            }
        } else {
            i = 2;
            i2 = 0;
            b66VarU = e;
        }
        int i12 = Build.VERSION.SDK_INT;
        e66 e66Var = h;
        if (i12 >= 33 && (mmc.G(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            List directProfilesForAttributes = audioManagerC.getDirectProfilesForAttributes(ad0Var.a());
            HashMap map = new HashMap();
            map.put(2, new HashSet(oxe.a(12)));
            for (int i13 = i2; i13 < directProfilesForAttributes.size(); i13++) {
                AudioProfile audioProfileJ = xj.j(directProfilesForAttributes.get(i13));
                if (audioProfileJ.getEncapsulationType() != 1) {
                    int format = audioProfileJ.getFormat();
                    if (mmc.D(format) || e66Var.containsKey(Integer.valueOf(format))) {
                        if (map.containsKey(Integer.valueOf(format))) {
                            Set set = (Set) map.get(Integer.valueOf(format));
                            set.getClass();
                            set.addAll(oxe.a(audioProfileJ.getChannelMasks()));
                        } else {
                            map.put(Integer.valueOf(format), new HashSet(oxe.a(audioProfileJ.getChannelMasks())));
                        }
                    }
                }
            }
            x56 x56VarO = b66.o();
            for (Map.Entry entry : map.entrySet()) {
                x56VarO.b(new ed0(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
            }
            return new fd0(x56VarO.g(), b66VarU, list);
        }
        if (audioDeviceInfo2 == null) {
            devices = audioManagerC.getDevices(i);
        } else {
            devices = new AudioDeviceInfo[1];
            devices[i2] = audioDeviceInfo2;
        }
        int length = devices.length;
        for (int i14 = i2; i14 < length; i14++) {
            if (knf.d(devices[i14].getType())) {
                return new fd0(b66.u(ed0.d), b66VarU, list);
            }
        }
        h66 h66Var = new h66(4);
        h66Var.b(2);
        if (mmc.G(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            x56 x56VarO2 = b66.o();
            oic it2 = e66Var.keySet().iterator();
            while (it2.hasNext()) {
                Integer num = (Integer) it2.next();
                int iIntValue = num.intValue();
                if (Build.VERSION.SDK_INT >= mmc.m(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), ad0Var.a())) {
                    x56VarO2.b(num);
                }
            }
            x56VarO2.b(2);
            h66Var.h(x56VarO2.g());
            return new fd0(a(oxe.n(h66Var.i()), 10), b66VarU, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", i2) == 1;
        if (z) {
            i3 = 0;
            if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
                h66Var.h(g);
            }
        } else {
            String str = Build.MANUFACTURER;
            if (str.equals("Amazon") || str.equals("Xiaomi")) {
                i3 = 0;
                if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
                    h66Var.h(g);
                }
            } else {
                i3 = 0;
            }
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", i3) != 1) {
            return new fd0(a(oxe.n(h66Var.i()), 10), b66VarU, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            h66Var.h(oxe.a(intArrayExtra));
        }
        return new fd0(a(oxe.n(h66Var.i()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), b66VarU, list);
    }

    public final Pair c(b bVar, ad0 ad0Var) {
        String str = bVar.p;
        int iN = bVar.K;
        int i = bVar.J;
        str.getClass();
        int iB = vy7.b(str, bVar.l);
        if (!h.containsKey(Integer.valueOf(iB))) {
            return null;
        }
        SparseArray sparseArray = this.a;
        if (iB == 18 && !mmc.i(sparseArray, 18)) {
            iB = 6;
        } else if ((iB == 8 && !mmc.i(sparseArray, 8)) || (iB == 30 && !mmc.i(sparseArray, 30))) {
            iB = 7;
        }
        if (!mmc.i(sparseArray, iB)) {
            return null;
        }
        ed0 ed0Var = (ed0) sparseArray.get(iB);
        ed0Var.getClass();
        int i2 = ed0Var.b;
        i66 i66Var = ed0Var.c;
        boolean zContains = false;
        if (i == -1 || iB == 18) {
            int i3 = bVar.L;
            if (i3 == -1) {
                i3 = 48000;
            }
            if (i66Var == null) {
                int i4 = ed0Var.a;
                i2 = 10;
                while (true) {
                    if (i2 <= 0) {
                        i2 = 0;
                        break;
                    }
                    int iN2 = mmc.n(i2);
                    if (iN2 != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i4).setSampleRate(i3).setChannelMask(iN2).build(), ad0Var.a())) {
                        break;
                    }
                    i2--;
                }
            }
        } else {
            if (!bVar.p.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                ed0 ed0Var2 = ed0.d;
                if (i66Var != null) {
                    int iN3 = iN != -1 ? iN : mmc.n(i);
                    if (iN3 != 0) {
                        zContains = i66Var.contains(Integer.valueOf(iN3));
                    }
                } else if (i <= i2) {
                    zContains = true;
                }
                if (!zContains) {
                    return null;
                }
            } else if (i > 10) {
                return null;
            }
            i2 = i;
        }
        HashSet hashSet = yt7.a;
        if (iN == -1 || i != i2) {
            iN = mmc.n(i2);
        }
        if (iN == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iB), Integer.valueOf(iN));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001a  */
    public final boolean equals(Object obj) {
        boolean zContentEquals;
        if (this != obj) {
            if (obj instanceof fd0) {
                fd0 fd0Var = (fd0) obj;
                SparseArray sparseArray = fd0Var.a;
                String str = mmc.a;
                SparseArray sparseArray2 = this.a;
                if (sparseArray2 == null) {
                    if (sparseArray == null) {
                        zContentEquals = true;
                    } else {
                        zContentEquals = false;
                    }
                } else if (sparseArray == null) {
                    zContentEquals = false;
                } else if (Build.VERSION.SDK_INT >= 31) {
                    zContentEquals = sparseArray2.contentEquals(sparseArray);
                } else {
                    int size = sparseArray2.size();
                    if (size == sparseArray.size()) {
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                if (Objects.equals(sparseArray2.valueAt(i), sparseArray.get(sparseArray2.keyAt(i)))) {
                                    i++;
                                }
                            } else {
                                zContentEquals = true;
                            }
                        }
                    }
                    zContentEquals = false;
                }
                if (!zContentEquals || this.b != fd0Var.b || !Objects.equals(this.c, fd0Var.c) || !Objects.equals(this.d, fd0Var.d)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode;
        int i = this.b * 31;
        String str = mmc.a;
        int i2 = Build.VERSION.SDK_INT;
        SparseArray sparseArray = this.a;
        if (i2 >= 31) {
            iHashCode = sparseArray.contentHashCode();
        } else {
            iHashCode = 17;
            for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                iHashCode = Objects.hashCode(sparseArray.valueAt(i3)) + ((sparseArray.keyAt(i3) + (iHashCode * 31)) * 31);
            }
        }
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((i + iHashCode) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}
