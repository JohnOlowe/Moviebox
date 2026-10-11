/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.message.bean;

import com.transsion.usercenter.message.bean.MessageEntity;
import com.transsion.usercenter.message.bean.MessageMultiItem$a;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

public final class MessageMultiItem
implements a,
Serializable {
    public static final MessageMultiItem$a Companion;
    public MessageEntity data;
    private final int itemType;

    static {
        MessageMultiItem$a messageMultiItem$a;
        Companion = messageMultiItem$a = new MessageMultiItem$a(null);
    }

    public MessageMultiItem(int n8) {
        this.itemType = n8;
    }

    public final MessageEntity getData() {
        MessageEntity messageEntity = this.data;
        if (messageEntity != null) {
            return messageEntity;
        }
        Intrinsics.z("data");
        return null;
    }

    public int getItemType() {
        return this.itemType;
    }

    public final void setData(MessageEntity messageEntity) {
        Intrinsics.h(messageEntity, "<set-?>");
        this.data = messageEntity;
    }
}

