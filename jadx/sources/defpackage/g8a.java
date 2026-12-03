package defpackage;

import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.datatransport.TransportRegistrar;
import com.pickle.client.secure.SecureBridgeError;
import com.stytch.sdk.common.smsRetriever.StytchSMSRetrieverImpl;
import io.jsonwebtoken.security.WeakKeyException;
import java.util.NoSuchElementException;
import kotlinx.serialization.UnknownFieldException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g8a implements md3, dib, OnFailureListener, OnCanceledListener, OnCompleteListener, q23, lw4 {
    public final /* synthetic */ int a;

    public /* synthetic */ g8a(gkc gkcVar) {
        this.a = 22;
    }

    public static /* synthetic */ void b() {
        throw new IllegalArgumentException();
    }

    public static void e(int i) {
        throw new UnknownFieldException(oe9.j(i, "An unknown field for index "));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void f(int i, int i2) {
        throw new ArrayIndexOutOfBoundsException("Failed writing " + ((char) i) + ((Object) " at index ") + i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void g(int i, long j) {
        throw new ArrayIndexOutOfBoundsException("Failed writing " + ((char) i) + ((Object) " at index ") + j);
    }

    public static /* synthetic */ void h(long j) {
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + j);
    }

    public static /* synthetic */ void i(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, int i2, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12) {
        throw new WeakKeyException("The " + obj + obj2 + i + ((Object) " bits which is not secure enough for the ") + obj3 + obj4 + obj5 + ((Object) " MUST have a size >= ") + i2 + obj6 + obj7 + obj8 + obj9 + obj10 + obj11 + obj12);
    }

    public static /* synthetic */ void j(String str) {
        throw new NoSuchElementException(str);
    }

    public static /* synthetic */ void k(String str, Object obj, Object obj2) {
        throw new IllegalArgumentException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void l(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException((str + obj + obj2 + obj3 + obj4).toString());
    }

    public static /* synthetic */ void m(String str, String str2) throws SecureBridgeError {
        throw new SecureBridgeError(str, str2);
    }

    public static /* synthetic */ void o(StringBuilder sb, Object obj, Object obj2) {
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void p() {
        throw new IllegalStateException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void q(int i, int i2) {
        throw new ArrayIndexOutOfBoundsException("Failed writing " + ((char) i) + ((Object) " at index ") + i2);
    }

    public static /* synthetic */ void r(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static /* synthetic */ void s(String str, Object obj, Object obj2) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void t() {
        throw new NoSuchElementException();
    }

    @Override // defpackage.dib
    public boolean a() {
        return false;
    }

    @Override // defpackage.md3
    public void accept(Object obj) {
        ((w8a) obj).b.getClass();
    }

    @Override // defpackage.lw4
    public iw4[] c() {
        l8c l8cVar = new l8c(0L);
        f45 f45Var = b66.b;
        return new iw4[]{new pec(1, qrb.T, l8cVar, new wn1(up9.e))};
    }

    @Override // defpackage.q23
    public Object n(v7 v7Var) {
        switch (this.a) {
            case 17:
                return TransportRegistrar.lambda$getComponents$0(v7Var);
            case 18:
                return TransportRegistrar.lambda$getComponents$1(v7Var);
            default:
                return TransportRegistrar.lambda$getComponents$2(v7Var);
        }
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public void onCanceled() {
        StytchSMSRetrieverImpl.start$lambda$4();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        StytchSMSRetrieverImpl.start$lambda$5(task);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        StytchSMSRetrieverImpl.start$lambda$3(exc);
    }

    public /* synthetic */ g8a(int i) {
        this.a = i;
    }
}
