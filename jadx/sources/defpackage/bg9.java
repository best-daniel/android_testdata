package defpackage;

import android.util.Base64;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bg9 {
    public static byte[] a(JSONObject jSONObject) throws JSONException {
        LinkedHashMap linkedHashMap = dg9.a;
        String strOptString = jSONObject.optString("challenge", "");
        strOptString.getClass();
        if (strOptString.length() == 0) {
            throw new JSONException("Challenge not found in request or is unexpectedly empty");
        }
        byte[] bArrDecode = Base64.decode(strOptString, 11);
        bArrDecode.getClass();
        return bArrDecode;
    }
}
