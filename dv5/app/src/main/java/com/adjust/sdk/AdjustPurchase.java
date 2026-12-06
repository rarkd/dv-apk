package com.adjust.sdk;

/* JADX INFO: loaded from: classes.dex */
public class AdjustPurchase {
    private final String productId;
    private final String purchaseToken;

    public AdjustPurchase(String str, String str2) {
        this.productId = str;
        this.purchaseToken = str2;
    }

    String getProductId() {
        return this.productId;
    }

    String getPurchaseToken() {
        return this.purchaseToken;
    }
}
