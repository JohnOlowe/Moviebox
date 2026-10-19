#!/usr/bin/env bash
# Real, Java-compatible OkHttp/Okio for host-only interceptor regressions.
# Native app compilation still uses the original APK's API stubs; these jars never enter D8.
set -euo pipefail
VENDOR="${1:-/tmp/ghosthand-tools/vendor}"
OUT="$VENDOR/test-okhttp-3.14.9-okio-1.17.2.jar"
if [ -s "$OUT" ]; then exit 0; fi
WORK="$(mktemp -d /tmp/moviebox-test-http.XXXXXX)"
trap 'rm -rf "$WORK"' EXIT
mkdir -p "$WORK/okhttp" "$WORK/okio" "$WORK/classes" "$WORK/generated/okhttp3/internal"
# Immutable commits behind okhttp parent-3.14.9 and okio-parent-1.17.2 (Apache-2.0).
curl -fsSL --retry 3 --max-time 120 \
  https://codeload.github.com/square/okhttp/tar.gz/ad97bd3df34376eec85aa187dc8f45cfde8a2c01 -o "$WORK/okhttp.tar.gz"
curl -fsSL --retry 3 --max-time 120 \
  https://codeload.github.com/square/okio/tar.gz/f95aabc6605d3ea8349385cf2de34e229d58d60e -o "$WORK/okio.tar.gz"
printf '%s  %s\n' \
  2e686684228edad948a87f8e4ffd0c58f8116be0c9c12d28745036db5f04bc53 "$WORK/okhttp.tar.gz" \
  3721c7f1fbafe4e24f4ba4094fc6f275984a4d27e5fa8769a0ac3a4638dfe8ca "$WORK/okio.tar.gz" | sha256sum -c -
tar -xzf "$WORK/okhttp.tar.gz" -C "$WORK/okhttp" --strip-components=1
tar -xzf "$WORK/okio.tar.gz" -C "$WORK/okio" --strip-components=1
sed 's/${project.version}/3.14.9/g' "$WORK/okhttp/okhttp/src/main/java-templates/okhttp3/internal/Version.java" \
  > "$WORK/generated/okhttp3/internal/Version.java"

# Compile-only annotations and optional Conscrypt API. The host uses its real JDK TLS
# provider; none of these stubs are included in the test jar (or the APK).
python3 - "$WORK/generated" <<'PY'
from pathlib import Path
import sys
root=Path(sys.argv[1])
def put(name, content):
    p=root/name
    p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text(content)
for name in ['Nullable', 'Nonnull', 'ParametersAreNonnullByDefault']:
    put('javax/annotation/'+name+'.java', 'package javax.annotation; public @interface '+name+' {}\n')
put('javax/annotation/meta/TypeQualifierDefault.java', '''package javax.annotation.meta;
public @interface TypeQualifierDefault { java.lang.annotation.ElementType[] value(); }
''')
put('org/codehaus/mojo/animal_sniffer/IgnoreJRERequirement.java', '''package org.codehaus.mojo.animal_sniffer;
public @interface IgnoreJRERequirement {}
''')
put('org/conscrypt/Conscrypt.java', '''package org.conscrypt;
import java.security.Provider;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
public final class Conscrypt {
  public static boolean isAvailable() { return false; }
  public static boolean isConscrypt(SSLSocket s) { return false; }
  public static boolean isConscrypt(SSLSocketFactory f) { return false; }
  public static void setUseSessionTickets(SSLSocket s, boolean enabled) { throw new UnsupportedOperationException(); }
  public static void setHostname(SSLSocket s, String host) { throw new UnsupportedOperationException(); }
  public static void setApplicationProtocols(SSLSocket s, String[] names) { throw new UnsupportedOperationException(); }
  public static String getApplicationProtocol(SSLSocket s) { throw new UnsupportedOperationException(); }
  public static void setUseEngineSocket(SSLSocketFactory f, boolean enabled) { throw new UnsupportedOperationException(); }
  public static ProviderBuilder newProviderBuilder() { throw new UnsupportedOperationException(); }
  public static final class ProviderBuilder {
    public ProviderBuilder provideTrustManager() { throw new UnsupportedOperationException(); }
    public Provider build() { throw new UnsupportedOperationException(); }
  }
}
''')
PY
find "$WORK/okhttp/okhttp/src/main/java" "$WORK/okio/okio/src/main/java" "$WORK/generated" \
  -name '*.java' > "$WORK/sources.txt"
"$VENDOR/jre/bin/java" -jar "$VENDOR/ecj.jar" -source 8 -target 8 -proc:none -nowarn \
  -classpath "$VENDOR/android.jar" -d "$WORK/classes" @"$WORK/sources.txt"
python3 - "$WORK" "$WORK/test-http.jar" <<'PY'
from pathlib import Path
import sys, zipfile
work=Path(sys.argv[1])
with zipfile.ZipFile(sys.argv[2], 'w', zipfile.ZIP_DEFLATED) as jar:
    for p in sorted((work/'classes').rglob('*.class')):
        name=p.relative_to(work/'classes').as_posix()
        if name.startswith(('okhttp3/', 'okio/')): jar.write(p, name)
    resources=work/'okhttp/okhttp/src/main/resources'
    for p in sorted(resources.rglob('*')):
        if p.is_file(): jar.write(p, p.relative_to(resources).as_posix())
    for project in ['okhttp', 'okio']:
        jar.write(work/project/'LICENSE.txt', 'META-INF/'+project+'-LICENSE.txt')
PY
mv "$WORK/test-http.jar" "$OUT"
