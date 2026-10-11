package com.transsion.memberapi;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018Jb\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020\bHÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\t\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u001e\u0010\n\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u001e\u0010\u0018\"\u0004\b\u001f\u0010\u001a¨\u0006/"}, d2 = {"Lcom/transsion/memberapi/PropertiesBean;", "Ljava/io/Serializable;", "key", "", "value", "type", "compare", "total", "", "used", "remaining", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", "getValue", "setValue", "getType", "setType", "getCompare", "setCompare", "getTotal", "()Ljava/lang/Integer;", "setTotal", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getUsed", "setUsed", "getRemaining", "setRemaining", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/transsion/memberapi/PropertiesBean;", "equals", "", "other", "", "hashCode", "toString", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PropertiesBean implements Serializable {
    private String compare;
    private String key;
    private Integer remaining;
    private Integer total;
    private String type;
    private Integer used;
    private String value;

    public PropertiesBean(String str, String str2, String str3, String str4, Integer num, Integer num2, Integer num3) {
        this.key = str;
        this.value = str2;
        this.type = str3;
        this.compare = str4;
        this.total = num;
        this.used = num2;
        this.remaining = num3;
    }

    public static /* synthetic */ PropertiesBean copy$default(PropertiesBean propertiesBean, String str, String str2, String str3, String str4, Integer num, Integer num2, Integer num3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = propertiesBean.key;
        }
        if ((i11 & 2) != 0) {
            str2 = propertiesBean.value;
        }
        String str5 = str2;
        if ((i11 & 4) != 0) {
            str3 = propertiesBean.type;
        }
        String str6 = str3;
        if ((i11 & 8) != 0) {
            str4 = propertiesBean.compare;
        }
        String str7 = str4;
        if ((i11 & 16) != 0) {
            num = propertiesBean.total;
        }
        Integer num4 = num;
        if ((i11 & 32) != 0) {
            num2 = propertiesBean.used;
        }
        Integer num5 = num2;
        if ((i11 & 64) != 0) {
            num3 = propertiesBean.remaining;
        }
        return propertiesBean.copy(str, str5, str6, str7, num4, num5, num3);
    }

    public final String component1() {
        return this.key;
    }

    public final String component2() {
        return this.value;
    }

    public final String component3() {
        return this.type;
    }

    public final String component4() {
        return this.compare;
    }

    public final Integer component5() {
        return this.total;
    }

    public final Integer component6() {
        return this.used;
    }

    public final Integer component7() {
        return this.remaining;
    }

    public final PropertiesBean copy(String str, String str2, String str3, String str4, Integer num, Integer num2, Integer num3) {
        return new PropertiesBean(str, str2, str3, str4, num, num2, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PropertiesBean)) {
            return false;
        }
        PropertiesBean propertiesBean = (PropertiesBean) obj;
        if (Intrinsics.c(this.key, propertiesBean.key) && Intrinsics.c(this.value, propertiesBean.value) && Intrinsics.c(this.type, propertiesBean.type) && Intrinsics.c(this.compare, propertiesBean.compare) && Intrinsics.c(this.total, propertiesBean.total) && Intrinsics.c(this.used, propertiesBean.used) && Intrinsics.c(this.remaining, propertiesBean.remaining)) {
            return true;
        }
        return false;
    }

    public final String getCompare() {
        return this.compare;
    }

    public final String getKey() {
        return this.key;
    }

    public final Integer getRemaining() {
        return this.remaining;
    }

    public final Integer getTotal() {
        return this.total;
    }

    public final String getType() {
        return this.type;
    }

    public final Integer getUsed() {
        return this.used;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        String str = this.key;
        int i17 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i18 = i11 * 31;
        String str2 = this.value;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i19 = (i18 + i12) * 31;
        String str3 = this.type;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i20 = (i19 + i13) * 31;
        String str4 = this.compare;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i21 = (i20 + i14) * 31;
        Integer num = this.total;
        if (num == null) {
            i15 = 0;
        } else {
            i15 = num.hashCode();
        }
        int i22 = (i21 + i15) * 31;
        Integer num2 = this.used;
        if (num2 == null) {
            i16 = 0;
        } else {
            i16 = num2.hashCode();
        }
        int i23 = (i22 + i16) * 31;
        Integer num3 = this.remaining;
        if (num3 != null) {
            i17 = num3.hashCode();
        }
        return i23 + i17;
    }

    public final void setCompare(String str) {
        this.compare = str;
    }

    public final void setKey(String str) {
        this.key = str;
    }

    public final void setRemaining(Integer num) {
        this.remaining = num;
    }

    public final void setTotal(Integer num) {
        this.total = num;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setUsed(Integer num) {
        this.used = num;
    }

    public final void setValue(String str) {
        this.value = str;
    }

    public String toString() {
        String str = this.key;
        String str2 = this.value;
        String str3 = this.type;
        String str4 = this.compare;
        Integer num = this.total;
        Integer num2 = this.used;
        Integer num3 = this.remaining;
        return "PropertiesBean(key=" + str + ", value=" + str2 + ", type=" + str3 + ", compare=" + str4 + ", total=" + num + ", used=" + num2 + ", remaining=" + num3 + ")";
    }
}
