package com.stytch.sdk.common.network;

import com.stytch.sdk.BuildConfig;
import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.DeviceInfo;
import defpackage.ch0;
import defpackage.ksb;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.tob;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class InfoHeaderModel {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final Item app;
    private final Item device;
    private final Item os;
    private final Item sdk;

    public InfoHeaderModel(Item item, Item item2, Item item3, Item item4) {
        item.getClass();
        item2.getClass();
        item3.getClass();
        item4.getClass();
        this.sdk = item;
        this.app = item2;
        this.os = item3;
        this.device = item4;
    }

    public static /* synthetic */ InfoHeaderModel copy$default(InfoHeaderModel infoHeaderModel, Item item, Item item2, Item item3, Item item4, int i, Object obj) {
        if ((i & 1) != 0) {
            item = infoHeaderModel.sdk;
        }
        if ((i & 2) != 0) {
            item2 = infoHeaderModel.app;
        }
        if ((i & 4) != 0) {
            item3 = infoHeaderModel.os;
        }
        if ((i & 8) != 0) {
            item4 = infoHeaderModel.device;
        }
        return infoHeaderModel.copy(item, item2, item3, item4);
    }

    public final Item component1() {
        return this.sdk;
    }

    public final Item component2() {
        return this.app;
    }

    public final Item component3() {
        return this.os;
    }

    public final Item component4() {
        return this.device;
    }

    public final InfoHeaderModel copy(Item item, Item item2, Item item3, Item item4) {
        item.getClass();
        item2.getClass();
        item3.getClass();
        item4.getClass();
        return new InfoHeaderModel(item, item2, item3, item4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfoHeaderModel)) {
            return false;
        }
        InfoHeaderModel infoHeaderModel = (InfoHeaderModel) obj;
        return rg6.d(this.sdk, infoHeaderModel.sdk) && rg6.d(this.app, infoHeaderModel.app) && rg6.d(this.os, infoHeaderModel.os) && rg6.d(this.device, infoHeaderModel.device);
    }

    public final Item getApp() {
        return this.app;
    }

    public final Item getDevice() {
        return this.device;
    }

    public final String getJson() {
        String json = this.sdk.getJson();
        String json2 = this.app.getJson();
        String json3 = this.os.getJson();
        String json4 = this.device.getJson();
        StringBuilder sbO = ch0.o("\n                {\n                  \"sdk\": ", json, ",\n                  \"app\": ", json2, ",\n                  \"os\": ");
        sbO.append(json3);
        sbO.append(",\n                  \"device\": ");
        sbO.append(json4);
        sbO.append("\n                }\n                ");
        return tob.e(sbO.toString());
    }

    public final Item getOs() {
        return this.os;
    }

    public final Item getSdk() {
        return this.sdk;
    }

    public int hashCode() {
        return this.device.hashCode() + ((this.os.hashCode() + ((this.app.hashCode() + (this.sdk.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "InfoHeaderModel(sdk=" + this.sdk + ", app=" + this.app + ", os=" + this.os + ", device=" + this.device + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final InfoHeaderModel fromDeviceInfo(DeviceInfo deviceInfo) {
            deviceInfo.getClass();
            Item item = new Item(ConstantsKt.AUTH_HEADER_SDK_NAME, BuildConfig.STYTCH_SDK_VERSION, null, null, 12, null);
            String applicationPackageName = deviceInfo.getApplicationPackageName();
            if (applicationPackageName == null) {
                applicationPackageName = "";
            }
            String applicationVersion = deviceInfo.getApplicationVersion();
            if (applicationVersion == null) {
                applicationVersion = "";
            }
            Item item2 = new Item(applicationPackageName, applicationVersion, null, null, 12, null);
            String osName = deviceInfo.getOsName();
            String str = osName == null ? "" : osName;
            String osVersion = deviceInfo.getOsVersion();
            Item item3 = new Item(str, osVersion == null ? "" : osVersion, null, null, 12, null);
            String deviceName = deviceInfo.getDeviceName();
            if (deviceName == null) {
                deviceName = "";
            }
            String screenSize = deviceInfo.getScreenSize();
            return new InfoHeaderModel(item, item2, item3, new Item(deviceName, screenSize != null ? screenSize : "", "model", "screen_size"));
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Item {
        public static final int $stable = 0;
        private final String identifier;
        private final String identifierName;
        private final String version;
        private final String versionName;

        public Item(String str, String str2, String str3, String str4) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            str4.getClass();
            this.identifier = str;
            this.version = str2;
            this.identifierName = str3;
            this.versionName = str4;
        }

        public static /* synthetic */ Item copy$default(Item item, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = item.identifier;
            }
            if ((i & 2) != 0) {
                str2 = item.version;
            }
            if ((i & 4) != 0) {
                str3 = item.identifierName;
            }
            if ((i & 8) != 0) {
                str4 = item.versionName;
            }
            return item.copy(str, str2, str3, str4);
        }

        public final String component1() {
            return this.identifier;
        }

        public final String component2() {
            return this.version;
        }

        public final String component3() {
            return this.identifierName;
        }

        public final String component4() {
            return this.versionName;
        }

        public final Item copy(String str, String str2, String str3, String str4) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            str4.getClass();
            return new Item(str, str2, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Item)) {
                return false;
            }
            Item item = (Item) obj;
            return rg6.d(this.identifier, item.identifier) && rg6.d(this.version, item.version) && rg6.d(this.identifierName, item.identifierName) && rg6.d(this.versionName, item.versionName);
        }

        public final String getIdentifier() {
            return this.identifier;
        }

        public final String getIdentifierName() {
            return this.identifierName;
        }

        public final String getJson() {
            String str = this.identifierName;
            String str2 = this.identifier;
            return qq6.j(ch0.o("{ \"", str, "\": \"", str2, "\", \""), this.versionName, "\": \"", this.version, "\" }");
        }

        public final String getVersion() {
            return this.version;
        }

        public final String getVersionName() {
            return this.versionName;
        }

        public int hashCode() {
            return this.versionName.hashCode() + ksb.h(ksb.h(this.identifier.hashCode() * 31, 31, this.version), 31, this.identifierName);
        }

        public String toString() {
            String str = this.identifier;
            String str2 = this.version;
            return qq6.j(ch0.o("Item(identifier=", str, ", version=", str2, ", identifierName="), this.identifierName, ", versionName=", this.versionName, ")");
        }

        public /* synthetic */ Item(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? "identifier" : str3, (i & 8) != 0 ? "version" : str4);
        }
    }
}
