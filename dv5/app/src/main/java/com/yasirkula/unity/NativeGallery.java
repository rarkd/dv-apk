package com.yasirkula.unity;

import android.app.Activity;
import android.app.RemoteAction;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class NativeGallery {
    public static final int MEDIA_TYPE_AUDIO = 4;
    public static final int MEDIA_TYPE_IMAGE = 1;
    public static final int MEDIA_TYPE_VIDEO = 2;
    public static boolean PermissionFreeMode;
    public static boolean mediaSaveOmitDCIM;
    public static boolean overwriteExistingMedia;

    public static boolean CanSelectMultipleMedia() {
        return true;
    }

    public static boolean CanSelectMultipleMediaTypes() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x022c A[Catch: IllegalStateException -> 0x02bb, Exception -> 0x02da, TRY_LEAVE, TryCatch #7 {IllegalStateException -> 0x02bb, blocks: (B:104:0x0226, B:106:0x022c), top: B:258:0x0226 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0299 A[Catch: Exception -> 0x02a5, IllegalStateException -> 0x02a7, TryCatch #23 {IllegalStateException -> 0x02a7, Exception -> 0x02a5, blocks: (B:132:0x0293, B:134:0x0299, B:137:0x02a0, B:131:0x0290), top: B:279:0x0290 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x02a0 A[Catch: Exception -> 0x02a5, IllegalStateException -> 0x02a7, TRY_LEAVE, TryCatch #23 {IllegalStateException -> 0x02a7, Exception -> 0x02a5, blocks: (B:132:0x0293, B:134:0x0299, B:137:0x02a0, B:131:0x0290), top: B:279:0x0290 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:176:0x0352  */
    /* JADX WARN: Code duplicated, block: B:178:0x035e  */
    /* JADX WARN: Code duplicated, block: B:182:0x0374 A[LOOP:0: B:52:0x0122->B:182:0x0374, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:224:0x047c  */
    /* JADX WARN: Code duplicated, block: B:226:0x047f A[Catch: Exception -> 0x04d3, PHI: r2 r5
  0x047f: PHI (r2v9 android.database.Cursor) = (r2v8 android.database.Cursor), (r2v11 android.database.Cursor) binds: [B:234:0x048c, B:225:0x047d] A[DONT_GENERATE, DONT_INLINE]
  0x047f: PHI (r5v9 android.net.Uri) = (r5v7 android.net.Uri), (r5v13 android.net.Uri) binds: [B:234:0x048c, B:225:0x047d] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #19 {Exception -> 0x04d3, blocks: (B:207:0x041f, B:209:0x042a, B:211:0x0437, B:239:0x04a1, B:226:0x047f, B:237:0x0491, B:238:0x0499, B:244:0x04cf, B:245:0x04d2), top: B:268:0x041f }] */
    /* JADX WARN: Code duplicated, block: B:237:0x0491 A[Catch: Exception -> 0x04d3, TRY_ENTER, TryCatch #19 {Exception -> 0x04d3, blocks: (B:207:0x041f, B:209:0x042a, B:211:0x0437, B:239:0x04a1, B:226:0x047f, B:237:0x0491, B:238:0x0499, B:244:0x04cf, B:245:0x04d2), top: B:268:0x041f }] */
    /* JADX WARN: Code duplicated, block: B:238:0x0499 A[Catch: Exception -> 0x04d3, TryCatch #19 {Exception -> 0x04d3, blocks: (B:207:0x041f, B:209:0x042a, B:211:0x0437, B:239:0x04a1, B:226:0x047f, B:237:0x0491, B:238:0x0499, B:244:0x04cf, B:245:0x04d2), top: B:268:0x041f }] */
    /* JADX WARN: Code duplicated, block: B:244:0x04cf A[Catch: Exception -> 0x04d3, TryCatch #19 {Exception -> 0x04d3, blocks: (B:207:0x041f, B:209:0x042a, B:211:0x0437, B:239:0x04a1, B:226:0x047f, B:237:0x0491, B:238:0x0499, B:244:0x04cf, B:245:0x04d2), top: B:268:0x041f }] */
    /* JADX WARN: Code duplicated, block: B:262:0x021c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x04d7 A[EDGE_INSN: B:288:0x04d7->B:248:0x04d7 BREAK  A[LOOP:0: B:52:0x0122->B:182:0x0374], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:95:0x020b A[PHI: r5 r12 r19
  0x020b: PHI (r5v18 android.net.Uri) = (r5v17 android.net.Uri), (r5v24 android.net.Uri) binds: [B:94:0x0209, B:87:0x01fa] A[DONT_GENERATE, DONT_INLINE]
  0x020b: PHI (r12v24 android.database.Cursor) = (r12v23 android.database.Cursor), (r12v28 android.database.Cursor) binds: [B:94:0x0209, B:87:0x01fa] A[DONT_GENERATE, DONT_INLINE]
  0x020b: PHI (r19v8 java.lang.String) = (r19v7 java.lang.String), (r19v14 java.lang.String) binds: [B:94:0x0209, B:87:0x01fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:98:0x0211  */
    public static String SaveMedia(Context context, int mediaType, String filePath, String directoryName) throws Throwable {
        Uri uri;
        String string;
        String strSubstring;
        File file;
        String str;
        Cursor cursor;
        Cursor cursorQuery;
        Uri uriWithAppendedId;
        String str2;
        Cursor cursorQuery2;
        String str3;
        Uri uriWithAppendedId2;
        Uri uriInsert;
        Uri uriInsert2;
        String str4;
        File file2;
        Context context2;
        String strGetPathFromURI;
        File file3 = new File(filePath);
        if (!file3.exists()) {
            Log.e("Unity", "Original media file is missing or inaccessible!");
            return "";
        }
        int iLastIndexOf = filePath.lastIndexOf(47);
        int iLastIndexOf2 = filePath.lastIndexOf(46);
        String strSubstring2 = iLastIndexOf >= 0 ? filePath.substring(iLastIndexOf + 1) : filePath;
        String strSubstring3 = iLastIndexOf2 >= 0 ? filePath.substring(iLastIndexOf2 + 1) : "";
        String mimeTypeFromExtension = strSubstring3.length() > 0 ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(strSubstring3.toLowerCase(Locale.ENGLISH)) : null;
        ContentValues contentValues = new ContentValues();
        String str5 = "title";
        contentValues.put("title", strSubstring2);
        contentValues.put("_display_name", strSubstring2);
        contentValues.put("date_added", Long.valueOf(System.currentTimeMillis() / 1000));
        if (mimeTypeFromExtension != null && mimeTypeFromExtension.length() > 0) {
            contentValues.put("mime_type", mimeTypeFromExtension);
        }
        if (mediaType == 1) {
            int iGetImageOrientation = NativeGalleryUtils.GetImageOrientation(context, filePath);
            if (iGetImageOrientation == 3) {
                contentValues.put("orientation", (Integer) 180);
            } else if (iGetImageOrientation == 5 || iGetImageOrientation == 6) {
                contentValues.put("orientation", (Integer) 90);
            } else if (iGetImageOrientation == 7 || iGetImageOrientation == 8) {
                contentValues.put("orientation", (Integer) 270);
            }
        }
        if (mediaType == 1) {
            uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else if (mediaType == 2) {
            uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        } else {
            uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        }
        Uri uri2 = uri;
        String str6 = "Saved media to: ";
        String str7 = "_id";
        String str8 = "android.intent.action.MEDIA_SCANNER_SCAN_FILE";
        String str9 = "Exception:";
        if (Build.VERSION.SDK_INT >= 29) {
            if (mediaSaveOmitDCIM) {
                str2 = directoryName + "/";
            } else {
                str2 = "DCIM/" + directoryName + "/";
            }
            String str10 = "relative_path";
            contentValues.put("relative_path", str2);
            contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            int i = 0;
            while (i < 2) {
                File file4 = file3;
                contentValues.put("is_pending", (Boolean) true);
                if (i == 1) {
                    String str11 = ((strSubstring3.length() <= 0 || strSubstring2.length() <= strSubstring3.length()) ? strSubstring2 : strSubstring2.substring(0, (strSubstring2.length() - strSubstring3.length()) - 1)) + " " + new SimpleDateFormat("yyyy-MM-dd'T'HH.mm.ss").format(new Date());
                    if (strSubstring3.length() > 0) {
                        str11 = str11 + "." + strSubstring3;
                    }
                    contentValues.put(str5, str11);
                    contentValues.put("_display_name", str11);
                }
                if (!overwriteExistingMedia) {
                    uriInsert2 = context.getContentResolver().insert(uri2, contentValues);
                    str3 = strSubstring3;
                } else {
                    try {
                        cursorQuery2 = context.getContentResolver().query(uri2, new String[]{str7}, "relative_path=? AND _display_name=?", new String[]{contentValues.getAsString(str10), contentValues.getAsString("_display_name")}, null);
                        if (cursorQuery2 != null) {
                            try {
                                try {
                                    if (cursorQuery2.moveToFirst()) {
                                        str3 = strSubstring3;
                                        try {
                                            uriWithAppendedId2 = ContentUris.withAppendedId(uri2, cursorQuery2.getLong(cursorQuery2.getColumnIndex(str7)));
                                            try {
                                                Log.d("Unity", "Overwriting existing media");
                                            } catch (Exception e) {
                                                e = e;
                                                Log.e("Unity", "Couldn't overwrite existing media's metadata:", e);
                                                if (cursorQuery2 != null) {
                                                    cursorQuery2.close();
                                                }
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            uriWithAppendedId2 = null;
                                            Log.e("Unity", "Couldn't overwrite existing media's metadata:", e);
                                            if (cursorQuery2 != null) {
                                                cursorQuery2.close();
                                            }
                                            uriInsert = uriWithAppendedId2;
                                            if (uriInsert == null) {
                                                uriInsert = context.getContentResolver().insert(uri2, contentValues);
                                            }
                                            uriInsert2 = uriInsert;
                                            if (uriInsert2 != null) {
                                                try {
                                                    try {
                                                        try {
                                                            file2 = file4;
                                                            try {
                                                                if (NativeGalleryUtils.WriteFileToStream(file2, context.getContentResolver().openOutputStream(uriInsert2))) {
                                                                    contentValues.put("is_pending", (Boolean) false);
                                                                    context.getContentResolver().update(uriInsert2, contentValues, null, null);
                                                                    StringBuilder sb = new StringBuilder();
                                                                    str4 = str6;
                                                                    try {
                                                                        sb.append(str4);
                                                                        sb.append(uriInsert2.toString());
                                                                        Log.d("Unity", sb.toString());
                                                                        try {
                                                                            str8 = str8;
                                                                            try {
                                                                                Intent intent = new Intent(str8);
                                                                                intent.setData(uriInsert2);
                                                                                str7 = str7;
                                                                                context2 = context;
                                                                                try {
                                                                                    context2.sendBroadcast(intent);
                                                                                    str5 = str5;
                                                                                    str9 = str9;
                                                                                } catch (IllegalStateException e3) {
                                                                                    e = e3;
                                                                                    str5 = str5;
                                                                                    str9 = str9;
                                                                                    if (i == 1) {
                                                                                        Log.e("Unity", str9, e);
                                                                                    }
                                                                                    context.getContentResolver().delete(uriInsert2, null, null);
                                                                                    if (overwriteExistingMedia) {
                                                                                        break;
                                                                                        return "";
                                                                                    }
                                                                                    i++;
                                                                                    str7 = str7;
                                                                                    str10 = str10;
                                                                                    str6 = str4;
                                                                                    file3 = file2;
                                                                                    str8 = str8;
                                                                                    str9 = str9;
                                                                                    strSubstring3 = str3;
                                                                                    str5 = str5;
                                                                                    strSubstring2 = strSubstring2;
                                                                                } catch (Exception e4) {
                                                                                    e = e4;
                                                                                    str5 = str5;
                                                                                    str9 = str9;
                                                                                    try {
                                                                                        Log.e("Unity", str9, e);
                                                                                    } catch (IllegalStateException e5) {
                                                                                        e = e5;
                                                                                    } catch (Exception e6) {
                                                                                        e = e6;
                                                                                        Log.e("Unity", str9, e);
                                                                                        if (overwriteExistingMedia && e.getClass().getName().equals("android.app.RecoverableSecurityException")) {
                                                                                            try {
                                                                                                context.startIntentSender(((RemoteAction) e.getClass().getMethod("getUserAction", new Class[0]).invoke(e, new Object[0])).getActionIntent().getIntentSender(), null, 0, 0, 0);
                                                                                                String strGetPathFromURI2 = NativeGalleryUtils.GetPathFromURI(context2, uriInsert2);
                                                                                                return (strGetPathFromURI2 == null || strGetPathFromURI2.length() <= 0) ? uriInsert2.toString() : strGetPathFromURI2;
                                                                                            } catch (Exception e7) {
                                                                                                Log.e("Unity", "RecoverableSecurityException failure:", e7);
                                                                                                return "";
                                                                                            }
                                                                                        }
                                                                                        context.getContentResolver().delete(uriInsert2, null, null);
                                                                                        return "";
                                                                                    }
                                                                                }
                                                                            } catch (IllegalStateException e8) {
                                                                                e = e8;
                                                                                str5 = str5;
                                                                                str9 = str9;
                                                                                if (i == 1) {
                                                                                    Log.e("Unity", str9, e);
                                                                                }
                                                                                context.getContentResolver().delete(uriInsert2, null, null);
                                                                                if (overwriteExistingMedia) {
                                                                                    break;
                                                                                    return "";
                                                                                }
                                                                                i++;
                                                                                str7 = str7;
                                                                                str10 = str10;
                                                                                str6 = str4;
                                                                                file3 = file2;
                                                                                str8 = str8;
                                                                                str9 = str9;
                                                                                strSubstring3 = str3;
                                                                                str5 = str5;
                                                                                strSubstring2 = strSubstring2;
                                                                            } catch (Exception e9) {
                                                                                e = e9;
                                                                                context2 = context;
                                                                                str5 = str5;
                                                                                str9 = str9;
                                                                                Log.e("Unity", str9, e);
                                                                                strGetPathFromURI = NativeGalleryUtils.GetPathFromURI(context2, uriInsert2);
                                                                                if (strGetPathFromURI != null) {
                                                                                    strGetPathFromURI = uriInsert2.toString();
                                                                                } else {
                                                                                    strGetPathFromURI = uriInsert2.toString();
                                                                                }
                                                                                return strGetPathFromURI;
                                                                            }
                                                                        } catch (IllegalStateException e10) {
                                                                            e = e10;
                                                                            str8 = str8;
                                                                        } catch (Exception e11) {
                                                                            e = e11;
                                                                            str8 = str8;
                                                                        }
                                                                        strGetPathFromURI = NativeGalleryUtils.GetPathFromURI(context2, uriInsert2);
                                                                        if (strGetPathFromURI != null) {
                                                                            strGetPathFromURI = uriInsert2.toString();
                                                                        } else {
                                                                            strGetPathFromURI = uriInsert2.toString();
                                                                        }
                                                                        return strGetPathFromURI;
                                                                    } catch (IllegalStateException e12) {
                                                                        e = e12;
                                                                    }
                                                                } else {
                                                                    str4 = str6;
                                                                    str7 = str7;
                                                                    str5 = str5;
                                                                    str8 = str8;
                                                                    str9 = str9;
                                                                    str10 = str10;
                                                                }
                                                            } catch (IllegalStateException e13) {
                                                                e = e13;
                                                                str4 = str6;
                                                            }
                                                        } catch (IllegalStateException e14) {
                                                            e = e14;
                                                            str4 = str6;
                                                            file2 = file4;
                                                        }
                                                    } catch (IllegalStateException e15) {
                                                        e = e15;
                                                        str4 = str6;
                                                        str7 = str7;
                                                        str5 = str5;
                                                        str8 = str8;
                                                        str9 = str9;
                                                        file2 = file4;
                                                    }
                                                } catch (Exception e16) {
                                                    e = e16;
                                                    context2 = context;
                                                    str9 = str9;
                                                }
                                                if (i == 1) {
                                                    Log.e("Unity", str9, e);
                                                }
                                                context.getContentResolver().delete(uriInsert2, null, null);
                                            } else {
                                                str4 = str6;
                                                str10 = str10;
                                                str7 = str7;
                                                str5 = str5;
                                                str8 = str8;
                                                str9 = str9;
                                                file2 = file4;
                                            }
                                            if (overwriteExistingMedia) {
                                                break;
                                                return "";
                                            }
                                            i++;
                                            str7 = str7;
                                            str10 = str10;
                                            str6 = str4;
                                            file3 = file2;
                                            str8 = str8;
                                            str9 = str9;
                                            strSubstring3 = str3;
                                            str5 = str5;
                                            strSubstring2 = strSubstring2;
                                        }
                                    } else {
                                        str3 = strSubstring3;
                                        uriWithAppendedId2 = null;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    if (cursorQuery2 != null) {
                                        cursorQuery2.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception e17) {
                                e = e17;
                                str3 = strSubstring3;
                            }
                        } else {
                            str3 = strSubstring3;
                            uriWithAppendedId2 = null;
                        }
                        if (cursorQuery2 != null) {
                            cursorQuery2.close();
                        }
                    } catch (Exception e18) {
                        e = e18;
                        str3 = strSubstring3;
                        uriWithAppendedId2 = null;
                        cursorQuery2 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        cursorQuery2 = null;
                    }
                    uriInsert = uriWithAppendedId2;
                    if (uriInsert == null) {
                        uriInsert = context.getContentResolver().insert(uri2, contentValues);
                    }
                    uriInsert2 = uriInsert;
                }
                if (uriInsert2 != null) {
                    file2 = file4;
                    if (NativeGalleryUtils.WriteFileToStream(file2, context.getContentResolver().openOutputStream(uriInsert2))) {
                        contentValues.put("is_pending", (Boolean) false);
                        context.getContentResolver().update(uriInsert2, contentValues, null, null);
                        StringBuilder sb2 = new StringBuilder();
                        str4 = str6;
                        sb2.append(str4);
                        sb2.append(uriInsert2.toString());
                        Log.d("Unity", sb2.toString());
                        str8 = str8;
                        Intent intent2 = new Intent(str8);
                        intent2.setData(uriInsert2);
                        str7 = str7;
                        context2 = context;
                        context2.sendBroadcast(intent2);
                        str5 = str5;
                        str9 = str9;
                        strGetPathFromURI = NativeGalleryUtils.GetPathFromURI(context2, uriInsert2);
                        if (strGetPathFromURI != null || strGetPathFromURI.length() <= 0) {
                            strGetPathFromURI = uriInsert2.toString();
                        }
                        return strGetPathFromURI;
                    }
                    str4 = str6;
                    str7 = str7;
                    str5 = str5;
                    str8 = str8;
                    str9 = str9;
                    str10 = str10;
                    if (i == 1) {
                        Log.e("Unity", str9, e);
                    }
                    context.getContentResolver().delete(uriInsert2, null, null);
                } else {
                    str4 = str6;
                    str10 = str10;
                    str7 = str7;
                    str5 = str5;
                    str8 = str8;
                    str9 = str9;
                    file2 = file4;
                }
                if (overwriteExistingMedia) {
                    break;
                }
                i++;
                str7 = str7;
                str10 = str10;
                str6 = str4;
                file3 = file2;
                str8 = str8;
                str9 = str9;
                strSubstring3 = str3;
                str5 = str5;
                strSubstring2 = strSubstring2;
            }
        } else {
            String str12 = strSubstring2;
            String str13 = strSubstring3;
            File file5 = new File(mediaSaveOmitDCIM ? Environment.getExternalStorageDirectory() : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), directoryName);
            file5.mkdirs();
            if (str13.length() <= 0 || str12.length() <= str13.length()) {
                string = str12;
                strSubstring = string;
            } else {
                string = str12;
                strSubstring = string.substring(0, (str12.length() - str13.length()) - 1);
            }
            int i2 = 1;
            while (true) {
                file = new File(file5, string);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(strSubstring);
                int i3 = i2 + 1;
                sb3.append(i2);
                string = sb3.toString();
                if (str13.length() > 0) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(string);
                    sb4.append(".");
                    String str14 = str13;
                    sb4.append(str14);
                    String string2 = sb4.toString();
                    str = str14;
                    string = string2;
                } else {
                    str = str13;
                }
                if (!overwriteExistingMedia && file.exists()) {
                    str13 = str;
                    i2 = i3;
                }
            }
            try {
                if (NativeGalleryUtils.WriteFileToStream(file3, new FileOutputStream(file))) {
                    contentValues.put("_data", file.getAbsolutePath());
                    if (!overwriteExistingMedia) {
                        context.getContentResolver().insert(uri2, contentValues);
                    } else {
                        try {
                            cursorQuery = context.getContentResolver().query(uri2, new String[]{"_id"}, "_data=?", new String[]{contentValues.getAsString("_data")}, null);
                            if (cursorQuery != null) {
                                try {
                                    try {
                                        if (cursorQuery.moveToFirst()) {
                                            uriWithAppendedId = ContentUris.withAppendedId(uri2, cursorQuery.getLong(cursorQuery.getColumnIndex("_id")));
                                            try {
                                                Log.d("Unity", "Overwriting existing media");
                                            } catch (Exception e19) {
                                                e = e19;
                                                Log.e("Unity", "Couldn't overwrite existing media's metadata:", e);
                                                if (cursorQuery != null) {
                                                }
                                                if (uriWithAppendedId == null) {
                                                    context.getContentResolver().insert(uri2, contentValues);
                                                } else {
                                                    context.getContentResolver().update(uriWithAppendedId, contentValues, null, null);
                                                }
                                                Log.d("Unity", "Saved media to: " + file.getPath());
                                                Intent intent3 = new Intent(str8);
                                                intent3.setData(Uri.fromFile(file));
                                                context.sendBroadcast(intent3);
                                                return file.getAbsolutePath();
                                            }
                                        } else {
                                            uriWithAppendedId = null;
                                        }
                                    } catch (Exception e20) {
                                        e = e20;
                                        uriWithAppendedId = null;
                                        Log.e("Unity", "Couldn't overwrite existing media's metadata:", e);
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (uriWithAppendedId == null) {
                                            context.getContentResolver().insert(uri2, contentValues);
                                        } else {
                                            context.getContentResolver().update(uriWithAppendedId, contentValues, null, null);
                                        }
                                        Log.d("Unity", "Saved media to: " + file.getPath());
                                        Intent intent4 = new Intent(str8);
                                        intent4.setData(Uri.fromFile(file));
                                        context.sendBroadcast(intent4);
                                        return file.getAbsolutePath();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    cursor = cursorQuery;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    throw th;
                                }
                            } else {
                                uriWithAppendedId = null;
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        } catch (Exception e21) {
                            e = e21;
                            cursorQuery = null;
                        } catch (Throwable th4) {
                            th = th4;
                            cursor = null;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                        if (uriWithAppendedId == null) {
                            context.getContentResolver().insert(uri2, contentValues);
                        } else {
                            context.getContentResolver().update(uriWithAppendedId, contentValues, null, null);
                        }
                    }
                    Log.d("Unity", "Saved media to: " + file.getPath());
                    Intent intent5 = new Intent(str8);
                    intent5.setData(Uri.fromFile(file));
                    context.sendBroadcast(intent5);
                    return file.getAbsolutePath();
                }
            } catch (Exception e22) {
                Log.e("Unity", str9, e22);
            }
        }
        return "";
    }

    public static void MediaDeleteFile(Context context, String path, int mediaType) {
        if (mediaType == 1) {
            context.getContentResolver().delete(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "_data=?", new String[]{path});
        } else if (mediaType == 2) {
            context.getContentResolver().delete(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, "_data=?", new String[]{path});
        } else {
            context.getContentResolver().delete(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, "_data=?", new String[]{path});
        }
    }

    public static void PickMedia(Context context, final NativeGalleryMediaReceiver mediaReceiver, int mediaType, boolean selectMultiple, String savePath, String mime, String title) {
        if (CheckPermission(context, true, mediaType) != 1) {
            if (!selectMultiple) {
                mediaReceiver.OnMediaReceived("");
                return;
            } else {
                mediaReceiver.OnMultipleMediaReceived("");
                return;
            }
        }
        Bundle bundle = new Bundle();
        bundle.putInt(NativeGalleryMediaPickerFragment.MEDIA_TYPE_ID, mediaType);
        bundle.putBoolean(NativeGalleryMediaPickerFragment.SELECT_MULTIPLE_ID, selectMultiple);
        bundle.putString(NativeGalleryMediaPickerFragment.SAVE_PATH_ID, savePath);
        bundle.putString(NativeGalleryMediaPickerFragment.MIME_ID, mime);
        bundle.putString(NativeGalleryMediaPickerFragment.TITLE_ID, title);
        NativeGalleryMediaPickerFragment nativeGalleryMediaPickerFragment = new NativeGalleryMediaPickerFragment(mediaReceiver);
        nativeGalleryMediaPickerFragment.setArguments(bundle);
        ((Activity) context).getFragmentManager().beginTransaction().add(0, nativeGalleryMediaPickerFragment).commit();
    }

    public static int CheckPermission(Context context, final boolean readPermission, final int mediaType) {
        if (Build.VERSION.SDK_INT < 23 || PermissionFreeMode) {
            return 1;
        }
        if (!readPermission) {
            if (Build.VERSION.SDK_INT >= 29) {
                return 1;
            }
            if (context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                return 0;
            }
        }
        if (Build.VERSION.SDK_INT < 33 || context.getApplicationInfo().targetSdkVersion < 33) {
            if (context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                return 0;
            }
        } else if (Build.VERSION.SDK_INT < 34) {
            if ((mediaType & 1) == 1 && context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0) {
                return 0;
            }
            if ((mediaType & 2) == 2 && context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                return 0;
            }
            if ((mediaType & 4) == 4 && context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                return 0;
            }
        }
        return 1;
    }

    public static void RequestPermission(Context context, final NativeGalleryPermissionReceiver permissionReceiver, final boolean readPermission, final int mediaType, final int lastCheckResult) {
        if (CheckPermission(context, readPermission, mediaType) == 1) {
            permissionReceiver.OnPermissionResult(1);
            return;
        }
        if (lastCheckResult == 0) {
            permissionReceiver.OnPermissionResult(0);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(NativeGalleryPermissionFragment.READ_PERMISSION_ONLY, readPermission);
        bundle.putInt(NativeGalleryPermissionFragment.MEDIA_TYPE_ID, mediaType);
        NativeGalleryPermissionFragment nativeGalleryPermissionFragment = new NativeGalleryPermissionFragment(permissionReceiver);
        nativeGalleryPermissionFragment.setArguments(bundle);
        ((Activity) context).getFragmentManager().beginTransaction().add(0, nativeGalleryPermissionFragment).commit();
    }

    public static void OpenSettings(Context context) {
        Uri uriFromParts = Uri.fromParts("package", context.getPackageName(), null);
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(uriFromParts);
        context.startActivity(intent);
    }

    public static String GetMimeTypeFromExtension(String extension) {
        String mimeTypeFromExtension;
        return (extension == null || extension.length() == 0 || (mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(extension.toLowerCase(Locale.ENGLISH))) == null) ? "" : mimeTypeFromExtension;
    }

    public static String LoadImageAtPath(Context context, String path, final String temporaryFilePath, final int maxSize) {
        return NativeGalleryUtils.LoadImageAtPath(context, path, temporaryFilePath, maxSize);
    }

    public static String GetImageProperties(Context context, final String path) {
        return NativeGalleryUtils.GetImageProperties(context, path);
    }

    public static String GetVideoProperties(Context context, final String path) {
        return NativeGalleryUtils.GetVideoProperties(context, path);
    }

    public static String GetVideoThumbnail(Context context, final String path, final String savePath, final boolean saveAsJpeg, int maxSize, double captureTime) {
        return NativeGalleryUtils.GetVideoThumbnail(context, path, savePath, saveAsJpeg, maxSize, captureTime);
    }
}
