package defpackage;

import android.media.AudioFormat;
import android.media.Spatializer;
import android.os.Build;
import androidx.media3.common.b;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gw3 implements l69 {
    public final /* synthetic */ tw3 a;
    public final /* synthetic */ ow3 b;

    public /* synthetic */ gw3(tw3 tw3Var, ow3 ow3Var) {
        this.a = tw3Var;
        this.b = ow3Var;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x006c A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:82:0x00de  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ec  */
    @Override // defpackage.l69
    public final boolean apply(Object obj) {
        Boolean bool;
        m30 m30Var;
        Spatializer spatializer;
        Spatializer spatializer2;
        Spatializer spatializer3;
        boolean zCanBeSpatialized;
        Spatializer spatializer4;
        int i;
        m30 m30Var2;
        b bVar = (b) obj;
        tw3 tw3Var = this.a;
        tw3Var.getClass();
        if (this.b.C && ((bool = tw3Var.j) == null || !bool.booleanValue())) {
            int i2 = bVar.J;
            String str = bVar.p;
            if (i2 != -1 && i2 > 2) {
                if (str == null) {
                    if (Build.VERSION.SDK_INT >= 32 && (m30Var = tw3Var.h) != null && m30Var.b && (spatializer = (Spatializer) m30Var.c) != null && spatializer.isAvailable() && (spatializer2 = (Spatializer) tw3Var.h.c) != null && spatializer2.isEnabled()) {
                        m30 m30Var3 = tw3Var.h;
                        ad0 ad0Var = tw3Var.i;
                        spatializer3 = (Spatializer) m30Var3.c;
                        if (spatializer3 == null && m30Var3.b && spatializer3.isAvailable() && (spatializer4 = (Spatializer) m30Var3.c) != null && spatializer4.isEnabled()) {
                            int i3 = bVar.J;
                            if (Objects.equals(str, "audio/eac3-joc")) {
                                if (i3 == 16) {
                                    i = 12;
                                } else {
                                    i = i3;
                                }
                            } else if (Objects.equals(str, "audio/iamf")) {
                                if (i3 == -1) {
                                    i = 6;
                                } else {
                                    i = i3;
                                }
                            } else if (Objects.equals(str, "audio/ac4") && (i3 == 18 || i3 == 21)) {
                                i = 24;
                            } else {
                                i = i3;
                            }
                            int iN = bVar.K;
                            if (iN == -1 || i3 != i) {
                                iN = mmc.n(i);
                            }
                            if (iN == 0) {
                                zCanBeSpatialized = false;
                            } else {
                                AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iN);
                                int i4 = bVar.L;
                                if (i4 != -1) {
                                    channelMask.setSampleRate(i4);
                                }
                                Spatializer spatializer5 = (Spatializer) m30Var3.c;
                                spatializer5.getClass();
                                zCanBeSpatialized = g5.d(spatializer5).canBeSpatialized(ad0Var.a(), channelMask.build());
                            }
                        } else {
                            zCanBeSpatialized = false;
                        }
                        if (zCanBeSpatialized) {
                        }
                    }
                    return false;
                }
                switch (str) {
                    case "audio/eac3-joc":
                    case "audio/ac3":
                    case "audio/ac4":
                    case "audio/eac3":
                        if (Build.VERSION.SDK_INT >= 32 && (m30Var2 = tw3Var.h) != null && m30Var2.b) {
                        }
                    default:
                        if (Build.VERSION.SDK_INT >= 32) {
                            m30 m30Var4 = tw3Var.h;
                            ad0 ad0Var2 = tw3Var.i;
                            spatializer3 = (Spatializer) m30Var4.c;
                            if (spatializer3 == null) {
                                zCanBeSpatialized = false;
                            } else {
                                zCanBeSpatialized = false;
                            }
                            if (zCanBeSpatialized) {
                            }
                        }
                        return false;
                }
            }
        }
        return true;
    }
}
