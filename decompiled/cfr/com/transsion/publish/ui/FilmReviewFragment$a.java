/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.os.Bundle;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.publish.api.GroupBean;
import com.transsion.publish.ui.FilmReviewFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class FilmReviewFragment$a {
    private FilmReviewFragment$a() {
    }

    public /* synthetic */ FilmReviewFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final FilmReviewFragment a(int n8, Subject subject, int n9, GroupBean groupBean) {
        FilmReviewFragment filmReviewFragment = new FilmReviewFragment();
        Bundle bundle = new Bundle();
        String string2 = "sourceType";
        bundle.putInt(string2, n8);
        String string3 = "sourceMode";
        bundle.putInt(string3, n9);
        if (subject != null) {
            string3 = "subject";
            bundle.putSerializable(string3, subject);
        }
        if (groupBean != null) {
            string3 = "group";
            bundle.putSerializable(string3, groupBean);
        }
        filmReviewFragment.setArguments(bundle);
        return filmReviewFragment;
    }
}

