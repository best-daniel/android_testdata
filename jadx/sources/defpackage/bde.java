package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bde {
    public static final t1e g = new t1e("io.grpc.internal.ManagedChannelServiceConfig.MethodInfo", 0, null);
    public final Long a;
    public final Boolean b;
    public final Integer c;
    public final Integer d;
    public final mfe e;
    public final bbe f;

    public bde(Map map, boolean z) {
        long j;
        boolean z2;
        mfe mfeVar;
        bbe bbeVar;
        this.a = zof.Z("timeout", map);
        this.b = zof.a0("waitForReady", map);
        Integer numX = zof.X("maxResponseMessageBytes", map);
        this.c = numX;
        if (numX != null) {
            crf.h(numX.intValue() >= 0, "maxInboundMessageSize %s exceeds bounds", numX);
        }
        Integer numX2 = zof.X("maxRequestMessageBytes", map);
        this.d = numX2;
        if (numX2 != null) {
            crf.h(numX2.intValue() >= 0, "maxOutboundMessageSize %s exceeds bounds", numX2);
        }
        Map mapV = z ? zof.V("retryPolicy", map) : null;
        if (mapV == null) {
            j = 0;
            mfeVar = null;
            z2 = true;
        } else {
            Integer numX3 = zof.X("maxAttempts", mapV);
            crf.l(numX3, "maxAttempts cannot be empty");
            int iIntValue = numX3.intValue();
            crf.d("maxAttempts must be greater than 1: %s", iIntValue, iIntValue >= 2);
            int iMin = Math.min(iIntValue, 5);
            Long lZ = zof.Z("initialBackoff", mapV);
            crf.l(lZ, "initialBackoff cannot be empty");
            long jLongValue = lZ.longValue();
            crf.b(jLongValue, "initialBackoffNanos must be greater than 0: %s", jLongValue > 0);
            Long lZ2 = zof.Z("maxBackoff", mapV);
            crf.l(lZ2, "maxBackoff cannot be empty");
            long jLongValue2 = lZ2.longValue();
            j = 0;
            z2 = true;
            crf.b(jLongValue2, "maxBackoff must be greater than 0: %s", jLongValue2 > 0);
            Double dW = zof.W("backoffMultiplier", mapV);
            crf.l(dW, "backoffMultiplier cannot be empty");
            double dDoubleValue = dW.doubleValue();
            crf.h(dDoubleValue > 0.0d, "backoffMultiplier must be greater than 0: %s", dW);
            Long lZ3 = zof.Z("perAttemptRecvTimeout", mapV);
            crf.h(lZ3 == null || lZ3.longValue() >= 0, "perAttemptRecvTimeout cannot be negative: %s", lZ3);
            Set setA = wfe.a("retryableStatusCodes", mapV);
            wjf.H(setA != null, "%s is required in retry policy", "retryableStatusCodes");
            wjf.H(!setA.contains(c7e.OK), "%s must not contain OK", "retryableStatusCodes");
            crf.c("retryableStatusCodes cannot be empty without perAttemptRecvTimeout", (lZ3 == null && setA.isEmpty()) ? false : true);
            mfeVar = new mfe(iMin, jLongValue, jLongValue2, dDoubleValue, lZ3, setA);
        }
        this.e = mfeVar;
        Map mapV2 = z ? zof.V("hedgingPolicy", map) : null;
        if (mapV2 == null) {
            bbeVar = null;
        } else {
            Integer numX4 = zof.X("maxAttempts", mapV2);
            crf.l(numX4, "maxAttempts cannot be empty");
            int iIntValue2 = numX4.intValue();
            crf.d("maxAttempts must be greater than 1: %s", iIntValue2, iIntValue2 >= 2 ? z2 : false);
            int iMin2 = Math.min(iIntValue2, 5);
            Long lZ4 = zof.Z("hedgingDelay", mapV2);
            crf.l(lZ4, "hedgingDelay cannot be empty");
            long jLongValue3 = lZ4.longValue();
            crf.b(jLongValue3, "hedgingDelay must not be negative: %s", jLongValue3 >= j ? z2 : false);
            Set setA2 = wfe.a("nonFatalStatusCodes", mapV2);
            if (setA2 == null) {
                setA2 = Collections.unmodifiableSet(EnumSet.noneOf(c7e.class));
            } else {
                wjf.H(!setA2.contains(c7e.OK), "%s must not contain OK", "nonFatalStatusCodes");
            }
            bbeVar = new bbe(iMin2, jLongValue3, setA2);
        }
        this.f = bbeVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bde)) {
            return false;
        }
        bde bdeVar = (bde) obj;
        return jmf.a(this.a, bdeVar.a) && jmf.a(this.b, bdeVar.b) && jmf.a(this.c, bdeVar.c) && jmf.a(this.d, bdeVar.d) && jmf.a(this.e, bdeVar.e) && jmf.a(this.f, bdeVar.f);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f});
    }

    public final String toString() {
        m30 m30VarG = fjf.g(this);
        m30VarG.f(this.a, "timeoutNanos");
        m30VarG.f(this.b, "waitForReady");
        m30VarG.f(this.c, "maxInboundMessageSize");
        m30VarG.f(this.d, "maxOutboundMessageSize");
        m30VarG.f(this.e, "retryPolicy");
        m30VarG.f(this.f, "hedgingPolicy");
        return m30VarG.toString();
    }
}
