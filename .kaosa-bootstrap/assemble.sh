set -e
OUT=$1; MT=$2; SM=$3; MSC=$4
rm -rf "$OUT"; mkdir -p "$OUT"
rsync -a --exclude .git --exclude .gitmodules --exclude SharedModules --exclude MediaServiceCore "$MT"/ "$OUT"/
rsync -a --exclude .git --exclude .gitmodules "$SM"/ "$OUT"/SharedModules/
rsync -a --exclude .git --exclude .gitmodules --exclude SharedModules "$MSC"/ "$OUT"/MediaServiceCore/
cd "$OUT"
rm -rf .github/workflows docs CLAUDE.md CHANGELOG.md CHANGELOG.es.md TRANSLATING.md crowdin.yml .github/ISSUE_TEMPLATE .github/assets tools/update_manifest.py \
  SharedModules/README.md SharedModules/appupdatechecker2/README.md MediaServiceCore/README.md mobile/src/debug/assets/README.md .reuse
find . -name 'CLAUDE.md' -delete
# Upstream test folders carry real Google sign-in tokens; they are not needed to build the app.
find MediaServiceCore SharedModules -type d \( -path '*/src/test' -o -path '*/src/androidTest' \) -prune -exec rm -rf {} +
find . -name 'DiagnosticRedactorTest.java' -delete
