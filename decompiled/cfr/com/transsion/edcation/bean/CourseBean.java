/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.bean;

import androidx.collection.s;
import com.transsion.moviedetailapi.bean.Cover;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class CourseBean
implements Serializable {
    private final String category;
    private final String contentRating;
    private final String countryName;
    private final Cover cover;
    private final Integer durationSeconds;
    private final String genre;
    private int seenStatus;
    private final String subjectId;
    private final Integer subjectType;
    private final String title;
    private final long viewers;

    public CourseBean(String string2, Integer n8, int n9, String string3, Cover cover, String string4, String string5, String string6, Integer n10, long l8, String string7) {
        this.subjectId = string2;
        this.subjectType = n8;
        this.seenStatus = n9;
        this.title = string3;
        this.cover = cover;
        this.category = string4;
        this.contentRating = string5;
        this.genre = string6;
        this.durationSeconds = n10;
        this.viewers = l8;
        this.countryName = string7;
    }

    public /* synthetic */ CourseBean(String string2, Integer serializable, int n8, String object, Cover cover, String string3, String object2, String string4, Integer object3, long l8, String string5, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        String string6;
        String string7;
        String string8;
        Cover cover2;
        String string9;
        Integer n10;
        int n11 = n9;
        int n12 = n9 & 2;
        String string10 = null;
        if (n12 != 0) {
            n12 = 0;
            n10 = null;
        } else {
            n10 = serializable;
        }
        int n13 = n11 & 4;
        Object object4 = null;
        n13 = n13 != 0 ? 0 : n8;
        int n14 = n11 & 8;
        if (n14 != 0) {
            n14 = 0;
            string9 = null;
        } else {
            string9 = object;
        }
        int n15 = n11 & 0x10;
        if (n15 != 0) {
            n15 = 0;
            cover2 = null;
        } else {
            cover2 = cover;
        }
        int n16 = n11 & 0x20;
        if (n16 != 0) {
            n16 = 0;
            string8 = null;
        } else {
            string8 = string3;
        }
        int n17 = n11 & 0x40;
        if (n17 != 0) {
            n17 = 0;
            string7 = null;
        } else {
            string7 = object2;
        }
        int n18 = n11 & 0x80;
        if (n18 != 0) {
            n18 = 0;
            string6 = null;
        } else {
            string6 = string4;
        }
        int n19 = n11 & 0x100;
        object4 = n19 != 0 ? Integer.valueOf(0) : object3;
        n19 = n11 & 0x200;
        long l9 = n19 != 0 ? 0L : l8;
        if ((n11 &= 0x400) == 0) {
            string10 = string5;
        }
        serializable = this;
        object = n10;
        string3 = string9;
        object2 = cover2;
        string4 = string8;
        object3 = string7;
        this(string2, n10, n13, string9, cover2, string8, string7, string6, (Integer)object4, l9, string10);
    }

    public static /* synthetic */ CourseBean copy$default(CourseBean courseBean, String string2, Integer n8, int n9, String string3, Cover cover, String string4, String string5, String string6, Integer n10, long l8, String string7, int n11, Object object) {
        CourseBean courseBean2 = courseBean;
        int n12 = n11;
        int n13 = n11 & 1;
        String string8 = n13 != 0 ? courseBean.subjectId : string2;
        int n14 = n12 & 2;
        Integer n15 = n14 != 0 ? courseBean2.subjectType : n8;
        int n16 = n12 & 4;
        n16 = n16 != 0 ? courseBean2.seenStatus : n9;
        int n17 = n12 & 8;
        String string9 = n17 != 0 ? courseBean2.title : string3;
        int n18 = n12 & 0x10;
        Cover cover2 = n18 != 0 ? courseBean2.cover : cover;
        int n19 = n12 & 0x20;
        String string10 = n19 != 0 ? courseBean2.category : string4;
        int n20 = n12 & 0x40;
        String string11 = n20 != 0 ? courseBean2.contentRating : string5;
        int n21 = n12 & 0x80;
        String string12 = n21 != 0 ? courseBean2.genre : string6;
        int n22 = n12 & 0x100;
        Integer n23 = n22 != 0 ? courseBean2.durationSeconds : n10;
        int n24 = n12 & 0x200;
        long l9 = n24 != 0 ? courseBean2.viewers : l8;
        String string13 = (n12 &= 0x400) != 0 ? courseBean2.countryName : string7;
        string2 = string8;
        n8 = n15;
        n9 = n16;
        string3 = string9;
        cover = cover2;
        string4 = string10;
        string5 = string11;
        string6 = string12;
        n10 = n23;
        l8 = l9;
        string7 = string13;
        return courseBean.copy(string8, n15, n16, string9, cover2, string10, string11, string12, n23, l9, string13);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final long component10() {
        return this.viewers;
    }

    public final String component11() {
        return this.countryName;
    }

    public final Integer component2() {
        return this.subjectType;
    }

    public final int component3() {
        return this.seenStatus;
    }

    public final String component4() {
        return this.title;
    }

    public final Cover component5() {
        return this.cover;
    }

    public final String component6() {
        return this.category;
    }

    public final String component7() {
        return this.contentRating;
    }

    public final String component8() {
        return this.genre;
    }

    public final Integer component9() {
        return this.durationSeconds;
    }

    public final CourseBean copy(String string2, Integer n8, int n9, String string3, Cover cover, String string4, String string5, String string6, Integer n10, long l8, String string7) {
        CourseBean courseBean = new CourseBean(string2, n8, n9, string3, cover, string4, string5, string6, n10, l8, string7);
        return courseBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof CourseBean;
        if (n8 == 0) {
            return false;
        }
        object = (CourseBean)object;
        Object object2 = this.subjectId;
        Object object3 = ((CourseBean)object).subjectId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.subjectType;
        object3 = ((CourseBean)object).subjectType;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.seenStatus;
        int n9 = ((CourseBean)object).seenStatus;
        if (n8 != n9) {
            return false;
        }
        object2 = this.title;
        object3 = ((CourseBean)object).title;
        n8 = Intrinsics.c(object2, object3) ? '\u0001' : '\u0000';
        if (n8 == 0) {
            return false;
        }
        object2 = this.cover;
        object3 = ((CourseBean)object).cover;
        n8 = Intrinsics.c(object2, object3) ? '\u0001' : '\u0000';
        if (n8 == 0) {
            return false;
        }
        object2 = this.category;
        object3 = ((CourseBean)object).category;
        n8 = Intrinsics.c(object2, object3) ? '\u0001' : '\u0000';
        if (n8 == 0) {
            return false;
        }
        object2 = this.contentRating;
        object3 = ((CourseBean)object).contentRating;
        n8 = Intrinsics.c(object2, object3) ? '\u0001' : '\u0000';
        if (n8 == 0) {
            return false;
        }
        object2 = this.genre;
        object3 = ((CourseBean)object).genre;
        n8 = Intrinsics.c(object2, object3) ? '\u0001' : '\u0000';
        if (n8 == 0) {
            return false;
        }
        object2 = this.durationSeconds;
        object3 = ((CourseBean)object).durationSeconds;
        n8 = Intrinsics.c(object2, object3) ? '\u0001' : '\u0000';
        if (n8 == 0) {
            return false;
        }
        long l8 = this.viewers;
        long l9 = ((CourseBean)object).viewers;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? (char)'\u0000' : (l10 < 0L ? (char)'\uffffffff' : '\u0001');
        if (n8 != 0) {
            return false;
        }
        object2 = this.countryName;
        object = ((CourseBean)object).countryName;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getContentRating() {
        return this.contentRating;
    }

    public final String getCountryName() {
        return this.countryName;
    }

    public final Cover getCover() {
        return this.cover;
    }

    public final Integer getDurationSeconds() {
        return this.durationSeconds;
    }

    public final String getGenre() {
        return this.genre;
    }

    public final int getSeenStatus() {
        return this.seenStatus;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final Integer getSubjectType() {
        return this.subjectType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getViewers() {
        return this.viewers;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.subjectId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.subjectType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.seenStatus;
        n9 = (n9 + n8) * 31;
        object = this.title;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.cover;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Cover)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.category;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.contentRating;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.genre;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.durationSeconds;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        long l8 = this.viewers;
        n8 = s.a(l8);
        n9 = (n9 + n8) * 31;
        object = this.countryName;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setSeenStatus(int n8) {
        this.seenStatus = n8;
    }

    public String toString() {
        String string2 = this.subjectId;
        Integer n8 = this.subjectType;
        int n9 = this.seenStatus;
        String string3 = this.title;
        Cover cover = this.cover;
        String string4 = this.category;
        String string5 = this.contentRating;
        String string6 = this.genre;
        Integer n10 = this.durationSeconds;
        long l8 = this.viewers;
        String string7 = this.countryName;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CourseBean(subjectId=");
        stringBuilder.append(string2);
        stringBuilder.append(", subjectType=");
        stringBuilder.append(n8);
        stringBuilder.append(", seenStatus=");
        stringBuilder.append(n9);
        stringBuilder.append(", title=");
        stringBuilder.append(string3);
        stringBuilder.append(", cover=");
        stringBuilder.append(cover);
        stringBuilder.append(", category=");
        stringBuilder.append(string4);
        stringBuilder.append(", contentRating=");
        stringBuilder.append(string5);
        stringBuilder.append(", genre=");
        stringBuilder.append(string6);
        stringBuilder.append(", durationSeconds=");
        stringBuilder.append(n10);
        stringBuilder.append(", viewers=");
        stringBuilder.append(l8);
        stringBuilder.append(", countryName=");
        stringBuilder.append(string7);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

