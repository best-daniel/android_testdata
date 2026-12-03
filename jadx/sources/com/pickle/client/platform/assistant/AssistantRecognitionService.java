package com.pickle.client.platform.assistant;

import android.R;
import android.content.AttributionSource;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.speech.ModelDownloadListener;
import android.speech.RecognitionService;
import android.speech.SpeechRecognizer;
import android.util.Xml;
import defpackage.f70;
import defpackage.g70;
import defpackage.jv2;
import defpackage.kv2;
import defpackage.rg6;
import defpackage.u0e;
import defpackage.xj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class AssistantRecognitionService extends RecognitionService {
    public SpeechRecognizer a;
    public final LinkedHashMap b = new LinkedHashMap();

    public final SpeechRecognizer a(Context context) {
        Object obj;
        List<ResolveInfo> listQueryIntentServices = getPackageManager().queryIntentServices(new Intent("android.speech.RecognitionService"), 128);
        listQueryIntentServices.getClass();
        ArrayList arrayList = new ArrayList(kv2.d(listQueryIntentServices, 10));
        Iterator<T> it = listQueryIntentServices.iterator();
        while (it.hasNext()) {
            arrayList.add(((ResolveInfo) it.next()).serviceInfo);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            ServiceInfo serviceInfo = (ServiceInfo) obj2;
            if (!rg6.d(serviceInfo.packageName, getPackageName()) && serviceInfo.exported) {
                XmlResourceParser xmlResourceParserLoadXmlMetaData = serviceInfo.loadXmlMetaData(getPackageManager(), "android.speech");
                boolean z = true;
                if (xmlResourceParserLoadXmlMetaData != null) {
                    try {
                        for (int eventType = xmlResourceParserLoadXmlMetaData.getEventType(); eventType != 2 && eventType != 1; eventType = xmlResourceParserLoadXmlMetaData.next()) {
                        }
                        if (!rg6.d(xmlResourceParserLoadXmlMetaData.getName(), "recognition-service")) {
                            z = false;
                        } else if (Build.VERSION.SDK_INT >= 31) {
                            TypedArray typedArrayObtainAttributes = getPackageManager().getResourcesForApplication(serviceInfo.applicationInfo).obtainAttributes(Xml.asAttributeSet(xmlResourceParserLoadXmlMetaData), new int[]{R.attr.selectableAsDefault});
                            try {
                                z = typedArrayObtainAttributes.getBoolean(0, true);
                                typedArrayObtainAttributes.recycle();
                            } catch (Throwable th) {
                                typedArrayObtainAttributes.recycle();
                                throw th;
                            }
                        }
                        u0e.i(xmlResourceParserLoadXmlMetaData, null);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            u0e.i(xmlResourceParserLoadXmlMetaData, th2);
                            throw th3;
                        }
                    }
                }
                if (z) {
                    arrayList2.add(obj2);
                }
            }
        }
        int size2 = arrayList2.size();
        do {
            if (i >= size2) {
                obj = null;
                break;
            }
            obj = arrayList2.get(i);
            i++;
        } while (!rg6.d(((ServiceInfo) obj).packageName, "com.google.android.googlequicksearchbox"));
        ServiceInfo serviceInfo2 = (ServiceInfo) obj;
        ComponentName componentName = (serviceInfo2 == null && (serviceInfo2 = (ServiceInfo) jv2.P(arrayList2)) == null) ? null : new ComponentName(serviceInfo2.packageName, serviceInfo2.name);
        if (componentName == null) {
            return null;
        }
        return SpeechRecognizer.createSpeechRecognizer(context, componentName);
    }

    public final SpeechRecognizer b(AttributionSource attributionSource) {
        LinkedHashMap linkedHashMap = this.b;
        SpeechRecognizer speechRecognizer = (SpeechRecognizer) linkedHashMap.get(attributionSource);
        if (speechRecognizer != null) {
            return speechRecognizer;
        }
        Context contextCreateContext = createContext(xj.d().setNextAttributionSource(attributionSource).build());
        contextCreateContext.getClass();
        SpeechRecognizer speechRecognizerA = a(contextCreateContext);
        if (speechRecognizerA == null) {
            return null;
        }
        linkedHashMap.put(attributionSource, speechRecognizerA);
        return speechRecognizerA;
    }

    @Override // android.speech.RecognitionService
    public final void onCancel(RecognitionService.Callback callback) {
        callback.getClass();
        SpeechRecognizer speechRecognizer = this.a;
        if (speechRecognizer != null) {
            speechRecognizer.cancel();
        }
        SpeechRecognizer speechRecognizer2 = this.a;
        if (speechRecognizer2 != null) {
            speechRecognizer2.destroy();
        }
        this.a = null;
    }

    @Override // android.speech.RecognitionService
    public final void onCheckRecognitionSupport(Intent intent, AttributionSource attributionSource, RecognitionService.SupportCallback supportCallback) {
        intent.getClass();
        attributionSource.getClass();
        supportCallback.getClass();
        SpeechRecognizer speechRecognizerB = b(attributionSource);
        if (speechRecognizerB == null) {
            supportCallback.onError(5);
        } else {
            speechRecognizerB.checkRecognitionSupport(intent, getMainExecutor(), new g70(supportCallback));
        }
    }

    @Override // android.speech.RecognitionService, android.app.Service
    public final void onDestroy() {
        SpeechRecognizer speechRecognizer = this.a;
        if (speechRecognizer != null) {
            speechRecognizer.destroy();
        }
        this.a = null;
        LinkedHashMap linkedHashMap = this.b;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((SpeechRecognizer) it.next()).destroy();
        }
        linkedHashMap.clear();
        super.onDestroy();
    }

    @Override // android.speech.RecognitionService
    public final void onStartListening(Intent intent, RecognitionService.Callback callback) {
        Context contextCreateContext;
        intent.getClass();
        callback.getClass();
        SpeechRecognizer speechRecognizer = this.a;
        if (speechRecognizer != null) {
            speechRecognizer.destroy();
        }
        this.a = null;
        if (Build.VERSION.SDK_INT >= 31) {
            AttributionSource callingAttributionSource = callback.getCallingAttributionSource();
            callingAttributionSource.getClass();
            contextCreateContext = createContext(xj.d().setNextAttributionSource(callingAttributionSource).build());
            contextCreateContext.getClass();
        } else {
            contextCreateContext = this;
        }
        SpeechRecognizer speechRecognizerA = a(contextCreateContext);
        if (speechRecognizerA == null) {
            try {
                callback.error(5);
            } catch (Throwable unused) {
            }
        } else {
            this.a = speechRecognizerA;
            speechRecognizerA.setRecognitionListener(new f70(callback));
            speechRecognizerA.startListening(intent);
        }
    }

    @Override // android.speech.RecognitionService
    public final void onStopListening(RecognitionService.Callback callback) {
        callback.getClass();
        SpeechRecognizer speechRecognizer = this.a;
        if (speechRecognizer != null) {
            speechRecognizer.stopListening();
        }
    }

    @Override // android.speech.RecognitionService
    public final void onTriggerModelDownload(Intent intent, AttributionSource attributionSource, ModelDownloadListener modelDownloadListener) {
        intent.getClass();
        attributionSource.getClass();
        modelDownloadListener.getClass();
        SpeechRecognizer speechRecognizerB = b(attributionSource);
        if (speechRecognizerB == null) {
            modelDownloadListener.onError(5);
        } else {
            speechRecognizerB.triggerModelDownload(intent, getMainExecutor(), modelDownloadListener);
        }
    }

    @Override // android.speech.RecognitionService
    public final void onTriggerModelDownload(Intent intent, AttributionSource attributionSource) {
        intent.getClass();
        attributionSource.getClass();
        SpeechRecognizer speechRecognizerB = b(attributionSource);
        if (speechRecognizerB != null) {
            speechRecognizerB.triggerModelDownload(intent);
        }
    }
}
