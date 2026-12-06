package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1fSDK {
    public final boolean AFInAppEventParameterName(String str) {
        return AFInAppEventParameterName(this, str);
    }

    private static /* synthetic */ boolean AFInAppEventParameterName(AFf1fSDK aFf1fSDK, String str) {
        return values(str, TimeUnit.HOURS, 1L);
    }

    private static boolean values(String str, TimeUnit timeUnit, long j) {
        Long longOrNull;
        Object objM129constructorimpl;
        Intrinsics.checkNotNullParameter(timeUnit, "");
        if (str != null && (longOrNull = StringsKt.toLongOrNull(str)) != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM129constructorimpl = Result.m129constructorimpl(Boolean.valueOf(Math.abs(longOrNull.longValue() - TimeUnit.MILLISECONDS.toSeconds(AFb1vSDK.valueOf().AFInAppEventType().d().AFKeystoreWrapper())) < timeUnit.toSeconds(1L)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM129constructorimpl = Result.m129constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM132exceptionOrNullimpl = Result.m132exceptionOrNullimpl(objM129constructorimpl);
            if (thM132exceptionOrNullimpl != null) {
                StringBuilder sb = new StringBuilder("Could not convert ");
                sb.append(str);
                sb.append(" to TS");
                AFLogger.afErrorLog(sb.toString(), thM132exceptionOrNullimpl);
            }
            if (Result.m135isFailureimpl(objM129constructorimpl)) {
                objM129constructorimpl = null;
            }
            Boolean bool = (Boolean) objM129constructorimpl;
            if (bool != null) {
                return bool.booleanValue();
            }
        }
        return false;
    }
}
