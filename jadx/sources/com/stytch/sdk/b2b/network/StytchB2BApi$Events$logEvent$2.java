package com.stytch.sdk.b2b.network;

import com.stytch.sdk.common.network.InfoHeaderModel;
import com.stytch.sdk.common.network.StytchDataResponse;
import com.stytch.sdk.common.network.models.CommonRequests;
import com.stytch.sdk.common.network.models.NoResponseData;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.kv2;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.zh3;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.b2b.network.StytchB2BApi$Events$logEvent$2", f = "StytchB2BApi.kt", l = {891}, m = "invokeSuspend")
public final class StytchB2BApi$Events$logEvent$2 extends utb implements Function1 {
    final /* synthetic */ String $appSessionId;
    final /* synthetic */ Date $clientSentAt;
    final /* synthetic */ Map<String, Object> $details;
    final /* synthetic */ Exception $error;
    final /* synthetic */ String $eventId;
    final /* synthetic */ String $eventName;
    final /* synthetic */ InfoHeaderModel $infoHeaderModel;
    final /* synthetic */ String $persistentId;
    final /* synthetic */ String $timezone;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchB2BApi$Events$logEvent$2(InfoHeaderModel infoHeaderModel, String str, String str2, String str3, Date date, String str4, String str5, Map<String, ? extends Object> map, Exception exc, jf3<? super StytchB2BApi$Events$logEvent$2> jf3Var) {
        super(1, jf3Var);
        this.$infoHeaderModel = infoHeaderModel;
        this.$eventId = str;
        this.$appSessionId = str2;
        this.$persistentId = str3;
        this.$clientSentAt = date;
        this.$timezone = str4;
        this.$eventName = str5;
        this.$details = map;
        this.$error = exc;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new StytchB2BApi$Events$logEvent$2(this.$infoHeaderModel, this.$eventId, this.$appSessionId, this.$persistentId, this.$clientSentAt, this.$timezone, this.$eventName, this.$details, this.$error, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super StytchDataResponse<NoResponseData>> jf3Var) {
        return ((StytchB2BApi$Events$logEvent$2) create(jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.label;
        if (i == 0) {
            mwc.g(obj);
            StytchB2BApi stytchB2BApi = StytchB2BApi.INSTANCE;
            StytchB2BApiService apiService$sdk_release = stytchB2BApi.getApiService$sdk_release();
            CommonRequests.Events.EventTelemetry eventTelemetry = new CommonRequests.Events.EventTelemetry(this.$eventId, this.$appSessionId, this.$persistentId, this.$clientSentAt, this.$timezone, new CommonRequests.Events.VersionIdentifier(this.$infoHeaderModel.getApp().getIdentifier(), this.$infoHeaderModel.getApp().getVersion()), new CommonRequests.Events.VersionIdentifier(this.$infoHeaderModel.getOs().getIdentifier(), this.$infoHeaderModel.getOs().getVersion()), new CommonRequests.Events.VersionIdentifier(this.$infoHeaderModel.getSdk().getIdentifier(), this.$infoHeaderModel.getSdk().getVersion()), new CommonRequests.Events.DeviceIdentifier(this.$infoHeaderModel.getDevice().getIdentifier(), this.$infoHeaderModel.getDevice().getVersion()));
            String publicToken$sdk_release = stytchB2BApi.getPublicToken$sdk_release();
            String str = this.$eventName;
            Map<String, Object> map = this.$details;
            Exception exc = this.$error;
            List<CommonRequests.Events.Event> listM = kv2.m(new CommonRequests.Events.Event(eventTelemetry, new CommonRequests.Events.EventEvent(publicToken$sdk_release, str, map, exc != null ? exc.getMessage() : null)));
            this.label = 1;
            Object objLogEvent = apiService$sdk_release.logEvent(listM, this);
            zh3 zh3Var = zh3.a;
            if (objLogEvent == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        return new StytchDataResponse(new NoResponseData());
    }
}
