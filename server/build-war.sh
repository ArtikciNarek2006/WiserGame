#!/bin/sh
set -eu

servlet_api="$1"
war="$2"
staging=$(mktemp -d)
trap 'rm -rf -- "$staging"' EXIT

mkdir -p "$staging/WEB-INF/classes" "$staging/WEB-INF/lib"
cp -R index.html css js "$staging/"
if [ -d res ]; then
    cp -R res "$staging/"
fi
cp WEB-INF/web.xml "$staging/WEB-INF/"
cp WEB-INF/lib/mysql-connector-j-8.2.0.jar "$staging/WEB-INF/lib/"

find WEB-INF/src/main/java -name '*.java' > "$staging/sources"
javac --release 17 -encoding UTF-8 -cp "$servlet_api" -d "$staging/WEB-INF/classes" @"$staging/sources"
rm "$staging/sources"
jar --create --file "$war" -C "$staging" .
