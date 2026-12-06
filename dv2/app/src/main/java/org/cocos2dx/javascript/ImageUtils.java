package org.cocos2dx.javascript;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Base64;
import android.widget.Toast;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class ImageUtils {
    private static int calculateInSampleSize(BitmapFactory.Options options, int i2, int i3) {
        int i4 = 1;
        if (i2 == 0 && i3 == 0) {
            return 1;
        }
        int i5 = options.outHeight;
        int i6 = options.outWidth;
        if (i5 > i3 || i6 > i2) {
            int i7 = i5 / 2;
            int i8 = i6 / 2;
            while (i7 / i4 >= i3 && i8 / i4 >= i2) {
                i4 *= 2;
            }
        }
        return i4;
    }

    public static String getBase64WithHeader(Context context, Uri uri) {
        String str;
        String strUriToBase64 = uriToBase64(context, uri);
        if (strUriToBase64 == null) {
            return null;
        }
        if (uri.toString().toLowerCase().endsWith(".png")) {
            str = "png";
        } else {
            str = uri.toString().toLowerCase().endsWith(".webp") ? "webp" : "jpeg";
        }
        return "data:image/" + str + ";base64," + strUriToBase64;
    }

    private static Bitmap.CompressFormat getImageFormat(String str) {
        if (str.toLowerCase().endsWith(".png")) {
            return Bitmap.CompressFormat.PNG;
        }
        return str.toLowerCase().endsWith(".webp") ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG;
    }

    public static String uriToBase64(Context context, Uri uri) {
        return uriToBase64(context, uri, 0, 0, 80);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00bd A[Catch: Exception -> 0x00b9, TRY_LEAVE, TryCatch #4 {Exception -> 0x00b9, blocks: (B:43:0x00b5, B:47:0x00bd), top: B:66:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00cf A[Catch: Exception -> 0x00cb, TRY_LEAVE, TryCatch #2 {Exception -> 0x00cb, blocks: (B:52:0x00c7, B:56:0x00cf), top: B:62:0x00c7 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static String uriToBase64(Context context, Uri uri, int i2, int i3, int i4) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        try {
            ContentResolver contentResolver = context.getContentResolver();
            inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            try {
                if (inputStreamOpenInputStream == null) {
                    Toast.makeText(context, "Can't open", 0).show();
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    return null;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                inputStreamOpenInputStream.close();
                options.inSampleSize = calculateInSampleSize(options, i2, i3);
                options.inJustDecodeBounds = false;
                inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                if (bitmapDecodeStream == null) {
                    Toast.makeText(context, "decode fail", 0).show();
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    return null;
                }
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        bitmapDecodeStream.compress(getImageFormat(uri.toString()), i4, byteArrayOutputStream);
                        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                        bitmapDecodeStream.recycle();
                        inputStreamOpenInputStream.close();
                        byteArrayOutputStream.close();
                        try {
                            inputStreamOpenInputStream.close();
                            byteArrayOutputStream.close();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                        return strEncodeToString;
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStreamOpenInputStream;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                            } catch (Exception e5) {
                                e5.printStackTrace();
                                throw th;
                            }
                        } else if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        throw th;
                    }
                } catch (Exception e6) {
                    e = e6;
                    e.printStackTrace();
                    Toast.makeText(context, "process fail: " + e.getMessage(), 0).show();
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                        } catch (Exception e7) {
                            e7.printStackTrace();
                            return null;
                        }
                    } else if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    return null;
                }
            } catch (Exception e8) {
                e = e8;
                byteArrayOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = null;
                inputStream = inputStreamOpenInputStream;
                if (inputStream != null) {
                    inputStream.close();
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                } else if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                throw th;
            }
        } catch (Exception e9) {
            e = e9;
            byteArrayOutputStream = null;
            inputStreamOpenInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
            if (inputStream != null) {
                inputStream.close();
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
            } else if (byteArrayOutputStream != null) {
                byteArrayOutputStream.close();
            }
            throw th;
        }
    }
}
