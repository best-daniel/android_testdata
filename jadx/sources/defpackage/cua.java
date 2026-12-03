package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cua {
    public static final /* synthetic */ fq6[] a = {new n68(cua.class, "stateDescription", "getStateDescription(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1), new n68(cua.class, "progressBarRangeInfo", "getProgressBarRangeInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", 1), new n68(cua.class, "paneTitle", "getPaneTitle(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1), new n68(cua.class, "liveRegion", "getLiveRegion(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1), new n68(cua.class, "focused", "getFocused(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new n68(cua.class, "isContainer", "isContainer(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new n68(cua.class, "isTraversalGroup", "isTraversalGroup(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new n68(cua.class, "isSensitiveData", "isSensitiveData(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new n68(cua.class, "contentType", "getContentType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentType;", 1), new n68(cua.class, "contentDataType", "getContentDataType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentDataType;", 1), new n68(cua.class, "fillableData", "getFillableData(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/FillableData;", 1), new n68(cua.class, "traversalIndex", "getTraversalIndex(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F", 1), new n68(cua.class, "horizontalScrollAxisRange", "getHorizontalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1), new n68(cua.class, "verticalScrollAxisRange", "getVerticalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1), new n68(cua.class, "role", "getRole(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1), new n68(cua.class, "testTag", "getTestTag(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1), new n68(cua.class, "textSubstitution", "getTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1), new n68(cua.class, "isShowingTextSubstitution", "isShowingTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new n68(cua.class, "inputText", "getInputText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1), new n68(cua.class, "editableText", "getEditableText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1), new n68(cua.class, "textSelectionRange", "getTextSelectionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 1), new n68(cua.class, "textCompositionRange", "getTextCompositionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/TextRange;", 1), new n68(cua.class, "imeAction", "getImeAction(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1), new n68(cua.class, "selected", "getSelected(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new n68(cua.class, "collectionInfo", "getCollectionInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;", 1), new n68(cua.class, "collectionItemInfo", "getCollectionItemInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;", 1), new n68(cua.class, "toggleableState", "getToggleableState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;", 1), new n68(cua.class, "inputTextSuggestionState", "getInputTextSuggestionState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/InputTextSuggestionState;", 1), new n68(cua.class, "isEditable", "isEditable(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new n68(cua.class, "maxTextLength", "getMaxTextLength(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1), new n68(cua.class, "shape", "getShape(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/graphics/Shape;", 1), new n68(cua.class, "customActions", "getCustomActions(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;", 1)};

    static {
        dua duaVar = aua.a;
        dua duaVar2 = pta.a;
    }

    public static void a(eua euaVar, Function1 function1) {
        euaVar.a(pta.a, new v4(null, function1));
    }

    public static void b(eua euaVar, ma5 ma5Var) {
        euaVar.a(pta.b, new v4(null, ma5Var));
    }

    public static final void c(String str, eua euaVar) {
        dua duaVar = aua.a;
        euaVar.a(aua.a, kv2.m(str));
    }

    public static final void d(eua euaVar, ve3 ve3Var) {
        dua duaVar = aua.a;
        dua duaVar2 = aua.r;
        fq6 fq6Var = a[8];
        euaVar.a(duaVar2, ve3Var);
    }

    public static final void e(eua euaVar, List list) {
        dua duaVar = pta.x;
        fq6 fq6Var = a[31];
        euaVar.a(duaVar, list);
    }

    public static final void f(String str, eua euaVar) {
        dua duaVar = aua.a;
        dua duaVar2 = aua.d;
        fq6 fq6Var = a[2];
        euaVar.a(duaVar2, str);
    }

    public static final void g(eua euaVar, int i) {
        dua duaVar = aua.z;
        fq6 fq6Var = a[14];
        euaVar.a(duaVar, new ex9(i));
    }

    public static final void h(eua euaVar, boolean z) {
        dua duaVar = aua.a;
        dua duaVar2 = aua.J;
        fq6 fq6Var = a[23];
        euaVar.a(duaVar2, Boolean.valueOf(z));
    }

    public static final void i(eua euaVar, e3b e3bVar) {
        dua duaVar = aua.a;
        dua duaVar2 = aua.Q;
        fq6 fq6Var = a[30];
        euaVar.a(duaVar2, e3bVar);
    }

    public static final void j(String str, eua euaVar) {
        dua duaVar = aua.b;
        fq6 fq6Var = a[0];
        euaVar.a(duaVar, str);
    }

    public static final void k(eua euaVar) {
        dua duaVar = aua.n;
        fq6 fq6Var = a[6];
        euaVar.a(duaVar, Boolean.TRUE);
    }

    public static final void l(eua euaVar, float f) {
        dua duaVar = aua.a;
        dua duaVar2 = aua.u;
        fq6 fq6Var = a[11];
        euaVar.a(duaVar2, Float.valueOf(f));
    }
}
