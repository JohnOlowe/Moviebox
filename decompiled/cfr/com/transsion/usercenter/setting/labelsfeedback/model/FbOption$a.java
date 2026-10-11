/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback.model;

import android.content.Context;
import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.setting.labelsfeedback.model.FbOption;
import com.transsion.usercenter.setting.labelsfeedback.model.FbOptionList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class FbOption$a {
    private FbOption$a() {
    }

    public /* synthetic */ FbOption$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final MMKV c() {
        return (MMKV)FbOption.access$getMmkv$delegate$cp().getValue();
    }

    public final List a(Context context) {
        Object[] objectArray = context;
        int n8 = 5;
        int n9 = 7;
        int n10 = 6;
        int n11 = 4;
        int n12 = 3;
        int n13 = 2;
        int n14 = 1;
        Intrinsics.h(context, "context");
        Object object = this.b();
        if (object != null) {
            return ((FbOptionList)object).getLabelList();
        }
        int n15 = R$string.feedback_viewing_experience;
        object = context.getString(n15);
        Object object2 = "getString(...)";
        Intrinsics.g(object, (String)object2);
        int n16 = R$string.feedback_subtitls;
        Object object3 = context.getString(n16);
        Intrinsics.g(object3, (String)object2);
        int n17 = R$string.feedback_download;
        Object object4 = context.getString(n17);
        Intrinsics.g(object4, (String)object2);
        int n18 = R$string.feedback_file_management;
        Object object5 = context.getString(n18);
        Intrinsics.g(object5, (String)object2);
        int n19 = R$string.feedback_copyright;
        Object object6 = context.getString(n19);
        Intrinsics.g(object6, (String)object2);
        int n20 = R$string.feedback_pornographic_content;
        Object object7 = context.getString(n20);
        Intrinsics.g(object7, (String)object2);
        int n21 = R$string.other;
        objectArray = context.getString(n21);
        Intrinsics.g(objectArray, (String)object2);
        object2 = new FbOption(n14, (String)object);
        object = new FbOption(n13, (String)object3);
        object3 = new FbOption(n12, (String)object4);
        object4 = new FbOption(n11, (String)object5);
        object5 = new FbOption(n10, (String)object6);
        object6 = new FbOption(n9, (String)object7);
        object7 = new FbOption(n8, (String)objectArray);
        objectArray = new FbOption[n9];
        objectArray[0] = object2;
        objectArray[n14] = object;
        objectArray[n13] = object3;
        objectArray[n12] = object4;
        objectArray[n11] = object5;
        objectArray[n8] = object6;
        objectArray[n10] = object7;
        return CollectionsKt.o(objectArray);
    }

    public final FbOptionList b() {
        Object object = this.c();
        Object object2 = "LAST_SERVER_OPTION";
        if ((object = ((MMKV)object).k((String)object2)) == null) {
            object = "";
        }
        object2 = FbOptionList.class;
        try {
            object = o.d((String)object, (Class)object2);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
        return (FbOptionList)object;
    }

    public final void d(FbOptionList object) {
        if (object != null) {
            object = o.j(object);
            Object object2 = FbOption.Companion;
            object2 = ((FbOption$a)object2).c();
            String string2 = "LAST_SERVER_OPTION";
            try {
                ((MMKV)object2).v(string2, (String)object);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }
}

