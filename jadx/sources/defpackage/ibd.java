package defpackage;

import android.graphics.Shader;
import android.os.Build;
import androidx.credentials.exceptions.GetCredentialCustomException;
import androidx.credentials.exceptions.GetCredentialException;
import androidx.credentials.exceptions.publickeycredential.GetPublicKeyCredentialDomException;
import androidx.credentials.internal.FrameworkClassParsingException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ibd {
    public static final i30 a = new i30("Allow adding to Photos in Settings to save these photos.", "사진을 저장하려면 설정에서 사진 추가를 허용해 주세요.", "写真を保存するには、設定で「写真」への追加を許可してください。", "Bu fotoğrafları kaydetmek için Ayarlar’dan Fotoğraflar’a eklemeye izin ver.", "如要儲存這些相片，請在「設定」中允許加入至「相片」。");
    public static final i30 b = new i30("Photos access is off", "사진 접근 권한이 꺼져 있어요", "写真へのアクセスがオフです", "Fotoğraflar erişimi kapalı", "「相片」存取權限已關閉");
    public static final i30 c = new i30("More", "더 보기", "その他", "Daha fazla", "更多");
    public static final i30 d = new i30("Couldn’t load that photo", "사진을 불러오지 못했어요", "写真を読み込めませんでした", "Fotoğraf yüklenemedi", "無法載入相片");
    public static final i30 e = new i30("Photo saved", "사진을 저장했어요", "写真を保存しました", "Fotoğraf kaydedildi", "已儲存相片");
    public static final i30 f = new i30("Photos saved", "사진을 저장했어요", "写真を保存しました", "Fotoğraflar kaydedildi", "已儲存相片");
    public static final i30 g = new i30("iOS didn't show the Photos permission prompt. Try saving again.", "사진 권한 요청이 표시되지 않았어요. 다시 저장해 주세요.", "iOSが写真の許可ダイアログを表示しませんでした。もう一度保存してみてください。", "iOS, Fotoğraflar izin isteğini göstermedi. Yeniden kaydetmeyi dene.", "iOS未有顯示「相片」權限要求，請再次嘗試儲存。");
    public static final i30 h = new i30("Photos access wasn't requested", "사진 접근 권한을 요청하지 못했어요", "写真へのアクセスを要求できませんでした", "Fotoğraflar erişimi istenemedi", "未能要求「相片」存取權限");
    public static final i30 i = new i30("Save photo", "사진 저장", "写真を保存", "Fotoğrafı kaydet", "儲存相片");
    public static final i30 j = new i30("Save photos", "사진 저장", "写真を保存", "Fotoğrafları kaydet", "儲存相片");
    public static final i30 k = new i30("Show in chat", "채팅에서 보기", "チャットで表示", "Sohbette göster", "在聊天中顯示");
    public static final i30 l = new i30("Photos couldn't add this file. Try saving again.", "사진 앱에 이 파일을 추가하지 못했어요. 다시 저장해 주세요.", "「写真」にこのファイルを追加できませんでした。もう一度保存してみてください。", "Fotoğraflar bu dosyayı ekleyemedi. Yeniden kaydetmeyi dene.", "「相片」無法加入此檔案，請再次嘗試儲存。");
    public static final i30 m = new i30("Couldn't save to Photos", "사진에 저장하지 못했어요", "「写真」に保存できませんでした", "Fotoğraflar’a kaydedilemedi", "無法儲存到「相片」");

    public static GetCredentialException a(String str, String str2) {
        Exception excB;
        try {
            GetPublicKeyCredentialDomException getPublicKeyCredentialDomException = new GetPublicKeyCredentialDomException(new a1(26), null);
            if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_ABORT_ERROR")) {
                excB = jof.b(new a1(0), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_CONSTRAINT_ERROR")) {
                excB = jof.b(new a1(1), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_DATA_CLONE_ERROR")) {
                excB = jof.b(new a1(2), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_DATA_ERROR")) {
                excB = jof.b(new a1(3), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_ENCODING_ERROR")) {
                excB = jof.b(new a1(4), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_HIERARCHY_REQUEST_ERROR")) {
                excB = jof.b(new a1(5), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_IN_USE_ATTRIBUTE_ERROR")) {
                excB = jof.b(new a1(6), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_INVALID_CHARACTER_ERROR")) {
                excB = jof.b(new a1(7), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_INVALID_MODIFICATION_ERROR")) {
                excB = jof.b(new a1(8), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_INVALID_NODE_TYPE_ERROR")) {
                excB = jof.b(new a1(9), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_INVALID_STATE_ERROR")) {
                excB = jof.b(new a1(10), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NAMESPACE_ERROR")) {
                excB = jof.b(new a1(11), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NETWORK_ERROR")) {
                excB = jof.b(new a1(12), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NO_MODIFICATION_ALLOWED_ERROR")) {
                excB = jof.b(new a1(13), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NOT_ALLOWED_ERROR")) {
                excB = jof.b(new a1(14), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NOT_FOUND_ERROR")) {
                excB = jof.b(new a1(15), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NOT_READABLE_ERROR")) {
                excB = jof.b(new a1(16), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NOT_SUPPORTED_ERROR")) {
                excB = jof.b(new a1(17), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_OPERATION_ERROR")) {
                excB = jof.b(new a1(18), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_OPT_OUT_ERROR")) {
                excB = jof.b(new a1(19), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_QUOTA_EXCEEDED_ERROR")) {
                excB = jof.b(new a1(20), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_READ_ONLY_ERROR")) {
                excB = jof.b(new a1(21), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_SECURITY_ERROR")) {
                excB = jof.b(new a1(22), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_SYNTAX_ERROR")) {
                excB = jof.b(new a1(23), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_TIMEOUT_ERROR")) {
                excB = jof.b(new a1(24), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_TRANSACTION_INACTIVE_ERROR")) {
                excB = jof.b(new a1(25), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_UNKNOWN_ERROR")) {
                excB = jof.b(new a1(26), str2, getPublicKeyCredentialDomException);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_VERSION_ERROR")) {
                excB = jof.b(new a1(27), str2, getPublicKeyCredentialDomException);
            } else {
                if (!str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_WRONG_DOCUMENT_ERROR")) {
                    throw new FrameworkClassParsingException();
                }
                excB = jof.b(new a1(28), str2, getPublicKeyCredentialDomException);
            }
            return (GetCredentialException) excB;
        } catch (FrameworkClassParsingException unused) {
            return new GetCredentialCustomException(str, str2);
        }
    }

    public static String b(kx9 kx9Var) {
        kx9Var.getClass();
        int iOrdinal = kx9Var.ordinal();
        if (iOrdinal == 0) {
            return "connecting";
        }
        if (iOrdinal == 1) {
            return "connected";
        }
        if (iOrdinal == 2) {
            return "disconnected";
        }
        if (iOrdinal == 3) {
            return "reconnecting";
        }
        x21.d();
        return null;
    }

    public static final Shader.TileMode c(int i2) {
        if (i2 == 0) {
            return Shader.TileMode.CLAMP;
        }
        if (i2 == 1) {
            return Shader.TileMode.REPEAT;
        }
        if (i2 == 2) {
            return Shader.TileMode.MIRROR;
        }
        if (i2 == 3) {
            return Build.VERSION.SDK_INT >= 31 ? Shader.TileMode.DECAL : Shader.TileMode.CLAMP;
        }
        return Shader.TileMode.CLAMP;
    }
}
