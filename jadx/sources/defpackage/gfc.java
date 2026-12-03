package defpackage;

import android.graphics.Paint;
import android.hardware.camera2.CaptureRequest;
import android.util.Log;
import java.util.Collection;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gfc {
    public static final i30 a = new i30("Approve", "승인", "承認", "Onayla", "批准");
    public static final i30 b = new i30("Couldn’t approve. Try again.", "승인하지 못했어요. 다시 시도해 주세요.", "承認できませんでした。もう一度お試しください。", "Onaylanamadı. Tekrar dene.", "無法批准，請再試一次。");
    public static final i30 c = new i30("Approve a new device?", "새 기기를 승인할까요?", "新しいデバイスを承認しますか？", "Yeni bir cihaz onaylansın mı?", "要批准新裝置嗎？");
    public static final i30 d = new i30("The request was cancelled. Start again on the other device.", "요청을 취소했어요. 다른 기기에서 다시 시작하세요.", "リクエストをキャンセルしました。他のデバイスでやり直してください。", "İstek iptal edildi. Diğer cihazda yeniden başlat.", "已取消請求。請在另一部裝置上重新開始。");
    public static final i30 e = new i30("Couldn’t verify you. Try again.", "본인 확인에 실패했어요. 다시 시도해 주세요.", "本人確認に失敗しました。もう一度お試しください。", "Kimliğin doğrulanamadı. Tekrar dene.", "無法驗證你的身份，請再試一次。");
    public static final i30 f = new i30("Cancel", "취소", "キャンセル", "Vazgeç", "取消");
    public static final i30 g = new i30("The request was cancelled", "요청이 취소됐어요", "リクエストはキャンセルされました", "İstek iptal edildi", "請求已取消");
    public static final i30 h = new i30("6-digit code", "6자리 코드", "6桁のコード", "6 haneli kod", "6位數代碼");
    public static final i30 i = new i30("Your other device is showing a 6-digit code.", "다른 기기 화면에 6자리 코드가 보여요.", "他のデバイスに6桁のコードが表示されています。", "Diğer cihazında 6 haneli bir kod görünüyor.", "你的另一部裝置正顯示6位數代碼。");
    public static final i30 j = new i30("Enter the code from your other device", "다른 기기에 표시된 코드를 입력하세요", "他のデバイスに表示されたコードを入力してください", "Diğer cihazındaki kodu gir", "輸入另一部裝置上顯示的代碼");
    public static final i30 k = new i30("The code didn’t match", "코드가 맞지 않았어요", "コードが一致しませんでした", "Kod eşleşmedi", "代碼不相符");
    public static final i30 l = new i30("Never share this code. Pickle will never ask you for it.", "이 코드는 누구에게도 알리지 마세요. 피클은 이 코드를 묻지 않아요.", "このコードは誰にも教えないでください。Pickleがコードを尋ねることはありません。", "Bu kodu kimseyle paylaşma. Pickle bu kodu senden asla istemez.", "切勿向任何人透露此代碼。Pickle絕不會向你索取此代碼。");
    public static final i30 m = new i30("The request was declined", "다른 기기에서 거절했어요", "他のデバイスで拒否されました", "İstek reddedildi", "請求已被拒絕");
    public static final i30 n = new i30("Done", "확인", "完了", "Bitti", "完成");
    public static final i30 o = new i30("The request expired", "요청이 만료됐어요", "リクエストの有効期限が切れました", "İsteğin süresi doldu", "請求已逾期");
    public static final i30 p = new i30("Not now", "나중에", "今はしない", "Şimdi değil", "暫時不要");
    public static final i30 q = new i30("Couldn’t receive your key", "키를 받지 못했어요", "キーを受信できませんでした", "Anahtarın alınamadı", "無法接收你的密鑰");
    public static final i30 r = new i30("Your encryption key is ready", "암호화 키가 준비됐어요", "暗号化キーの準備ができました", "Şifreleme anahtarın hazır", "你的加密密鑰已準備就緒");
    public static final i30 s = new i30("Receiving your key", "키를 받는 중이에요", "キーを受信しています", "Anahtarın alınıyor", "正在接收你的密鑰");
    public static final i30 t = new i30("Key shared", "키를 공유했어요", "キーを共有しました", "Anahtar paylaşıldı", "已分享密鑰");
    public static final i30 u = new i30("Start again on this device.", "이 기기에서 다시 시작하세요.", "このデバイスでやり直してください。", "Bu cihazda yeniden başlat.", "請在此裝置上重新開始。");
    public static final i30 v = new i30("Approved on another device", "다른 기기에서 승인했어요", "別のデバイスで承認されました", "Başka bir cihazda onaylandı", "已在另一部裝置上批准");
    public static final i30 w = new i30("Something went wrong. Try again.", "문제가 생겼어요. 다시 시도해 주세요.", "問題が発生しました。もう一度お試しください。", "Bir sorun oluştu. Tekrar dene.", "發生問題，請再試一次。");
    public static final i30 x = new i30("Open Pickle on a device that has your key and approve this request.", "키가 있는 기기에서 피클을 열고 이 요청을 승인해 주세요.", "キーがあるデバイスでPickleを開き、このリクエストを承認してください。", "Anahtarının bulunduğu bir cihazda Pickle uygulamasını açıp bu isteği onayla.", "請在有你密鑰的裝置上開啟Pickle，並批准此請求。");
    public static final i30 y = new i30("Approve on your other device", "다른 기기에서 승인해 주세요", "他のデバイスで承認してください", "Diğer cihazında onayla", "請在另一部裝置上批准");

    public static final rbc a() {
        return new rbc(new Paint(7));
    }

    public static Collection b(Object obj) {
        if ((obj instanceof yp6) && !(obj instanceof zp6)) {
            i(obj, "kotlin.collections.MutableCollection");
            throw null;
        }
        try {
            return (Collection) obj;
        } catch (ClassCastException e2) {
            rg6.i(e2, gfc.class.getName());
            throw e2;
        }
    }

    public static Map c(Object obj) {
        if ((obj instanceof yp6) && !(obj instanceof bq6)) {
            i(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e2) {
            rg6.i(e2, gfc.class.getName());
            throw e2;
        }
    }

    public static void d(int i2, Object obj) {
        if (obj == null || g(i2, obj)) {
            return;
        }
        i(obj, "kotlin.jvm.functions.Function" + i2);
        throw null;
    }

    public static final Paint e(rbc rbcVar) {
        if (rbcVar == null) {
            n86.a("Extracting native reference is only supported from androidx.compose.ui.graphics.AndroidPaint instances but received " + yo9.a(rbcVar.getClass()).f());
        }
        return (Paint) rbcVar.c;
    }

    public static long f(long j2, long j3) {
        long j4 = j2 & 1229782938247303441L;
        long j5 = j2 & 2459565876494606882L;
        long j6 = j2 & 4919131752989213764L;
        long j7 = j2 & (-8608480567731124088L);
        long j8 = j3 & 1229782938247303441L;
        long j9 = j3 & 2459565876494606882L;
        long j10 = j3 & 4919131752989213764L;
        long j11 = j3 & (-8608480567731124088L);
        long j12 = (((j4 * j8) ^ (j5 * j11)) ^ (j6 * j10)) ^ (j7 * j9);
        long j13 = (((j4 * j9) ^ (j5 * j8)) ^ (j6 * j11)) ^ (j7 * j10);
        long j14 = (((j4 * j10) ^ (j5 * j9)) ^ (j6 * j8)) ^ (j7 * j11);
        return (j12 & 1229782938247303441L) | (j13 & 2459565876494606882L) | (j14 & 4919131752989213764L) | (((((j4 * j11) ^ (j5 * j10)) ^ (j6 * j9)) ^ (j7 * j8)) & (-8608480567731124088L));
    }

    public static boolean g(int i2, Object obj) {
        int arity;
        if (obj instanceof cb5) {
            if (obj instanceof lb5) {
                arity = ((lb5) obj).getArity();
            } else if (obj instanceof ma5) {
                arity = 0;
            } else if (obj instanceof Function1) {
                arity = 1;
            } else if (obj instanceof bb5) {
                arity = 2;
            } else if (obj instanceof Function3) {
                arity = 3;
            } else if (obj instanceof db5) {
                arity = 4;
            } else if (obj instanceof eb5) {
                arity = 5;
            } else if (obj instanceof fb5) {
                arity = 6;
            } else if (obj instanceof gb5) {
                arity = 7;
            } else if (obj instanceof hb5) {
                arity = 8;
            } else if (obj instanceof ib5) {
                arity = 9;
            } else if (obj instanceof na5) {
                arity = 10;
            } else if (obj instanceof oa5) {
                arity = 11;
            } else if (obj instanceof qa5) {
                arity = 13;
            } else if (obj instanceof ra5) {
                arity = 14;
            } else if (obj instanceof sa5) {
                arity = 15;
            } else if (obj instanceof ta5) {
                arity = 16;
            } else if (obj instanceof ua5) {
                arity = 17;
            } else if (obj instanceof va5) {
                arity = 18;
            } else if (obj instanceof wa5) {
                arity = 19;
            } else if (obj instanceof ya5) {
                arity = 20;
            } else {
                arity = obj instanceof za5 ? 21 : -1;
            }
            if (arity == i2) {
                return true;
            }
        }
        return false;
    }

    public static void h(long[] jArr, long[] jArr2) {
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr2[0];
        long j5 = jArr2[1];
        long jReverse = Long.reverse(j2);
        long jReverse2 = Long.reverse(j3);
        long jReverse3 = Long.reverse(j4);
        long jReverse4 = Long.reverse(j5);
        long jReverse5 = Long.reverse(f(jReverse, jReverse3));
        long jF = f(j2, j4) << 1;
        long jReverse6 = Long.reverse(f(jReverse2, jReverse4));
        long jF2 = f(j3, j5);
        long j6 = jF2 << 1;
        long jReverse7 = Long.reverse(f(jReverse ^ jReverse2, jReverse3 ^ jReverse4));
        long jF3 = ((f(j2 ^ j3, j4 ^ j5) << 1) ^ ((jReverse6 ^ jF) ^ j6)) ^ ((jF2 << 63) ^ (jF2 << 58));
        jArr[0] = jReverse5 ^ ((jF3 >>> 7) ^ (((jF3 >>> 1) ^ jF3) ^ (jF3 >>> 2)));
        jArr[1] = ((jF3 << 57) ^ ((jF3 << 63) ^ (jF3 << 62))) ^ ((jReverse7 ^ ((jF ^ jReverse5) ^ jReverse6)) ^ (((j6 ^ (j6 >>> 1)) ^ (j6 >>> 2)) ^ (j6 >>> 7)));
    }

    public static void i(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(oe9.m(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        rg6.i(classCastException, gfc.class.getName());
        throw classCastException;
    }

    public static final void j(CaptureRequest.Builder builder, Object obj, Object obj2) {
        if (obj == null || !(obj instanceof CaptureRequest.Key)) {
            return;
        }
        try {
            builder.set((CaptureRequest.Key) obj, obj2);
        } catch (IllegalArgumentException e2) {
            Log.w("CXCP", "Failed to set [" + ((CaptureRequest.Key) obj).getName() + ": " + obj2 + "] on CaptureRequest.Builder", e2);
        }
    }

    public static final void k(CaptureRequest.Builder builder, Map map) {
        map.getClass();
        for (Map.Entry entry : map.entrySet()) {
            j(builder, entry.getKey(), entry.getValue());
        }
    }

    public static void l(int i2, byte[] bArr, byte[] bArr2) {
        int i3 = 0;
        do {
            bArr[i3] = (byte) (bArr[i3] ^ bArr2[i2 + i3]);
            int i4 = i3 + 1;
            bArr[i4] = (byte) (bArr[i4] ^ bArr2[i2 + i4]);
            int i5 = i3 + 2;
            bArr[i5] = (byte) (bArr[i5] ^ bArr2[i2 + i5]);
            int i6 = i3 + 3;
            bArr[i6] = (byte) (bArr[i6] ^ bArr2[i2 + i6]);
            i3 += 4;
        } while (i3 < 16);
    }

    public static void m(byte[] bArr, byte[] bArr2) {
        int i2 = 0;
        do {
            bArr[i2] = (byte) (bArr[i2] ^ bArr2[i2]);
            int i3 = i2 + 1;
            bArr[i3] = (byte) (bArr[i3] ^ bArr2[i3]);
            int i4 = i2 + 2;
            bArr[i4] = (byte) (bArr[i4] ^ bArr2[i4]);
            int i5 = i2 + 3;
            bArr[i5] = (byte) (bArr[i5] ^ bArr2[i5]);
            i2 += 4;
        } while (i2 < 16);
    }
}
