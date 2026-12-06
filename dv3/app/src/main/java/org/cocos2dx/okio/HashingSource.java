package org.cocos2dx.okio;

import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class HashingSource extends ForwardingSource {
    private final Mac mac;
    private final MessageDigest messageDigest;

    private HashingSource(Source source, String str) {
        super(source);
        try {
            this.messageDigest = MessageDigest.getInstance(str);
            this.mac = null;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public static HashingSource hmacSha1(Source source, ByteString byteString) {
        return new HashingSource(source, byteString, "HmacSHA1");
    }

    public static HashingSource hmacSha256(Source source, ByteString byteString) {
        return new HashingSource(source, byteString, "HmacSHA256");
    }

    public static HashingSource md5(Source source) {
        return new HashingSource(source, "MD5");
    }

    public static HashingSource sha1(Source source) {
        return new HashingSource(source, "SHA-1");
    }

    public static HashingSource sha256(Source source) {
        return new HashingSource(source, "SHA-256");
    }

    public final ByteString hash() {
        MessageDigest messageDigest = this.messageDigest;
        return ByteString.of(messageDigest != null ? messageDigest.digest() : this.mac.doFinal());
    }

    @Override // org.cocos2dx.okio.ForwardingSource, org.cocos2dx.okio.Source
    public long read(Buffer buffer, long j2) {
        long j3 = super.read(buffer, j2);
        if (j3 != -1) {
            long j4 = buffer.size;
            long j5 = j4 - j3;
            f fVar = buffer.head;
            while (j4 > j5) {
                fVar = fVar.f3772g;
                j4 -= (long) (fVar.f3768c - fVar.f3767b);
            }
            while (j4 < buffer.size) {
                int i2 = (int) ((((long) fVar.f3767b) + j5) - j4);
                MessageDigest messageDigest = this.messageDigest;
                if (messageDigest != null) {
                    messageDigest.update(fVar.f3766a, i2, fVar.f3768c - i2);
                } else {
                    this.mac.update(fVar.f3766a, i2, fVar.f3768c - i2);
                }
                j5 = ((long) (fVar.f3768c - fVar.f3767b)) + j4;
                fVar = fVar.f3771f;
                j4 = j5;
            }
        }
        return j3;
    }

    private HashingSource(Source source, ByteString byteString, String str) {
        super(source);
        try {
            Mac mac = Mac.getInstance(str);
            this.mac = mac;
            mac.init(new SecretKeySpec(byteString.toByteArray(), str));
            this.messageDigest = null;
        } catch (InvalidKeyException e2) {
            throw new IllegalArgumentException(e2);
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }
}
