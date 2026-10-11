/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.control;

import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.Video;
import com.transsnet.downloader.manager.DownloadEsHelper;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

public final class a$a {
    private a$a() {
    }

    public /* synthetic */ a$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final String a(Subject object) {
        boolean bl;
        boolean bl2;
        Serializable serializable;
        boolean bl3 = false;
        Object object2 = null;
        serializable = object != null && (serializable = ((Subject)object).getShortTVFirstEp()) != null && (serializable = ((ShortTVItem)serializable).getVideo()) != null ? ((Media)serializable).getVideoAddress() : null;
        if (object != null && (bl2 = ((Subject)object).getBuiltIn()) == (bl = true)) {
            CharSequence charSequence;
            if (serializable != null && (charSequence = ((Video)serializable).getUrl()) != null) {
                bl = false;
                String string2 = "main/";
                int n8 = 2;
                bl3 = StringsKt.W((String)charSequence, string2, false, n8, null);
                if (bl3) {
                    object2 = DownloadEsHelper.m.a().g().getAbsolutePath();
                    if ((object = ((Subject)object).getTitle()) == null) {
                        object = "";
                    }
                    charSequence = new StringBuilder();
                    ((StringBuilder)charSequence).append((String)object);
                    ((StringBuilder)charSequence).append(".mp4");
                    object = ((StringBuilder)charSequence).toString();
                    charSequence = new StringBuilder();
                    ((StringBuilder)charSequence).append((String)object2);
                    ((StringBuilder)charSequence).append("/");
                    ((StringBuilder)charSequence).append((String)object);
                    object = ((StringBuilder)charSequence).toString();
                    ((Video)serializable).setUrl((String)object);
                    object2 = object;
                } else {
                    object2 = charSequence;
                }
            }
        } else if (serializable != null) {
            object2 = ((Video)serializable).getUrl();
        }
        return object2;
    }
}

