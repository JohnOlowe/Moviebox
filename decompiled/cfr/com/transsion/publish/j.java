/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish;

import android.content.Context;
import android.content.Intent;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.publish.PublishManager;
import com.transsion.publish.api.GroupBean;
import com.transsion.publish.api.IPublishApi;
import com.transsion.publish.ui.FilmReviewActivity;
import com.transsion.publish.ui.SelectImageActivity;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class j
implements IPublishApi {
    public void a(Context context, String string2, String string3, String string4) {
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "groupId");
        Intrinsics.h(string3, "groupName");
        Intrinsics.h(string4, "groupImage");
        Intent intent = new Intent(context, FilmReviewActivity.class);
        intent.setFlags(0x10000000);
        intent.putExtra("sourceType", 2);
        GroupBean groupBean = new GroupBean();
        groupBean.setGroupId(string2);
        groupBean.setName(string3);
        groupBean.setAvatar(string4);
        intent.putExtra("group", groupBean);
        context.startActivity(intent);
    }

    public void b(Context context) {
        Intrinsics.h(context, "context");
        Intent intent = new Intent(context, FilmReviewActivity.class);
        intent.setFlags(0x10000000);
        intent.putExtra("sourceType", 2);
        context.startActivity(intent);
    }

    public void c() {
        PublishManager.Companion.a().reset();
    }

    public boolean d() {
        return PublishManager.Companion.a().uploading();
    }

    public void e(Context context, String string2, String string3, String string4, String string5, int n8) {
        Object object = context;
        Object object2 = string2;
        String string6 = string4;
        String string7 = string5;
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "subjectId");
        Intrinsics.h(string3, "cover");
        Intrinsics.h(string4, "title");
        Intrinsics.h(string5, "description");
        Intent intent = new Intent(context, FilmReviewActivity.class);
        int n9 = 0x10000000;
        intent.setFlags(n9);
        intent.putExtra("sourceType", 2);
        intent.putExtra("sourceMode", n8);
        int n10 = -1 >>> 5;
        long l8 = 0L;
        long l9 = 0L;
        int n11 = -1;
        Subject subject = new Subject(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, l8, null, null, l9, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, n11, n10, null);
        Serializable serializable = subject.getCover();
        if (serializable == null) {
            Cover cover;
            n9 = 0;
            Serializable serializable2 = 0;
            Integer n12 = 0;
            Integer n13 = 0;
            int n14 = 384;
            String string8 = "";
            String string9 = "";
            serializable = cover;
            Cover cover2 = cover;
            cover = null;
            object = intent;
            intent = null;
            ((Cover)serializable)((Integer)serializable2, n12, n13, string3, string8, string9, null, null, null, n14, null);
            serializable2 = serializable;
            serializable = subject;
            subject.setCover(cover2);
        } else {
            serializable = subject;
            object = intent;
            Cover cover = subject.getCover();
            if (cover != null) {
                cover.setUrl(string3);
            }
        }
        ((Subject)serializable).setSubjectId((String)object2);
        ((Subject)serializable).setTitle(string6);
        ((Subject)serializable).setDescription(string7);
        ((Intent)object).putExtra("subject", serializable);
        object2 = object;
        object = context;
        context.startActivity((Intent)object2);
    }

    public boolean f() {
        return PublishManager.Companion.a().isFail();
    }

    public void g(Context context, String string2, String string3, String string4, String string5, int n8) {
        Object object = context;
        Object object2 = string2;
        String string6 = string4;
        String string7 = string5;
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "subjectId");
        Intrinsics.h(string3, "cover");
        Intrinsics.h(string4, "title");
        Intrinsics.h(string5, "description");
        Intent intent = new Intent(context, FilmReviewActivity.class);
        int n9 = 0x10000000;
        intent.setFlags(n9);
        intent.putExtra("sourceType", 1);
        intent.putExtra("sourceMode", n8);
        int n10 = -1 >>> 5;
        long l8 = 0L;
        long l9 = 0L;
        int n11 = -1;
        Subject subject = new Subject(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, l8, null, null, l9, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, n11, n10, null);
        Serializable serializable = subject.getCover();
        if (serializable == null) {
            Cover cover;
            n9 = 0;
            Serializable serializable2 = 0;
            Integer n12 = 0;
            Integer n13 = 0;
            int n14 = 384;
            String string8 = "";
            String string9 = "";
            serializable = cover;
            Cover cover2 = cover;
            cover = null;
            object = intent;
            intent = null;
            ((Cover)serializable)((Integer)serializable2, n12, n13, string3, string8, string9, null, null, null, n14, null);
            serializable2 = serializable;
            serializable = subject;
            subject.setCover(cover2);
        } else {
            serializable = subject;
            object = intent;
            Cover cover = subject.getCover();
            if (cover != null) {
                cover.setUrl(string3);
            }
        }
        ((Subject)serializable).setSubjectId((String)object2);
        ((Subject)serializable).setTitle(string6);
        ((Subject)serializable).setDescription(string7);
        ((Intent)object).putExtra("subject", serializable);
        object2 = object;
        object = context;
        context.startActivity((Intent)object2);
    }

    public Intent h(Context context) {
        Intrinsics.h(context, "context");
        Intent intent = new Intent(context, SelectImageActivity.class);
        intent.putExtra("key_type", 7);
        return intent;
    }
}

