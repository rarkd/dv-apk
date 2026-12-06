package com.appsflyer.internal;

import android.content.Intent;
import com.appsflyer.AFLogger;
import java.util.ConcurrentModificationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes.dex */
public final class AFi1jSDK {
    final Intent AFKeystoreWrapper;

    public AFi1jSDK(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "");
        this.AFKeystoreWrapper = intent;
    }

    public final String AFKeystoreWrapper(final String str) {
        Intrinsics.checkNotNullParameter(str, "");
        Function0<String> function0 = new Function0<String>() { // from class: com.appsflyer.internal.AFi1jSDK.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFInAppEventType, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return AFi1jSDK.this.AFKeystoreWrapper.getStringExtra(str);
            }
        };
        StringBuilder sb = new StringBuilder("Error while trying to read ");
        sb.append(str);
        sb.append(" extra from intent");
        return (String) AFInAppEventParameterName(function0, sb.toString(), null, true);
    }

    public final boolean valueOf(final String str) {
        Intrinsics.checkNotNullParameter(str, "");
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: com.appsflyer.internal.AFi1jSDK.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFKeystoreWrapper, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(AFi1jSDK.this.AFKeystoreWrapper.hasExtra(str));
            }
        };
        StringBuilder sb = new StringBuilder("Error while trying to check presence of ");
        sb.append(str);
        sb.append(" extra from intent");
        Boolean bool = (Boolean) AFInAppEventParameterName(function0, sb.toString(), Boolean.TRUE, true);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final Intent AFInAppEventParameterName(final String str, final long j) {
        Intrinsics.checkNotNullParameter(str, "");
        Function0<Intent> function0 = new Function0<Intent>() { // from class: com.appsflyer.internal.AFi1jSDK.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: valueOf, reason: merged with bridge method [inline-methods] */
            public final Intent invoke() {
                return AFi1jSDK.this.AFKeystoreWrapper.putExtra(str, j);
            }
        };
        StringBuilder sb = new StringBuilder("Error while trying to write ");
        sb.append(str);
        sb.append(" extra to intent");
        return (Intent) AFInAppEventParameterName(function0, sb.toString(), null, true);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0086 A[Catch: all -> 0x008f, TryCatch #3 {all -> 0x008f, blocks: (B:24:0x0076, B:26:0x0086, B:27:0x008e), top: B:40:0x0076, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x008e A[Catch: all -> 0x008f, TRY_LEAVE, TryCatch #3 {all -> 0x008f, blocks: (B:24:0x0076, B:26:0x0086, B:27:0x008e), top: B:40:0x0076, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final <T> T AFInAppEventParameterName(Function0<? extends T> function0, String str, T t, boolean z) {
        Object objM129constructorimpl;
        Object objM129constructorimpl2;
        Object objAFInAppEventParameterName;
        KClass[] kClassArr;
        Throwable thM132exceptionOrNullimpl;
        Object objM129constructorimpl3;
        synchronized (this.AFKeystoreWrapper) {
            try {
                Result.Companion companion = Result.INSTANCE;
                AFi1jSDK aFi1jSDK = this;
                objM129constructorimpl = Result.m129constructorimpl(function0.invoke());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM129constructorimpl = Result.m129constructorimpl(ResultKt.createFailure(th));
            }
            KClass[] kClassArr2 = {Reflection.getOrCreateKotlinClass(ConcurrentModificationException.class), Reflection.getOrCreateKotlinClass(ArrayIndexOutOfBoundsException.class)};
            Throwable thM132exceptionOrNullimpl2 = Result.m132exceptionOrNullimpl(objM129constructorimpl);
            if (thM132exceptionOrNullimpl2 != null) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    if (ArraysKt.contains(kClassArr2, Reflection.getOrCreateKotlinClass(thM132exceptionOrNullimpl2.getClass()))) {
                        if (z) {
                            objAFInAppEventParameterName = AFInAppEventParameterName(function0, str, t, false);
                        } else {
                            AFLogger.afErrorLog(str, thM132exceptionOrNullimpl2, false, false);
                            objAFInAppEventParameterName = t;
                        }
                        objM129constructorimpl2 = Result.m129constructorimpl(objAFInAppEventParameterName);
                        objM129constructorimpl = objM129constructorimpl2;
                        kClassArr = new KClass[]{Reflection.getOrCreateKotlinClass(RuntimeException.class)};
                        thM132exceptionOrNullimpl = Result.m132exceptionOrNullimpl(objM129constructorimpl);
                        if (thM132exceptionOrNullimpl != null) {
                            Result.Companion companion4 = Result.INSTANCE;
                            if (ArraysKt.contains(kClassArr, Reflection.getOrCreateKotlinClass(thM132exceptionOrNullimpl.getClass()))) {
                                AFLogger.afErrorLog(str, thM132exceptionOrNullimpl, false, false);
                                objM129constructorimpl3 = Result.m129constructorimpl(t);
                                objM129constructorimpl = (T) objM129constructorimpl3;
                            } else {
                                throw thM132exceptionOrNullimpl;
                            }
                        }
                        ResultKt.throwOnFailure(objM129constructorimpl);
                    } else {
                        throw thM132exceptionOrNullimpl2;
                    }
                } catch (Throwable th2) {
                    Result.Companion companion5 = Result.INSTANCE;
                    objM129constructorimpl2 = Result.m129constructorimpl(ResultKt.createFailure(th2));
                }
            } else {
                kClassArr = new KClass[]{Reflection.getOrCreateKotlinClass(RuntimeException.class)};
                thM132exceptionOrNullimpl = Result.m132exceptionOrNullimpl(objM129constructorimpl);
                if (thM132exceptionOrNullimpl != null) {
                    try {
                        Result.Companion companion6 = Result.INSTANCE;
                        if (ArraysKt.contains(kClassArr, Reflection.getOrCreateKotlinClass(thM132exceptionOrNullimpl.getClass()))) {
                            AFLogger.afErrorLog(str, thM132exceptionOrNullimpl, false, false);
                            objM129constructorimpl3 = Result.m129constructorimpl(t);
                            objM129constructorimpl = (T) objM129constructorimpl3;
                        } else {
                            throw thM132exceptionOrNullimpl;
                        }
                    } catch (Throwable th3) {
                        Result.Companion companion7 = Result.INSTANCE;
                        objM129constructorimpl3 = Result.m129constructorimpl(ResultKt.createFailure(th3));
                    }
                }
                ResultKt.throwOnFailure(objM129constructorimpl);
            }
            throw th;
        }
        return (T) objM129constructorimpl;
    }
}
