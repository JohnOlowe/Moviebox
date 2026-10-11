/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.pslink;

import android.text.TextUtils;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.commercialization.pslink.PsLinkDownLoadButton;
import com.transsion.commercialization.pslink.a;
import com.transsion.commercialization.pslink.b;
import com.transsnet.launcherlib.PalmStoreDownLoadTaskInfo;
import kotlin.jvm.internal.Intrinsics;

public final class PsLinkDownLoadButton$b
implements b {
    final /* synthetic */ PsLinkDownLoadButton a;

    PsLinkDownLoadButton$b(PsLinkDownLoadButton psLinkDownLoadButton) {
        this.a = psLinkDownLoadButton;
    }

    public void a(String string2, String string3, PalmStoreDownLoadTaskInfo palmStoreDownLoadTaskInfo, String string4) {
        boolean bl;
        Intrinsics.h(string2, "callBackName");
        Intrinsics.h(string3, "param");
        Object object = com.transsion.commercialization.pslink.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("callBackCommon: ");
        charSequence.append(string2);
        String string5 = ", ";
        charSequence.append(string5);
        charSequence.append(string3);
        charSequence.append(string5);
        charSequence.append(string4);
        charSequence = charSequence.toString();
        ((a)object).a((String)charSequence);
        object = PsLinkDownLoadButton.access$getMItemInfo$p(this.a);
        if (object != null) {
            object = ((RecommendInfo)object).getPackageName();
        } else {
            bl = false;
            object = null;
        }
        bl = TextUtils.equals((CharSequence)object, string4);
        if (bl) {
            object = this.a;
            PsLinkDownLoadButton.access$dealWithCallBack((PsLinkDownLoadButton)object, string2, string3, palmStoreDownLoadTaskInfo, string4);
        }
    }
}

