#!/usr/bin/env python3
"""Strip java.* / javax.* packages owned by the host JRE module system from android.jar."""
import sys, zipfile

JRE_PREFIXES = (
    "java/",
    "javax/annotation/processing/",
    "javax/lang/model/",
    "javax/net/",
    "javax/security/",
    "javax/sql/",
    "javax/tools/",
    "javax/xml/",
    "org/ietf/jgss/",
    "org/w3c/dom/",
    "org/xml/sax/",
    "jdk/",
    "sun/",
)

src, dst = sys.argv[1], sys.argv[2]
kept = 0
with zipfile.ZipFile(src, "r") as zin, zipfile.ZipFile(dst, "w", zipfile.ZIP_DEFLATED) as zout:
    for item in zin.infolist():
        if any(item.filename.startswith(p) for p in JRE_PREFIXES):
            continue
        zout.writestr(item, zin.read(item.filename))
        kept += 1
print(f"    android-classpath.jar: {kept} entries")
