package defpackage;

import android.net.Uri;
import com.linecorp.linesdk.LineFriendProfile;
import com.linecorp.linesdk.LineGroup;
import com.linecorp.linesdk.LineProfile;
import com.linecorp.linesdk.openchat.OpenChatRoomInfo;
import io.jsonwebtoken.JwsHeader;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fi6 extends aq0 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fi6(int i) {
        super(5);
        this.b = i;
    }

    public static LineProfile A0(JSONObject jSONObject) throws JSONException {
        String strOptString = jSONObject.optString("pictureUrl", null);
        return new LineProfile(strOptString == null ? null : Uri.parse(strOptString), jSONObject.getString("userId"), jSONObject.getString("displayName"), jSONObject.optString("statusMessage", null));
    }

    @Override // defpackage.aq0
    public final Object Q(JSONObject jSONObject) throws JSONException {
        int i = 0;
        switch (this.b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArray = jSONObject.getJSONArray("keys");
                while (i < jSONArray.length()) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    x23 x23Var = new x23();
                    x23Var.a = jSONObject2.getString("kty");
                    x23Var.b = jSONObject2.getString(JwsHeader.ALGORITHM);
                    x23Var.c = jSONObject2.getString("use");
                    x23Var.d = jSONObject2.getString(JwsHeader.KEY_ID);
                    x23Var.e = jSONObject2.getString("crv");
                    x23Var.f = jSONObject2.getString("x");
                    x23Var.g = jSONObject2.getString("y");
                    arrayList.add(new di6(x23Var));
                    i++;
                }
                ci6 ci6Var = new ci6();
                ci6Var.a = arrayList;
                return new ei6(ci6Var);
            case 1:
                String string = jSONObject.getString("token_type");
                if ("Bearer".equals(string)) {
                    return new ip9(jSONObject.getString("access_token"), jSONObject.getLong("expires_in") * 1000, jSONObject.getString("refresh_token"), eba.c(jSONObject.getString("scope")));
                }
                throw new JSONException(ch0.i("Illegal token type. token_type=", string));
            case 2:
                return new u4(jSONObject.getString("client_id"), jSONObject.getLong("expires_in") * 1000, eba.c(jSONObject.getString("scope")));
            case 3:
                x23 x23Var2 = new x23();
                x23Var2.a = jSONObject.getString("issuer");
                x23Var2.b = jSONObject.getString("authorization_endpoint");
                x23Var2.c = jSONObject.getString("token_endpoint");
                x23Var2.d = jSONObject.getString("jwks_uri");
                x23Var2.e = m17.g(jSONObject.getJSONArray("response_types_supported"));
                x23Var2.f = m17.g(jSONObject.getJSONArray("subject_types_supported"));
                x23Var2.g = m17.g(jSONObject.getJSONArray("id_token_signing_alg_values_supported"));
                return new fl8(x23Var2);
            case 4:
                ArrayList arrayList2 = new ArrayList();
                JSONArray jSONArray2 = jSONObject.getJSONArray("friends");
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i2);
                    LineProfile lineProfileA0 = A0(jSONObject3);
                    arrayList2.add(new LineFriendProfile(lineProfileA0.a, lineProfileA0.b, lineProfileA0.c, lineProfileA0.d, jSONObject3.optString("displayNameOverridden", null)));
                }
                String strOptString = jSONObject.optString("pageToken", null);
                be5 be5Var = new be5(0);
                be5Var.b = arrayList2;
                be5Var.c = strOptString;
                return be5Var;
            case 5:
                boolean z = jSONObject.getBoolean("friendFlag");
                d47 d47Var = new d47();
                d47Var.a = z;
                return d47Var;
            case 6:
                ArrayList arrayList3 = new ArrayList();
                JSONArray jSONArray3 = jSONObject.getJSONArray("groups");
                while (i < jSONArray3.length()) {
                    JSONObject jSONObject4 = jSONArray3.getJSONObject(i);
                    String strOptString2 = jSONObject4.optString("pictureUrl", null);
                    arrayList3.add(new LineGroup(jSONObject4.getString("groupId"), jSONObject4.getString("groupName"), strOptString2 == null ? null : Uri.parse(strOptString2)));
                    i++;
                }
                String strOptString3 = jSONObject.optString("pageToken", null);
                be5 be5Var2 = new be5(1);
                be5Var2.b = arrayList3;
                be5Var2.c = strOptString3;
                return be5Var2;
            case 7:
                return gv7.valueOf(jSONObject.getString("state").toUpperCase());
            case 8:
                ArrayList arrayList4 = new ArrayList();
                if (jSONObject.has("results")) {
                    JSONArray jSONArray4 = jSONObject.getJSONArray("results");
                    for (int i3 = 0; i3 < jSONArray4.length(); i3++) {
                        JSONObject jSONObject5 = jSONArray4.getJSONObject(i3);
                        int i4 = jSONObject5.get("status").equals("OK".toLowerCase()) ? 1 : 2;
                        String string2 = jSONObject5.getString("to");
                        oua ouaVar = new oua(0);
                        ouaVar.b = string2;
                        ouaVar.c = i4;
                        arrayList4.add(ouaVar);
                    }
                }
                return arrayList4;
            case 9:
                return Boolean.valueOf(jSONObject.getBoolean("agreed"));
            case 10:
                return new OpenChatRoomInfo(jSONObject.getString("openchatId"), jSONObject.getString("url"));
            case 11:
                return cl8.valueOf(jSONObject.getString("type").toUpperCase());
            case 12:
                return dl8.valueOf(jSONObject.getString("status").toUpperCase());
            default:
                return A0(jSONObject);
        }
    }
}
