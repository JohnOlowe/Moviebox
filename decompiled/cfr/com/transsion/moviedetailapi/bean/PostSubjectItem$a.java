/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Link;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PostSubjectItem$a {
    private PostSubjectItem$a() {
    }

    public /* synthetic */ PostSubjectItem$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final PostSubjectItem a(PostSubjectItem postSubjectItem) {
        Intrinsics.h(postSubjectItem, "data");
        String string2 = postSubjectItem.getContent();
        String string3 = postSubjectItem.getCreatedAt();
        Group group = postSubjectItem.getGroup();
        Boolean bl = postSubjectItem.getHasLike();
        Boolean bl2 = postSubjectItem.isSubjectRate();
        Link link = postSubjectItem.getLink();
        Media media = postSubjectItem.getMedia();
        String string4 = postSubjectItem.getPostId();
        Stat stat = postSubjectItem.getStat();
        Integer n8 = postSubjectItem.getStatus();
        Subject subject = postSubjectItem.getSubject();
        Integer n9 = postSubjectItem.getSubjectRate();
        String string5 = postSubjectItem.getTitle();
        String string6 = postSubjectItem.getUpdatedAt();
        User user = postSubjectItem.getUser();
        String string7 = postSubjectItem.getOps();
        String string8 = postSubjectItem.getItemType();
        Integer n10 = postSubjectItem.getBlur();
        String string9 = postSubjectItem.getTran_ops();
        boolean bl3 = postSubjectItem.isCache();
        boolean bl4 = postSubjectItem.getBuiltIn();
        CommentBean commentBean = postSubjectItem.getHotComment();
        PostSubjectItem postSubjectItem2 = new PostSubjectItem(string2, string3, group, bl, bl2, link, media, string4, stat, n8, subject, n9, string5, string6, user, string7, string8, n10, string9, bl3, null, null, null, null, false, null, false, null, bl4, false, false, false, commentBean, -269484032, 0, null);
        return postSubjectItem2;
    }
}

