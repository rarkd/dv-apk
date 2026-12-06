package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.hardware.SensorManager;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.appsflyer.AFLogger;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.io.encoding.Base64;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1qSDK extends HashMap<String, Object> {
    private static int $10 = 0;
    private static int $11 = 1;
    private static char AFInAppEventType = 0;
    private static char AFKeystoreWrapper = 0;
    private static int AFLogger = 0;
    private static byte[] d = null;
    private static int e = 0;
    private static int force = 0;
    private static char registerClient = 0;
    private static int unregisterClient = 0;
    private static short[] v = null;
    private static char valueOf = 0;
    private static int w = 1;
    private final Map<String, Object> AFInAppEventParameterName;
    private final Context values;

    static {
        AFInAppEventType();
        ViewConfiguration.getScrollDefaultDelay();
        Gravity.getAbsoluteGravity(0, 0);
        Color.red(0);
        ViewConfiguration.getFadingEdgeLength();
        TextUtils.indexOf("", "", 0, 0);
        TypedValue.complexToFraction(0, 0.0f, 0.0f);
        TextUtils.indexOf("", "", 0);
        View.resolveSize(0, 0);
        TextUtils.indexOf("", "", 0, 0);
        ExpandableListView.getPackedPositionType(0L);
        Color.red(0);
        TextUtils.indexOf((CharSequence) "", '0', 0, 0);
        Color.blue(0);
        TextUtils.indexOf("", "", 0);
        TextUtils.indexOf("", "");
        TextUtils.getOffsetAfter("", 0);
        View.resolveSize(0, 0);
        TextUtils.indexOf("", "", 0);
        TextUtils.indexOf((CharSequence) "", '0');
        int i = force + 17;
        w = i % 128;
        int i2 = i % 2;
    }

    static void AFInAppEventType() {
        AFKeystoreWrapper = (char) 24264;
        registerClient = (char) 63721;
        AFInAppEventType = (char) 5476;
        valueOf = (char) 64623;
        e = -1309634689;
        AFLogger = 1099409257;
        unregisterClient = -804683925;
        d = new byte[]{-56, -79, -7, 0, -5, 84, -92, Ascii.EM, -13, SignedBytes.MAX_POWER_OF_TWO, -77, 10, -13, SignedBytes.MAX_POWER_OF_TWO, -78, -14, 6, -10, Ascii.CAN, -4, Ascii.RS, -12, 2, Ascii.SI, 68, -79, Ascii.FF, -14, 8, 5, -16, 71, -92, Ascii.EM, 19, Ascii.DC2, -47, -21, Ascii.FS, Ascii.SI, 68, -105, 113, -68, -73, -90, -71, -80, -69, -112, -56, -10, 101, -87, -80, -85, 4, 84, -55, -93, -16, 99, -70, -93, -16, 98, -94, -74, -90, -56, -84, -50, -92, -78, -65, -12, 97, -68, -94, -72, -75, -96, -85, -85, -85, 118, -88, -111, Ascii.GS, 59, 49, -16, 41, Ascii.EM, Ascii.NAK, 56, 57, -12, 45, 45, 37, 43, 34, 43, 34, 35, 44, -7, Ascii.RS, Ascii.FS, -4, 83, -49, 6, Ascii.SI, 92, -50, Ascii.SO, 2, -14, Ascii.DC4, -8, Ascii.SUB, -16, Ascii.RS, Ascii.VT, SignedBytes.MAX_POWER_OF_TWO, -51, 8, Ascii.SO, 4, 1, Ascii.FF, 67, -52, -7, Ascii.RS, Ascii.FS, Ascii.FS, 37, -19, -25, Ascii.CAN, Ascii.VT, 53, 59, 60, Ascii.SO, 103, 34, 7, 102, 62, Base64.padSymbol, 55, -15, 54, 62, 57, 59, Base64.padSymbol, 84, 106, 102, 116, 88, 122, 82, 100, 97, 86, -7, -73, -85, Ascii.SO, Ascii.SO, Ascii.SO, Ascii.SO, Ascii.SO, Ascii.SO, Ascii.SO, Ascii.SO, Ascii.SO, Ascii.SO, Ascii.SO};
    }

    public AFd1qSDK(Map<String, Object> map, Context context) {
        this.AFInAppEventParameterName = map;
        this.values = context;
        put(valueOf(), AFInAppEventParameterName());
    }

    private static StringBuilder AFKeystoreWrapper(String... strArr) throws Exception {
        int i;
        ArrayList arrayList = new ArrayList();
        int length = strArr.length;
        for (int i2 = 0; i2 < 3; i2++) {
            arrayList.add(Integer.valueOf(strArr[i2].length()));
        }
        Collections.sort(arrayList);
        int iIntValue = ((Integer) arrayList.get(0)).intValue();
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        while (i3 < iIntValue) {
            int length2 = strArr.length;
            Integer numValueOf = null;
            int i4 = 0;
            while (true) {
                if ((i4 < 3 ? 'B' : '9') != 'B') {
                    break;
                }
                int i5 = w + ModuleDescriptor.MODULE_VERSION;
                force = i5 % 128;
                int i6 = i5 % 2;
                int iCharAt = strArr[i4].charAt(i3);
                if (numValueOf != null) {
                    iCharAt ^= numValueOf.intValue();
                    i = force + 57;
                    w = i % 128;
                } else {
                    i = w + 13;
                    force = i % 128;
                }
                int i7 = i % 2;
                numValueOf = Integer.valueOf(iCharAt);
                i4++;
            }
            sb.append(Integer.toHexString(numValueOf.intValue()));
            i3++;
            int i8 = w + 55;
            force = i8 % 128;
            int i9 = i8 % 2;
        }
        return sb;
    }

    private String valueOf() {
        int i = force + 89;
        w = i % 128;
        int i2 = i % 2;
        try {
            String string = Integer.toString(Build.VERSION.SDK_INT);
            Map<String, Object> map = this.AFInAppEventParameterName;
            Object[] objArr = new Object[1];
            a("뷍獃㟧껳皵蘨㐬疒刊\ue36fҸ\uf739", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 11, objArr);
            String string2 = map.get(((String) objArr[0]).intern()).toString();
            Map<String, Object> map2 = this.AFInAppEventParameterName;
            Object[] objArr2 = new Object[1];
            a("踄\ue9ed嵨뼦瘺\uf25e", 4 - TextUtils.lastIndexOf("", '0', 0), objArr2);
            String string3 = map2.get(((String) objArr2[0]).intern()).toString();
            if (string3 == null) {
                Object[] objArr3 = new Object[1];
                a("庍Ͱ븅鼂稰\ueec8\ue3ac샡", 8 - ExpandableListView.getPackedPositionType(0L), objArr3);
                string3 = ((String) objArr3[0]).intern();
            }
            StringBuilder sb = new StringBuilder(string2);
            sb.reverse();
            StringBuilder sbAFKeystoreWrapper = AFKeystoreWrapper(string, string3, sb.toString());
            int length = sbAFKeystoreWrapper.length();
            if (length <= 4) {
                while (true) {
                    if ((length < 4 ? 'V' : 'N') == 'N') {
                        break;
                    }
                    length++;
                    sbAFKeystoreWrapper.append('1');
                    int i3 = w + 25;
                    force = i3 % 128;
                    int i4 = i3 % 2;
                }
            } else {
                int i5 = force + 5;
                w = i5 % 128;
                if (i5 % 2 == 0) {
                    sbAFKeystoreWrapper.delete(2, length);
                } else {
                    sbAFKeystoreWrapper.delete(4, length);
                }
            }
            Object[] objArr4 = new Object[1];
            b((short) (TextUtils.getOffsetAfter("", 0) + 59), (byte) View.MeasureSpec.getSize(0), 1852909574 - (ViewConfiguration.getTouchSlop() >> 8), (-100) - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 260626319 - (ViewConfiguration.getFadingEdgeLength() >> 16), objArr4);
            sbAFKeystoreWrapper.insert(0, ((String) objArr4[0]).intern());
            return sbAFKeystoreWrapper.toString();
        } catch (Exception e2) {
            Object[] objArr5 = new Object[1];
            b((short) ((-2) - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), (byte) (ViewConfiguration.getPressedStateDuration() >> 16), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1852909499, TextUtils.indexOf((CharSequence) "", '0') - 62, 260626321 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr5);
            AFLogger.afErrorLogForExcManagerOnly(((String) objArr5[0]).intern(), e2);
            StringBuilder sb2 = new StringBuilder();
            Object[] objArr6 = new Object[1];
            b((short) (ExpandableListView.getPackedPositionChild(0L) + 78), (byte) (ViewConfiguration.getTouchSlop() >> 8), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1852909568, (-61) - TextUtils.getTrimmedLength(""), 260626360 - TextUtils.indexOf("", "", 0), objArr6);
            sb2.append(((String) objArr6[0]).intern());
            sb2.append(e2);
            AFLogger.afRDLog(sb2.toString());
            Object[] objArr7 = new Object[1];
            b((short) (TextUtils.indexOf((CharSequence) "", '0', 0) + 92), (byte) KeyEvent.normalizeMetaState(0), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1852909573, (-97) - TextUtils.lastIndexOf("", '0', 0), (ViewConfiguration.getEdgeSlop() >> 16) + 260626401, objArr7);
            return ((String) objArr7[0]).intern();
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0267  */
    private String AFInAppEventParameterName() {
        String string;
        int i;
        try {
            Map<String, Object> map = this.AFInAppEventParameterName;
            Object[] objArr = new Object[1];
            a("뷍獃㟧껳皵蘨㐬疒刊\ue36fҸ\uf739", 12 - View.getDefaultSize(0, 0), objArr);
            String string2 = map.get(((String) objArr[0]).intern()).toString();
            Map<String, Object> map2 = this.AFInAppEventParameterName;
            Object[] objArr2 = new Object[1];
            b((short) (Color.argb(0, 0, 0, 0) - 34), (byte) View.MeasureSpec.makeMeasureSpec(0, 0), 1852909569 - Color.red(0), (-87) - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), Gravity.getAbsoluteGravity(0, 0) + 260626407, objArr2);
            String string3 = map2.get(((String) objArr2[0]).intern()).toString();
            Object[] objArr3 = new Object[1];
            b((short) ((-43) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), (byte) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 1852909521 + View.resolveSizeAndState(0, 0, 0), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) - 96, 260626421 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr3);
            String strIntern = ((String) objArr3[0]).intern();
            Object[] objArr4 = new Object[1];
            a("툸班롚뷜찻憕", AndroidCharacter.getMirror('0') - '+', objArr4);
            String strReplaceAll = strIntern.replaceAll(((String) objArr4[0]).intern(), "");
            StringBuilder sb = new StringBuilder();
            sb.append(string2);
            sb.append(string3);
            sb.append(strReplaceAll);
            String strAFInAppEventType = AFb1mSDK.AFInAppEventType(sb.toString());
            StringBuilder sb2 = new StringBuilder("");
            sb2.append(strAFInAppEventType.substring(0, 16));
            string = sb2.toString();
        } catch (Exception e2) {
            Object[] objArr5 = new Object[1];
            b((short) ((-7) - (ViewConfiguration.getKeyRepeatDelay() >> 16)), (byte) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 1852909570 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (-65) - View.getDefaultSize(0, 0), ((Process.getThreadPriority(0) + 20) >> 6) + 260626426, objArr5);
            AFLogger.afErrorLogForExcManagerOnly(((String) objArr5[0]).intern(), e2);
            StringBuilder sb3 = new StringBuilder();
            Object[] objArr6 = new Object[1];
            a("ᅍ\udb2b\ue21f\u2d74Ⱀ㪼\uee37モ\ue460ᑱ㴸酎킂䓓棘ᐵ幉㓒梑鋺겗裘ॐ얋穏濛甘ꪘⴸ娯ퟺ믚㵗絻噬\uf367䮓빴슆鯋窩㝡孚ﵟ", TextUtils.indexOf("", "") + 44, objArr6);
            sb3.append(((String) objArr6[0]).intern());
            sb3.append(e2);
            AFLogger.afRDLog(sb3.toString());
            StringBuilder sb4 = new StringBuilder("");
            Object[] objArr7 = new Object[1];
            b((short) ((-52) - (ViewConfiguration.getKeyRepeatDelay() >> 16)), (byte) (TextUtils.lastIndexOf("", '0') + 1), 1852909565 - (ViewConfiguration.getScrollBarSize() >> 8), (ViewConfiguration.getDoubleTapTimeout() >> 16) - 85, 260626462 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), objArr7);
            sb4.append(((String) objArr7[0]).intern());
            string = sb4.toString();
        }
        String str = string;
        try {
            Context context = this.values;
            Object[] objArr8 = new Object[1];
            a("嵨뼦嚛䞔\u0d45梒㛖ఒ棘ᐵ\u1cce켻\u12c1콂尣\u0ff7䈧焥섍兪譵\uedc0偟찚嘽丢\ue950ᔢ\ue27f靚쓛塰蓐沨ꧏꛘ褏\uec5b", (ViewConfiguration.getTapTimeout() >> 16) + 37, objArr8);
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter(((String) objArr8[0]).intern()));
            int intExtra = -2700;
            if (intentRegisterReceiver != null) {
                int i2 = force + 57;
                w = i2 % 128;
                int i3 = i2 % 2;
                Object[] objArr9 = new Object[1];
                b((short) ((-103) - (ViewConfiguration.getPressedStateDuration() >> 16)), (byte) Drawable.resolveOpacity(0, 0), (Process.myPid() >> 22) + 1852909583, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) - 91, 260626480 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr9);
                intExtra = intentRegisterReceiver.getIntExtra(((String) objArr9[0]).intern(), -2700);
            }
            String str2 = this.values.getApplicationInfo().nativeLibraryDir;
            if (str2 != null) {
                Object[] objArr10 = new Object[1];
                b((short) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 7), (byte) ((-1) - TextUtils.indexOf((CharSequence) "", '0')), ((Process.getThreadPriority(0) + 20) >> 6) + 1852909587, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) - 100, (Process.myPid() >> 22) + 260626490, objArr10);
                if (!(str2.contains(((String) objArr10[0]).intern()))) {
                    i = 0;
                } else {
                    int i4 = force + 19;
                    w = i4 % 128;
                    int i5 = i4 % 2;
                    i = 1;
                }
            } else {
                i = 0;
            }
            Context context2 = this.values;
            Object[] objArr11 = new Object[1];
            a("⏺㷱ᖇ\u0b8c흀ẅ", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 6, objArr11);
            int size = ((SensorManager) context2.getSystemService(((String) objArr11[0]).intern())).getSensorList(-1).size();
            StringBuilder sb5 = new StringBuilder();
            Object[] objArr12 = new Object[1];
            a("䷈䦏", (ViewConfiguration.getTapTimeout() >> 16) + 1, objArr12);
            sb5.append(((String) objArr12[0]).intern());
            sb5.append(intExtra);
            Object[] objArr13 = new Object[1];
            b((short) (Gravity.getAbsoluteGravity(0, 0) - 83), (byte) (ExpandableListView.getPackedPositionChild(0L) + 1), 1852909505 - TextUtils.getOffsetBefore("", 0), (-101) - TextUtils.getCapsMode("", 0, 0), TextUtils.indexOf("", "") + 260626492, objArr13);
            sb5.append(((String) objArr13[0]).intern());
            sb5.append(i);
            Object[] objArr14 = new Object[1];
            a("ß㝖", 1 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), objArr14);
            sb5.append(((String) objArr14[0]).intern());
            sb5.append(size);
            Object[] objArr15 = new Object[1];
            a("ᶹ㽵", 2 - View.MeasureSpec.getSize(0), objArr15);
            sb5.append(((String) objArr15[0]).intern());
            sb5.append(this.AFInAppEventParameterName.size());
            String string4 = sb5.toString();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            byte[] bArrValues = AFa1ySDK.values(AFa1ySDK.AFKeystoreWrapper(string4));
            StringBuilder sb7 = new StringBuilder();
            int length = bArrValues.length;
            int i6 = 0;
            while (true) {
                if ((i6 < length ? (char) 15 : 'Q') == 'Q') {
                    sb6.append(sb7.toString());
                    String string5 = sb6.toString();
                    int i7 = force + 9;
                    w = i7 % 128;
                    int i8 = i7 % 2;
                    return string5;
                }
                String hexString = Integer.toHexString(bArrValues[i6]);
                if (hexString.length() == 1) {
                    hexString = "0".concat(String.valueOf(hexString));
                }
                sb7.append(hexString);
                i6++;
            }
        } catch (Exception e3) {
            Object[] objArr16 = new Object[1];
            a("걠\ue0a1䖂\ueeac\ueff2Ѿ鯥\ueaf3\ue575鹋㵗絻꒶頙흀ẅ", KeyEvent.normalizeMetaState(0) + 16, objArr16);
            AFLogger.afErrorLogForExcManagerOnly(((String) objArr16[0]).intern(), e3);
            StringBuilder sb8 = new StringBuilder();
            Object[] objArr17 = new Object[1];
            a("ᅍ\udb2b\ue21f\u2d74Ⱀ㪼\uee37モ\ue460ᑱ㴸酎킂䓓棘ᐵ幉㓒梑鋺겗裘ॐ얋穏濛甘ꪘⴸ娯ퟺ믚㵗絻噬\uf367䮓빴슆鯋窩㝡孚ﵟ", 44 - (ViewConfiguration.getTouchSlop() >> 8), objArr17);
            sb8.append(((String) objArr17[0]).intern());
            sb8.append(e3);
            AFLogger.afRDLog(sb8.toString());
            StringBuilder sb9 = new StringBuilder();
            sb9.append(str);
            Object[] objArr18 = new Object[1];
            a("揄⇕䓏錨\uf8cf瓆㡡冔自馷(㺣頶⥓炯䍄", 16 - (ViewConfiguration.getScrollBarSize() >> 8), objArr18);
            sb9.append(((String) objArr18[0]).intern());
            return sb9.toString();
        }
    }

    public static class AFa1ySDK {
        static byte[] AFKeystoreWrapper(String str) throws Exception {
            return str.getBytes(Charset.defaultCharset());
        }

        static byte[] values(byte[] bArr) throws Exception {
            for (int i = 0; i < bArr.length; i++) {
                bArr[i] = (byte) (bArr[i] ^ ((i % 2) + 42));
            }
            return bArr;
        }
    }

    private static void a(String str, int i, Object[] objArr) {
        Object charArray;
        int i2 = 2;
        if ((str != null ? 'O' : '%') != 'O') {
            charArray = str;
        } else {
            charArray = str.toCharArray();
            int i3 = $10 + 109;
            $11 = i3 % 128;
            int i4 = i3 % 2;
        }
        char[] cArr = (char[]) charArray;
        AFj1pSDK aFj1pSDK = new AFj1pSDK();
        char[] cArr2 = new char[cArr.length];
        aFj1pSDK.AFKeystoreWrapper = 0;
        char[] cArr3 = new char[2];
        int i5 = $10 + 65;
        $11 = i5 % 128;
        int i6 = i5 % 2;
        while (true) {
            if (aFj1pSDK.AFKeystoreWrapper >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            cArr3[0] = cArr[aFj1pSDK.AFKeystoreWrapper];
            cArr3[1] = cArr[aFj1pSDK.AFKeystoreWrapper + 1];
            int i7 = 58224;
            int i8 = 0;
            while (true) {
                if ((i8 < 16 ? '7' : (char) 15) != 15) {
                    int i9 = $11;
                    int i10 = i9 + 1;
                    $10 = i10 % 128;
                    int i11 = i10 % i2;
                    char c = cArr3[1];
                    char c2 = cArr3[0];
                    char c3 = (char) (c - (((c2 + i7) ^ ((c2 << 4) + ((char) (((long) valueOf) ^ (-153834358171198606L))))) ^ ((c2 >>> 5) + ((char) (((long) registerClient) ^ (-153834358171198606L))))));
                    cArr3[1] = c3;
                    cArr3[0] = (char) (c2 - (((c3 >>> 5) + ((char) (((long) AFKeystoreWrapper) ^ (-153834358171198606L)))) ^ ((c3 + i7) ^ ((c3 << 4) + ((char) (((long) AFInAppEventType) ^ (-153834358171198606L)))))));
                    i7 -= 40503;
                    i8++;
                    int i12 = i9 + 31;
                    $10 = i12 % 128;
                    int i13 = i12 % 2;
                    cArr2 = cArr2;
                    i2 = 2;
                }
            }
            char[] cArr4 = cArr2;
            cArr4[aFj1pSDK.AFKeystoreWrapper] = cArr3[0];
            cArr4[aFj1pSDK.AFKeystoreWrapper + 1] = cArr3[1];
            aFj1pSDK.AFKeystoreWrapper += 2;
            cArr2 = cArr4;
            i2 = 2;
        }
    }

    private static void b(short s, byte b, int i, int i2, int i3, Object[] objArr) {
        boolean z;
        int length;
        byte[] bArr;
        int i4;
        AFj1nSDK aFj1nSDK = new AFj1nSDK();
        StringBuilder sb = new StringBuilder();
        int i5 = i2 + ((int) (((long) AFLogger) ^ 7817788349036865294L));
        if ((i5 == -1 ? 'I' : (char) 3) != 'I') {
            z = false;
        } else {
            int i6 = $11 + 29;
            $10 = i6 % 128;
            int i7 = i6 % 2;
            z = true;
        }
        if (z) {
            byte[] bArr2 = d;
            if (!(bArr2 == null)) {
                int i8 = $11 + 1;
                $10 = i8 % 128;
                if (i8 % 2 != 0) {
                    length = bArr2.length;
                    bArr = new byte[length];
                    i4 = 1;
                } else {
                    length = bArr2.length;
                    bArr = new byte[length];
                    i4 = 0;
                }
                while (true) {
                    if (!(i4 < length)) {
                        break;
                    }
                    bArr[i4] = (byte) (((long) bArr2[i4]) ^ 7817788349036865294L);
                    i4++;
                }
                bArr2 = bArr;
            }
            if ((bArr2 != null ? 'T' : (char) 0) != 0) {
                i5 = (byte) (((byte) (((long) d[i3 + ((int) (((long) e) ^ 7817788349036865294L))]) ^ 7817788349036865294L)) + ((int) (((long) AFLogger) ^ 7817788349036865294L)));
            } else {
                i5 = (short) (((short) (((long) v[i3 + ((int) (((long) e) ^ 7817788349036865294L))]) ^ 7817788349036865294L)) + ((int) (((long) AFLogger) ^ 7817788349036865294L)));
                int i9 = $10 + 35;
                $11 = i9 % 128;
                int i10 = i9 % 2;
            }
        }
        if (i5 > 0) {
            int i11 = $11 + 125;
            $10 = i11 % 128;
            int i12 = i11 % 2;
            aFj1nSDK.AFInAppEventParameterName = ((i3 + i5) - 2) + ((int) (((long) e) ^ 7817788349036865294L)) + (z ? 1 : 0);
            aFj1nSDK.valueOf = (char) (((int) (((long) unregisterClient) ^ 7817788349036865294L)) + i);
            sb.append(aFj1nSDK.valueOf);
            aFj1nSDK.values = aFj1nSDK.valueOf;
            byte[] bArr3 = d;
            if (bArr3 != null) {
                int length2 = bArr3.length;
                byte[] bArr4 = new byte[length2];
                int i13 = 0;
                while (true) {
                    if ((i13 < length2 ? (char) 0 : 'K') != 0) {
                        break;
                    }
                    bArr4[i13] = (byte) (((long) bArr3[i13]) ^ 7817788349036865294L);
                    i13++;
                }
                bArr3 = bArr4;
            }
            boolean z2 = (bArr3 != null ? 'B' : '@') == 'B';
            aFj1nSDK.AFKeystoreWrapper = 1;
            while (aFj1nSDK.AFKeystoreWrapper < i5) {
                if (z2) {
                    byte[] bArr5 = d;
                    int i14 = aFj1nSDK.AFInAppEventParameterName;
                    aFj1nSDK.AFInAppEventParameterName = i14 - 1;
                    aFj1nSDK.valueOf = (char) (aFj1nSDK.values + (((byte) (((byte) (((long) bArr5[i14]) ^ 7817788349036865294L)) + s)) ^ b));
                } else {
                    short[] sArr = v;
                    int i15 = aFj1nSDK.AFInAppEventParameterName;
                    aFj1nSDK.AFInAppEventParameterName = i15 - 1;
                    aFj1nSDK.valueOf = (char) (aFj1nSDK.values + (((short) (((short) (((long) sArr[i15]) ^ 7817788349036865294L)) + s)) ^ b));
                }
                sb.append(aFj1nSDK.valueOf);
                aFj1nSDK.values = aFj1nSDK.valueOf;
                aFj1nSDK.AFKeystoreWrapper++;
            }
        }
        objArr[0] = sb.toString();
    }
}
