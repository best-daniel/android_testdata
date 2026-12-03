package com.stytch.sdk.b2b.member;

import com.stytch.sdk.b2b.network.models.MemberData;
import com.stytch.sdk.b2b.network.models.MemberDeleteAuthenticationFactorData;
import com.stytch.sdk.b2b.network.models.MemberResponseData;
import com.stytch.sdk.b2b.network.models.MfaMethod;
import com.stytch.sdk.b2b.network.models.UpdateMemberResponseData;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.jf3;
import defpackage.rg6;
import defpackage.zkb;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface Member {
    Object deleteFactor(MemberAuthenticationFactor memberAuthenticationFactor, jf3<? super StytchResult<MemberDeleteAuthenticationFactorData>> jf3Var);

    void deleteFactor(MemberAuthenticationFactor memberAuthenticationFactor, Function1 function1);

    CompletableFuture<StytchResult<MemberDeleteAuthenticationFactorData>> deleteFactorCompletable(MemberAuthenticationFactor memberAuthenticationFactor);

    Object get(jf3<? super StytchResult<MemberResponseData>> jf3Var);

    void get(Function1 function1);

    CompletableFuture<StytchResult<MemberResponseData>> getCompletable();

    zkb getOnChange();

    MemberData getSync();

    void onChange(Function1 function1);

    Object update(UpdateParams updateParams, jf3<? super StytchResult<UpdateMemberResponseData>> jf3Var);

    void update(UpdateParams updateParams, Function1 function1);

    CompletableFuture<StytchResult<UpdateMemberResponseData>> updateCompletable(UpdateParams updateParams);

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class UpdateParams {
        public static final int $stable = 8;
        private final MfaMethod defaultMfaMethod;
        private final Boolean mfaEnrolled;
        private final String mfaPhoneNumber;
        private final String name;
        private final Map<String, Object> untrustedMetadata;

        public /* synthetic */ UpdateParams(String str, Map map, Boolean bool, String str2, MfaMethod mfaMethod, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : map, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : mfaMethod);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UpdateParams copy$default(UpdateParams updateParams, String str, Map map, Boolean bool, String str2, MfaMethod mfaMethod, int i, Object obj) {
            if ((i & 1) != 0) {
                str = updateParams.name;
            }
            if ((i & 2) != 0) {
                map = updateParams.untrustedMetadata;
            }
            if ((i & 4) != 0) {
                bool = updateParams.mfaEnrolled;
            }
            if ((i & 8) != 0) {
                str2 = updateParams.mfaPhoneNumber;
            }
            if ((i & 16) != 0) {
                mfaMethod = updateParams.defaultMfaMethod;
            }
            MfaMethod mfaMethod2 = mfaMethod;
            Boolean bool2 = bool;
            return updateParams.copy(str, map, bool2, str2, mfaMethod2);
        }

        public final String component1() {
            return this.name;
        }

        public final Map<String, Object> component2() {
            return this.untrustedMetadata;
        }

        public final Boolean component3() {
            return this.mfaEnrolled;
        }

        public final String component4() {
            return this.mfaPhoneNumber;
        }

        public final MfaMethod component5() {
            return this.defaultMfaMethod;
        }

        public final UpdateParams copy(String str, Map<String, ? extends Object> map, Boolean bool, String str2, MfaMethod mfaMethod) {
            return new UpdateParams(str, map, bool, str2, mfaMethod);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdateParams)) {
                return false;
            }
            UpdateParams updateParams = (UpdateParams) obj;
            return rg6.d(this.name, updateParams.name) && rg6.d(this.untrustedMetadata, updateParams.untrustedMetadata) && rg6.d(this.mfaEnrolled, updateParams.mfaEnrolled) && rg6.d(this.mfaPhoneNumber, updateParams.mfaPhoneNumber) && this.defaultMfaMethod == updateParams.defaultMfaMethod;
        }

        public final MfaMethod getDefaultMfaMethod() {
            return this.defaultMfaMethod;
        }

        public final Boolean getMfaEnrolled() {
            return this.mfaEnrolled;
        }

        public final String getMfaPhoneNumber() {
            return this.mfaPhoneNumber;
        }

        public final String getName() {
            return this.name;
        }

        public final Map<String, Object> getUntrustedMetadata() {
            return this.untrustedMetadata;
        }

        public int hashCode() {
            String str = this.name;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Map<String, Object> map = this.untrustedMetadata;
            int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
            Boolean bool = this.mfaEnrolled;
            int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
            String str2 = this.mfaPhoneNumber;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            MfaMethod mfaMethod = this.defaultMfaMethod;
            return iHashCode4 + (mfaMethod != null ? mfaMethod.hashCode() : 0);
        }

        public String toString() {
            return "UpdateParams(name=" + this.name + ", untrustedMetadata=" + this.untrustedMetadata + ", mfaEnrolled=" + this.mfaEnrolled + ", mfaPhoneNumber=" + this.mfaPhoneNumber + ", defaultMfaMethod=" + this.defaultMfaMethod + ")";
        }

        public UpdateParams(String str) {
            this(str, null, null, null, null, 30, null);
        }

        public UpdateParams(String str, Map<String, ? extends Object> map) {
            this(str, map, null, null, null, 28, null);
        }

        public UpdateParams(String str, Map<String, ? extends Object> map, Boolean bool) {
            this(str, map, bool, null, null, 24, null);
        }

        public UpdateParams(String str, Map<String, ? extends Object> map, Boolean bool, String str2) {
            this(str, map, bool, str2, null, 16, null);
        }

        public UpdateParams(String str, Map<String, ? extends Object> map, Boolean bool, String str2, MfaMethod mfaMethod) {
            this.name = str;
            this.untrustedMetadata = map;
            this.mfaEnrolled = bool;
            this.mfaPhoneNumber = str2;
            this.defaultMfaMethod = mfaMethod;
        }

        public UpdateParams() {
            this(null, null, null, null, null, 31, null);
        }
    }
}
