package com.adjust.sdk;

/* JADX INFO: loaded from: classes.dex */
public class AdjustPurchaseVerificationResult {
    private final int code;
    private final String message;
    private final String verificationStatus;

    public AdjustPurchaseVerificationResult(String str, int i, String str2) {
        this.verificationStatus = str;
        this.code = i;
        this.message = str2;
    }

    public String getVerificationStatus() {
        return this.verificationStatus;
    }

    public int getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }
}
