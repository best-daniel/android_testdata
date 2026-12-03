package defpackage;

import android.graphics.Bitmap;
import android.webkit.WebResourceResponse;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.io.ByteArrayInputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hud {
    /* JADX WARN: Failed to calculate best type for var: r10v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v1 ??, new type: qc5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v1 ??, new type: qc5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v2 ??, new type: qc5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v4 ??, new type: qc5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v6 ??, new type: qc5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v4 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v19 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v8 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r2v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v13 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r2v60 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v60 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r2v62 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v62 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r38v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r38v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r38v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r38v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r38v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r38v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v12 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v18 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v21 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v26 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v26 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v5 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r55v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r55v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v14 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v10 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r55v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r55v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v4 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static final void a(defpackage.yx1 r42, boolean r43, defpackage.g9c r44, double r45, java.lang.String r47, defpackage.id0 r48, kotlin.jvm.functions.Function1 r49, defpackage.ol5 r50, defpackage.y28 r51, kotlin.jvm.functions.Function1 r52, defpackage.ma5 r53, androidx.compose.runtime.Composer r54, int r55) {
        /*
            Method dump skipped, instruction units count: 1024
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hud.a(yx1, boolean, g9c, double, java.lang.String, id0, kotlin.jvm.functions.Function1, ol5, y28, kotlin.jvm.functions.Function1, ma5, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:105:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:109:0x025f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0263  */
    /* JADX WARN: Code duplicated, block: B:113:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:115:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:118:0x031d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0321  */
    /* JADX WARN: Code duplicated, block: B:121:0x0367  */
    /* JADX WARN: Code duplicated, block: B:124:0x0372  */
    /* JADX WARN: Code duplicated, block: B:126:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x01e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:? A[LOOP:0: B:99:0x01b7->B:128:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:86:0x0108  */
    /* JADX WARN: Code duplicated, block: B:89:0x017d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0181  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:95:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [androidx.compose.runtime.Composer, qc5] */
    /* JADX WARN: Type inference failed for: r10v2, types: [qc5] */
    /* JADX WARN: Type inference failed for: r10v5, types: [qc5] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v8, types: [int] */
    /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v7, types: [w50] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void b(final yy1 yy1Var, final id0 id0Var, g9c g9cVar, final double d, final String str, final y28 y28Var, az1 az1Var, final ma5 ma5Var, Composer composer, final int i, final int i2) {
        int i3;
        az1 az1Var2;
        ma5 ma5Var2;
        int i4;
        boolean z;
        g9c g9cVar2;
        final az1 az1Var3;
        ?? r10;
        sm9 sm9VarU;
        az1 az1Var4;
        String str2;
        zy1 zy1Var;
        uc2 uc2Var;
        r08 r08Var;
        boolean zI;
        Object objS;
        f63 f63Var;
        boolean z2;
        String str3;
        ?? r15;
        r08 r08Var2;
        f63 f63Var2;
        ?? r16;
        List list;
        Iterator it;
        int i5;
        ma5Var.getClass();
        ?? r11 = (qc5) composer;
        r11.g0(-1180663129);
        if ((i & 6) == 0) {
            i3 = (r11.i(yy1Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? r11.g(id0Var) : r11.i(id0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= r11.i(g9cVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= r11.c(d) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= r11.g(str) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= r11.i(y28Var) ? 131072 : 65536;
        }
        int i6 = i2 & 64;
        if (i6 == 0) {
            if ((1572864 & i) == 0) {
                az1Var2 = az1Var;
                i3 |= r11.g(az1Var2) ? 1048576 : 524288;
            }
            if ((12582912 & i) == 0) {
                ma5Var2 = ma5Var;
                if (r11.i(ma5Var2)) {
                    i5 = 8388608;
                } else {
                    i5 = 4194304;
                }
                i3 |= i5;
            } else {
                ma5Var2 = ma5Var;
            }
            i4 = i3;
            if ((i4 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (r11.V(i4 & 1, z)) {
                if (i6 != 0) {
                    az1Var4 = az1.d;
                } else {
                    az1Var4 = az1Var2;
                }
                long jE = e72.E(g9cVar, "textPrimary", qv2.b, azc.a());
                str2 = yy1Var.d;
                zy1Var = (zy1) jv2.P(k(yy1Var, id0Var));
                if (zy1Var != null) {
                    uc2Var = zy1Var.b;
                } else {
                    uc2Var = null;
                }
                r08Var = r08.b;
                Modifier modifierD = m8b.d(r08Var, 1.0f);
                zI = r11.i(yy1Var);
                objS = r11.S();
                if (zI || objS == s43.a) {
                    objS = new zx1(yy1Var, 2);
                    r11.o0(objS);
                }
                Modifier modifierH = m8b.h(xbf.j(mx1.B(sta.b(modifierD, false, (Function1) objS), (r28) y28Var.a.get("press-dim"), null, false, null, null, ma5Var2, r11, 30), 0.0f, (float) az1Var4.c, 1), 45.0f, 0.0f, 2);
                z1a z1aVarA = y1a.a(new z30(12.0f, true, new oq3(14)), mm5.y1, r11, 54);
                int iHashCode = Long.hashCode(r11.T);
                gx8 gx8VarM = r11.m();
                Modifier modifierF = gjf.f(r11, modifierH);
                m43.r.getClass();
                f63Var = l43.b;
                r11.i0();
                if (r11.S) {
                    r11.l(f63Var);
                } else {
                    r11.r0();
                }
                bjf.j(l43.f, r11, z1aVarA);
                bjf.j(l43.e, r11, gx8VarM);
                bjf.j(l43.g, r11, Integer.valueOf(iHashCode));
                bjf.i(r11, l43.h);
                bjf.j(l43.d, r11, modifierF);
                if (uc2Var == null) {
                    if (id0Var.a) {
                        list = yy1Var.e;
                        if (!list.isEmpty()) {
                            it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z2 = false;
                                    if (!sob.z(((z52) it.next()).b, "://", false)) {
                                    }
                                }
                            }
                        }
                    }
                    r15 = 0;
                    r11.e0(-1609167529);
                    r11.q(false);
                    g9cVar2 = g9cVar;
                    str3 = str2;
                    r08Var2 = r08Var;
                    bx6 bx6Var = new bx6(1.0f, true);
                    iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, r11, r15);
                    int iHashCode2 = Long.hashCode(r11.T);
                    gx8 gx8VarM2 = r11.m();
                    Modifier modifierF2 = gjf.f(r11, bx6Var);
                    m43.r.getClass();
                    f63Var2 = l43.b;
                    r11.i0();
                    if (r11.S) {
                        r11.l(f63Var2);
                    } else {
                        r11.r0();
                    }
                    nr nrVar = l43.f;
                    bjf.j(nrVar, r11, iw2VarA);
                    nr nrVar2 = l43.e;
                    bjf.j(nrVar2, r11, gx8VarM2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    nr nrVar3 = l43.g;
                    bjf.j(nrVar3, r11, numValueOf);
                    e43 e43Var = l43.h;
                    bjf.i(r11, e43Var);
                    nr nrVar4 = l43.d;
                    bjf.j(nrVar4, r11, modifierF2);
                    r16 = r15;
                    e(yy1Var.b, yy1Var.c, az1Var4.a * d, az1Var4.b * d, w65.c, jE, str, 1, null, r11, ((i4 << 6) & 3670016) | 12607488, 256);
                    if (str3 != null) {
                        r11.e0(491541182);
                        i1f.a(r11, m8b.f(r08Var2, 4.0f));
                        d(str3, d * 13.0d, d * 17.0d, e72.E(g9cVar2, "textSecondary", qv2.c(0.5f, qv2.b), azc.a()), str, 2, null, r11, (i4 & 57344) | 196608);
                        r11.q(r16);
                    } else {
                        r11.e0(491974593);
                        r11.q(r16);
                    }
                    r11.q(true);
                    Modifier modifierL = m8b.l(r08Var2, 20.0f);
                    js7 js7VarC = my0.c(mm5.e, r16);
                    int iHashCode3 = Long.hashCode(r11.T);
                    gx8 gx8VarM3 = r11.m();
                    Modifier modifierF3 = gjf.f(r11, modifierL);
                    r11.i0();
                    if (r11.S) {
                        r11.l(f63Var2);
                    } else {
                        r11.r0();
                    }
                    bjf.j(nrVar, r11, js7VarC);
                    bjf.j(nrVar2, r11, gx8VarM3);
                    ih1.o(iHashCode3, r11, nrVar3, r11, e43Var);
                    bjf.j(nrVar4, r11, modifierF3);
                    w50.a.a("log-icon-chevron-right", m8b.l(r08Var2, 16.0f), new qv2(e72.E(g9cVar2, "textTertiary", qv2.c(0.3f, qv2.b), azc.a())), null, null, r11, 196662, 24);
                    ?? r12 = r11;
                    r12.q(true);
                    r12.q(true);
                    az1Var3 = az1Var4;
                    r10 = r12;
                } else {
                    z2 = false;
                }
                r11.e0(-1609679742);
                str3 = str2;
                r08Var2 = r08Var;
                c(uc2Var, id0Var, 64.0d, 22.0d, g9cVar, dmd.b(acf.a(m8b.l(r08Var, 64.0f), q1a.b(12.0f)), e72.E(g9cVar, "surfaceFillSoft", qv2.c(0.05f, qv2.b), azc.a()), cjf.a), r11, (i4 & 112) | 3520 | ((i4 << 6) & 57344));
                g9cVar2 = g9cVar;
                r11.q(z2);
                r15 = z2;
                bx6 bx6Var2 = new bx6(1.0f, true);
                iw2 iw2VarA2 = hw2.a(kjd.c, mm5.A1, r11, r15);
                int iHashCode4 = Long.hashCode(r11.T);
                gx8 gx8VarM4 = r11.m();
                Modifier modifierF4 = gjf.f(r11, bx6Var2);
                m43.r.getClass();
                f63Var2 = l43.b;
                r11.i0();
                if (r11.S) {
                    r11.l(f63Var2);
                } else {
                    r11.r0();
                }
                nr nrVar5 = l43.f;
                bjf.j(nrVar5, r11, iw2VarA2);
                nr nrVar6 = l43.e;
                bjf.j(nrVar6, r11, gx8VarM4);
                Integer numValueOf2 = Integer.valueOf(iHashCode4);
                nr nrVar7 = l43.g;
                bjf.j(nrVar7, r11, numValueOf2);
                e43 e43Var2 = l43.h;
                bjf.i(r11, e43Var2);
                nr nrVar8 = l43.d;
                bjf.j(nrVar8, r11, modifierF4);
                r16 = r15;
                e(yy1Var.b, yy1Var.c, az1Var4.a * d, az1Var4.b * d, w65.c, jE, str, 1, null, r11, ((i4 << 6) & 3670016) | 12607488, 256);
                if (str3 != null) {
                    r11.e0(491541182);
                    i1f.a(r11, m8b.f(r08Var2, 4.0f));
                    d(str3, d * 13.0d, d * 17.0d, e72.E(g9cVar2, "textSecondary", qv2.c(0.5f, qv2.b), azc.a()), str, 2, null, r11, (i4 & 57344) | 196608);
                    r11.q(r16);
                } else {
                    r11.e0(491974593);
                    r11.q(r16);
                }
                r11.q(true);
                Modifier modifierL2 = m8b.l(r08Var2, 20.0f);
                js7 js7VarC2 = my0.c(mm5.e, r16);
                int iHashCode5 = Long.hashCode(r11.T);
                gx8 gx8VarM5 = r11.m();
                Modifier modifierF5 = gjf.f(r11, modifierL2);
                r11.i0();
                if (r11.S) {
                    r11.l(f63Var2);
                } else {
                    r11.r0();
                }
                bjf.j(nrVar5, r11, js7VarC2);
                bjf.j(nrVar6, r11, gx8VarM5);
                ih1.o(iHashCode5, r11, nrVar7, r11, e43Var2);
                bjf.j(nrVar8, r11, modifierF5);
                w50.a.a("log-icon-chevron-right", m8b.l(r08Var2, 16.0f), new qv2(e72.E(g9cVar2, "textTertiary", qv2.c(0.3f, qv2.b), azc.a())), null, null, r11, 196662, 24);
                ?? r13 = r11;
                r13.q(true);
                r13.q(true);
                az1Var3 = az1Var4;
                r10 = r13;
            } else {
                g9cVar2 = g9cVar;
                r11.Y();
                az1Var3 = az1Var2;
                r10 = r11;
            }
            sm9VarU = r10.u();
            if (sm9VarU != null) {
                final g9c g9cVar3 = g9cVar2;
                sm9VarU.d = new bb5() { // from class: ty1
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        hud.b(yy1Var, id0Var, g9cVar3, d, str, y28Var, az1Var3, ma5Var, (Composer) obj, bc3.h(i | 1), i2);
                        return iic.a;
                    }
                };
            }
        }
        i3 |= 1572864;
        az1Var2 = az1Var;
        if ((12582912 & i) == 0) {
            ma5Var2 = ma5Var;
            if (r11.i(ma5Var2)) {
                i5 = 8388608;
            } else {
                i5 = 4194304;
            }
            i3 |= i5;
        } else {
            ma5Var2 = ma5Var;
        }
        i4 = i3;
        if ((i4 & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (r11.V(i4 & 1, z)) {
            if (i6 != 0) {
                az1Var4 = az1.d;
            } else {
                az1Var4 = az1Var2;
            }
            long jE2 = e72.E(g9cVar, "textPrimary", qv2.b, azc.a());
            str2 = yy1Var.d;
            zy1Var = (zy1) jv2.P(k(yy1Var, id0Var));
            if (zy1Var != null) {
                uc2Var = zy1Var.b;
            } else {
                uc2Var = null;
            }
            r08Var = r08.b;
            Modifier modifierD2 = m8b.d(r08Var, 1.0f);
            zI = r11.i(yy1Var);
            objS = r11.S();
            if (zI) {
                objS = new zx1(yy1Var, 2);
                r11.o0(objS);
            } else {
                objS = new zx1(yy1Var, 2);
                r11.o0(objS);
            }
            Modifier modifierH2 = m8b.h(xbf.j(mx1.B(sta.b(modifierD2, false, (Function1) objS), (r28) y28Var.a.get("press-dim"), null, false, null, null, ma5Var2, r11, 30), 0.0f, (float) az1Var4.c, 1), 45.0f, 0.0f, 2);
            z1a z1aVarA2 = y1a.a(new z30(12.0f, true, new oq3(14)), mm5.y1, r11, 54);
            int iHashCode6 = Long.hashCode(r11.T);
            gx8 gx8VarM6 = r11.m();
            Modifier modifierF6 = gjf.f(r11, modifierH2);
            m43.r.getClass();
            f63Var = l43.b;
            r11.i0();
            if (r11.S) {
                r11.l(f63Var);
            } else {
                r11.r0();
            }
            bjf.j(l43.f, r11, z1aVarA2);
            bjf.j(l43.e, r11, gx8VarM6);
            bjf.j(l43.g, r11, Integer.valueOf(iHashCode6));
            bjf.i(r11, l43.h);
            bjf.j(l43.d, r11, modifierF6);
            if (uc2Var == null) {
                if (id0Var.a) {
                    list = yy1Var.e;
                    if (!list.isEmpty()) {
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                z2 = false;
                                if (!sob.z(((z52) it.next()).b, "://", false)) {
                                }
                            }
                        }
                    }
                }
                r15 = 0;
                r11.e0(-1609167529);
                r11.q(false);
                g9cVar2 = g9cVar;
                str3 = str2;
                r08Var2 = r08Var;
                bx6 bx6Var3 = new bx6(1.0f, true);
                iw2 iw2VarA3 = hw2.a(kjd.c, mm5.A1, r11, r15);
                int iHashCode7 = Long.hashCode(r11.T);
                gx8 gx8VarM7 = r11.m();
                Modifier modifierF7 = gjf.f(r11, bx6Var3);
                m43.r.getClass();
                f63Var2 = l43.b;
                r11.i0();
                if (r11.S) {
                    r11.l(f63Var2);
                } else {
                    r11.r0();
                }
                nr nrVar9 = l43.f;
                bjf.j(nrVar9, r11, iw2VarA3);
                nr nrVar10 = l43.e;
                bjf.j(nrVar10, r11, gx8VarM7);
                Integer numValueOf3 = Integer.valueOf(iHashCode7);
                nr nrVar11 = l43.g;
                bjf.j(nrVar11, r11, numValueOf3);
                e43 e43Var3 = l43.h;
                bjf.i(r11, e43Var3);
                nr nrVar12 = l43.d;
                bjf.j(nrVar12, r11, modifierF7);
                r16 = r15;
                e(yy1Var.b, yy1Var.c, az1Var4.a * d, az1Var4.b * d, w65.c, jE2, str, 1, null, r11, ((i4 << 6) & 3670016) | 12607488, 256);
                if (str3 != null) {
                    r11.e0(491541182);
                    i1f.a(r11, m8b.f(r08Var2, 4.0f));
                    d(str3, d * 13.0d, d * 17.0d, e72.E(g9cVar2, "textSecondary", qv2.c(0.5f, qv2.b), azc.a()), str, 2, null, r11, (i4 & 57344) | 196608);
                    r11.q(r16);
                } else {
                    r11.e0(491974593);
                    r11.q(r16);
                }
                r11.q(true);
                Modifier modifierL3 = m8b.l(r08Var2, 20.0f);
                js7 js7VarC3 = my0.c(mm5.e, r16);
                int iHashCode8 = Long.hashCode(r11.T);
                gx8 gx8VarM8 = r11.m();
                Modifier modifierF8 = gjf.f(r11, modifierL3);
                r11.i0();
                if (r11.S) {
                    r11.l(f63Var2);
                } else {
                    r11.r0();
                }
                bjf.j(nrVar9, r11, js7VarC3);
                bjf.j(nrVar10, r11, gx8VarM8);
                ih1.o(iHashCode8, r11, nrVar11, r11, e43Var3);
                bjf.j(nrVar12, r11, modifierF8);
                w50.a.a("log-icon-chevron-right", m8b.l(r08Var2, 16.0f), new qv2(e72.E(g9cVar2, "textTertiary", qv2.c(0.3f, qv2.b), azc.a())), null, null, r11, 196662, 24);
                ?? r14 = r11;
                r14.q(true);
                r14.q(true);
                az1Var3 = az1Var4;
                r10 = r14;
            } else {
                z2 = false;
            }
            r11.e0(-1609679742);
            str3 = str2;
            r08Var2 = r08Var;
            c(uc2Var, id0Var, 64.0d, 22.0d, g9cVar, dmd.b(acf.a(m8b.l(r08Var, 64.0f), q1a.b(12.0f)), e72.E(g9cVar, "surfaceFillSoft", qv2.c(0.05f, qv2.b), azc.a()), cjf.a), r11, (i4 & 112) | 3520 | ((i4 << 6) & 57344));
            g9cVar2 = g9cVar;
            r11.q(z2);
            r15 = z2;
            bx6 bx6Var4 = new bx6(1.0f, true);
            iw2 iw2VarA4 = hw2.a(kjd.c, mm5.A1, r11, r15);
            int iHashCode9 = Long.hashCode(r11.T);
            gx8 gx8VarM9 = r11.m();
            Modifier modifierF9 = gjf.f(r11, bx6Var4);
            m43.r.getClass();
            f63Var2 = l43.b;
            r11.i0();
            if (r11.S) {
                r11.l(f63Var2);
            } else {
                r11.r0();
            }
            nr nrVar13 = l43.f;
            bjf.j(nrVar13, r11, iw2VarA4);
            nr nrVar14 = l43.e;
            bjf.j(nrVar14, r11, gx8VarM9);
            Integer numValueOf4 = Integer.valueOf(iHashCode9);
            nr nrVar15 = l43.g;
            bjf.j(nrVar15, r11, numValueOf4);
            e43 e43Var4 = l43.h;
            bjf.i(r11, e43Var4);
            nr nrVar16 = l43.d;
            bjf.j(nrVar16, r11, modifierF9);
            r16 = r15;
            e(yy1Var.b, yy1Var.c, az1Var4.a * d, az1Var4.b * d, w65.c, jE2, str, 1, null, r11, ((i4 << 6) & 3670016) | 12607488, 256);
            if (str3 != null) {
                r11.e0(491541182);
                i1f.a(r11, m8b.f(r08Var2, 4.0f));
                d(str3, d * 13.0d, d * 17.0d, e72.E(g9cVar2, "textSecondary", qv2.c(0.5f, qv2.b), azc.a()), str, 2, null, r11, (i4 & 57344) | 196608);
                r11.q(r16);
            } else {
                r11.e0(491974593);
                r11.q(r16);
            }
            r11.q(true);
            Modifier modifierL4 = m8b.l(r08Var2, 20.0f);
            js7 js7VarC4 = my0.c(mm5.e, r16);
            int iHashCode10 = Long.hashCode(r11.T);
            gx8 gx8VarM10 = r11.m();
            Modifier modifierF10 = gjf.f(r11, modifierL4);
            r11.i0();
            if (r11.S) {
                r11.l(f63Var2);
            } else {
                r11.r0();
            }
            bjf.j(nrVar13, r11, js7VarC4);
            bjf.j(nrVar14, r11, gx8VarM10);
            ih1.o(iHashCode10, r11, nrVar15, r11, e43Var4);
            bjf.j(nrVar16, r11, modifierF10);
            w50.a.a("log-icon-chevron-right", m8b.l(r08Var2, 16.0f), new qv2(e72.E(g9cVar2, "textTertiary", qv2.c(0.3f, qv2.b), azc.a())), null, null, r11, 196662, 24);
            ?? r17 = r11;
            r17.q(true);
            r17.q(true);
            az1Var3 = az1Var4;
            r10 = r17;
        } else {
            g9cVar2 = g9cVar;
            r11.Y();
            az1Var3 = az1Var2;
            r10 = r11;
        }
        sm9VarU = r10.u();
        if (sm9VarU != null) {
            final g9c g9cVar4 = g9cVar2;
            sm9VarU.d = new bb5() { // from class: ty1
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    hud.b(yy1Var, id0Var, g9cVar4, d, str, y28Var, az1Var3, ma5Var, (Composer) obj, bc3.h(i | 1), i2);
                    return iic.a;
                }
            };
        }
    }

    public static final void c(final uc2 uc2Var, final id0 id0Var, final double d, final double d2, final g9c g9cVar, final Modifier modifier, Composer composer, final int i) {
        int i2;
        boolean z;
        yc0 yc0Var;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1180080164);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(uc2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? qc5Var.g(id0Var) : qc5Var.i(id0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.c(d) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var.c(d2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var.i(g9cVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= qc5Var.g(modifier) ? 131072 : 65536;
        }
        if (qc5Var.V(i2 & 1, (74899 & i2) != 74898)) {
            uu1 uu1Var = uc2Var != null ? (uu1) ((a73) id0Var.d).invoke(uc2Var.a, Double.valueOf(((double) ((p24) qc5Var.k(h63.h)).c()) * d)) : null;
            js7 js7VarC = my0.c(mm5.e, false);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifier);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, js7VarC);
            bjf.j(l43.e, qc5Var, gx8VarM);
            bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
            bjf.i(qc5Var, l43.h);
            bjf.j(l43.d, qc5Var, modifierF);
            Bitmap bitmapK = (uc2Var == null || !rg6.d(uu1Var, tu1.a) || (yc0Var = (yc0) id0Var.i) == null) ? null : yc0Var.k(uc2Var);
            boolean z2 = uu1Var instanceof su1;
            uue uueVar = re3.a;
            if (z2) {
                qc5Var.e0(-1614949388);
                z = true;
                xse.b(((su1) uu1Var).a, null, m8b.c, uueVar, null, qc5Var, 25008, 232);
                qc5Var.q(false);
            } else {
                z = true;
                if (bitmapK != null) {
                    qc5Var.e0(-1614945084);
                    xse.b(new fn(bitmapK), null, m8b.c, uueVar, null, qc5Var, 25008, 232);
                    qc5Var.q(false);
                } else if (rg6.d(uu1Var, ru1.a)) {
                    qc5Var.e0(-1614939098);
                    w50.a.c("photo", m8b.l(r08.b, (float) d2), e72.E(g9cVar, "textTertiary", qv2.c(0.3f, qv2.b), azc.a()), qc5Var, 24582);
                    qc5Var.q(false);
                } else {
                    qc5Var.e0(1476693792);
                    qc5Var.q(false);
                }
            }
            qc5Var.q(z);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5() { // from class: vy1
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    hud.c(uc2Var, id0Var, d, d2, g9cVar, modifier, (Composer) obj, bc3.h(i | 1));
                    return iic.a;
                }
            };
        }
    }

    public static final void d(final String str, final double d, final double d2, final long j, final String str2, final int i, Modifier modifier, Composer composer, final int i2) {
        String str3;
        int i3;
        qc5 qc5Var;
        Modifier modifier2;
        String strG;
        qc5 qc5Var2;
        boolean z;
        boolean z2;
        long j2 = j;
        str.getClass();
        qc5 qc5Var3 = (qc5) composer;
        qc5Var3.g0(1121633856);
        if ((i2 & 6) == 0) {
            str3 = str;
            i3 = (qc5Var3.g(str3) ? 4 : 2) | i2;
        } else {
            str3 = str;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= qc5Var3.c(d) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= qc5Var3.c(d2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= qc5Var3.f(j2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= qc5Var3.g(str2) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i3 |= qc5Var3.e(i) ? 131072 : 65536;
        }
        int i4 = i3 | 1572864;
        if (qc5Var3.V(i4 & 1, (599187 & i4) != 599186)) {
            o72 o72VarA = p72.a(str3);
            String str4 = o72VarA.a;
            if (str4 != null) {
                w50 w50Var = w50.a;
                strG = w50.g(str4);
            } else {
                strG = null;
            }
            z1a z1aVarA = y1a.a(new z30(5.0f, true, new oq3(14)), mm5.Z, qc5Var3, 54);
            int iHashCode = Long.hashCode(qc5Var3.T);
            gx8 gx8VarM = qc5Var3.m();
            modifier2 = r08.b;
            Modifier modifierF = gjf.f(qc5Var3, modifier2);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var3.i0();
            if (qc5Var3.S) {
                qc5Var3.l(f63Var);
            } else {
                qc5Var3.r0();
            }
            nr nrVar = l43.f;
            bjf.j(nrVar, qc5Var3, z1aVarA);
            nr nrVar2 = l43.e;
            bjf.j(nrVar2, qc5Var3, gx8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            nr nrVar3 = l43.g;
            bjf.j(nrVar3, qc5Var3, numValueOf);
            e43 e43Var = l43.h;
            bjf.i(qc5Var3, e43Var);
            String str5 = strG;
            nr nrVar4 = l43.d;
            bjf.j(nrVar4, qc5Var3, modifierF);
            if (str5 != null) {
                qc5Var3.e0(-260405568);
                Modifier modifierF2 = m8b.f(modifier2, (float) d2);
                js7 js7VarC = my0.c(mm5.e, false);
                int iHashCode2 = Long.hashCode(qc5Var3.T);
                gx8 gx8VarM2 = qc5Var3.m();
                Modifier modifierF3 = gjf.f(qc5Var3, modifierF2);
                qc5Var3.i0();
                if (qc5Var3.S) {
                    qc5Var3.l(f63Var);
                } else {
                    qc5Var3.r0();
                }
                bjf.j(nrVar, qc5Var3, js7VarC);
                bjf.j(nrVar2, qc5Var3, gx8VarM2);
                ih1.o(iHashCode2, qc5Var3, nrVar3, qc5Var3, e43Var);
                bjf.j(nrVar4, qc5Var3, modifierF3);
                j2 = j;
                z = false;
                w50.a.a(str5, m8b.l(modifier2, (float) d), new qv2(j2), null, null, qc5Var3, ((i4 >> 3) & 896) | 196608, 24);
                qc5Var2 = qc5Var3;
                z2 = true;
                qc5Var2.q(true);
                qc5Var2.q(false);
            } else {
                qc5Var2 = qc5Var3;
                z = false;
                z2 = true;
                qc5Var2.e0(-260215290);
                qc5Var2.q(false);
            }
            kp9 kp9Var = g62.d;
            su suVarH = h(sob.k0(x7f.g(o72VarA.b)).toString(), str2);
            int i5 = i4 >> 3;
            qc5 qc5Var4 = qc5Var2;
            qc5Var = qc5Var4;
            c5c.e(suVarH, new bx6(1.0f, z), 0L, 0L, 0L, null, 0L, 2, false, i, 0, null, null, e72.G(d, w65.b, j2, d2, qc5Var4, (i5 & 14) | 48 | (i5 & 896) | ((i4 << 3) & 7168), 0), qc5Var, 0, (i5 & 57344) | 384, 241660);
            qc5Var.q(z2);
        } else {
            qc5Var = qc5Var3;
            qc5Var.Y();
            modifier2 = modifier;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            final Modifier modifier3 = modifier2;
            sm9VarU.d = new bb5() { // from class: xy1
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    hud.d(str, d, d2, j, str2, i, modifier3, (Composer) obj, bc3.h(i2 | 1));
                    return iic.a;
                }
            };
        }
    }

    public static final void e(final String str, final String str2, final double d, final double d2, final w65 w65Var, final long j, final String str3, int i, Modifier modifier, Composer composer, final int i2, final int i3) {
        int i4;
        final int i5;
        final Modifier modifier2;
        String strG;
        r08 r08Var;
        str2 = str2;
        fs0 fs0Var = mm5.e;
        str2.getClass();
        w65Var.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1182494690);
        if ((i2 & 6) == 0) {
            i4 = (qc5Var.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= qc5Var.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= qc5Var.c(d) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= qc5Var.c(d2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= qc5Var.g(w65Var) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= qc5Var.f(j) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= qc5Var.g(str3) ? 1048576 : 524288;
        }
        int i6 = i3 & 128;
        if (i6 != 0) {
            i4 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            i4 |= qc5Var.e(i) ? 8388608 : 4194304;
        }
        int i7 = i4 | 100663296;
        if (qc5Var.V(i7 & 1, (i7 & 38347923) != 38347922)) {
            int i8 = i6 != 0 ? Integer.MAX_VALUE : i;
            o72 o72VarA = p72.a(str);
            String str4 = o72VarA.a;
            if (str4 != null) {
                w50 w50Var = w50.a;
                strG = w50.g(str4);
            } else {
                strG = null;
            }
            String str5 = str4 == null ? p72.b(o72VarA.b).a : null;
            int i9 = i8;
            int i10 = i7;
            z1a z1aVarA = y1a.a(new z30(5.0f, true, new oq3(14)), mm5.Z, qc5Var, 54);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            r08 r08Var2 = r08.b;
            Modifier modifierF = gjf.f(qc5Var, r08Var2);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            nr nrVar = l43.f;
            bjf.j(nrVar, qc5Var, z1aVarA);
            nr nrVar2 = l43.e;
            bjf.j(nrVar2, qc5Var, gx8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            nr nrVar3 = l43.g;
            bjf.j(nrVar3, qc5Var, numValueOf);
            e43 e43Var = l43.h;
            bjf.i(qc5Var, e43Var);
            nr nrVar4 = l43.d;
            bjf.j(nrVar4, qc5Var, modifierF);
            if (strG != null) {
                qc5Var.e0(-49255238);
                Modifier modifierL = m8b.l(r08Var2, (float) d2);
                js7 js7VarC = my0.c(fs0Var, false);
                int iHashCode2 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM2 = qc5Var.m();
                Modifier modifierF2 = gjf.f(qc5Var, modifierL);
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                bjf.j(nrVar, qc5Var, js7VarC);
                bjf.j(nrVar2, qc5Var, gx8VarM2);
                ih1.o(iHashCode2, qc5Var, nrVar3, qc5Var, e43Var);
                bjf.j(nrVar4, qc5Var, modifierF2);
                w50.a.a(strG, m8b.l(r08Var2, (float) (0.8333333333333334d * d2)), new qv2(j), null, null, qc5Var, ((i10 >> 9) & 896) | 196608, 24);
                qc5Var = qc5Var;
                qc5Var.q(true);
                qc5Var.q(false);
                r08Var = r08Var2;
                i10 = i10;
            } else {
                r08Var = r08Var2;
                if (str5 != null) {
                    qc5Var.e0(-49001813);
                    Modifier modifierL2 = m8b.l(r08Var, (float) d2);
                    js7 js7VarC2 = my0.c(fs0Var, false);
                    int iHashCode3 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM3 = qc5Var.m();
                    Modifier modifierF3 = gjf.f(qc5Var, modifierL2);
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    bjf.j(nrVar, qc5Var, js7VarC2);
                    bjf.j(nrVar2, qc5Var, gx8VarM3);
                    ih1.o(iHashCode3, qc5Var, nrVar3, qc5Var, e43Var);
                    bjf.j(nrVar4, qc5Var, modifierF3);
                    c5c.d(str5, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, e72.G(0.7916666666666666d * d2, null, j, 0.0d, qc5Var, (i10 >> 9) & 896, 10), qc5Var, 0, 27648, 106494);
                    qc5Var = qc5Var;
                    qc5Var.q(true);
                    qc5Var.q(false);
                } else {
                    qc5Var.e0(-48766368);
                    qc5Var.q(false);
                }
            }
            int i11 = i10 >> 9;
            qc5 qc5Var2 = qc5Var;
            c5c.e(h(str2, str3), new bx6(1.0f, false), 0L, 0L, 0L, null, 0L, 2, false, i9, 0, null, null, e72.G(d, w65Var, j, d2, qc5Var, ((i10 >> 6) & 14) | (i11 & 112) | (i11 & 896) | (i10 & 7168), 0), qc5Var2, 0, (57344 & i11) | 384, 241660);
            qc5Var = qc5Var2;
            qc5Var.q(true);
            modifier2 = r08Var;
            i5 = i9;
        } else {
            qc5Var.Y();
            i5 = i;
            modifier2 = modifier;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5() { // from class: uy1
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iH = bc3.h(i2 | 1);
                    hud.e(str, str2, d, d2, w65Var, j, str3, i5, modifier2, (Composer) obj, iH, i3);
                    return iic.a;
                }
            };
        }
    }

    public static final void f(z23 z23Var, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1168308589);
        if (qc5Var.V(i & 1, (i & 3) != 2)) {
            j63 j63Var = ip8.a;
            hp8 hp8Var = (hp8) qc5Var.k(j63Var);
            boolean zG = qc5Var.g(hp8Var);
            Object objS = qc5Var.S();
            if (zG || objS == s43.a) {
                objS = hp8Var != null ? new gf8(hp8Var) : null;
                qc5Var.o0(objS);
            }
            jjf.a(j63Var.a((gf8) objS), z23Var, qc5Var, 48);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new kf6(z23Var, i, 12);
        }
    }

    public static l80 g() throws InterruptedException {
        the theVar = l80.h;
        l80 l80Var = ((l80[]) theVar.c)[1];
        if (l80Var == null) {
            long jNanoTime = System.nanoTime();
            l80.k.await(l80.l, TimeUnit.MILLISECONDS);
            if (((l80[]) theVar.c)[1] != null || System.nanoTime() - jNanoTime < l80.m) {
                return null;
            }
            return l80.i;
        }
        long jNanoTime2 = l80Var.g - System.nanoTime();
        if (jNanoTime2 > 0) {
            l80.k.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        theVar.m(l80Var);
        l80Var.e = 2;
        return l80Var;
    }

    public static final su h(String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            return new su(str);
        }
        Set set = v42.a;
        return v42.a(new su(str), str2, azc.a());
    }

    public static final String i(yy1 yy1Var) {
        String string;
        String str = yy1Var.c;
        String str2 = yy1Var.d;
        if (str2 != null) {
            kp9 kp9Var = g62.d;
            string = sob.k0(x7f.g(p72.a(str2).b)).toString();
        } else {
            string = null;
        }
        if (string == null || string.length() == 0) {
            return str;
        }
        return str + ", " + string;
    }

    public static final String j(int i) {
        return i == 1 ? ou6.h.a() : new i30(ih1.g(i, " items"), ih1.g(i, "개 항목"), ih1.g(i, "件"), ih1.g(i, " öğe"), ih1.g(i, "個項目")).a();
    }

    public static final ArrayList k(yy1 yy1Var, id0 id0Var) {
        yy1Var.getClass();
        List<z52> list = yy1Var.e;
        ArrayList arrayList = new ArrayList();
        for (z52 z52Var : list) {
            uc2 uc2VarJ = id0Var.j(z52Var.b);
            zy1 zy1Var = uc2VarJ != null ? new zy1(z52Var, uc2VarJ) : null;
            if (zy1Var != null) {
                arrayList.add(zy1Var);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (hashSet.add(((zy1) obj).b.a)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static String l(String str) {
        return oe9.m("(\"", str, "*\")");
    }

    public static String m(byte[] bArr) {
        bArr.getClass();
        CharsetDecoder charsetDecoderNewDecoder = zq1.a.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        CharsetDecoder charsetDecoderOnUnmappableCharacter = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        CharBuffer charBufferAllocate = CharBuffer.allocate(8192);
        while (true) {
            CoderResult coderResultDecode = charsetDecoderOnUnmappableCharacter.decode(byteBufferWrap, charBufferAllocate, true);
            if (coderResultDecode.isError()) {
                return null;
            }
            if (coderResultDecode.isUnderflow()) {
                while (true) {
                    CoderResult coderResultFlush = charsetDecoderOnUnmappableCharacter.flush(charBufferAllocate);
                    if (coderResultFlush.isError()) {
                        return null;
                    }
                    if (coderResultFlush.isUnderflow()) {
                        return "utf-8";
                    }
                    charBufferAllocate.clear();
                }
            } else {
                charBufferAllocate.clear();
            }
        }
    }

    public static LinkedHashMap n(int i, kq5 kq5Var) {
        LinkedHashMap linkedHashMapF = jq7.f(new lr8("Accept-Ranges", "bytes"), new lr8("X-Content-Type-Options", "nosniff"), new lr8("Cache-Control", "no-store"), new lr8("Access-Control-Allow-Origin", "*"));
        if (kq5Var.equals(jq5.a)) {
            return linkedHashMapF;
        }
        if (kq5Var instanceof hq5) {
            hq5 hq5Var = (hq5) kq5Var;
            StringBuilder sbN = ch0.n("bytes ", hq5Var.a, "-", hq5Var.b, "/");
            sbN.append(i);
            linkedHashMapF.put("Content-Range", sbN.toString());
            return linkedHashMapF;
        }
        if (!kq5Var.equals(iq5.a)) {
            x21.d();
            return null;
        }
        linkedHashMapF.put("Content-Range", "bytes */" + i);
        return linkedHashMapF;
    }

    public static void o(l80 l80Var) {
        if (l80.i == null) {
            l80.i = new l80();
            i80 i80Var = new i80("Okio Watchdog");
            i80Var.setDaemon(true);
            i80Var.start();
        }
        long jNanoTime = System.nanoTime();
        long j = l80Var.c;
        boolean z = l80Var.a;
        if (j != 0 && z) {
            l80Var.g = Math.min(j, l80Var.c() - jNanoTime) + jNanoTime;
        } else if (j != 0) {
            l80Var.g = jNanoTime + j;
        } else {
            if (!z) {
                lb8.q();
                return;
            }
            l80Var.g = l80Var.c();
        }
        the theVar = l80.h;
        int i = theVar.b + 1;
        theVar.b = i;
        l80[] l80VarArr = (l80[]) theVar.c;
        if (i == l80VarArr.length) {
            l80[] l80VarArr2 = new l80[i * 2];
            x40.p(0, 0, 14, l80VarArr, l80VarArr2);
            theVar.c = l80VarArr2;
        }
        theVar.j(i, l80Var);
        if (l80Var.f == 1) {
            l80.k.signal();
        }
    }

    public static String p(kq5 kq5Var) {
        if (kq5Var.equals(jq5.a)) {
            return "OK";
        }
        if (kq5Var instanceof hq5) {
            return "Partial Content";
        }
        if (kq5Var.equals(iq5.a)) {
            return "Range Not Satisfiable";
        }
        x21.d();
        return null;
    }

    public static WebResourceResponse q() {
        return new WebResourceResponse("text/plain", "utf-8", 403, "Forbidden", lx5.k, new ByteArrayInputStream(new byte[0]));
    }

    public static int r(kq5 kq5Var) {
        if (kq5Var.equals(jq5.a)) {
            return 200;
        }
        if (kq5Var instanceof hq5) {
            return 206;
        }
        if (kq5Var.equals(iq5.a)) {
            return 416;
        }
        x21.d();
        return 0;
    }
}
