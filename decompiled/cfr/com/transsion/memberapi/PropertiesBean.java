/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class PropertiesBean
implements Serializable {
    private String compare;
    private String key;
    private Integer remaining;
    private Integer total;
    private String type;
    private Integer used;
    private String value;

    public PropertiesBean(String string2, String string3, String string4, String string5, Integer n8, Integer n9, Integer n10) {
        this.key = string2;
        this.value = string3;
        this.type = string4;
        this.compare = string5;
        this.total = n8;
        this.used = n9;
        this.remaining = n10;
    }

    public static /* synthetic */ PropertiesBean copy$default(PropertiesBean propertiesBean, String string2, String object, String string3, String object2, Integer object3, Integer object4, Integer n8, int n9, Object object5) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = propertiesBean.key;
        }
        if ((n10 = n9 & 2) != 0) {
            object = propertiesBean.value;
        }
        object5 = object;
        int n11 = n9 & 4;
        if (n11 != 0) {
            string3 = propertiesBean.type;
        }
        String string4 = string3;
        n11 = n9 & 8;
        if (n11 != 0) {
            object2 = propertiesBean.compare;
        }
        String string5 = object2;
        n11 = n9 & 0x10;
        if (n11 != 0) {
            object3 = propertiesBean.total;
        }
        Integer n12 = object3;
        n11 = n9 & 0x20;
        if (n11 != 0) {
            object4 = propertiesBean.used;
        }
        Integer n13 = object4;
        n11 = n9 & 0x40;
        if (n11 != 0) {
            n8 = propertiesBean.remaining;
        }
        Integer n14 = n8;
        object = propertiesBean;
        string3 = string2;
        object2 = object5;
        object3 = string4;
        object4 = string5;
        n8 = n12;
        object5 = n14;
        return propertiesBean.copy(string2, (String)object2, string4, string5, n12, n13, n14);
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

    public final PropertiesBean copy(String string2, String string3, String string4, String string5, Integer n8, Integer n9, Integer n10) {
        PropertiesBean propertiesBean = new PropertiesBean(string2, string3, string4, string5, n8, n9, n10);
        return propertiesBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PropertiesBean;
        if (!bl2) {
            return false;
        }
        object = (PropertiesBean)object;
        Object object2 = this.key;
        Object object3 = ((PropertiesBean)object).key;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.value;
        object3 = ((PropertiesBean)object).value;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.type;
        object3 = ((PropertiesBean)object).type;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.compare;
        object3 = ((PropertiesBean)object).compare;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.total;
        object3 = ((PropertiesBean)object).total;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.used;
        object3 = ((PropertiesBean)object).used;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.remaining;
        object = ((PropertiesBean)object).remaining;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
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
        int n8;
        int n9;
        String string2 = this.key;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.value;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.type;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.compare;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.total;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.used;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.remaining;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setCompare(String string2) {
        this.compare = string2;
    }

    public final void setKey(String string2) {
        this.key = string2;
    }

    public final void setRemaining(Integer n8) {
        this.remaining = n8;
    }

    public final void setTotal(Integer n8) {
        this.total = n8;
    }

    public final void setType(String string2) {
        this.type = string2;
    }

    public final void setUsed(Integer n8) {
        this.used = n8;
    }

    public final void setValue(String string2) {
        this.value = string2;
    }

    public String toString() {
        String string2 = this.key;
        String string3 = this.value;
        String string4 = this.type;
        String string5 = this.compare;
        Integer n8 = this.total;
        Integer n9 = this.used;
        Integer n10 = this.remaining;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PropertiesBean(key=");
        stringBuilder.append(string2);
        stringBuilder.append(", value=");
        stringBuilder.append(string3);
        stringBuilder.append(", type=");
        stringBuilder.append(string4);
        stringBuilder.append(", compare=");
        stringBuilder.append(string5);
        stringBuilder.append(", total=");
        stringBuilder.append(n8);
        stringBuilder.append(", used=");
        stringBuilder.append(n9);
        stringBuilder.append(", remaining=");
        stringBuilder.append(n10);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

