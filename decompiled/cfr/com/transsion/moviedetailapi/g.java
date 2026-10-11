/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi;

import com.transsion.baseui.R$drawable;
import com.transsion.moviedetailapi.SubjectType;

public abstract class g {
    public static final int a(Integer n8) {
        int n9;
        int n10;
        SubjectType subjectType = SubjectType.AUDIO;
        int n11 = subjectType.getValue();
        if (n8 != null && (n10 = n8.intValue()) == n11) {
            n9 = R$drawable.ic_tag_audio;
        } else {
            subjectType = SubjectType.MUSIC;
            n11 = subjectType.getValue();
            if (n8 != null && (n10 = n8.intValue()) == n11) {
                n9 = R$drawable.ic_tag_music;
            } else {
                subjectType = SubjectType.TV;
                n11 = subjectType.getValue();
                if (n8 != null && (n10 = n8.intValue()) == n11) {
                    n9 = R$drawable.ic_tag_tv;
                } else {
                    subjectType = SubjectType.SHORT_TV;
                    n11 = subjectType.getValue();
                    if (n8 != null && (n10 = n8.intValue()) == n11) {
                        n9 = R$drawable.ic_tag_short_tv;
                    } else {
                        subjectType = SubjectType.EDUCATION;
                        n11 = subjectType.getValue();
                        if (n8 != null && (n10 = n8.intValue()) == n11) {
                            n9 = R$drawable.ic_tag_edu;
                        } else {
                            subjectType = SubjectType.SPORT;
                            n11 = subjectType.getValue();
                            if (n8 != null && (n10 = n8.intValue()) == n11) {
                                n9 = R$drawable.ic_tag_sport;
                            } else {
                                subjectType = SubjectType.MOVIE;
                                n11 = subjectType.getValue();
                                if (n8 != null && (n10 = n8.intValue()) == n11) {
                                    n9 = R$drawable.ic_tag_movie;
                                } else {
                                    subjectType = SubjectType.OUTSIDE_FILE;
                                    n11 = subjectType.getValue();
                                    n9 = n8 != null && (n9 = n8.intValue()) == n11 ? R$drawable.ic_tag_local_file : R$drawable.ic_tag_video_def;
                                }
                            }
                        }
                    }
                }
            }
        }
        return n9;
    }
}

