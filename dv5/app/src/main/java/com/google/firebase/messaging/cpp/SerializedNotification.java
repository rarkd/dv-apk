package com.google.firebase.messaging.cpp;

import com.google.flatbuffers.BaseVector;
import com.google.flatbuffers.Constants;
import com.google.flatbuffers.FlatBufferBuilder;
import com.google.flatbuffers.StringVector;
import com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class SerializedNotification extends Table {
    public static void ValidateVersion() {
        Constants.FLATBUFFERS_1_12_0();
    }

    public static SerializedNotification getRootAsSerializedNotification(ByteBuffer _bb) {
        return getRootAsSerializedNotification(_bb, new SerializedNotification());
    }

    public static SerializedNotification getRootAsSerializedNotification(ByteBuffer _bb, SerializedNotification obj) {
        _bb.order(ByteOrder.LITTLE_ENDIAN);
        return obj.__assign(_bb.getInt(_bb.position()) + _bb.position(), _bb);
    }

    public void __init(int _i, ByteBuffer _bb) {
        __reset(_i, _bb);
    }

    public SerializedNotification __assign(int _i, ByteBuffer _bb) {
        __init(_i, _bb);
        return this;
    }

    public String title() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer titleAsByteBuffer() {
        return __vector_as_bytebuffer(4, 1);
    }

    public ByteBuffer titleInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 4, 1);
    }

    public String body() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer bodyAsByteBuffer() {
        return __vector_as_bytebuffer(6, 1);
    }

    public ByteBuffer bodyInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 6, 1);
    }

    public String icon() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer iconAsByteBuffer() {
        return __vector_as_bytebuffer(8, 1);
    }

    public ByteBuffer iconInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 8, 1);
    }

    public String sound() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer soundAsByteBuffer() {
        return __vector_as_bytebuffer(10, 1);
    }

    public ByteBuffer soundInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 10, 1);
    }

    public String badge() {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer badgeAsByteBuffer() {
        return __vector_as_bytebuffer(12, 1);
    }

    public ByteBuffer badgeInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 12, 1);
    }

    public String tag() {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer tagAsByteBuffer() {
        return __vector_as_bytebuffer(14, 1);
    }

    public ByteBuffer tagInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 14, 1);
    }

    public String color() {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer colorAsByteBuffer() {
        return __vector_as_bytebuffer(16, 1);
    }

    public ByteBuffer colorInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 16, 1);
    }

    public String clickAction() {
        int i__offset = __offset(18);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer clickActionAsByteBuffer() {
        return __vector_as_bytebuffer(18, 1);
    }

    public ByteBuffer clickActionInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 18, 1);
    }

    public String bodyLocKey() {
        int i__offset = __offset(20);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer bodyLocKeyAsByteBuffer() {
        return __vector_as_bytebuffer(20, 1);
    }

    public ByteBuffer bodyLocKeyInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 20, 1);
    }

    public String bodyLocArgs(int j) {
        int i__offset = __offset(22);
        if (i__offset != 0) {
            return __string(__vector(i__offset) + (j * 4));
        }
        return null;
    }

    public int bodyLocArgsLength() {
        int i__offset = __offset(22);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public StringVector bodyLocArgsVector() {
        return bodyLocArgsVector(new StringVector());
    }

    public StringVector bodyLocArgsVector(StringVector obj) {
        int i__offset = __offset(22);
        if (i__offset != 0) {
            return obj.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public String titleLocKey() {
        int i__offset = __offset(24);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer titleLocKeyAsByteBuffer() {
        return __vector_as_bytebuffer(24, 1);
    }

    public ByteBuffer titleLocKeyInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 24, 1);
    }

    public String titleLocArgs(int j) {
        int i__offset = __offset(26);
        if (i__offset != 0) {
            return __string(__vector(i__offset) + (j * 4));
        }
        return null;
    }

    public int titleLocArgsLength() {
        int i__offset = __offset(26);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public StringVector titleLocArgsVector() {
        return titleLocArgsVector(new StringVector());
    }

    public StringVector titleLocArgsVector(StringVector obj) {
        int i__offset = __offset(26);
        if (i__offset != 0) {
            return obj.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public String androidChannelId() {
        int i__offset = __offset(28);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer androidChannelIdAsByteBuffer() {
        return __vector_as_bytebuffer(28, 1);
    }

    public ByteBuffer androidChannelIdInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 28, 1);
    }

    public static int createSerializedNotification(FlatBufferBuilder builder, int titleOffset, int bodyOffset, int iconOffset, int soundOffset, int badgeOffset, int tagOffset, int colorOffset, int click_actionOffset, int body_loc_keyOffset, int body_loc_argsOffset, int title_loc_keyOffset, int title_loc_argsOffset, int android_channel_idOffset) {
        builder.startTable(13);
        addAndroidChannelId(builder, android_channel_idOffset);
        addTitleLocArgs(builder, title_loc_argsOffset);
        addTitleLocKey(builder, title_loc_keyOffset);
        addBodyLocArgs(builder, body_loc_argsOffset);
        addBodyLocKey(builder, body_loc_keyOffset);
        addClickAction(builder, click_actionOffset);
        addColor(builder, colorOffset);
        addTag(builder, tagOffset);
        addBadge(builder, badgeOffset);
        addSound(builder, soundOffset);
        addIcon(builder, iconOffset);
        addBody(builder, bodyOffset);
        addTitle(builder, titleOffset);
        return endSerializedNotification(builder);
    }

    public static void startSerializedNotification(FlatBufferBuilder builder) {
        builder.startTable(13);
    }

    public static void addTitle(FlatBufferBuilder builder, int titleOffset) {
        builder.addOffset(0, titleOffset, 0);
    }

    public static void addBody(FlatBufferBuilder builder, int bodyOffset) {
        builder.addOffset(1, bodyOffset, 0);
    }

    public static void addIcon(FlatBufferBuilder builder, int iconOffset) {
        builder.addOffset(2, iconOffset, 0);
    }

    public static void addSound(FlatBufferBuilder builder, int soundOffset) {
        builder.addOffset(3, soundOffset, 0);
    }

    public static void addBadge(FlatBufferBuilder builder, int badgeOffset) {
        builder.addOffset(4, badgeOffset, 0);
    }

    public static void addTag(FlatBufferBuilder builder, int tagOffset) {
        builder.addOffset(5, tagOffset, 0);
    }

    public static void addColor(FlatBufferBuilder builder, int colorOffset) {
        builder.addOffset(6, colorOffset, 0);
    }

    public static void addClickAction(FlatBufferBuilder builder, int clickActionOffset) {
        builder.addOffset(7, clickActionOffset, 0);
    }

    public static void addBodyLocKey(FlatBufferBuilder builder, int bodyLocKeyOffset) {
        builder.addOffset(8, bodyLocKeyOffset, 0);
    }

    public static void addBodyLocArgs(FlatBufferBuilder builder, int bodyLocArgsOffset) {
        builder.addOffset(9, bodyLocArgsOffset, 0);
    }

    public static int createBodyLocArgsVector(FlatBufferBuilder builder, int[] data) {
        builder.startVector(4, data.length, 4);
        for (int length = data.length - 1; length >= 0; length--) {
            builder.addOffset(data[length]);
        }
        return builder.endVector();
    }

    public static void startBodyLocArgsVector(FlatBufferBuilder builder, int numElems) {
        builder.startVector(4, numElems, 4);
    }

    public static void addTitleLocKey(FlatBufferBuilder builder, int titleLocKeyOffset) {
        builder.addOffset(10, titleLocKeyOffset, 0);
    }

    public static void addTitleLocArgs(FlatBufferBuilder builder, int titleLocArgsOffset) {
        builder.addOffset(11, titleLocArgsOffset, 0);
    }

    public static int createTitleLocArgsVector(FlatBufferBuilder builder, int[] data) {
        builder.startVector(4, data.length, 4);
        for (int length = data.length - 1; length >= 0; length--) {
            builder.addOffset(data[length]);
        }
        return builder.endVector();
    }

    public static void startTitleLocArgsVector(FlatBufferBuilder builder, int numElems) {
        builder.startVector(4, numElems, 4);
    }

    public static void addAndroidChannelId(FlatBufferBuilder builder, int androidChannelIdOffset) {
        builder.addOffset(12, androidChannelIdOffset, 0);
    }

    public static int endSerializedNotification(FlatBufferBuilder builder) {
        return builder.endTable();
    }

    public static final class Vector extends BaseVector {
        public Vector __assign(int _vector, int _element_size, ByteBuffer _bb) {
            __reset(_vector, _element_size, _bb);
            return this;
        }

        public SerializedNotification get(int j) {
            return get(new SerializedNotification(), j);
        }

        public SerializedNotification get(SerializedNotification obj, int j) {
            return obj.__assign(SerializedNotification.__indirect(__element(j), this.bb), this.bb);
        }
    }
}
