package com.stytch.sdk.common;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import defpackage.ma5;
import defpackage.vn6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class NetworkChangeListener {
    private static boolean networkIsAvailable;
    public static final NetworkChangeListener INSTANCE = new NetworkChangeListener();
    private static ma5 callback = new vn6(29);
    private static final NetworkChangeListener$networkCallback$1 networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.stytch.sdk.common.NetworkChangeListener$networkCallback$1
        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            network.getClass();
            super.onAvailable(network);
            NetworkChangeListener networkChangeListener = NetworkChangeListener.INSTANCE;
            if (!networkChangeListener.getNetworkIsAvailable()) {
                NetworkChangeListener.callback.invoke();
            }
            networkChangeListener.setNetworkIsAvailable(true);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            network.getClass();
            super.onLost(network);
            NetworkChangeListener.INSTANCE.setNetworkIsAvailable(false);
        }
    };
    public static final int $stable = 8;

    private NetworkChangeListener() {
    }

    public final void configure(Context context, ma5 ma5Var) {
        context.getClass();
        ma5Var.getClass();
        callback = ma5Var;
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).addTransportType(1).addTransportType(0).build();
        Object systemService = context.getSystemService((Class<Object>) ConnectivityManager.class);
        systemService.getClass();
        ((ConnectivityManager) systemService).registerNetworkCallback(networkRequestBuild, networkCallback);
    }

    public final boolean getNetworkIsAvailable() {
        return networkIsAvailable;
    }

    public final void setNetworkIsAvailable(boolean z) {
        networkIsAvailable = z;
    }
}
