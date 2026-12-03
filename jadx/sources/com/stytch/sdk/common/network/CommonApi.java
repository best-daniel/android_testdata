package com.stytch.sdk.common.network;

import com.stytch.sdk.common.DeviceInfo;
import com.stytch.sdk.common.EndpointOptions;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.dfp.DFPConfiguration;
import com.stytch.sdk.common.network.models.BootstrapData;
import defpackage.jf3;
import defpackage.ma5;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface CommonApi {
    void configure(String str, DeviceInfo deviceInfo, EndpointOptions endpointOptions, ma5 ma5Var, DFPConfiguration dFPConfiguration);

    void configureDFP(DFPConfiguration dFPConfiguration);

    Object getBootstrapData(jf3<? super StytchResult<BootstrapData>> jf3Var);
}
