/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import java.io.Serializable;

public class ProtocolVersion
implements Serializable,
Cloneable {
    private static final long serialVersionUID = 8950662842175091068L;
    protected final int major;
    protected final int minor;
    protected final String protocol;

    public ProtocolVersion(String object, int n8, int n9) {
        if (object != null) {
            if (n8 >= 0) {
                if (n9 >= 0) {
                    this.protocol = object;
                    this.major = n8;
                    this.minor = n9;
                    return;
                }
                object = new IllegalArgumentException("Protocol minor version number may not be negative");
                throw object;
            }
            object = new IllegalArgumentException("Protocol major version number must not be negative.");
            throw object;
        }
        object = new IllegalArgumentException("Protocol name must not be null.");
        throw object;
    }

    public Object clone() {
        return super.clone();
    }

    public int compareToVersion(ProtocolVersion object) {
        if (object != null) {
            Object object2 = this.protocol;
            CharSequence charSequence = ((ProtocolVersion)object).protocol;
            boolean n8 = ((String)object2).equals(charSequence);
            if (n8) {
                int n9;
                int n10;
                int n12 = this.getMajor();
                n12 = n12 - (n10 = ((ProtocolVersion)object).getMajor());
                if (n12 == 0) {
                    int n13 = this.getMinor();
                    int n14 = ((ProtocolVersion)object).getMinor();
                    n9 = n13 - n14;
                }
                return n9;
            }
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("Versions for different protocols cannot be compared. ");
            ((StringBuilder)charSequence).append(this);
            ((StringBuilder)charSequence).append(" ");
            ((StringBuilder)charSequence).append(object);
            object = ((StringBuilder)charSequence).toString();
            object2 = new IllegalArgumentException((String)object);
            throw object2;
        }
        object = new IllegalArgumentException("Protocol version must not be null.");
        throw object;
    }

    public final boolean equals(Object object) {
        int n8;
        int n9;
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n10 = object instanceof ProtocolVersion;
        if (n10 == 0) {
            return false;
        }
        object = (ProtocolVersion)object;
        String string2 = this.protocol;
        String string3 = ((ProtocolVersion)object).protocol;
        n10 = string2.equals(string3);
        if (n10 == 0 || (n10 = this.major) != (n9 = ((ProtocolVersion)object).major) || (n10 = this.minor) != (n8 = ((ProtocolVersion)object).minor)) {
            bl = false;
        }
        return bl;
    }

    public ProtocolVersion forVersion(int n8, int n9) {
        int n10 = this.major;
        if (n8 == n10 && n9 == (n10 = this.minor)) {
            return this;
        }
        String string2 = this.protocol;
        ProtocolVersion protocolVersion = new ProtocolVersion(string2, n8, n9);
        return protocolVersion;
    }

    public final int getMajor() {
        return this.major;
    }

    public final int getMinor() {
        return this.minor;
    }

    public final String getProtocol() {
        return this.protocol;
    }

    public final boolean greaterEquals(ProtocolVersion protocolVersion) {
        boolean bl;
        boolean bl2 = this.isComparable(protocolVersion);
        if (bl2 && (bl = this.compareToVersion(protocolVersion)) >= false) {
            bl = true;
        } else {
            bl = false;
            protocolVersion = null;
        }
        return bl;
    }

    public final int hashCode() {
        int n8 = this.protocol.hashCode();
        int n9 = this.major * 100000;
        n8 ^= n9;
        n9 = this.minor;
        return n8 ^ n9;
    }

    public boolean isComparable(ProtocolVersion object) {
        String string2;
        boolean bl;
        if (object != null && (bl = (string2 = this.protocol).equals(object = ((ProtocolVersion)object).protocol))) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public final boolean lessEquals(ProtocolVersion protocolVersion) {
        boolean bl;
        boolean bl2 = this.isComparable(protocolVersion);
        if (bl2 && (bl = this.compareToVersion(protocolVersion)) <= false) {
            bl = true;
        } else {
            bl = false;
            protocolVersion = null;
        }
        return bl;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = this.protocol;
        stringBuilder.append(string2);
        stringBuilder.append('/');
        string2 = Integer.toString(this.major);
        stringBuilder.append(string2);
        stringBuilder.append('.');
        string2 = Integer.toString(this.minor);
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }
}

