package com.kakao.sdk.auth;

import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.kakao.sdk.common.model.ClientError;
import com.kakao.sdk.common.model.ClientErrorCause;
import com.kakao.sdk.common.model.KakaoSdkError;
import com.pickle.client.R;
import defpackage.bka;
import defpackage.gze;
import defpackage.kv2;
import defpackage.kw;
import defpackage.mvd;
import defpackage.sb;
import defpackage.uyb;
import defpackage.xb;
import defpackage.xub;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class TalkAuthCodeActivity extends kw {
    public static final /* synthetic */ int f = 0;
    public ResultReceiver b;
    public final xb c;
    public final String d;
    public final String e;

    public TalkAuthCodeActivity() {
        xb xbVarRegisterForActivityResult = registerForActivityResult(new sb(4), new uyb(this, 0));
        xbVarRegisterForActivityResult.getClass();
        this.c = xbVarRegisterForActivityResult;
        this.d = "com.kakao.sdk.talk.error.type";
        this.e = "com.kakao.sdk.talk.error.description";
    }

    public final void j(KakaoSdkError kakaoSdkError) {
        ResultReceiver resultReceiver = this.b;
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("key.exception", kakaoSdkError);
            resultReceiver.send(0, bundle);
        }
        finish();
    }

    @Override // androidx.fragment.app.g, defpackage.g23, defpackage.f23, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle extras;
        super.onCreate(bundle);
        setContentView(R.layout.activity_talk_auth_code);
        try {
            Bundle extras2 = getIntent().getExtras();
            if (extras2 == null) {
                throw new IllegalArgumentException("no extras.");
            }
            Bundle bundle2 = extras2.getBundle("key.bundle");
            if (bundle2 != null) {
                ResultReceiver resultReceiver = (ResultReceiver) gze.e(bundle2, "key.result.receiver", ResultReceiver.class);
                if (resultReceiver == null) {
                    throw new IllegalStateException();
                }
                this.b = resultReceiver;
            }
            int i = extras2.getInt("key.request.code");
            xub xubVar = bka.d;
            mvd.f("requestCode: " + i);
            Intent intent = (Intent) gze.e(extras2, "key.login.intent", Intent.class);
            mvd.f("loginIntent:");
            if (intent != null && (extras = intent.getExtras()) != null) {
                mvd.f("\tcom.kakao.sdk.talk.appKey : " + extras.getString("com.kakao.sdk.talk.appKey"));
                mvd.f("\tcom.kakao.sdk.talk.redirectUri : " + extras.getString("com.kakao.sdk.talk.redirectUri"));
                mvd.f("\tcom.kakao.sdk.talk.kaHeader : " + extras.getString("com.kakao.sdk.talk.kaHeader"));
                Bundle bundle3 = extras.getBundle("com.kakao.sdk.talk.extraparams");
                if (bundle3 != null) {
                    mvd.f("\tcom.kakao.sdk.talk.extraparams");
                    Set<String> setKeySet = bundle3.keySet();
                    setKeySet.getClass();
                    Set<String> set = setKeySet;
                    ArrayList arrayList = new ArrayList(kv2.d(set, 10));
                    for (String str : set) {
                        arrayList.add("\t\t" + str + " : " + bundle3.getString(str));
                    }
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        xub xubVar2 = bka.d;
                        mvd.f((String) obj);
                    }
                }
            }
            this.c.a(intent, null);
        } catch (Throwable th) {
            xub xubVar3 = bka.d;
            mvd.d(th);
            ClientError clientError = new ClientError(ClientErrorCause.Unknown);
            clientError.initCause(th);
            j(clientError);
        }
    }
}
