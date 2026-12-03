package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import androidx.media3.common.b;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gt7 {
    public static final HashMap a = new HashMap();

    public static void a(String str, ArrayList arrayList) {
        int i = 1;
        if ("audio/raw".equals(str)) {
            Collections.sort(arrayList, new vx2(new s16(16), i));
        }
        if (Build.VERSION.SDK_INT >= 32 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((at7) arrayList.get(0)).a)) {
            return;
        }
        arrayList.add((at7) arrayList.remove(0));
    }

    public static MediaCodecInfo.CodecProfileLevel b(int i, int i2) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i;
        codecProfileLevel.level = i2;
        return codecProfileLevel;
    }

    public static String c(b bVar) {
        au2 au2VarE;
        boolean z;
        String str = bVar.p;
        if ("audio/eac3-joc".equals(str)) {
            if (Objects.equals(Build.MANUFACTURER, "Google")) {
                return null;
            }
            return "audio/eac3";
        }
        if ("audio/vnd.dts.hd".equals(str) || "audio/vnd.dts.uhd;profile=p2".equals(str)) {
            return "audio/vnd.dts";
        }
        if ("video/dolby-vision".equals(str) && (au2VarE = bu2.e(bVar)) != null && (z = au2VarE.b)) {
            crf.q(z);
            int i = au2VarE.a;
            if (i == 16 || i == 256) {
                return "video/hevc";
            }
            if (i == 512) {
                return "video/avc";
            }
            if (i == 1024) {
                tv2 tv2Var = bVar.H;
                if (tv2Var != null && tv2Var.c == 6 && tv2Var.b == 1) {
                    return null;
                }
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(str)) {
            return "video/hevc";
        }
        return null;
    }

    public static String d(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("video/mv-hevc")) {
            if ("c2.qti.mvhevc.decoder".equals(str) || "c2.qti.mvhevc.decoder.secure".equals(str)) {
                return "video/x-mvhevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    public static synchronized List e(String str, boolean z, boolean z2) {
        try {
            et7 et7Var = new et7(str, z, z2);
            HashMap map = a;
            List list = (List) map.get(et7Var);
            if (list != null) {
                return list;
            }
            ArrayList arrayListF = f(et7Var, new the(z, z2, str.equals("video/mv-hevc")));
            if (z) {
                arrayListF.isEmpty();
            }
            a(str, arrayListF);
            b66 b66VarQ = b66.q(arrayListF);
            map.put(et7Var, b66VarQ);
            return b66VarQ;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static ArrayList f(et7 et7Var, the theVar) throws MediaCodecUtil$DecoderQueryException {
        String strD;
        String str;
        the theVar2 = theVar;
        int i = theVar2.b;
        try {
            ArrayList arrayList = new ArrayList();
            String str2 = et7Var.a;
            boolean z = et7Var.b;
            MediaCodecInfo[] codecInfos = (MediaCodecInfo[]) theVar2.c;
            if (codecInfos == null) {
                codecInfos = new MediaCodecList(i).getCodecInfos();
                theVar2.c = codecInfos;
            }
            int length = codecInfos.length;
            int i2 = 0;
            while (i2 < length) {
                MediaCodecInfo[] codecInfos2 = (MediaCodecInfo[]) theVar2.c;
                if (codecInfos2 == null) {
                    codecInfos2 = new MediaCodecList(i).getCodecInfos();
                    theVar2.c = codecInfos2;
                }
                MediaCodecInfo mediaCodecInfo = codecInfos2[i2];
                if (!mediaCodecInfo.isAlias()) {
                    String name = mediaCodecInfo.getName();
                    if (!mediaCodecInfo.isEncoder() && (strD = d(mediaCodecInfo, name, str2)) != null) {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(strD);
                            boolean zIsFeatureSupported = capabilitiesForType.isFeatureSupported("tunneled-playback");
                            boolean zIsFeatureRequired = capabilitiesForType.isFeatureRequired("tunneled-playback");
                            boolean z2 = et7Var.c;
                            if ((z2 || !zIsFeatureRequired) && (!z2 || zIsFeatureSupported)) {
                                boolean zIsFeatureSupported2 = capabilitiesForType.isFeatureSupported("secure-playback");
                                boolean zIsFeatureRequired2 = capabilitiesForType.isFeatureRequired("secure-playback");
                                if ((z || !zIsFeatureRequired2) && (!z || zIsFeatureSupported2)) {
                                    str = name;
                                    try {
                                        boolean zIsHardwareAccelerated = mediaCodecInfo.isHardwareAccelerated();
                                        boolean zIsSoftwareOnly = mediaCodecInfo.isSoftwareOnly();
                                        boolean zIsVendor = mediaCodecInfo.isVendor();
                                        if (z == zIsFeatureSupported2) {
                                            arrayList.add(at7.i(str, str2, strD, capabilitiesForType, zIsHardwareAccelerated, zIsSoftwareOnly, zIsVendor));
                                        }
                                    } catch (Exception e) {
                                        e = e;
                                        q8f.p("MediaCodecUtil", "Failed to query codec " + str + " (" + strD + ")");
                                        throw e;
                                    }
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            str = name;
                        }
                    }
                }
                i2++;
                theVar2 = theVar;
            }
            return arrayList;
        } catch (Exception e3) {
            throw new MediaCodecUtil$DecoderQueryException("Failed to query underlying media codecs", e3);
        }
    }

    public static up9 g(b bVar, boolean z, boolean z2) {
        Iterable iterableE;
        List listE = e(bVar.p, z, z2);
        String strC = c(bVar);
        if (strC == null) {
            f45 f45Var = b66.b;
            iterableE = up9.e;
        } else {
            iterableE = e(strC, z, z2);
        }
        x56 x56VarO = b66.o();
        x56VarO.d(listE);
        x56VarO.d(iterableE);
        return x56VarO.g();
    }
}
