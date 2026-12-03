package com.stytch.sdk.consumer.userManagement;

import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.common.network.models.NameData;
import com.stytch.sdk.consumer.network.models.DeleteAuthenticationFactorData;
import com.stytch.sdk.consumer.network.models.UpdateUserResponseData;
import com.stytch.sdk.consumer.network.models.UserData;
import com.stytch.sdk.consumer.network.models.UserSearchResponseData;
import defpackage.jf3;
import defpackage.oe9;
import defpackage.rg6;
import defpackage.zkb;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface UserManagement {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class SearchParams {
        public static final int $stable = 0;
        private final String email;

        public SearchParams(String str) {
            str.getClass();
            this.email = str;
        }

        public static /* synthetic */ SearchParams copy$default(SearchParams searchParams, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = searchParams.email;
            }
            return searchParams.copy(str);
        }

        public final String component1() {
            return this.email;
        }

        public final SearchParams copy(String str) {
            str.getClass();
            return new SearchParams(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SearchParams) && rg6.d(this.email, ((SearchParams) obj).email);
        }

        public final String getEmail() {
            return this.email;
        }

        public int hashCode() {
            return this.email.hashCode();
        }

        public String toString() {
            return oe9.m("SearchParams(email=", this.email, ")");
        }
    }

    Object deleteFactor(UserAuthenticationFactor userAuthenticationFactor, jf3<? super StytchResult<DeleteAuthenticationFactorData>> jf3Var);

    void deleteFactor(UserAuthenticationFactor userAuthenticationFactor, Function1 function1);

    CompletableFuture<StytchResult<DeleteAuthenticationFactorData>> deleteFactorCompletable(UserAuthenticationFactor userAuthenticationFactor);

    zkb getOnChange();

    UserData getSyncUser();

    Object getUser(jf3<? super StytchResult<UserData>> jf3Var);

    void getUser(Function1 function1);

    CompletableFuture<StytchResult<UserData>> getUserCompletable();

    void onChange(Function1 function1);

    Object search(SearchParams searchParams, jf3<? super StytchResult<UserSearchResponseData>> jf3Var);

    void search(SearchParams searchParams, Function1 function1);

    CompletableFuture<StytchResult<UserSearchResponseData>> searchCompletable(SearchParams searchParams);

    Object update(UpdateParams updateParams, jf3<? super StytchResult<UpdateUserResponseData>> jf3Var);

    void update(UpdateParams updateParams, Function1 function1);

    CompletableFuture<StytchResult<UpdateUserResponseData>> updateCompletable(UpdateParams updateParams);

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class UpdateParams {
        public static final int $stable = 8;
        private final NameData name;
        private final Map<String, Object> untrustedMetadata;

        public /* synthetic */ UpdateParams(NameData nameData, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : nameData, (i & 2) != 0 ? null : map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UpdateParams copy$default(UpdateParams updateParams, NameData nameData, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                nameData = updateParams.name;
            }
            if ((i & 2) != 0) {
                map = updateParams.untrustedMetadata;
            }
            return updateParams.copy(nameData, map);
        }

        public final NameData component1() {
            return this.name;
        }

        public final Map<String, Object> component2() {
            return this.untrustedMetadata;
        }

        public final UpdateParams copy(NameData nameData, Map<String, ? extends Object> map) {
            return new UpdateParams(nameData, map);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdateParams)) {
                return false;
            }
            UpdateParams updateParams = (UpdateParams) obj;
            return rg6.d(this.name, updateParams.name) && rg6.d(this.untrustedMetadata, updateParams.untrustedMetadata);
        }

        public final NameData getName() {
            return this.name;
        }

        public final Map<String, Object> getUntrustedMetadata() {
            return this.untrustedMetadata;
        }

        public int hashCode() {
            NameData nameData = this.name;
            int iHashCode = (nameData == null ? 0 : nameData.hashCode()) * 31;
            Map<String, Object> map = this.untrustedMetadata;
            return iHashCode + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "UpdateParams(name=" + this.name + ", untrustedMetadata=" + this.untrustedMetadata + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public UpdateParams(NameData nameData) {
            this(nameData, null, 2, 0 == true ? 1 : 0);
        }

        public UpdateParams(NameData nameData, Map<String, ? extends Object> map) {
            this.name = nameData;
            this.untrustedMetadata = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public UpdateParams() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
    }
}
