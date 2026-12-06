package org.cocos2dx.okio;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class Options extends AbstractList<ByteString> implements RandomAccess {
    final ByteString[] byteStrings;
    final int[] trie;

    private Options(ByteString[] byteStringArr, int[] iArr) {
        this.byteStrings = byteStringArr;
        this.trie = iArr;
    }

    private static void buildTrieRecursive(long j2, Buffer buffer, int i2, List<ByteString> list, int i3, int i4, List<Integer> list2) {
        int iIntValue;
        int i5;
        int i6;
        int i7;
        if (i3 >= i4) {
            throw new AssertionError();
        }
        for (int i8 = i3; i8 < i4; i8++) {
            if (list.get(i8).size() < i2) {
                throw new AssertionError();
            }
        }
        ByteString byteString = list.get(i3);
        ByteString byteString2 = list.get(i4 - 1);
        if (i2 == byteString.size()) {
            int i9 = i3 + 1;
            i5 = i9;
            iIntValue = list2.get(i3).intValue();
            byteString = list.get(i9);
        } else {
            iIntValue = -1;
            i5 = i3;
        }
        if (byteString.getByte(i2) == byteString2.getByte(i2)) {
            int iMin = Math.min(byteString.size(), byteString2.size());
            int i10 = 0;
            for (int i11 = i2; i11 < iMin && byteString.getByte(i11) == byteString2.getByte(i11); i11++) {
                i10++;
            }
            long jIntCount = 1 + j2 + ((long) intCount(buffer)) + 2 + ((long) i10);
            buffer.writeInt(-i10);
            buffer.writeInt(iIntValue);
            int i12 = i2;
            while (true) {
                i6 = i2 + i10;
                if (i12 >= i6) {
                    break;
                }
                buffer.writeInt(byteString.getByte(i12) & 255);
                i12++;
            }
            if (i5 + 1 == i4) {
                if (i6 != list.get(i5).size()) {
                    throw new AssertionError();
                }
                buffer.writeInt(list2.get(i5).intValue());
                return;
            } else {
                Buffer buffer2 = new Buffer();
                buffer.writeInt((int) ((((long) intCount(buffer2)) + jIntCount) * (-1)));
                buildTrieRecursive(jIntCount, buffer2, i6, list, i5, i4, list2);
                buffer.write(buffer2, buffer2.size());
                return;
            }
        }
        int i13 = 1;
        for (int i14 = i5 + 1; i14 < i4; i14++) {
            if (list.get(i14 - 1).getByte(i2) != list.get(i14).getByte(i2)) {
                i13++;
            }
        }
        long jIntCount2 = j2 + ((long) intCount(buffer)) + 2 + ((long) (i13 * 2));
        buffer.writeInt(i13);
        buffer.writeInt(iIntValue);
        for (int i15 = i5; i15 < i4; i15++) {
            byte b2 = list.get(i15).getByte(i2);
            if (i15 == i5 || b2 != list.get(i15 - 1).getByte(i2)) {
                buffer.writeInt(b2 & 255);
            }
        }
        Buffer buffer3 = new Buffer();
        int i16 = i5;
        while (i16 < i4) {
            byte b3 = list.get(i16).getByte(i2);
            int i17 = i16 + 1;
            int i18 = i17;
            while (true) {
                if (i18 >= i4) {
                    i7 = i4;
                    break;
                } else {
                    if (b3 != list.get(i18).getByte(i2)) {
                        i7 = i18;
                        break;
                    }
                    i18++;
                }
            }
            if (i17 == i7 && i2 + 1 == list.get(i16).size()) {
                buffer.writeInt(list2.get(i16).intValue());
            } else {
                buffer.writeInt((int) ((((long) intCount(buffer3)) + jIntCount2) * (-1)));
                buildTrieRecursive(jIntCount2, buffer3, i2 + 1, list, i16, i7, list2);
            }
            buffer3 = buffer3;
            i16 = i7;
        }
        Buffer buffer4 = buffer3;
        buffer.write(buffer4, buffer4.size());
    }

    private static int intCount(Buffer buffer) {
        return (int) (buffer.size() / 4);
    }

    public static Options of(ByteString... byteStringArr) {
        if (byteStringArr.length == 0) {
            return new Options(new ByteString[0], new int[]{0, -1});
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(byteStringArr));
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.add(-1);
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.set(Collections.binarySearch(arrayList, byteStringArr[i3]), Integer.valueOf(i3));
        }
        if (((ByteString) arrayList.get(0)).size() == 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        int i4 = 0;
        while (i4 < arrayList.size()) {
            ByteString byteString = (ByteString) arrayList.get(i4);
            int i5 = i4 + 1;
            int i6 = i5;
            while (i6 < arrayList.size()) {
                ByteString byteString2 = (ByteString) arrayList.get(i6);
                if (!byteString2.startsWith(byteString)) {
                    break;
                }
                if (byteString2.size() == byteString.size()) {
                    throw new IllegalArgumentException("duplicate option: " + byteString2);
                }
                if (((Integer) arrayList2.get(i6)).intValue() > ((Integer) arrayList2.get(i4)).intValue()) {
                    arrayList.remove(i6);
                    arrayList2.remove(i6);
                } else {
                    i6++;
                }
            }
            i4 = i5;
        }
        Buffer buffer = new Buffer();
        buildTrieRecursive(0L, buffer, 0, arrayList, 0, arrayList.size(), arrayList2);
        int iIntCount = intCount(buffer);
        int[] iArr = new int[iIntCount];
        for (int i7 = 0; i7 < iIntCount; i7++) {
            iArr[i7] = buffer.readInt();
        }
        if (buffer.exhausted()) {
            return new Options((ByteString[]) byteStringArr.clone(), iArr);
        }
        throw new AssertionError();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.byteStrings.length;
    }

    @Override // java.util.AbstractList, java.util.List
    public ByteString get(int i2) {
        return this.byteStrings[i2];
    }
}
